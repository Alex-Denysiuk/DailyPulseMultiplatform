package com.alexd.dailypulsemultiplatform.db

//import app.cash.sqldelight.db.SqlDriver
//import com.squareup.sqldelight.jdbc.driver.JdbcSqliteDriver
//import com.alexd.dailypulsemultiplatform.MyDatabase // Замініть на ваш згенерований клас бази даних
//
//actual class DatabaseDriverFactory {
//    actual fun createDriver(): SqlDriver {
//        // Створюємо вбудовану SQLite базу даних в пам'яті (можна змінити на файл, якщо потрібно)
//        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
//        MyDatabase.Schema.create(driver)  // Ініціалізація схеми бази даних (створення таблиць)
//        return driver
//    }
//}