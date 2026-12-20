package com.example.roomdemo
//асинхронное выполнение
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class ProductRepository(private val productDao: ProductDao) {

    //получение всех товаров
    val allProducts: LiveData<List<Product>> =
        productDao.getAllProducts()
    //хранение результатов поиска
    val searchResults = MutableLiveData<List<Product>>()
    //асинхронная работа, без зависания интерфейса
    private val coroutineScope = CoroutineScope(Dispatchers.Main)
    //добавление товаров
    fun insertProduct(newproduct: Product) {
        coroutineScope.launch(Dispatchers.IO) {
            productDao.insertProduct(newproduct)
        }
    }
    //удаление товаров
    fun deleteProduct(name: String) {
        coroutineScope.launch(Dispatchers.IO) {
            productDao.deleteProduct(name)
        }
    }
    //поиск товаров: получаем название и записываем в серчРезалтс
    fun findProduct(name: String) {
        coroutineScope.launch(Dispatchers.Main) {
            searchResults.value = asyncFind(name).await()
        }
    }
    //Непосредственно поиск в БД
    private fun asyncFind(name: String): Deferred<List<Product>> =
        coroutineScope.async(Dispatchers.IO) {
            return@async productDao.findProduct(name)
        }
}