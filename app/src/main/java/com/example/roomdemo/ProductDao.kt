package com.example.roomdemo
//работа с таблицей БД
import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao //интерфейс для взаимодействия с бд
interface ProductDao {
    @Insert //+запись в таблицу
    fun insertProduct(product: Product)
    @Query("SELECT * FROM products WHERE productName = :name") //поиск
    fun findProduct(name: String): List<Product>
    @Query("DELETE FROM products WHERE productName = :name")
    fun deleteProduct(name: String)
    @Query("SELECT * FROM products") //получение записей
    fun getAllProducts(): LiveData<List<Product>>
}