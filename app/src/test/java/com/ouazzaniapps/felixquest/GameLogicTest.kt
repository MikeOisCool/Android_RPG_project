package com.ouazzaniapps.felixquest

import com.ouazzaniapps.felixquest.item.GameItems
import com.ouazzaniapps.felixquest.item.Inventory
import com.ouazzaniapps.felixquest.item.Item
import com.ouazzaniapps.felixquest.item.ItemNamen
import com.ouazzaniapps.felixquest.item.hasItemInInventory
import com.ouazzaniapps.felixquest.item.isEquippedItem
import com.ouazzaniapps.felixquest.item.isPotionStackFull
import com.ouazzaniapps.felixquest.item.isUniqueItemAlreadyInInventory
import com.ouazzaniapps.felixquest.item.isWeaponOrArmor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GameLogicTest {

    @Test
    fun useAmountOfPotionFromOnetoTwo() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.healPotion))
        )

        val updatedPlayer = handleEvent(player, GameEvent.BuyItem(GameItems.healPotion)).player

        val potion = updatedPlayer.inventory.items.single()

        assertEquals(2, potion.amount)
        assertEquals(ItemNamen.HEILTRANK, potion.name)
    }

    @Test
    fun notEnoughGold() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.healPotion)),
            gold = 0
        )
        var updatedPlayer = player
        repeat(12) {
            updatedPlayer =
                handleEvent(updatedPlayer, GameEvent.BuyItem(GameItems.healPotion)).player
        }
        val result = handleEvent(updatedPlayer, GameEvent.BuyItem(GameItems.healPotion))
        val potion = updatedPlayer.inventory.items.single()
        assertEquals(1, potion.amount)
        assertEquals(0, updatedPlayer.gold)
        assertEquals(EventStatus.NOT_ENOUGH_GOLD, result.status)
        assertEquals(updatedPlayer, result.player)

    }

    @Test
    fun buyPotionIncreasesAmount() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.healPotion)),
            gold = 200
        )
        var updatedPlayer = player
        for (x in 1..12) {
            updatedPlayer =
                handleEvent(updatedPlayer, GameEvent.BuyItem(GameItems.healPotion)).player
        }
        val result = handleEvent(updatedPlayer, GameEvent.BuyItem(GameItems.healPotion))
        val potion = updatedPlayer.inventory.items.single()
        assertEquals(10, potion.amount)
        assertEquals(110, result.player.gold)
        assertEquals(EventStatus.FULL_POTION_STACK, result.status)
        assertEquals(updatedPlayer, result.player)

    }

    @Test
    fun potionStackFullReturnsTrueAtTen() {
        val inventory = Inventory(
            items = listOf(GameItems.healPotion.copy(amount = 10))
        )

        val result = isPotionStackFull(
            item = GameItems.healPotion,
            inventory = inventory
        )

        assertTrue(result)
    }

    @Test
    fun sellPotionIncreasesGold() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.healPotion)),
            gold = 200
        )
        val eventResult = handleEvent(player, GameEvent.SellItem(GameItems.healPotion))

        assertEquals(205, eventResult.player.gold)
    }

    @Test
    fun sellPotionRemovesPotionFromInventory() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.healPotion.copy(amount = 1))),
            gold = 200
        )
        val eventResult = handleEvent(player, GameEvent.SellItem(GameItems.healPotion))

        assertEquals(emptyList<Item>(), eventResult.player.inventory.items)
        assertEquals(205, eventResult.player.gold)
        assertNull(eventResult.status)
    }

    @Test
    fun buyWithoutGoldDoesNothing() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.healPotion)),
            gold = 0
        )
        var updatedPlayer = player
        repeat(12) {
            updatedPlayer =
                handleEvent(updatedPlayer, GameEvent.BuyItem(GameItems.healPotion)).player
        }
        val result = handleEvent(updatedPlayer, GameEvent.BuyItem(GameItems.healPotion))
        val potion = updatedPlayer.inventory.items.single()
        assertEquals(1, potion.amount)
        assertEquals(0, updatedPlayer.gold)
        assertEquals(EventStatus.NOT_ENOUGH_GOLD, result.status)
        assertEquals(updatedPlayer, result.player)

    }

    @Test
    fun usePotionHealsPlayerAndRemovesLastPotion() {
        val player = testPlayer(
            hp = 50,
            inventory = Inventory(items = listOf(GameItems.healPotion))
        )

        val eventResult = handleEvent(player, GameEvent.UsePotion)

        assertEquals(70, eventResult.player.hp)
        assertEquals(emptyList<Item>(), eventResult.player.inventory.items)
    }

    @Test
    fun useBigPotionScalesHealWithPlayerLevel1() {
        val player = testPlayer(
            hp = 20,
            inventory = Inventory(items = listOf(GameItems.healBigPotion))
        )

        val eventResult = handleEvent(player, GameEvent.UseBigPotion)

        assertEquals(70, eventResult.player.hp)
        assertEquals(emptyList<Item>(), eventResult.player.inventory.items)
    }

    @Test
    fun useBigPotionScalesHealWithPlayerLevel3() {
        val player = testPlayer(
            hp = 20,
            maxHp = 120,
            level = 3,
            inventory = Inventory(items = listOf(GameItems.healBigPotion))
        )

        val eventResult = handleEvent(player, GameEvent.UseBigPotion)

        assertEquals(84, eventResult.player.hp)
        assertEquals(emptyList<Item>(), eventResult.player.inventory.items)
    }

    @Test
    fun equipWeaponOnlyWorksWhenWeaponIsInInventory() {
        val player = testPlayer(inventory = Inventory(items = emptyList()))

        val eventResult = handleEvent(player, GameEvent.EquipWeapon(GameItems.woodWeapon))

        assertNull(eventResult.player.equippedWeapon)
    }

    @Test
    fun equippedWeaponCannotBeSold() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.woodWeapon)),
            equippedWeapon = GameItems.woodWeapon
        )
        val sellWoodWeapon = handleEvent(player, GameEvent.SellItem(GameItems.woodWeapon))

        assertEquals(player, sellWoodWeapon.player)
        assertEquals(EventStatus.WEAPON_CANNOT_BE_SOLD_IS_EQUIPPED, sellWoodWeapon.status)
    }

    @Test
    fun equippedArmorCannotBeSold() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.simpleArmor)),
            equippedArmor = GameItems.simpleArmor
        )
        val sellArmor = handleEvent(player, GameEvent.SellItem(GameItems.simpleArmor))

        assertEquals(player, sellArmor.player)
        assertEquals(EventStatus.ARMOR_CANNOT_BE_SOLD_IS_EQUIPPED, sellArmor.status)
    }

    @Test
    fun cannotSellItemMissingFromInventory() {
        val player = testPlayer(
            inventory = Inventory(items = emptyList())
        )
        val sellArmor = handleEvent(player, GameEvent.SellItem(GameItems.simpleArmor))
        assertEquals(player, sellArmor.player)
        assertEquals(EventStatus.ITEM_NOT_IN_INVENTORY, sellArmor.status)
    }

    @Test
    fun hasItemInInventoryReturnsTrueWhenItemExists() {
        val inventory = Inventory(items = listOf(GameItems.woodWeapon))

        val result = hasItemInInventory(
            item = GameItems.woodWeapon,
            inventory = inventory
        )

        assertTrue(result)
    }

    @Test
    fun hasItemInInventoryReturnsFalseWhenItemIsMissing() {
        val inventory = Inventory(items = emptyList())

        val result = hasItemInInventory(
            item = GameItems.woodWeapon,
            inventory = inventory
        )

        assertFalse(result)
    }

    @Test
    fun buyWeaponDoesNotAddDuplicateWeapon() {
        val player = testPlayer(
            inventory = Inventory(items = emptyList()),
            gold = 100
        )
        var result = handleEvent(player, GameEvent.BuyItem(GameItems.woodWeapon))
        result = handleEvent(result.player, GameEvent.BuyItem(GameItems.woodWeapon))
        result = handleEvent(result.player, GameEvent.BuyItem(GameItems.woodWeapon))

        val weapon = result.player.inventory.items.single()

        assertEquals(ItemNamen.HOLZSCHWERT, weapon.name)
        assertEquals(1, weapon.amount)
        assertEquals(EventStatus.ALREADY_IN_INVENTORY, result.status)
        assertEquals(90, result.player.gold)
    }

    @Test
    fun sellWeaponIncreasesGoldAndRemovesIt() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.woodWeapon)),
        )
        val eventResult = handleEvent(player, GameEvent.SellItem(GameItems.woodWeapon))
        assertEquals(55, eventResult.player.gold)
        assertEquals(emptyList<Item>(), eventResult.player.inventory.items)
    }

    @Test
    fun weaponUnequipsIt() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.woodWeapon)),
            equippedWeapon = GameItems.woodWeapon
        )

        val eventResult = handleEvent(
            player,
            GameEvent.UnequipWeapon
        )

        assertNotNull(player.equippedWeapon)
        assertNull(eventResult.player.equippedWeapon)
        assertEquals(listOf(GameItems.woodWeapon), eventResult.player.inventory.items)
    }

    @Test
    fun armorUnequipsIt() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.simpleArmor)),
            equippedArmor = GameItems.simpleArmor
        )

        val eventResult = handleEvent(
            player,
            GameEvent.UnequipArmor
        )

        assertNotNull(player.equippedArmor)
        assertNull(eventResult.player.equippedArmor)
        assertEquals(listOf(GameItems.simpleArmor), eventResult.player.inventory.items)
    }

    @Test
    fun weaponIsWeaponOrArmor() {
        val result = isWeaponOrArmor(GameItems.woodWeapon)

        assertTrue(result)
    }

    @Test
    fun potionIsNotUniqueItemAlreadyInInventory() {
        val inventory = Inventory(items = listOf(GameItems.healPotion))

        val result = isUniqueItemAlreadyInInventory(
            item = GameItems.healPotion,
            inventory = inventory
        )

        assertFalse(result)
    }

    @Test
    fun equippedWeaponIsEquippedItem() {
        val player = testPlayer(
            inventory = Inventory(items = listOf(GameItems.woodWeapon)),
            equippedWeapon = GameItems.woodWeapon
        )

        val result = isEquippedItem(
            item = GameItems.woodWeapon,
            player = player
        )

        assertTrue(result)
    }

    @Test
    fun criticalEnemyDamageAppliesBeforeDefense() {
        val criticalDamage = calculateDamage(
            attackDamage = 8,
            critChance = 100,
            critMultiplier = 2
        )

        val finalDamage = calculateDamageAfterDefense(
            incomingDamage = criticalDamage.amount,
            defenderDefense = 10
        )

        assertTrue(criticalDamage.isCritical)
        assertEquals(6, finalDamage)
    }

    @Test
    fun deadPlayerCannotEquipWeapon() {
        val player = testPlayer(
            hp = 0,
            isDead = true,
            inventory = Inventory(items = listOf(GameItems.woodWeapon))
        )

        val updatedPlayer = handleEvent(player, GameEvent.EquipWeapon(GameItems.woodWeapon)).player

        assertEquals(player, updatedPlayer)
    }

    @Test
    fun deadPlayerCannotUnequipWeapon() {
        val player = testPlayer(
            hp = 0,
            isDead = true,
            inventory = Inventory(items = listOf(GameItems.woodWeapon)),
            equippedWeapon = GameItems.woodWeapon
        )

        val updatedPlayer = handleEvent(player, GameEvent.UnequipWeapon).player

        assertEquals(player, updatedPlayer)
    }

    @Test
    fun deadPlayerCannotEquipArmor() {
        val player = testPlayer(
            hp = 0,
            isDead = true,
            inventory = Inventory(items = listOf(GameItems.ironArmor))
        )

        val updatedPlayer = handleEvent(player, GameEvent.EquipArmor(GameItems.ironArmor)).player

        assertEquals(player, updatedPlayer)
    }

    @Test
    fun deadPlayerCannotUnequipArmor() {
        val player = testPlayer(
            hp = 0,
            isDead = true,
            inventory = Inventory(items = listOf(GameItems.ironArmor)),
            equippedArmor = GameItems.ironArmor
        )

        val updatedPlayer = handleEvent(player, GameEvent.UnequipArmor).player

        assertEquals(player, updatedPlayer)
    }

    @Test
    fun cannotFleeWithNotEnoughGold() {
        val player = testPlayer(
            gold = 0
        )

        val eventResult = handleEvent(player, GameEvent.Flee)

        assertEquals(EventStatus.NOT_ENOUGH_GOLD, eventResult.status)
        assertEquals(player, eventResult.player)
    }

    @Test
    fun canFleeWithEnoughGold() {
        val player = testPlayer(
            gold = 100
        )
        val eventResult = handleEvent(player, GameEvent.Flee)

        assertEquals(80, eventResult.player.gold)
        assertNull(eventResult.status)
    }

    @Test
    fun canFleeWithEnoughGoldLevel3() {
        val player = testPlayer(
            gold = 100,
            level = 3
        )
        val eventResult = handleEvent(player, GameEvent.Flee)

        assertEquals(60, eventResult.player.gold)
        assertNull(eventResult.status)
    }

    @Test
    fun canFleeWithExactGold() {
        val player = testPlayer(
            gold = 20,
            level = 1
        )

        val eventResult = handleEvent(player, GameEvent.Flee)

        assertEquals(0, eventResult.player.gold)
        assertNull(eventResult.status)
    }

    @Test
    fun cannotHealAlreadyFullHp() {
        val player = testPlayer(
            hp = 100,
            gold = 0
        )
        val eventResult = handleEvent(player, GameEvent.Heal(amount = 50))
        assertEquals(player, eventResult.player)
        assertEquals(EventStatus.ALREADY_FULL_HP, eventResult.status)
    }

    @Test
    fun cannotHealNoGold() {
        val player = testPlayer(
            hp = 80,
            gold = 0
        )
        val eventResult = handleEvent(player, GameEvent.Heal(amount = 50))
        assertEquals(player, eventResult.player)
        assertEquals(EventStatus.NOT_ENOUGH_GOLD, eventResult.status)
    }

    @Test
    fun canHealWithGold() {
        val player = testPlayer(
            hp = 80,
            gold = 100
        )
        val eventResult = handleEvent(player, GameEvent.Heal(amount = 50))
        assertEquals(100, eventResult.player.hp)
        assertEquals(50, eventResult.player.gold)
        assertNull(eventResult.status)
    }
    private fun testPlayer(
        hp: Int = 100,
        maxHp: Int = 100,
        level: Int = 1,
        inventory: Inventory = Inventory(items = emptyList()),
        equippedWeapon: Item? = null,
        equippedArmor: Item? = null,
        gold: Int = 50,
        isDead: Boolean = false
    ): Player {
        return Player(
            name = "TestPlayer",
            inventory = inventory,
            hp = hp,
            maxHp = maxHp,
            attack = 10,
            equippedWeapon = equippedWeapon,
            equippedArmor = equippedArmor,
            gold = gold,
            isDead = isDead,
            level = level
        )
    }
}

