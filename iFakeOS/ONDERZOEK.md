# iFakeOS • iOS op een Android-beginscherm

Ontwerpstudie en gebruiksgids · iOS 26 en 27 · Omalauncher · 21 december 2026

## 01  Wat je dagelijks merkt

Het beginscherm geeft antwoord op drie vragen. Hoe laat is het, wat komt er straks en hoe kom ik bij mijn apps? De klok krijgt de meeste ruimte. Onder de klok verschijnen een afspraak, eventueel de eerstvolgende wekker en de actieve mediasessie. Zoeken en de dock zitten binnen bereik van je duim. De achtergrond van het scherm zelf blijft transparant.

Veeg naar rechts voor de agenda en naar links voor de widgets. Veeg omhoog voor apps en omlaag voor het bedieningspaneel. Veeg in het bedieningspaneel naar rechts voor meldingen. Binnen de dock schuif je de pictogrammen apart opzij.

De drie belangrijkste nieuwe keuzes vind je bij **Aa** in het bedieningspaneel, bij **A–Z** in de appbibliotheek en door de **agendakaart lang in te drukken**. De laatste handeling wisselt tussen de naam van een afspraak en het neutrale woord Afspraak. Bij de volgende keer blijft je keuze bewaard.

## 02  Hoe het onderzoek is uitgevoerd

Ik heb de ontwerpprincipes en technische sessies van Apple naast de iPhone-gebruikershandleiding gelegd. De handleiding beschrijft wat iemand met een iPhone kan doen. De ontwerpsessies verklaren waarom vormen en bewegingen zo werken. Voor de vertaling naar Android heb ik de geïnstalleerde OWL-documentatie, de broncode van de launcher en voorbeelden op de resolutie van deze telefoon gebruikt.

De waarden voor afstanden, timing, transparantie en lettergrootte hieronder zijn ontwerpkeuzes voor iFakeOS. Apple beschrijft zijn systeem veelal in punten. De launcher werkt met eigen lay-outeenheden en Android-lettertypen. Er is geen pixelvergelijking of tijdmeting op een fysieke iPhone uitgevoerd.

## 03  Liquid Glass en leesbaarheid

In [Meet Liquid Glass](https://developer.apple.com/videos/play/wwdc2025/219/) maakt Apple onderscheid tussen een heldere variant voor rijke beeldinhoud en een meer gedempte variant voor complexe achtergronden. Plaatselijke verduistering houdt tekst leesbaar. [Platforms State of the Union 2026](https://developer.apple.com/videos/play/wwdc2026/102/) behandelt onder meer sterkere randscheiding en regelbare tint.

Voor deze preset is de hoeveelheid overlappend glas belangrijker dan één transparantiewaarde. Een eerste laag van 54 procent laat 46 procent door. Daarboven laat een tweede laag van 24 procent nog 76 procent door. Samen laten ze 0,46 × 0,76 ≈ 35 procent van het oorspronkelijke beeld door. Een extra donkere laag van 54 procent zou dat terugbrengen tot ongeveer 16 procent. Dat verklaart waarom een geopende map snel te donker aanvoelt.

De bibliotheek en het bedieningspaneel houden daarom een basisdekking van 54 procent. In de bibliotheek loopt de tweede laag geleidelijk op tot 24 procent. Bij een open map komt daar maximaal 14 procent overheen. Alleen het venster van de map krijgt een eigen tint van 54 procent. Het bedieningspaneel heeft een kleine extra tint boven de gedeelde laag. Dit rekenvoorbeeld geldt voor de onbedekte achtergrond bij volledige opening. Vervaging, systeemcompositie en het gekozen thema beïnvloeden de waarneming.

De statusbalk deelt de paneelachtergrond. De binnenste kleurverlopen beginnen transparant, zodat onder de Android-statusbalk geen harde tweede rand ontstaat. De kaartjes gebruiken een dun licht contour en een verloop. De lichtaccenten zijn statisch. OWL simuleert geen breking van bewegende beelden achter de lens.

## 04  Vorm, diepte en iconen

[Get to know the new design system](https://developer.apple.com/videos/play/wwdc2025/356/) beschrijft hoe geneste vormen dezelfde hoekcentra kunnen delen. Een capsule krijgt de halve hoogte als straal. Een binnenvlak dat overal even ver van een buitenvlak ligt, kan diens straal min de tussenruimte gebruiken. Die regels maken een rij bedieningselementen optisch rustig.

De zoekknop en batterijknop meten 44 dp hoog en hebben een straal van 22 dp. De dock heeft juist een langer recht gedeelte aan de boven- en onderkant. De hoekstraal bedraagt 41 procent van de hoogte. Een pictogram gebruikt een straal van 23,5 procent van de breedte. Het beeld vergroot binnen de uitsnede om de ronde achtergrond van veel Android-iconen op te vangen. Bij een logo dat al tot de rand loopt kan daardoor iets van de buitenkant wegvallen.

Apple beschrijft in [App icons](https://developer.apple.com/design/human-interface-guidelines/app-icons/) hoe vorm, lagen en weergavevarianten samenwerken. iFakeOS houdt de kleuren en herkenbare merken van de geïnstalleerde apps. De continue Apple-hoekcurve wordt benaderd met afgeronde rechthoeken. Een rood stipje op een favoriet volgt de meldingsindicator van Android. Het is geen teller en verschijnt alleen als de launcher de informatie krijgt.

## 05  Typografie, kleur en ruimte

[Typography](https://developer.apple.com/design/human-interface-guidelines/typography) behandelt onder meer leesbaarheid en visuele hiërarchie. Op het beginscherm staat de tijd in een stevig schreefloos lettertype, met de datum erboven. Lange afspraken en muziekregels krijgen een begrensde hoogte, zodat de dock bereikbaar blijft. De tijd en datum staan gecentreerd. De inhoud van kaarten begint links zodat je de titels onder elkaar kunt scannen.

De meldingstitel heeft grootte 16 en gewicht 600. De berichttekst heeft grootte 15. Tijdstip en afzender staan apart. De appnamen gebruiken grootte 13 en maximaal twee regels. Het zoekveld gebruikt 17. Dit zijn instellingen van de preset. Ondersteuning van alle Apple Dynamic Type-stappen is niet aangetoond.

De batterij gebruikt het thema-accent, vrije opslag de blauwe tint en meldingsstippen de rode tint uit het themapalet. Op de systeemkaart staat het percentage ook in cijfers en de vrije ruimte als hoeveelheid. Zo is het verschil tussen de twee ringen ook zonder kleur te begrijpen. Een lege batterijmeting krijgt een liggend streepje.

## 06  Beweging en aanraking

[Designing Fluid Interfaces](https://developer.apple.com/videos/play/wwdc2018/803/) laat zien waarom snelheid en richting meetellen bij het beëindigen van een veegbeweging. [Animate with springs](https://developer.apple.com/videos/play/wwdc2023/10158/) behandelt de rol van veren bij onderbreekbare bewegingen.

Een dockicoon krimpt tijdens aanraken tot 91 procent. Bij loslaten of annuleren keert het met een veer terug. De ronde bedieningselementen gebruiken 93 procent. Het verschil is klein genoeg om te laten zien waar de vinger landde. Een appgroep groeit vanuit het tikpunt, met een kubische vertraging bij het openen. Het groepsvenster opent in circa 320 ms en sluit in circa 220 ms. Omalauncher beheert het starten van Android-apps en het omslaan van hele pagina’s.

De instelling Rustige menu’s in Aa vervangt het verschuiven en vergroten van de detailmenu’s van het bedieningspaneel door een korte overgang van circa 150 ms. De beweging van de rest van Android blijft zoals die was. Aanrakingen die een keuze wijzigen, geven waar ondersteund een korte trilling. [Playing haptics](https://developer.apple.com/design/human-interface-guidelines/playing-haptics) beschrijft het functionele gebruik van voelbare feedback.

## 07  Beginscherm en informatiedichtheid

Volgens [Widgets](https://developer.apple.com/design/human-interface-guidelines/widgets) moet de belangrijkste informatie snel te lezen zijn. Daarom krijgt een afspraak met een begintijd vandaag voorrang op een dagvullende vermelding. Bij een lopende afspraak verschijnt de eindtijd. Als de agenda geen toegang heeft, kan de gebruiker de aanvraag via een tik starten. Zonder afspraken beschrijft de tekst de periode die werkelijk is gecontroleerd.

Het klokgedeelte opent de volledige agenda. De wekker verschijnt alleen met een geldige tijd en voldoende verticale ruimte. Tik erop om de bijbehorende klokapp te openen als Android die doorgeeft. De mediaspeler laat de albumhoes, titel en artiest zien en heeft een aparte afspeelknop. Op lage schermen verdwijnen extra onderdelen eerst. De zoekknop en de dock blijven onderaan.

Pagina 1 is intern een face op positie 0. De volledige kalender staat op -1 en de widgetpagina op 1. De ingebouwde strook staat uit. De dock op de widgetpagina is een eigen widget. Daarmee verschijnt er bij het openen van de appbibliotheek geen tweede systeemdock bovenop de vaste dock. De twee docks bewaren ieder hun eigen favorieten. Wijzigingen op de ene pagina moet je desgewenst ook op de andere aanbrengen.

## 08  Appbibliotheek en vindbaarheid

Apple combineert in de [appbibliotheek](https://support.apple.com/guide/iphone/find-and-use-your-apps-in-app-library-iph87abad19a/ios) automatische categorieën met zoeken. De Android-versie heeft haar eigen indeling en handmatige groepskeuze. Grote pictogrammen openen een app rechtstreeks. Het cluster kleine pictogrammen voert naar de hele groep. Een stip blijft zichtbaar buiten de uitsnede van het icoon.

Met A–Z wissel je naar een alfabetisch raster. Het rasterpictogram brengt de groepen terug. De keuze blijft bewaard. Bij een werkprofiel op een smal scherm krijgen de profielknoppen voorrang. De A–Z-knop verschijnt dan alleen als het persoonlijke profiel voldoende breedte heeft. Zoeken blijft beschikbaar. De sortering gebruikt de appnaam in kleine letters. De volgorde van accenten kan afwijken van de lokale iOS-sortering.

Een leeg Linux-vak neemt geen ruimte meer in. Zonder actieve Linux-omgeving verdwijnen Linux-apps uit de gewone lijst en uit de zoekresultaten. Bij invoer in de onderste balk kiest Enter dan standaard het eerste resultaat. Zonder resultaat verschijnt een melding en de preset roept geen Linux-installatie aan. Bij actieve Linux blijven de bestaande agentacties beschikbaar.

## 09  Bedieningspaneel en meldingen

De [iPhone-handleiding voor het bedieningspaneel](https://support.apple.com/en-gb/guide/iphone/iph59095ec58/27/ios/27) beschrijft groepen, het toevoegen van regelaars en het openen van meer opties. In iFakeOS blijven de bestaande groepen voor verbindingen, media en hulpmiddelen behouden. Verticaal vegen wisselt tussen groepen. Met de plusknop wijzig je de indeling. Dat is een andere handeling dan horizontaal wisselen tussen bediening en meldingen.

De nieuwe Aa-knop zet de drie weergavekeuzes bij elkaar. Meer contrast maakt de gedeelde glazen kaarten in dit paneel effen in de themakleur. De lichte achtergrond daarbuiten blijft gelijk. Rustige menu’s beperkt de beweging van detailvensters. Meldingstekst verbergen vervangt titel en bericht door een neutraal label en laat app en tijd zichtbaar. De schakelaars onthouden de keuze lokaal.

De [richtlijnen voor meldingen](https://developer.apple.com/design/human-interface-guidelines/notifications/) leggen nadruk op de informatie die iemand direct nodig heeft. Een gestapelde groep toont de afzender en het aantal meldingen. Bij verborgen inhoud verdwijnen ook de individuele antwoordacties uit de kaart. Tikken opent nog steeds de betreffende app. Deze keuze geldt voor dit paneel. De Android-vergrendeling, de oorspronkelijke melding en de rechten van de launcher veranderen niet.

## 10  Toegankelijkheid en eigen voorkeuren

[Accessibility](https://developer.apple.com/design/human-interface-guidelines/accessibility) en [de iPhone-weergaveopties](https://support.apple.com/en-euro/guide/iphone/iphd6804774e/27/ios/27) laten zien waarom transparantie, contrast en beweging afzonderlijke keuzes zijn. Iemand die snel last heeft van zoomen kan de lichtere glaslaag willen houden. Een ander wil juist een vaste donkere kaart om tekst boven een drukke foto te lezen.

De belangrijkste knoppen zoals zoeken, de wekker en de afspeelknop hebben een raakvlak van 44 dp hoog. Het Aa-menu gebruikt rijen van 52 dp hoog. Bij de schakelaars laat de stand van de knop naast kleur zien of de optie aanstaat. Kleine bedieningselementen in compacte kaarten blijven een aandachtspunt. Er is geen volledige TalkBack- of contrastmeting uitgevoerd.

Apple beschrijft in [Reduce Motion](https://support.apple.com/en-us/111781) hoe onder meer parallax en zoom de ervaring beïnvloeden. Parallax staat uit in iFakeOS. Voor minder beweging bij het starten van Android-apps kun je app-animation in de opgeslagen stijl uitschakelen. Dat staat los van de Aa-keuze in het bedieningspaneel.

## 11  Het tweede scherm

De eerste twee kaarten hebben hetzelfde formaat. Muziek gebruikt een hoes en afspeelknop als er artwork beschikbaar is. Anders blijft de bestaande golfweergave beschikbaar. Het aantal animatieframes gaat omlaag bij batterijbesparing. De app die media levert bepaalt welke acties werken. Zonder meldingstoegang leidt de mediakaart naar de relevante Android-instelling.

De systeemkaart toont het toestelmodel, een buitenring voor de batterij en een binnenring voor de vrije opslag. Het detailvenster houdt de technische informatie over systeem, geheugen, netwerk en batterij. Het onderscheid tussen vrij en gebruikt is belangrijk. De binnenring groeit als er meer ruimte vrijkomt. De technische detailpagina kan juist de hoeveelheid gebruikte opslag tonen.

De kaart Snelkeuzes geeft wifi, Bluetooth, mediavolume en helderheid een vaste plek. Een tik opent de bijbehorende Android-instellingen. De accentkleur bij Scherm volgt de donkere modus, het cijfer geeft de helderheid aan. De onderste rij opent agenda, apps en launcherinstellingen. De terminalknop verschijnt alleen met Linux en voldoende verticale ruimte. De kat en beide docks zijn behouden.

## 12  Wat zonder Linux blijft werken

De geïnstalleerde launcher behandelt Android-bronnen, een klok en lokale persistente waarden zelf. Een verplichte opdracht, een ingebed terminalvenster, een pakketvereiste of een run-handler kan een heel OWL-bestand afhankelijk maken van Linux. Dit volgt uit de geïnstalleerde documentatie en de [OWL-compiler](https://github.com/SimonSchubert/omalauncher/blob/81fe487/owl/src/main/kotlin/dev/omalauncher/widgets/lang/Compiler.kt). De [launcher](https://github.com/SimonSchubert/omalauncher/blob/81fe487/app/src/main/kotlin/dev/omalauncher/ui/home/Launcher.kt) beheert de paginabalken, de [panelen](https://github.com/SimonSchubert/omalauncher/blob/81fe487/app/src/main/kotlin/dev/omalauncher/ui/home/Panels.kt) houden rekening met de vrije ruimte om systeembalken.

**Android zelfstandig.** Klok, volgende afspraak, wekker, beide docks, appbibliotheek, zoeken, muziek, meldingen, bediening, kat, systeemringen en snelkeuzes gebruiken de launcher op Android. Voor gegevens zoals afspraken, albumhoezen en meldingsstippen blijven de Android-rechten gelden. De apps zelf kunnen internet nodig hebben.

**Kalender.** De ingebouwde Android-bron levert vanaf vandaag maximaal 100 nog niet afgelopen afspraken over 14 dagen. Met actieve Linux kan de kalender aanvullend een jaar ophalen. De bestaande momentopname kan later oudere informatie voor de verdere toekomst tonen. De Android-periode gaat voor. Bij intrekken van agendatoegang wordt de bewaarde momentopname gewist. De privacykeuze op pagina 1 verbergt alleen de titel op die kaart.

**Systeem.** De technische detailpagina gebruikt Android-gegevens zelfstandig. De optionele opdracht voor Arch voegt bij actieve Linux pakketgegevens toe. De launcher start geen terminal om de ringen te tekenen. De snelkeuzes tonen alleen een terminalactie als die beschikbaar is. De toetsenbalk hoort bij een actieve terminal.

**Installatie en wisselen.** Het commando iFakeOS en de loader zijn Bash-programma’s en hebben Linux nodig. De actieve configuratie kan daarna zelfstandig in de launcher draaien. Voor een nieuw toestel zonder Linux is dit geen zelfstandig Android-installatiepakket. Linux-apps en Codex in de lokale terminal hebben hun eigen runtime nodig.

## 13  Controle en resterende onzekerheden

Alle elf OWL-bestanden zijn met de geïnstalleerde owl-check gecontroleerd. De voorbeelden van de belangrijkste schermen zijn visueel bekeken. De eerste voorbeelden lieten een verkeerd uitgelijnd percentage en verkeerd gedraaide wifi-bogen zien. Die zijn gecorrigeerd. De actieve bestanden zijn vergeleken met de preset in Documents/Presets/iFakeOS.

Voor de Android-controle zijn tijdelijke versies met uitgeschakelde Linux-takken en zonder de twee optionele opdrachten weergegeven. Gecontroleerd zijn de kalender, het systeemvenster, de kaart zonder terminalknop en het alfabetische appoverzicht met uitgefilterde Linux-apps. Ook het Aa-menu is in geopende toestand bekeken. De normale bestanden zijn teruggezet. Dit is een simulatie op de aanwezige telefoon. Linux is niet verwijderd of gestopt.

De voorbeelden tonen stilstaande schermen. Ze bewijzen niet hoe snel het scherm op een vinger reageert, of Android elke actie op dit toestel toestaat, of hoe de systeemstatusbalk tijdens de overgang wordt samengesteld. Voor sommige talen meldt de launcher terugval op Engelse woorden. Enkele nieuwe widgets gebruiken rechtstreeks Nederlandse labels.

## 14  Herhaalbare praktijktest

1. Open de startpagina. Controleer de transparante achtergrond en de vrije ruimte tussen de dock en de Android-navigatiebalk. Veeg naar beide buurpagina’s en terug.
2. Druk lang op de afspraak. Controleer dat de titel verdwijnt en de tijd blijft staan. Herhaal om de titel terug te brengen. Tik op de klok om de maand te openen.
3. Veeg binnen de dock naar links voor de vijfde favoriet. Test lang indrukken en annuleren. Controleer beide docks afzonderlijk.
4. Open de bibliotheek, wissel met A–Z, zoek op een deel van een naam, wis de tekst en ga terug naar groepen. Test een losse app en het kleine cluster.
5. Open Aa. Kies meer contrast boven een lichte foto. Kies rustige menu’s en houd een volumeregelaar ingedrukt. Test met meldingen uit meerdere apps of de inhoud verborgen blijft.
6. Controleer na pauzeren en hervatten de hoes, titel en afspeelknop. Vergelijk batterij en vrije opslag met de Android-instellingen.
7. Test bij een volgende Android-start zonder Linux dezelfde handelingen. De terminalknop en Linux-apps horen te verdwijnen. De launcher moet de agenda en widgets blijven tonen. Een lege appzoekopdracht hoort geen installatie te starten.

## Update van de panelen

[Apple beschrijft navigatie tussen groepen](https://support.apple.com/guide/iphone/use-and-customize-control-center-iph59095ec58/27/ios/27). In iFakeOS blijven de groepssymbolen rechts bereikbaar bij het wisselen. Muziek krijgt een eigen pagina voor albumhoes en afspeelpositie. De themakleur markeert actieve regelaars.

[Apple biedt drie meldingsweergaven](https://support.apple.com/en-us/108781). De teller houdt het scherm rustig, stapels bundelen per app en de lijst toont losse meldingen. Naar links vegen toont acties. Alles wissen vraagt een tweede tik. Via Aa kun je privé-inhoud verbergen.
