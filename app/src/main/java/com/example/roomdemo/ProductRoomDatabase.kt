package com.example.roomdemo

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Product::class], //перечень сущностей БД
    version = 1,
    exportSchema = false
)
abstract class ProductRoomDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao //доступ к интерфейсу из файла
    companion object {
        private var INSTANCE: ProductRoomDatabase? = null
        fun getInstance(context: Context): ProductRoomDatabase {
            synchronized(this) {
                var instance = INSTANCE
                if (instance == null) {
                    //создание БД
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        ProductRoomDatabase::class.java,
                        "product_database"
                    )
                        .fallbackToDestructiveMigration(true)
                        .build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }
}