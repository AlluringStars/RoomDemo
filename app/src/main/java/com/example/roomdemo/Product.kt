package com.example.roomdemo

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(tableName = "products") //класс - сущность БД

class Product {
    @PrimaryKey(autoGenerate = true) //первичный ключ
    @ColumnInfo(name = "productId") //название таблицы
    var id: Int = 0
    @ColumnInfo(name = "productName") //название таблицы
    var productName: String = ""
    var quantity: Int = 0
    constructor()
    //хар-стики товара
    constructor(productname: String, quantity: Int) {
        this.productName = productname
        this.quantity = quantity
    }
}