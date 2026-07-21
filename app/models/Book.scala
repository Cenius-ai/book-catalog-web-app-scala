package models

case class Book(
  id:              Option[Long],
  title:           String,
  author:          String,
  isbn:            String,
  publicationYear: Int
)
