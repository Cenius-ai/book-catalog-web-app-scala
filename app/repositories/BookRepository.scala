package repositories

import javax.inject.{Inject, Singleton}
import scala.concurrent.{ExecutionContext, Future}
import play.api.db.slick.{DatabaseConfigProvider, HasDatabaseConfigProvider}
import slick.jdbc.JdbcProfile
import models.{Book, BookTable}

@Singleton
class BookRepository @Inject() (
    protected val dbConfigProvider: DatabaseConfigProvider
)(implicit ec: ExecutionContext)
    extends HasDatabaseConfigProvider[JdbcProfile] {

  import profile.api._

  private val books = BookTable.books

  def listAll(): Future[Seq[Book]] =
    db.run(books.sortBy(_.title).result)

  def findById(id: Long): Future[Option[Book]] =
    db.run(books.filter(_.id === id).result.headOption)

  def create(book: Book): Future[Book] = {
    val insertAction = (books returning books.map(_.id) into ((b, id) => b.copy(id = Some(id)))) += book
    db.run(insertAction)
  }
}
