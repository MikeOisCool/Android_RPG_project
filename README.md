# Android RPG Project

Ein Android-RPG, entwickelt mit Kotlin und Jetpack Compose.

## Vision und Lernziel

Dieses Projekt ist als Lernprojekt entstanden. Michael Ouaazzani-Chahdi hat den Code von Anfang an selbst geschrieben und die Funktionen Schritt fuer Schritt aufgebaut. ChatGPT und spaeter Codex wurden als Lernbegleitung genutzt: zum Erklaeren, Nachfragen, Pruefen von Aenderungen, Geben von Hints und zum gemeinsamen Verstehen von Kotlin, Jetpack Compose, ViewModel, StateFlow, Git und sauberer Projektstruktur.

Wichtig ist dabei: Michael moechte die Konzepte wirklich verstehen und nicht nur fertige Loesungen uebernehmen. Deshalb wird Code normalerweise selbst geschrieben, danach gemeinsam gelesen, verbessert und eingeordnet.

## Arbeitsregeln fuer Codex

- TEMP-ERINNERUNG bis Version 1.8: Vor dem Play-Store-Upload die Animations-Debugtexte in GameScreenHoch.kt und GameScreenQuer.kt entfernen; diese Erinnerung danach aus der README löschen.

Projektpfad: `C:\Users\acer\AndroidStudioProjects\FelixQuest`

- Der Nutzer moechte Kotlin/Jetpack Compose selbst lernen und Code-Dateien selbst schreiben.
- Codex soll keine Code-Dateien direkt aendern, ausser der Nutzer bittet ausdruecklich darum.
- Codex soll Code nur nach einer ausdruecklichen Aenderungsaufforderung selbst aendern. Eine Feststellung wie 'das kann weg' ist keine Bitte, die Aenderung selbst vorzunehmen.
- Codex darf Code lesen, erklaeren, Hints geben, Alternativen zeigen und Aenderungen pruefen.
- Die README liegt bei Codex und soll aktuell gehalten werden, besonders mit Datum, wenn wichtige Aenderungen gemacht wurden.
- Wenn Michael `commit` schreibt, soll Codex Aenderungen und README pruefen, die README bei Bedarf aktualisieren und danach genau drei Git-Befehle als kopierbaren Block geben: `git add ...`, `git commit -m "..."` und `git push`.
- Michael fuehrt diese drei Befehle selbst aus. `commit` allein ist keine Erlaubnis fuer Codex, Commit oder Push selbst auszufuehren. Codex darf das nur, wenn Michael ausdruecklich sagt, dass Codex selbst committen oder pushen soll.
- Wenn Michael allgemein `git` schreibt, soll Codex den Git-Stand pruefen und je nach Wunsch passende Befehle vorschlagen; bei `commit` gelten immer die drei Befehle inklusive Push.
- Wenn ein neues Thema begonnen wird, soll Codex sich zuerst in die relevanten Dateien vollstaendig einlesen und erst danach Hints, Bewertungen oder naechste Schritte geben.
- Bei jedem Commit-Wunsch soll Codex pruefen, ob die README oder der Aenderungsverlauf angepasst werden muss. Wenn ein relevanter Eintrag fehlt, soll Codex die README vor den Git-Zeilen angleichen.
- Bei jedem Commit-Wunsch soll Codex nach einer README-Anpassung den eingefuegten oder geaenderten README-Text sichtbar anzeigen, bevor die Git-Zeilen genannt werden.
- Kleine Aenderungen nicht einzeln committen, sondern sinnvoll buendeln.
- Wenn der Nutzer `commit` schreibt, soll Codex vor den Git-Zeilen pruefen, ob es noch eine kleine naheliegende Aenderung gibt, die thematisch zu diesem Commit gehoert. Falls ja, soll Codex Michael zuerst bitten, diese kleine Aenderung noch mitzunehmen.
- Codex soll bei Commit-Wuenschen aktiv fragen: "Passt noch etwas Kleines zu diesem Thema in denselben Commit?" und erst danach die Git-Zeilen geben.
- Lernstil: langsam hinfuehren, keine fertigen Komplettloesungen, ausser der Nutzer fragt ausdruecklich danach. Lieber kleine Hints, Verstaendnisfragen, kleine Challenges und kurze Erklaerungen, damit Michael aktiv mitdenkt und nicht nur abschreibt.
- Michaels Wissensstand ist nicht mehr reiner Anfang. Codex soll ihn als fortgeschrittenen Anfaenger behandeln: nicht alles vorkauen, sondern zuerst Denkfehler finden lassen, kleine Aufgaben stellen und danach gezielt erklaeren.
- Bei einfachen Syntaxfehlern darf Codex kurz direkt helfen. Bei Logik, Architektur, Tests und Compose-State soll Codex erst eine Frage oder einen kleinen Hinweis geben, damit Michael selbst weiterdenkt.
- Codex soll nach Michaels eigener Loesung aktiv pruefen: Passt die Logik? Ist der Name gut? Gibt es einen einfacheren Ausdruck? Passt es zum bestehenden Stil?
- Codex soll Michael passend fordern: erst eine kleine Aufgabe oder Frage stellen, danach das Ergebnis pruefen und dann je nach Verstaendnis mehr fordern oder wieder langsamer erklaeren.
- Codex soll Michael mehr fordern, wenn er ein Thema sichtbar verstanden hat, z.B. durch kleine Zusatztests, Refactoring-Fragen oder "Was passiert bei Level 3?"-Aufgaben.
- Codex soll aber wieder langsamer werden, wenn ein neues Kotlin/Compose-Konzept auftaucht, z.B. `remember`, `by`, `LaunchedEffect`, `Modifier`, `StateFlow` oder Testaufbau.
- Codex soll vor dem naechsten Arbeitsschritt kurz sagen, welchen Schritt es vorschlaegt und warum, damit Michael entscheiden kann, ob dieses Thema jetzt dran ist oder ob ein anderes Thema sinnvoller ist.
- Codex soll darauf achten, nicht zu viele gleichartige Refactor-Schritte direkt hintereinander vorzuschlagen, wenn sie thematisch besser in einen vorherigen Commit gepasst haetten.
- Vor der ersten Play-Store-Erstellung einer neuen App soll Codex Michael daran erinnern, App-Name, Entwickler-/Store-Brand und Paketname/Application-ID bewusst festzulegen. Der Paketname ist fuer Nutzer kaum sichtbar, aber technisch dauerhaft wichtig fuer Google Play, Updates und Eindeutigkeit. Empfehlung: klein geschrieben und im Domain-Stil, z.B. `com.ouazzaniapps.felixquest`.
- In neuen Chats zuerst diese Arbeitsregeln lesen.

## Aenderungsverlauf, neueste Eintraege zuerst

- 2026-12-06: App-Version auf 1.9 (VersionCode 9) angehoben; Hexe ab Spielerlevel 3 als Gegner ergaenzt und Animations-Debugtexte in Hoch- und Querformat auskommentiert. Felix-Bildauswahl fuer ungeruestete Schwerter und Ruestungen ohne Schwert erweitert; Hexenbild verkleinert/versetzt und Skelettbild um 5 Pixel nach oben verschoben.

- 2026-12-06: Fuenf transparente Felix-Grafiken ohne Ruestung mit Holz-, Eisen-, Silber-, Gold- und Diamantschwert als 512x512-Ressourcen ergaenzt und in playerImageRes eingebunden.
- 2026-12-06: Fuenf Felix-Grafiken mit Zauberstab fuer die Ruestungsvarianten ohne ausgeruestetes Schwert hinzugefuegt; playerImageRes zeigt die jeweils angelegte Ruestung auch ohne Waffe.

- 2026-12-06: Die Bildauswahl fuer Questwaffen ignoriert roemische Stufenendungen, sodass alle Stufen dieselbe passende Figurengrafik verwenden. Das Drachenbild wurde leicht nach links versetzt und auf 512x512 Pixel vereinheitlicht.

- 2026-12-05: Acht einzelne Gegnergrafiken fuer Goblin, Geist, Skelett, Wolf, Ork, Troll, Stier und Drache erstellt und in `Bilder/Monster` sowie als 512x512-Ressourcen in `drawable-nodpi` abgelegt.

- 2026-12-05: Die 25 Ausruestungsvarianten und die Basisgrafik als 512x512-PNG-Ressourcen in `app/src/main/res/drawable-nodpi` eingebunden. Die Originale in `Bilder` bleiben erhalten.


- 2026-12-05: Gegner erhalten eigene Krit- und Ausweichchancen, die in beiden Spielformaten angezeigt werden. Der Troll hat 30 Prozent Kritchance und steigert sie bei halben oder weniger HP auf 45 Prozent; der Geist hat 30 Prozent Ausweichchance.


- 2026-12-05: 25 einzeln erzeugte Felix-Grafiken fuer die Kombinationen aus fuenf Ruestungen und fuenf Schwertern ergaenzt. Alle blicken nach rechts und sind auf transparenten 2048x2048-PNG-Leinwaenden mit einheitlicher Figurenhoehe und Grundlinie ausgerichtet. Die Basisgrafik Felix-Pixel-Art wurde an dasselbe Format angepasst.


- 2026-12-05: Der gemeinsame HP-Balken animiert Aenderungen des HP-Anteils weich ueber 350 ms; die bestehenden Farbschwellen bleiben erhalten.

- 2026-12-03: EventResult-Status auf EventStatus-Enum umgestellt; Kauf- und Verkaufsstatus typisiert. Die GameLogic verhindert den Verkauf ausgeruesteter oder nicht vorhandener Items. Das GameViewModel protokolliert Kauf- und Verkaufspreise anhand der tatsaechlichen Gold-Differenz. Tests fuer Kauf-/Verkaufslogs und Verkaufsblockaden ergaenzt.

- 2026-12-04: Fluchtversuche liefern bei zu wenig Gold den Status EventStatus.NOT_ENOUGH_GOLD. Das GameViewModel erzeugt die passende Fluchtmeldung anhand des Status. Tests fuer erfolgreiche und erfolglose Flucht im GameLogic und GameViewModel ergaenzt.

- 2026-12-04: Die GameLogic meldet bei Heilung volle HP mit ALREADY_FULL_HP und zu wenig Gold mit NOT_ENOUGH_GOLD. Das GameViewModel wertet diese Status aus und protokolliert die Heilung nur bei erfolgreicher Anwendung. Unit-Tests fuer volle HP, zu wenig Gold und begrenzte Heilung ergaenzt.

- 2026-12-02: Unbenutztes RemoveInventoryItem-Event samt GameLogic- und ViewModel-Verarbeitung sowie den zwei dazugehoerigen Tests entfernt; Waffen und Ruestungen werden ueber den Shop verkauft.


- 2026-12-01: Event-Handler in GameLogic fuer Heilung, Ausruesten, Entfernen, Kaufen, Verkaufen und Fliehen in eigene Funktionen ausgelagert. README haelt ausserdem fest, dass Hexen wegen ihrer Aehnlichkeit mit dem Helden nicht als Gegner vorgesehen sind.


- 2026-11-15: Kauf-, Verkaufs- und Heilungsbehandlung in eigene GameViewModel-Handler ausgelagert. Treffertexte teilen sich einen Timer; der Mitteltext nutzt einen eigenen Timer. Die gemeinsame Timerfunktion nimmt eine Callback-Loeschaktion entgegen.

- 2026-11-08: Gemeinsame Logik fuer Angriffs-, Flucht- und Speicheraktionen sowie Game-Over- und Log-Scroll-Effekte ausgelagert. Inventarmengen, Gesamtangriff und Gesamtverteidigung werden fuer Hoch- und Querformat gemeinsam berechnet.

- 2026-11-07: Spielstandplaetze erhalten eigene Zustaende fuer leer, belegt und fehlerhaft; Ladefehler werden pro Platz angezeigt, sodass andere Plaetze verfuegbar bleiben. Heiltrank-Events ohne ungenutzten Mengenparameter modelliert und Zaubertrank-Wirkungen auch in der Verkaufsanzeige dargestellt.

- 2026-11-07: README an den aktuellen Stand angepasst: Speichern und Laden als vorhandenes Feature eingeordnet, Zaubertrank-Drops mit zwei unabhaengigen Wuerfen zu je 10 Prozent dokumentiert und die Anzahl der DropTable-Tests auf sechs korrigiert.

- 2026-11-07: Drop-, Gegner- und Item-Dateien in eigene Packages verschoben und Imports angepasst. Kampf-Logtexte nach GameLogText sowie die Quest-Fortschrittsberechnung nach QuestLogic ausgelagert. Unit-Tests erfolgreich; App- und Android-Testcode kompilieren.

- 2026-11-01: Drop-Auswahl in DropTable ausgelagert: levelabhaengige Waffen und Ruestungen, Heiltrank- und Zaubertrank-Drops sowie direkte Heilung. Sechs Unit-Tests pruefen erlaubte Drop-Ergebnisse und Levelgrenzen.

- 2026-10-31: Android-App-Version fuer das naechste Release auf VersionCode 7 und VersionName 1.7 erhoeht.

- 2026-10-31: Vier Zaubertraenke mit fuenf Angriffen Wirkung ergaenzt: kritische Treffer, Schutz vor gegnerischen Krits, garantiertes Ausweichen und nicht ausweichbare eigene Angriffe. Wirkungen und Trankstapel werden im Player gespeichert; Trinken im Inventar aktiviert den Effekt und verbraucht ein Item. Die anfangs verwendete Drop-Chance wurde spaeter angepasst; die aktuellen Werte stehen unter Item-Balancing. Sechs Unit-Tests pruefen Effekte, Verbrauch sowie fehlende Tranke und tote Spieler.

- 2026-10-31: Shop-Button ebenfalls in Schliessen umbenannt, passend zu Inventar und Quests.

- 2026-10-31: Nachts ergaenzen Geister und Skelette die bisherigen levelabhaengigen Gegner. Die aktuelle Tagesphase wird nach Siegen und beim Fliehen beruecksichtigt; laufende Kaempfe bleiben beim Phasenwechsel bestehen. Eigene Gegner-Emojis ergaenzt und Schliessen-Buttons in Inventar und Quests vereinheitlicht.

- 2026-10-31: Gewonnene Kaempfe werden pro besiegtem Gegner im Player gezaehlt, mit dem Spielstand gespeichert und geladen sowie in Hochformat, Querformat und beiden Speicheransichten als Siege angezeigt. Aeltere Spielstaende starten den Zaehler bei 0. Ueberschriften der Speicheransichten vergroessert und unterstrichen.

- 2026-10-31: Sechs Android-Tests fuer Spielstaende ergaenzt: leere Speicherplaetze, vollstaendiges Speichern und Laden, drei unabhaengige Plaetze, gezieltes Ueberschreiben, ungueltige Platznummern und beschaedigte JSON-Dateien. Alle sechs Tests auf Medium Phone und Pixel 8a erfolgreich; eigene Testordner schuetzen vorhandene Spielstaende.

- 2026-10-31: Die Spielanleitung beim Betreten des GameScreens erscheint nur noch auf Level 1; beim Laden hoeherer Level bleibt sie geschlossen.

- Hinweis: Die Datumsangaben sind aus den Git-Commits abgeleitet. Sie zeigen, wann ein Feature oder Refactoring ins Repository gekommen ist.


- 2026-09-08: Paketname/Application-ID fuer den Play-Store-Start auf OuazzaniApps umgestellt; `namespace`, `applicationId`, Kotlin-Packages, Imports und Test-Packages nutzen jetzt `com.ouazzaniapps.felixquest`.
- 2026-09-06: Eigenes Felix-Quest-App-Icon vorbereitet; Launcher-Hintergrund und Vordergrund ersetzen das Android-Standardicon.
- 2026-09-06: App vor dem Play-Store-Test auf Felix Quest umbenannt; App-Name, Packages, Test-Packages, Theme-Name und Gradle-Projektname wurden auf Felix Quest vorbereitet.
- 2026-09-06: GameOverScreen fuer Querformat verbessert; der Screen ist scrollbar und nutzt kompaktere Abstaende, Buttonhoehen und Log-Hoehe im Landscape-Modus.
- 2026-09-06: BattleScene erweitert; die Sonne kann als zusaetzlicher Fliehen-Ausloeser genutzt werden und ist in Hoch- und Querformat angebunden.
- 2026-09-06: Debug-Aktionen hinter einem Secret-Modus vorbereitet; die Debug-Buttons werden nur sichtbar, wenn der Startname das Secret aktiviert.
- 2026-08-31: App-Verlassen und Backstack-Verhalten verbessert; StartScreen und GameOverScreen koennen die App verlassen, GameOver entfernt den toten GameScreen aus dem Zurueck-Stapel.
- 2026-08-31: Quest-Reset und Quest-Start mit ViewModel-Tests abgesichert; `resetGame` setzt Quests auf den Anfangskatalog zurueck und `StartQuest` startet nur die gewaehlte Quest.
- 2026-08-31: Quest-Grundsystem begonnen; Quest-Datenmodell, Quest-Katalog, StartQuest-Event, Quest-State im ViewModel, Quest-Fortschritt nach besiegten Gegnern sowie QuestScreen mit Navigation aus Hoch- und Querformat vorbereitet.
- 2026-08-20: BattleScene-Grafik verbessert; Himmel, Sonne/Wolken, Figuren-Schatten, Plattform-Boden und leichte Idle-Animation ergaenzt.
- 2026-08-17: GameLogic schuetzt tote Spieler vor Ausruestungswechseln; Equip/Unequip fuer Waffen und Ruestungen wird bei Tod ignoriert und mit Tests abgesichert.
- 2026-08-16: Querformat-GameScreen weiter stabilisiert; TopLog, Spielerwerte, Gegnerwerte und Aktionsbuttons wurden klarer in linke und rechte Bereiche aufgeteilt, der Shop ist auch im Querformat erreichbar.
- 2026-08-16: Inventar schuetzt tote Spieler vor Ausruestungswechseln; Waffe und Ruestung koennen nach dem Tod nicht mehr aus- oder angelegt werden.
- 2026-08-15: Arbeitsregeln fuer Codex aktualisiert; Michaels Lernniveau wird als fortgeschrittener Anfaenger eingeordnet, Codex soll aktiver fordern, eigene Loesungen genauer pruefen und bei Commit-Wuenschen thematisch passende kleine Restarbeiten vorher ansprechen.
- 2026-08-04: Stats-Anzeige im Hoch- und Querformat weiter refactored; kleine StatRow/StatQuer-Bausteine reduzieren doppelte Label/Wert-Anzeigen.
- 2026-08-02: GameScreenHoch weiter refactored; PlayerStatsBlock, GameActionButtons und EnemyStatsBlock trennen Anzeige, Werte und Button-Aktionen klarer vom ViewModel.
- 2026-08-01: BattleScene-Tod-Feedback verbessert; beim Besiegen eines Gegners oder beim Tod des Spielers werden Schaden, Tod und Sieg kurz sichtbar angezeigt, bevor zum naechsten Zustand gewechselt wird.
- 2026-07-27: Angriffssperre gegen sehr schnelle Mehrfachklicks eingebaut; AttackEnemy wird bei laufendem Angriff, totem Spieler oder besiegtem Gegner ignoriert und der Angriffsbutton wird im Hoch- und Querformat sichtbar gesperrt.
- 2026-07-26: BattleScene-Feedback verbessert; Treffer-, Ausweich-, Tod- und Siegtexte werden links/rechts an der passenden Kampfposition angezeigt und zeitgesteuert ausgeblendet.
- 2026-07-24: Kritische Treffer werden vor der Verteidigung berechnet; BattleScene zeigt Treffertexte fuer Spieler- und Gegnerangriffe.
- 2026-07-20: Erste 2D-Kampfszene im Hochformat eingebaut; GameScreen ist scrollbaar, BattleScene zeigt Spieler/Gegner mit Namen, HP-Balken und Boden.
- 2026-07-20: Erste Kampfanimation eingebaut; Spieler und Gegner bewegen sich beim Angriff kurz aufeinander zu, BattleScene nutzt gegnerspezifische Icons.
- 2026-07-19: Shop-Logtexte in eigene Hilfsfunktionen ausgelagert und mit GameLogText-Tests abgesichert.
- 2026-07-19: Item-Zustandspruefungen fuer Shop-Events ausgelagert; ViewModel nutzt Helfer fuer ausgeruestete Items, Unique-Items und Waffen/Ruestungen.
- 2026-07-19: Shop-Logs im GameViewModel ergaenzt; doppelte Unique-Kaeufe und Verkauf ausgeruesteter Ausruestung werden abgefangen und mit ViewModel-Tests geprueft.
- 2026-07-19: Shop-Verkaufsbereiche weiter refactored; Verkauf von Traenken, Waffen und Ruestung laeuft ueber gemeinsame Shop-Komponenten. Waffen/Ruestung werden nicht mehr im Inventar weggeworfen, sondern ueber den Shop verkauft.
- 2026-07-19: Shop-Angebotsanzeige weiter refactored; Kaufstatus-Texte und Kaufbutton-Text wurden aus der UI-Entscheidung herausgezogen.
- 2026-07-19: Item-Pruefhelfer aus GameLogic in eigene Datei ItemChecks verschoben.
- 2026-07-19: Item-Icons fuer Shop und Inventar eingefuehrt; gemeinsame UI-Text-Hilfe fuer Item-Icons angelegt und Preis-Texte kompakter gemacht.
- 2026-07-19: Verkaufspruefung fuer vorhandene Inventar-Items ausgelagert und getestet.
- 2026-07-19: Unit-Tests fuer Item-Zustandshelfer ergaenzt.
- 2026-07-19: Shop-Kaufpruefungen fuer volle Heiltrank-Stacks und Unique-Items vereinheitlicht; GameLogic, ViewModel und ShopScreen nutzen gemeinsame Helfer.
- 2026-07-18: Shop-UI-Texte und Button-Darstellung ueberarbeitet; eigene Shop-Section und Shop-Buttons eingefuehrt, leere Texte zentriert und Shop-Verlassen-Button korrekt ausserhalb der Waffenliste platziert.
- 2026-07-15: GameLogic-Tests fuer Shop-Kauflogik ergaenzt; Heiltrank-Stacking, fehlendes Gold, Verkaufspreise und doppelte Waffenkaeufe werden geprueft.
- 2026-07-14: Haendler/Shop-Screen umgesetzt: levelabhaengige Angebote, Kaufen und Verkaufen, Gold-Pruefung, Stack-Limit fuer Heiltraenke sowie Verkaufsschutz fuer ausgeruestete Waffen/Ruestungen.
- 2026-07-11: GameLog-Meldungen fuer Angriff, Entfernen von Inventar-Items sowie Ablegen von Waffe und Ruestung ergaenzt.
- 2026-07-11: Haendler-Konzept mit levelabhaengigem Angebot, dynamischen Heiltrank-Preisen und Verkaufspreisen dokumentiert.
- 2026-07-11: Item-Balancing fuer Heiltraenke, Waffen und Ruestungen zentral in der README dokumentiert.
- 2026-07-08: Inventory-Logiktests und DropManager-Tests wurden ergaenzt; grosser Heiltrank Level-1-Test wurde vom Nutzer geschrieben und verstanden.
- 2026-07-08: Arbeitsregeln fuer Codex sowie Vision und Lernziel in der README festgehalten: Nutzer schreibt Code selbst, Codex erklaert/prueft und haelt README aktuell.
- 2026-07-08: Waffe und Ruestung koennen im Inventar abgelegt werden, ohne aus dem Inventar entfernt zu werden; GameLogic-Tests dafuer wurden vom Nutzer ergaenzt.
- 2026-07-06: Inventory-Item-Display weiter verfeinert.
- 2026-07-06: RemoveInventoryItem/Event/Logic/ViewModel/UI eingebaut; nicht ausgeruestete Waffen/Ruestungen koennen aus dem Inventar entfernt werden.
- 2026-07-05: Dodge-Handling, Dodge-Chancen und Dodge-Logging klarer getrennt.
- 2026-07-05: Potion-Usage-Logic und Potion-Logging getrennt/refactored.
- 2026-07-05: DamageResult eingefuehrt und Damage-Logik/Combat-Berechnung schrittweise geklaert.
- 2026-07-05: Inventory-Item-Vorbereitung in sichtbare Potion/Weapon/Armor-Listen geklaert.
- 2026-07-05: Base-Damage, Attack-Berechnung und Combat-Damage-Results extrahiert/refactored.
- 2026-07-04: InventorySection und EquipItem UI refactored; PotionItem als eigene Composable extrahiert.
- 2026-07-04: Game-Balance-Werte im GameViewModel extrahiert.
- 2026-07-03: Drops refactored und Inventory-UI verbessert.
- 2026-06-30: Drop- und Combat-Systeme weiter refactored.
- 2026-06-28: Weapon-Equip-System auf Item-Objekte umgestellt; Armor-System mit Ausruesten, Defense und Inventar-Updates eingebaut.
- 2026-06-28: Compose Previews fuer Game Screens ergaenzt; Game Screens, Player-Stats-Layout und scrollbares Inventar verbessert.
- 2026-06-28: DropManager und Item-Drop-System refactored; Inventory-Handling verbessert.
- 2026-06-27: Inventar erweitert; Waffen, Heiltraenke, Item-System und Waffenlogik wurden aufgebaut/refactored.
- 2026-06-14: Projektbasis gestartet (`RPG Version 0.1`), README angelegt, erste Kampf- und Drop-Logik refactored.

## Aktuelle Features

- Drei lokale Speicherplaetze mit Laden, Ueberschreibabfrage und Anzeige von Name, Level, Siegen und Speicherdatum; gespeichert werden Spieler samt Inventar und Ausruestung, Gegner, Quests, Kampflog und Tageszeit.
- Tag-Nacht-Zyklus ueber 120 Sekunden mit Mond und Sternen; nachts koennen Geister und Skelette erscheinen. Die Hexe kann ab Spielerlevel 3 als Gegner auftreten.
- Vier Zaubertraenke mit jeweils fuenf Angriffen Wirkung; aktive Wirkungen werden mit dem Player gespeichert.
- Siege werden pro besiegtem Gegner gezaehlt und mit dem Spielstand gespeichert.
- Linke Wolke/linker Stern oeffnet Quests, rechte Wolke/rechter Stern das Inventar; Sonne und Mond dienen zum Fliehen.
- Kampflog auf die letzten 1000 Eintraege begrenzt.


- Kampfsystem - seit 2026-06-14, mehrfach refactored am 2026-07-05
- Kritische Treffer - seit 2026-06-14, Chance/Benennung refactored am 2026-07-05
- Ausweichen - seit 2026-06-14, shared Dodge-Handling refactored am 2026-07-05
- XP-System - seit 2026-06-14
- Levelsystem - seit 2026-06-14
- Gegner-Skalierung - seit 2026-06-14
- Navigation - seit 2026-06-14
- Inventarsystem - erweitert am 2026-06-27
- Waffen - hinzugefuegt/umgebaut am 2026-06-27, Equip-System auf Item-Objekte umgestellt am 2026-06-28
- Ruestung/Ausruestung - hinzugefuegt am 2026-06-28
- Heiltraenke - hinzugefuegt am 2026-06-27, Potion-Logik refactored am 2026-07-05
- Grosser Heiltrank - nachweisbar seit 2026-06-27, Tests ergaenzt am 2026-07-08
- Heiltrank-Drops - nachweisbar seit 2026-06-14, DropManager refactored am 2026-06-28
- Inventar-Screen - seit 2026-06-14, UI refactored am 2026-07-04 und 2026-07-06
- Items aus Inventar entfernen - frueher hinzugefuegt am 2026-07-06, inzwischen entfernt; Waffen und Ruestungen werden ueber den Shop verkauft
- Waffe und Ruestung ablegen - hinzugefuegt am 2026-07-08
- Hoch- und Querformat - Game-Screen-Previews/Layout verbessert am 2026-06-28
- Inventory- und DropManager-Tests - hinzugefuegt am 2026-07-08
- Haendler/Shop-Screen - hinzugefuegt am 2026-07-14
- Items kaufen und verkaufen - hinzugefuegt am 2026-07-14
- Shop-Kauflogik-Tests - hinzugefuegt am 2026-07-15
- Shop-UI-Texte und Shop-Buttons - ueberarbeitet am 2026-07-18
- Shop-Verkaufsbereiche - refactored am 2026-07-19
- Shop-Angebotsstatus - refactored am 2026-07-19
- Shop-Logs und ViewModel-Tests - hinzugefuegt am 2026-07-19
- Shop-Logtexte - refactored und getestet am 2026-07-19
- Shop-Item-Zustandspruefungen - refactored am 2026-07-19
- Item-Zustandshelfer-Tests - hinzugefuegt am 2026-07-19
- Shop-Kaufpruefungen - vereinheitlicht am 2026-07-19
- Inventar-Verkaufspruefung - refactored und getestet am 2026-07-19
- ItemChecks-Datei - angelegt am 2026-07-19
- Item-Icons in Shop und Inventar - hinzugefuegt am 2026-07-19
- 2D-Kampfszene im Hochformat - hinzugefuegt am 2026-07-20
- Kampfanimation in BattleScene - hinzugefuegt am 2026-07-20
- BattleScene-Treffertexte und Krit-Schadensberechnung - angepasst am 2026-07-24
- BattleScene-Feedbacktexte fuer Treffer, Ausweichen, Tod und Sieg - angepasst am 2026-07-26
- Angriffssperre fuer schnelle Mehrfachklicks - hinzugefuegt am 2026-07-27
- BattleScene-Tod- und Siegfeedback - verbessert am 2026-08-01
- GameScreenHoch-UI-Bloecke und Button-Aktionen - refactored am 2026-08-02
- Stat-Anzeigen fuer Hoch- und Querformat - refactored am 2026-08-04
- Querformat-GameScreen mit eigenem TopLog, Shop-Aktion und klarerer Bereichsaufteilung - verbessert am 2026-08-16
- Ausruestungsaenderungen werden blockiert, wenn der Spieler tot ist - hinzugefuegt am 2026-08-16
- GameLogic-Tests fuer blockierte Ausruestungswechsel bei totem Spieler - hinzugefuegt am 2026-08-17
- BattleScene-Grafik mit Himmel, Deko, Schatten, Plattform-Boden und leichter Idle-Animation - verbessert am 2026-08-20
- Quest-Grundsystem mit QuestScreen, StartQuest-Event und Fortschritt fuer gestartete Quests - begonnen am 2026-08-31
- Quest-Reset und Quest-Start-Verhalten im ViewModel getestet - hinzugefuegt am 2026-08-31
- App-Verlassen ueber StartScreen und GameOverScreen sowie GameOver-Backstack verbessert - angepasst am 2026-08-31
- Debug-Modus fuer Entwickleraktionen per Startnamen-Secret - vorbereitet am 2026-09-06
- Sonne in der BattleScene als Fliehen-Ausloeser in Hoch- und Querformat - hinzugefuegt am 2026-09-06
- GameOverScreen im Querformat scrollbar und kompakter dargestellt - verbessert am 2026-09-06
- App-ID, Namespace, Packages und Projektname fuer Felix Quest umbenannt - angepasst am 2026-09-06
- Paketname/Application-ID fuer OuazzaniApps - angepasst am 2026-09-08
- Eigenes Felix-Quest-App-Icon - vorbereitet am 2026-09-06
- GameScreenHoch ohne Debug-Modus optisch ausgeglichen - verbessert am 2026-09-06

## Item-Balancing

- Heiltraenke skalieren mit dem Spieler-Level.
- Waffen haben feste Schadenswerte.
- Ruestungen haben feste Verteidigungswerte.
- Heiltrank-Preise koennen levelabhaengig berechnet werden, weil Heiltraenke mit hoeherem Level staerker wirken.

### Aktuelle Drop-Chancen

- Zaubertraenke: zwei unabhaengige Wuerfe pro besiegtem Gegner, jeweils mit 10 Prozent Chance. Jeder erfolgreiche Wurf waehlt einen der vier Zaubertraenke zufaellig aus; zwei gleiche oder verschiedene Traenke sind moeglich.
- Daraus ergeben sich vor Anwendung des Inventarlimits: 81 Prozent kein Zaubertrank, 18 Prozent genau einer und 1 Prozent zwei. Die Chance auf mindestens einen betraegt 19 Prozent.
- Waffen: 40 Prozent innerhalb der unterstuetzten Levelbereiche 1 bis 10.
- Ruestungen: 50 Prozent innerhalb der unterstuetzten Levelbereiche 0 bis 11.
- Kleiner Heiltrank: 30 Prozent; grosser Heiltrank: 20 Prozent; direkte Heilung nach dem Kampf: 30 Prozent. Diese Wuerfe erfolgen unabhaengig voneinander.

## Haendler-Konzept

Der Haendler ist als eigener Shop-Screen umgesetzt. Er verkauft Items levelabhaengig und nutzt Gold als Waehrung. Der Einstieg zum Haendler kann spaeter nach einem Level-Up angeboten werden, z.B. mit der Frage: "Moechtest du zum Haendler gehen?"

### Angebot

Das Haendler-Angebot ist erstmal fest und vom Spieler-Level abhaengig. Dadurch bleibt das Balancing verstaendlich und die Logik leichter lernbar.

- Level 1-2: kleine Heiltraenke, Holzschwert, einfache Ruestung
- Level 3-4: grosser Heiltrank, Eisenschwert, Eisen-Ruestung
- Level 5-6: bessere oder seltenere Ausruestung/Waffen
- Spaeter: optional zufaellige Tagesangebote oder Rabatte

### Preise

Jedes Item hat einen Grundpreis (`itemPrice`).

Der Kaufpreis wird mit `buyPrice(item, playerLevel)` berechnet.

- Waffen und Ruestungen behalten erstmal ihren festen Grundpreis.
- Heiltraenke werden mit hoeherem Spieler-Level teurer, weil sie durch die Level-Skalierung auch staerker wirken.

Der Verkaufspreis wird aus dem aktuellen Kaufpreis abgeleitet:

```kotlin
sellPrice = 50% von buyPrice(item, playerLevel)
```

Dadurch muss nicht gespeichert werden, zu welchem Preis ein Item frueher gekauft wurde.

### Kaufen

Beim Kaufen gelten folgende Regeln:

- Der Spieler braucht genug Gold.
- Das Item muss fuer das aktuelle Level freigeschaltet sein.
- Stackbare Items wie Heiltraenke duerfen das Maximum nicht ueberschreiten.
- Wenn ein Stack voll ist, erscheint eine Meldung im GameLog.
- Unique Items wie Waffen und Ruestungen sollen nicht doppelt gekauft werden.

### Verkaufen

Beim Verkaufen gelten folgende Regeln:

- Der Spieler bekommt Gold entsprechend dem Verkaufspreis.
- Heiltraenke werden stueckweise verkauft.
- Waffen und Ruestungen werden als ganzes Item verkauft.
- Ausgeruestete Waffen und Ruestungen werden im Shop nicht als verkaufbar angeboten.

## Naechste Lernfelder

- Tests fuer neue GameLogic-Regeln konsequenter schreiben
- ViewModel-Logs und GameLogic-Zustand sauber getrennt halten
- Compose-Layouts weiter in kleine, wiederverwendbare Bausteine aufteilen
- BattleScene und Querformat-UI weiter stabilisieren
- Bestehende Features wie Haendler, Kampfanimationen und BattleFeedback weiter verbessern

## Geplante Features

- Bestehende Quest-Abschluesse, Belohnungen und Wiederholungen umfassender testen; spaeter weitere Quest-Arten ergaenzen
- Bessere Grafik/Assets

## Technologien

- Kotlin
- Jetpack Compose
- ViewModel
- StateFlow
- Navigation Compose
- JUnit
- Coroutines

## Status

Lernprojekt in aktiver Entwicklung

### Letzte Aenderungen

- 2026-12-01: Kaufpruefungen geben aus GameLogic ein EventResult mit Player und Status zurueck; GameViewModel uebersetzt die Statuscodes fuer vollen Traenkestapel, bereits vorhandene Items und zu wenig Gold in Logtexte. Tests pruefen Status, Logtexte und den Vorrang eines vollen Stapels bei fehlendem Gold. Unit-Tests erfolgreich.


- 2026-10-30: Tag-Nacht-Zyklus auf 120 Sekunden verkuerzt (50 Sekunden Tag, 10 Sekunden Abenddaemmerung, 50 Sekunden Nacht, 10 Sekunden Morgendaemmerung). Der Mond wird nachts vor den Sternen gezeichnet. Die Textausrichtung von GameButtonHoch ist pro Button einstellbar; Gespeicherter Fortschritt nutzt zentrierten Text. Die erste Wolf-Quest verlangt jetzt 6 Woelfe, Folgestufen verdoppeln das Ziel weiterhin.

- 2026-10-30: Lokale Spielstaende mit drei Speicherplaetzen vorbereitet: Spieler samt Inventar und Ausruestung, Gegner, Quests, Kampflog und Tageszeit werden als JSON mit Speicherdatum gesichert und wiederhergestellt. Speicher- und Ladeansichten zeigen leere oder belegte Plaetze; belegte Plaetze werden erst nach Bestaetigung ueberschrieben. Speicheraktionen sind in Hoch- und Querformat angebunden. Laufende Heilungs-, Belohnungs- und Kampftext-Jobs werden beim Laden und Zuruecksetzen abgebrochen. Offen bleiben die Anzeige von Schreibfehlern, die Zurueck-Sperre waehrend des Speicherns, der Geraetetest und der Highscore.

- 2026-10-30: Tag-Nacht-Zyklus mit 5 Minuten Tag, 1 Minute Abenddaemmerung, 3 Minuten Nacht und 1 Minute Morgendaemmerung ergaenzt. Die Spielzeit pausiert ausserhalb des aktiven Spielbildschirms und bei Tod; neue Durchlaeufe starten am Tag. Himmelsfarben wechseln weich ueber 10 Sekunden, nachts erscheinen Mond und drei Sterne. Linke Wolke/linker Stern oeffnet Quests, rechte Wolke/rechter Stern das Inventar; Sonne und Mond dienen zum Fliehen. Bedienhinweise in Hoch- und Querformat angepasst.

- 2026-10-30: Kampflog auf die letzten 1000 Eintraege begrenzt und Logcat-Ausgabe in addLog deaktiviert; automatisches Scrollen in Hoch- und Querformat reagiert auf den Log-Inhalt statt nur auf die Anzahl. App-Version auf 1.6 (Versionscode 6) gesetzt.

- 2026-10-26: Quest-Beschreibung als Getter berechnet, damit sie bei Folgestufen automatisch die aktuelle Zielanzahl anzeigt.

- 2026-10-26: Troll ab Spielerlevel 8 und Drache ab Spielerlevel 12 als zufaellige Gegner ergaenzt; beide erhalten eigene Kampfwerte, Gold-/XP-Belohnungen und Symbole in der BattleScene.

- 2026-10-26: Silber-, Gold- und Diamantenruestung mit eigenen Preisen und Verteidigungswerten ergaenzt; Shop-Angebote und levelabhaengige Ruestungsdrops erweitert. App-Version im Build auf 1.4 (Versionscode 4) gesetzt.

- 2026-10-11: Quest-Waffen-Stufen vereinheitlicht; Quest-Belohnungswaffen behalten Basisnamen, die sichtbare Stufe wird zentral fuer Drop und QuestScreen erzeugt.




- 2026-10-11: Quest-Spezialwaffen koennen nun Stufen im Namen und staerkere Folgebelohnungen erhalten; Level-Up-Sprachausgabe wartet auf bereites TextToSpeech und Gegner-Treffer bewegen auch die Figur.
- 2026-09-14: BattleScene lebendiger gemacht; Figuren bewegen sich staerker im Idle, Schatten reagieren auf Bewegung und Treffer, Gegnerklicks ohne sichtbaren Ripple und Level-Up kann per TextToSpeech gesprochen werden.
- 2026-09-13: BattleScene-Optik und Bedienung verbessert; Hochformat zeigt groessere Sonne und Wolken, eine dritte Wolke wurde ergaenzt, schnelle Angriffsklicks starten die Animation kontrollierter und Spezialwaffen koennen im Shop verkauft werden.
- 2026-09-13: Quest-Spezialwaffen begonnen; Goblin-, Wolf- und Stier-Quests zeigen ihre Waffenbelohnung im QuestScreen an und koennen eigene Waffen ins Inventar legen, die als Spezialwaffen ausgeruestet und verkauft werden koennen.




