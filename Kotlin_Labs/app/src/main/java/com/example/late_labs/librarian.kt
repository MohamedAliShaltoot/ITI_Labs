package com.example.late_labs
open class LibraryItem(
    val title: String,
    val isbn: String,
    val publication: String,
    val numberOfPages: Int
) {
    var available: Boolean = true

    fun isAvailable(): Boolean {
        return available
    }
}

class Book(
    title: String,
    isbn: String,
    publication: String,
    numberOfPages: Int
) : LibraryItem(title, isbn, publication, numberOfPages)

class Journal(
    title: String,
    isbn: String,
    publication: String,
    numberOfPages: Int
) : LibraryItem(title, isbn, publication, numberOfPages)

class Magazine(
    title: String,
    isbn: String,
    publication: String,
    numberOfPages: Int
) : LibraryItem(title, isbn, publication, numberOfPages)
open class Person(
    val name: String,
    val id: Int
)

class Librarian(
    name: String,
    id: Int,
    val password: String
) : Person(name, id)

class User(
    name: String,
    id: Int,
    val job: String
) : Person(name, id)
class LibraryDatabase {

    var currentLibrarian: Librarian? = null

    private val availableBooks = mutableListOf<LibraryItem>()
    private val borrowedBooks = mutableMapOf<LibraryItem, User>()
    fun addBook(book: LibraryItem) {
        availableBooks.add(book)
        println("${book.title} added to library")
    }
    fun viewAvailableBooks() {
        if (availableBooks.isEmpty()) {
            println("No available books")
        } else {
            availableBooks.forEach {
                println(it.title)
            }
        }
    }
    fun lendBook(book: LibraryItem, user: User) {
        if (book.isAvailable()) {
            book.available = false
            availableBooks.remove(book)
            borrowedBooks[book] = user
            println("${book.title} lent to ${user.name}")
        } else {
            println("Book is not available")
        }
    }
    fun searchForABook(title: String): LibraryItem? {
        return availableBooks.find { it.title.equals(title, ignoreCase = true) }
    }
    fun receiveBookFromBorrower(book: LibraryItem) {
        if (borrowedBooks.containsKey(book)) {
            book.available = true
            borrowedBooks.remove(book)
            availableBooks.add(book)
            println("${book.title} returned to library")
        }
    }
}

fun main() {
    val librarian = Librarian("Sara", 1, "1234")
    val user = User("Mohamed Ali", 101, "Student @ ITI")

    val library = LibraryDatabase()
    library.currentLibrarian = librarian

    val book1 = Book("Kotlin Basics", "111", "TechPress", 200)
    val journal1 = Journal("BBC Journal", "222", "News", 100)


    library.addBook(book1)
    library.addBook(journal1)

    library.viewAvailableBooks()

    library.lendBook(book1, user)
    library.viewAvailableBooks()

    library.receiveBookFromBorrower(book1)
    library.viewAvailableBooks()
}
