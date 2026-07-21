package models

import slick.jdbc.H2Profile.api._

class BookTable(tag: Tag) extends Table[Book](tag, "books") {

  def id              = column[Long]("id", O.PrimaryKey, O.AutoInc)
  def title           = column[String]("title")
  def author          = column[String]("author")
  def isbn            = column[String]("isbn")
  def publicationYear = column[Int]("publication_year")

  def * = (id.?, title, author, isbn, publicationYear) <> (Book.tupled, Book.unapply)
}

object BookTable {
  val books = TableQuery[BookTable]
}
