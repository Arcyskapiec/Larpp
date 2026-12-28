package pl.anoja.larpp.ui.data

import pl.anoja.larpp.ui.component.card.expandable.CardDetail
// Cały plik ma charakter tymczasowy i służy wyłącznie do prezentacji aktualnych implementacji.
// Zostanie usunięty tak szybko, jak tylko będzie to możliwe.
// Wszystkie zawarte w nim dane zostały wygenerowane za pomocą sztucznej inteligencji.

// Tytuł jest zawsze widoczny, a szczegóły pokazują się po rozwinięciu karty.
data class DemoCard(
    val title: String,
    val details: List<CardDetail>
)

// Te przykładowe dane są oddzielone od ekranów i można je później podmienić.
// Zwraca przykładowe karty postaci.
fun characterDemoCards(): List<DemoCard> = listOf(
    DemoCard(
        "Aldric",
        listOf(
            CardDetail("name", "Aldric"),
            CardDetail("fullname", "Aldric Storm"),
            CardDetail("description", "A seasoned defender of the northern frontier."),
            CardDetail("contact_info", "aldric@example.com")
        )
    ),
    DemoCard(
        "Lyra",
        listOf(
            CardDetail("name", "Lyra"),
            CardDetail("fullname", "Lyra Moon"),
            CardDetail("description", "A quiet tracker familiar with woodland paths."),
            CardDetail("contact_info", "lyra@example.com")
        )
    ),
    DemoCard(
        "Mirel",
        listOf(
            CardDetail("name", "Mirel"),
            CardDetail("fullname", "Mirel Veil"),
            CardDetail("description", "A scholar who studies ancient magic."),
            CardDetail("contact_info", "mirel@example.com")
        )
    ),
    DemoCard(
        "Thorne",
        listOf(
            CardDetail("name", "Thorne"),
            CardDetail("fullname", "Thorne Oakshield"),
            CardDetail("description", "A steady guardian of the old forest."),
            CardDetail("contact_info", "thorne@example.com")
        )
    ),
    DemoCard(
        "Neris",
        listOf(
            CardDetail("name", "Neris"),
            CardDetail("fullname", "Neris Ash"),
            CardDetail("description", "A traveler searching for lost stories."),
            CardDetail("contact_info", "neris@example.com")
        )
    ),
    DemoCard(
        "Kara",
        listOf(
            CardDetail("name", "Kara"),
            CardDetail("fullname", "Kara Flint"),
            CardDetail("description", "A skilled craftsperson and explorer."),
            CardDetail("contact_info", "kara@example.com")
        )
    )
)

// Zwraca przykładowe karty wydarzeń.
fun eventDemoCards(): List<DemoCard> = listOf(
    DemoCard(
        "Campfire Gathering",
        listOf(
            CardDetail("name", "Campfire Gathering"),
            CardDetail("real_date_start", "2026-06-14 17:00"),
            CardDetail("real_date_end", "2026-06-14 22:00"),
            CardDetail("inworld_date_start", "Year 304, day 12"),
            CardDetail("inworld_date_end", "Year 304, day 12"),
            CardDetail("inworld_location", "Old Castle Ruins"),
            CardDetail("real_location", "Community Hall, Warsaw"),
            CardDetail("contact_info", "events@example.com")
        )
    ),
    DemoCard(
        "Guild Tournament",
        listOf(
            CardDetail("name", "Guild Tournament"),
            CardDetail("real_date_start", "2026-08-22 10:00"),
            CardDetail("real_date_end", "2026-08-22 18:00"),
            CardDetail("inworld_date_start", "Year 304, day 50"),
            CardDetail("inworld_date_end", "Year 304, day 51"),
            CardDetail("inworld_location", "City Arena"),
            CardDetail("real_location", "Sports Center, Krakow"),
            CardDetail("contact_info", "tournament@example.com")
        )
    ),
    DemoCard(
        "Market Day",
        listOf(
            CardDetail("name", "Market Day"),
            CardDetail("real_date_start", "2026-09-05 09:00"),
            CardDetail("real_date_end", "2026-09-05 16:00"),
            CardDetail("inworld_date_start", "Year 304, day 64"),
            CardDetail("inworld_date_end", "Year 304, day 64"),
            CardDetail("inworld_location", "Rivergate Market"),
            CardDetail("real_location", "Old Town Square, Gdansk"),
            CardDetail("contact_info", "market@example.com")
        )
    ),
    DemoCard(
        "Autumn Council",
        listOf(
            CardDetail("name", "Autumn Council"),
            CardDetail("real_date_start", "2026-10-12 18:00"),
            CardDetail("real_date_end", "2026-10-12 20:00"),
            CardDetail("inworld_date_start", "Year 304, day 91"),
            CardDetail("inworld_date_end", "Year 304, day 91"),
            CardDetail("inworld_location", "Council Hall"),
            CardDetail("real_location", "City Library, Poznan"),
            CardDetail("contact_info", "council@example.com")
        )
    ),
    DemoCard(
        "Winter Solstice",
        listOf(
            CardDetail("name", "Winter Solstice"),
            CardDetail("real_date_start", "2026-12-21 17:00"),
            CardDetail("real_date_end", "2026-12-21 21:00"),
            CardDetail("inworld_date_start", "Year 304, day 160"),
            CardDetail("inworld_date_end", "Year 304, day 160"),
            CardDetail("inworld_location", "Frostpeak Shrine"),
            CardDetail("real_location", "Mountain Lodge, Zakopane"),
            CardDetail("contact_info", "solstice@example.com")
        )
    ),
    DemoCard(
        "Newcomers' Welcome",
        listOf(
            CardDetail("name", "Newcomers' Welcome"),
            CardDetail("real_date_start", "2027-01-09 15:00"),
            CardDetail("real_date_end", "2027-01-09 18:00"),
            CardDetail("inworld_date_start", "Year 305, day 3"),
            CardDetail("inworld_date_end", "Year 305, day 3"),
            CardDetail("inworld_location", "The Lantern Inn"),
            CardDetail("real_location", "Central Cafe, Lodz"),
            CardDetail("contact_info", "welcome@example.com")
        )
    )
)

// Zwraca przykładowe karty grup.
fun groupDemoCards(): List<DemoCard> = listOf(
    DemoCard(
        "Northern Watch",
        listOf(
            CardDetail("name", "Northern Watch"),
            CardDetail("fullname", "The Northern Watch Adventuring Company"),
            CardDetail("contact_info", "northernwatch@example.com")
        )
    ),
    DemoCard(
        "Shadow Mages",
        listOf(
            CardDetail("name", "Shadow Mages"),
            CardDetail("fullname", "The Shadow Mages' Society"),
            CardDetail("contact_info", "shadowmages@example.com")
        )
    ),
    DemoCard(
        "Silver Compass",
        listOf(
            CardDetail("name", "Silver Compass"),
            CardDetail("fullname", "The Silver Compass Explorers"),
            CardDetail("contact_info", "compass@example.com")
        )
    ),
    DemoCard(
        "Dawn Keepers",
        listOf(
            CardDetail("name", "Dawn Keepers"),
            CardDetail("fullname", "The Order of Dawn Keepers"),
            CardDetail("contact_info", "dawn@example.com")
        )
    ),
    DemoCard(
        "Free Traders",
        listOf(
            CardDetail("name", "Free Traders"),
            CardDetail("fullname", "The Free Traders' Company"),
            CardDetail("contact_info", "traders@example.com")
        )
    ),
    DemoCard(
        "Green Circle",
        listOf(
            CardDetail("name", "Green Circle"),
            CardDetail("fullname", "The Green Circle Fellowship"),
            CardDetail("contact_info", "greencircle@example.com")
        )
    )
)
