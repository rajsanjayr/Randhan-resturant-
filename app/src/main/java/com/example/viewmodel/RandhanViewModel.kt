package com.example.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ContactMessage
import com.example.data.RandhanDatabase
import com.example.data.RandhanRepository
import com.example.data.Reservation
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// UI state and domain structures
data class MenuItem(
    val name: String,
    val price: Int,
    val category: String,
    val description: String,
    val iconResId: Int? = null
)

class RandhanViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: RandhanRepository

    init {
        val db = RandhanDatabase.getDatabase(application)
        repository = RandhanRepository(db.randhanDao())
    }

    // Reactive streams from database
    val reservations: StateFlow<List<Reservation>> = repository.allReservations
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val contactMessages: StateFlow<List<ContactMessage>> = repository.allContactMessages
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Current navigation state (0: Home, 1: Menu, 2: Book Table, 3: Gallery, 4: Contact/About)
    var currentTab by mutableStateOf(0)

    // Search & Filter for Menu
    var selectedCategory by mutableStateOf("All")
    var searchQuery by mutableStateOf("")

    // Lightbox / Detail view state for images
    var activeGalleryItem by mutableStateOf<GalleryItem?>(null)

    // Form inputs: Reservation
    var reserveName by mutableStateOf("")
    var reservePhone by mutableStateOf("")
    var reserveGuests by mutableStateOf("2")
    var reserveDate by mutableStateOf("")
    var reserveTime by mutableStateOf("")
    var reserveNotes by mutableStateOf("")
    var reservationSuccess by mutableStateOf<String?>(null)

    // Form inputs: Contact
    var contactName by mutableStateOf("")
    var contactPhone by mutableStateOf("")
    var contactEmail by mutableStateOf("")
    var contactMessageText by mutableStateOf("")
    var contactSuccess by mutableStateOf<String?>(null)

    // Menu list
    val menuItems = listOf(
        MenuItem(
            name = "Assamese Thali",
            price = 180,
            category = "Meals",
            description = "Traditional Assamese platter with aromatic Joha rice, dal, khar (signature raw papaya alkaline prep), pitika (roasted vegetable mash), and native condiments."
        ),
        MenuItem(
            name = "Chicken Thali",
            price = 250,
            category = "Meals",
            description = "Authentic full meal containing golden pan-fried local style chicken gravy, Joha rice, regional dal, fresh garden salad, and native leafy stir-fry."
        ),
        MenuItem(
            name = "Fish Curry",
            price = 220,
            category = "Curries",
            description = "Freshly caught local river fish slow-simmered in a light, tart tomato-and-lemon gravy (Masor Tenga) seasoned with native fenugreek and mustard seeds."
        ),
        MenuItem(
            name = "Duck Curry",
            price = 350,
            category = "Curries",
            description = "Traditional slow-roasted rich duck meat simmered gently with ash gourd (Kumura), crushed peppercorns, ginger, and wild native coriander herbs."
        ),
        MenuItem(
            name = "Mutton Curry",
            price = 320,
            category = "Curries",
            description = "Succulent local goat meat braised slow in a robust homestyle spiced gravy with split potatoes, fresh chilies, and ginger-garlic paste."
        ),
        MenuItem(
            name = "Chicken Fry",
            price = 220,
            category = "Snacks",
            description = "Marinated bone-in fresh chicken quarters shallow-fried with green chilies, julienned ginger, onions, and aromatic Assamese bay leaves."
        ),
        MenuItem(
            name = "Veg Meal",
            price = 150,
            category = "Meals",
            description = "A healthy Assamese platter featuring native boiled lentils, fire-roasted potato mash with mustard oil, traditional herbs, and native crispy fritters."
        ),
        MenuItem(
            name = "Fried Rice",
            price = 140,
            category = "Indo-Chinese",
            description = "Long-grain basmati rice tossed in an intense wok over high flame with crunchy farm vegetables, spring onions, and light premium soy sauce."
        ),
        MenuItem(
            name = "Chow Mein",
            price = 130,
            category = "Indo-Chinese",
            description = "Assamese roadside style wok-tossed premium noodles mixed with crunchy matchstick cabbage, carrot ribbons, and fresh chopped coriander."
        ),
        MenuItem(
            name = "Tea",
            price = 20,
            category = "Beverages",
            description = "Handpicked organic whole-leaf Assamese milk tea brewed rich and strong, directly sourced from estate gardens in Baksa district.",
            iconResId = 1 // Refers to custom tea image
        ),
        MenuItem(
            name = "Coffee",
            price = 40,
            category = "Beverages",
            description = "Aromatic high-mountain coffee beans freshly pressed and blended with sweet velvety milk, topped with a dusting of rich cocoa."
        ),
        MenuItem(
            name = "Cold Drink",
            price = 40,
            category = "Beverages",
            description = "A perfectly chilled selection of classic soft drinks served in cold glassware to balance and refresh your palate."
        )
    )

    // Form Submissions
    fun submitReservation() {
        if (reserveName.isBlank() || reservePhone.isBlank() || reserveDate.isBlank() || reserveTime.isBlank()) {
            return
        }
        viewModelScope.launch {
            val res = Reservation(
                name = reserveName,
                phone = reservePhone,
                guestCount = reserveGuests.toIntOrNull() ?: 2,
                date = reserveDate,
                time = reserveTime,
                notes = reserveNotes
            )
            repository.addReservation(res)
            reservationSuccess = "Table successfully reserved for ${res.guestCount} guests on ${res.date} at ${res.time}!"
            
            // Clear inputs
            reserveName = ""
            reservePhone = ""
            reserveDate = ""
            reserveTime = ""
            reserveNotes = ""
        }
    }

    fun deleteReservation(id: Long) {
        viewModelScope.launch {
            repository.removeReservation(id)
        }
    }

    fun submitContactMessage() {
        if (contactName.isBlank() || contactPhone.isBlank() || contactMessageText.isBlank()) {
            return
        }
        viewModelScope.launch {
            val msg = ContactMessage(
                name = contactName,
                email = contactEmail,
                phone = contactPhone,
                message = contactMessageText
            )
            repository.addContactMessage(msg)
            contactSuccess = "Thank you, ${msg.name}! Your message has been sent. We will contact you shortly."
            
            // Clear inputs
            contactName = ""
            contactEmail = ""
            contactPhone = ""
            contactMessageText = ""
        }
    }

    fun dismissReservationBanner() {
        reservationSuccess = null
    }

    fun dismissContactBanner() {
        contactSuccess = null
    }
}

// Model for Food Gallery
data class GalleryItem(
    val title: String,
    val category: String,
    val description: String,
    val localDrawableResId: Int? = null,
    val secondaryText: String = ""
)
