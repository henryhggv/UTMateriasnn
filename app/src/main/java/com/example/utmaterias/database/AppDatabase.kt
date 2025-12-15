package com.example.utmaterias.database
import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [MateriaEntity::class],
    version = 1
)
abstract class AppDatabase :RoomDatabase()