package com.example.data

import kotlinx.coroutines.flow.Flow

class RandhanRepository(private val randhanDao: RandhanDao) {
    val allReservations: Flow<List<Reservation>> = randhanDao.getAllReservations()
    val allContactMessages: Flow<List<ContactMessage>> = randhanDao.getAllContactMessages()

    suspend fun addReservation(reservation: Reservation): Long {
        return randhanDao.insertReservation(reservation)
    }

    suspend fun removeReservation(id: Long) {
        randhanDao.deleteReservationById(id)
    }

    suspend fun addContactMessage(message: ContactMessage): Long {
        return randhanDao.insertContactMessage(message)
    }
}
