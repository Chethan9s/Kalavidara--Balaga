package com.kalavidara.balaga.data

data class Troupe(
    val id: String,
    val name: String,
    val artForm: String,
    val district: String,
    val leadContact: String,
    val phone: String,
    val description: String,
    val groupPhotoUrl: String,
    val galleryImages: List<String>,
    val instruments: List<String>,
    val serviceArea: String,
    val equipmentNote: String,
    val memberCount: Int
)

val sampleTroupes = listOf(
    Troupe(
        id = "1",
        name = "Shri Veerabhadra Dollu Kunitha",
        artForm = "Dollu Kunitha",
        district = "Mysuru",
        leadContact = "Raju Nayak",
        phone = "+919876543210",
        description = "A 20-member troupe performing the energetic Dollu Kunitha drum dance, rooted in the Kuruba community tradition of Karnataka.",
        groupPhotoUrl = "https://images.unsplash.com/photo-1504609813442-a8924e83f76e?w=600",
        galleryImages = listOf(
            "https://images.unsplash.com/photo-1516450360452-9312f5e86fc7?w=400",
            "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=400",
            "https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400"
        ),
        instruments = listOf("Dollu (drum)", "Tala", "Harmonium"),
        serviceArea = "Mysuru, Mandya, Chamarajanagar",
        equipmentNote = "We have 12 Dollu drums and our own PA sound system.",
        memberCount = 20
    ),
    Troupe(
        id = "2",
        name = "Pooja Kunitha Seva Sangha",
        artForm = "Pooja Kunitha",
        district = "Tumakuru",
        leadContact = "Lakshmi Devi",
        phone = "+919845012345",
        description = "Traditional Pooja Kunitha troupe performing sacred rituals and folk dances for festivals and temple events across Karnataka.",
        groupPhotoUrl = "https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=600",
        galleryImages = listOf(
            "https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=400",
            "https://images.unsplash.com/photo-1470229722913-7c0e2dbbafd3?w=400"
        ),
        instruments = listOf("Nagari", "Tasha", "Flute"),
        serviceArea = "Tumakuru, Chitradurga, Davanagere",
        equipmentNote = "We carry our own traditional costumes and ritual props.",
        memberCount = 15
    ),
    Troupe(
        id = "3",
        name = "Goravara Kunitha Kala Tanda",
        artForm = "Goravara Kunitha",
        district = "Belagavi",
        leadContact = "Shivappa Gorava",
        phone = "+919731234567",
        description = "Authentic Goravara Kunitha performers dedicated to preserving the ancient art of the Gorava community of North Karnataka.",
        groupPhotoUrl = "https://images.unsplash.com/photo-1429962714451-bb934ecdc4ec?w=600",
        galleryImages = listOf(
            "https://images.unsplash.com/photo-1501386761578-eac5c94b800a?w=400",
            "https://images.unsplash.com/photo-1540575467063-178a50c2df87?w=400",
            "https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=400"
        ),
        instruments = listOf("Damaru", "Trishul bells", "Chende"),
        serviceArea = "Belagavi, Dharwad, Gadag",
        equipmentNote = "We have 8 Damaru drums and traditional Gorava attire for all members.",
        memberCount = 12
    ),
    Troupe(
        id = "4",
        name = "Yakshagana Mela Sangha",
        artForm = "Yakshagana",
        district = "Uttara Kannada",
        leadContact = "Prasad Hegde",
        phone = "+919632587410",
        description = "A renowned Yakshagana troupe performing the classical night-long dance-drama of coastal Karnataka with full costume and orchestra.",
        groupPhotoUrl = "https://images.unsplash.com/photo-1508700115892-45ecd05ae2ad?w=600",
        galleryImages = listOf(
            "https://images.unsplash.com/photo-1547153760-18fc86324498?w=400",
            "https://images.unsplash.com/photo-1524368535928-5b5e00ddc76b?w=400"
        ),
        instruments = listOf("Chende", "Maddale", "Harmonium", "Flute"),
        serviceArea = "Uttara Kannada, Udupi, Dakshina Kannada",
        equipmentNote = "Full costume set for 10 artists, own lighting and sound equipment.",
        memberCount = 18
    ),
    Troupe(
        id = "5",
        name = "Veeragase Natya Mandali",
        artForm = "Veeragase",
        district = "Shivamogga",
        leadContact = "Basavanna Nayak",
        phone = "+919845678901",
        description = "High-energy Veeragase performers enacting the valor of Veerabhadra through acrobatic dance and devotional music.",
        groupPhotoUrl = "https://images.unsplash.com/photo-1504609813442-a8924e83f76e?w=600",
        galleryImages = listOf(
            "https://images.unsplash.com/photo-1516450360452-9312f5e86fc7?w=400",
            "https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400"
        ),
        instruments = listOf("Tasha", "Nagari", "Tala"),
        serviceArea = "Shivamogga, Chikkamagaluru, Hassan",
        equipmentNote = "We have 6 Tasha drums and traditional Veeragase costumes.",
        memberCount = 10
    ),
    Troupe(
        id = "6",
        name = "Kamsale Kala Vrinda",
        artForm = "Kamsale",
        district = "Mandya",
        leadContact = "Mahadeva Swamy",
        phone = "+919741236547",
        description = "Devotional Kamsale performers dedicated to Lord Mahadeshwara, performing at temples and festivals across South Karnataka.",
        groupPhotoUrl = "https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=600",
        galleryImages = listOf(
            "https://images.unsplash.com/photo-1470229722913-7c0e2dbbafd3?w=400",
            "https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=400"
        ),
        instruments = listOf("Kamsale (cymbals)", "Tala", "Harmonium"),
        serviceArea = "Mandya, Mysuru, Chamarajanagar",
        equipmentNote = "We carry 20 pairs of Kamsale cymbals and traditional attire.",
        memberCount = 25
    )
)

val artForms = listOf(
    "All Art Forms", "Dollu Kunitha", "Pooja Kunitha",
    "Goravara Kunitha", "Yakshagana", "Veeragase", "Kamsale"
)

val districts = listOf(
    "All Districts", "Mysuru", "Tumakuru", "Belagavi",
    "Uttara Kannada", "Shivamogga", "Mandya",
    "Bengaluru", "Dharwad", "Udupi", "Dakshina Kannada"
)
