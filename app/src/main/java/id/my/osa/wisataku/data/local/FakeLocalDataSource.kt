package id.my.osa.wisataku.data.local

import id.my.osa.wisataku.domain.model.Destination

interface LocalDataSource {
    fun getAllDestinations(): List<Destination>
    fun getDestinationById(id: String): Destination?
}

class FakeLocalDataSource : LocalDataSource {

    private val destinations = listOf(
        Destination(
            id = "1",
            name = "Pantai Kuta",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/11/Kuta_Beach_%283%29.jpg/1280px-Kuta_Beach_%283%29.jpg",
            location = "Bali",
            category = "Pantai",
            rating = 4.5f,
            description = "Pantai Kuta adalah salah satu pantai paling terkenal di Bali. Terkenal dengan ombaknya yang cocok untuk surfing pemula dan sunset yang memukau. Pantai ini memiliki pasir putih yang membentang sepanjang 2.5 km dan menjadi destinasi favorit wisatawan domestik maupun mancanegara.",
            price = "Rp 15.000"
        ),
        Destination(
            id = "2",
            name = "Candi Borobudur",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8c/Borobudur-Nothwest-view.jpg/1280px-Borobudur-Nothwest-view.jpg",
            location = "Jawa Tengah",
            category = "Budaya",
            rating = 4.8f,
            description = "Candi Borobudur adalah candi Buddha terbesar di dunia dan merupakan Warisan Dunia UNESCO. Dibangun pada abad ke-9, candi ini memiliki 2.672 panel relief dan 504 arca Buddha. Borobudur menjadi salah satu keajaiban arsitektur dunia kuno.",
            price = "Rp 50.000"
        ),
        Destination(
            id = "3",
            name = "Raja Ampat",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3b/Piaynemo_Island%2C_Raja_Ampat%2C_West_Papua%2C_Indonesia.jpg/1280px-Piaynemo_Island%2C_Raja_Ampat%2C_West_Papua%2C_Indonesia.jpg",
            location = "Papua Barat",
            category = "Laut",
            rating = 4.9f,
            description = "Raja Ampat adalah surga bawah laut yang terletak di Papua Barat. Kepulauan ini memiliki keanekaragaman hayati laut terkaya di dunia dengan lebih dari 1.500 spesies ikan dan 600 spesies karang. Menjadi destinasi diving kelas dunia.",
            price = "Rp 500.000"
        ),
        Destination(
            id = "4",
            name = "Gunung Bromo",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d0/Gunung_Bromo_sunrise_-_Indonesia.jpg/1280px-Gunung_Bromo_sunrise_-_Indonesia.jpg",
            location = "Jawa Timur",
            category = "Gunung",
            rating = 4.7f,
            description = "Gunung Bromo adalah gunung berapi aktif di Jawa Timur yang terkenal dengan pemandangan sunrise yang spektakuler. Terletak di Taman Nasional Bromo Tengger Semeru, gunung ini dikelilingi lautan pasir yang luas dan menjadi ikon pariwisata Jawa Timur.",
            price = "Rp 35.000"
        ),
        Destination(
            id = "5",
            name = "Danau Toba",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/cc/Danau_Toba_dari_Samosir.jpg/1280px-Danau_Toba_dari_Samosir.jpg",
            location = "Sumatera Utara",
            category = "Danau",
            rating = 4.6f,
            description = "Danau Toba adalah danau vulkanik terbesar di dunia yang terbentuk dari letusan supervulkanik sekitar 75.000 tahun lalu. Di tengah danau terdapat Pulau Samosir yang kaya akan budaya Batak. Danau ini memiliki luas sekitar 1.130 km2.",
            price = "Rp 10.000"
        ),
        Destination(
            id = "6",
            name = "Tana Toraja",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c8/Tana_Toraja_Houses.jpg/1280px-Tana_Toraja_Houses.jpg",
            location = "Sulawesi Selatan",
            category = "Budaya",
            rating = 4.4f,
            description = "Tana Toraja terkenal dengan upacara pemakaman unik dan arsitektur tradisional Tongkonan. Daerah ini menawarkan pengalaman budaya yang sangat berbeda dengan ritual adat yang masih dilestarikan hingga saat ini. Terletak di pegunungan Sulawesi Selatan.",
            price = "Rp 25.000"
        ),
        Destination(
            id = "7",
            name = "Labuan Bajo",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/53/Labuan_Bajo%2C_Flores%2C_Indonesia.jpg/1280px-Labuan_Bajo%2C_Flores%2C_Indonesia.jpg",
            location = "NTT",
            category = "Pantai",
            rating = 4.8f,
            description = "Labuan Bajo adalah gerbang menuju Taman Nasional Komodo. Kota pelabuhan ini menawarkan pemandangan laut yang indah dan menjadi titik awal untuk menjelajahi pulau-pulau di sekitarnya. Terkenal dengan diving dan snorkeling kelas dunia.",
            price = "Rp 100.000"
        ),
        Destination(
            id = "8",
            name = "Kawah Ijen",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f5/Kawah-Ijen_Indonesia_Acidious-Lake-at_the-floor-of-the-crater-01.jpg/1280px-Kawah-Ijen_Indonesia_Acidious-Lake-at_the-floor-of-the-crater-01.jpg",
            location = "Jawa Timur",
            category = "Gunung",
            rating = 4.5f,
            description = "Kawah Ijen terkenal dengan api biru (blue fire) yang hanya bisa dilihat di dua tempat di dunia. Danau kawahnya memiliki pH rendah dan merupakan danau kawah asam terbesar di dunia. Pendakian dimulai tengah malam untuk melihat fenomena api biru.",
            price = "Rp 100.000"
        ),
        Destination(
            id = "9",
            name = "Pulau Komodo",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6b/Pulau_Padar_adalah_pulau_ketiga_terbesar_di_kawasan_Taman_Nasional_Komodo%2C_setelah_Pulau_Komodo_dan_Pulau_Rincaa.jpg/1280px-Pulau_Padar_adalah_pulau_ketiga_terbesar_di_kawasan_Taman_Nasional_Komodo%2C_setelah_Pulau_Komodo_dan_Pulau_Rincaa.jpg",
            location = "NTT",
            category = "Alam",
            rating = 4.9f,
            description = "Pulau Komodo adalah habitat asli komodo, kadal terbesar di dunia. Taman Nasional Komodo merupakan Warisan Dunia UNESCO dan New Seven Wonders of Nature. Selain komodo, pulau ini menawarkan pantai pink dan keindahan bawah laut yang luar biasa.",
            price = "Rp 150.000"
        ),
        Destination(
            id = "10",
            name = "Nusa Penida",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3f/Broken_Beach.jpg/1280px-Broken_Beach.jpg",
            location = "Bali",
            category = "Pantai",
            rating = 4.6f,
            description = "Nusa Penida adalah pulau kecil di tenggara Bali yang terkenal dengan tebing-tebing dramatis dan pantai yang masih alami. Spot terkenal termasuk Kelingking Beach yang berbentuk T-Rex, Angel's Billabong, dan Crystal Bay yang sempurna untuk snorkeling.",
            price = "Rp 75.000"
        ),
        Destination(
            id = "11",
            name = "Taman Mini Indonesia Indah",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/54/Tirta_Cerita_Multimedia_Show%2C_Taman_Mini_Indonesia_Indah.jpg/1280px-Tirta_Cerita_Multimedia_Show%2C_Taman_Mini_Indonesia_Indah.jpg",
            location = "Jakarta",
            category = "Budaya",
            rating = 4.2f,
            description = "Taman Mini Indonesia Indah (TMII) adalah taman rekreasi yang menampilkan keragaman budaya Indonesia dalam bentuk miniatur. Terdapat anjungan dari 34 provinsi, museum, dan berbagai wahana. TMII menjadi destinasi edukasi yang cocok untuk keluarga.",
            price = "Rp 25.000"
        ),
        Destination(
            id = "12",
            name = "Gunung Rinjani",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8e/Gunung_rinjani.jpg/1280px-Gunung_rinjani.jpg",
            location = "NTB",
            category = "Gunung",
            rating = 4.7f,
            description = "Gunung Rinjani adalah gunung berapi tertinggi kedua di Indonesia dengan ketinggian 3.726 mdpl. Di puncaknya terdengan Danau Segara Anak yang indah. Pendakian Rinjani menjadi salah satu trek terpopuler di Asia Tenggara dengan pemandangan yang menakjubkan.",
            price = "Rp 150.000"
        )
    )

    override fun getAllDestinations(): List<Destination> = destinations

    override fun getDestinationById(id: String): Destination? =
        destinations.find { it.id == id }
}
