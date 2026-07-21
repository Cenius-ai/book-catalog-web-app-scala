package repositories

import org.scalatestplus.play._
import org.scalatestplus.play.guice.GuiceOneAppPerSuite
import play.api.Application
import play.api.inject.guice.GuiceApplicationBuilder
import models.Book
import scala.concurrent.Await
import scala.concurrent.duration._

class BookRepositorySpec extends PlaySpec with GuiceOneAppPerSuite {

  override def fakeApplication(): Application =
    new GuiceApplicationBuilder()
      .configure(
        "slick.dbs.default.db.url" ->
          "jdbc:h2:mem:testrepo;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1",
        "db.default.url" ->
          "jdbc:h2:mem:testrepo;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1",
        "play.evolutions.db.default.autoApply" -> true
      )
      .build()

  private val repo = app.injector.instanceOf[BookRepository]
  private val timeout = 5.seconds

  "BookRepository" should {
    "listAll return seeded books" in {
      val books = Await.result(repo.listAll(), timeout)
      books must not be empty
      books.map(_.title) must contain("1984")
    }

    "findById return a book for an existing id" in {
      val books = Await.result(repo.listAll(), timeout)
      val firstId = books.head.id.get
      val found = Await.result(repo.findById(firstId), timeout)
      found mustBe defined
      found.get.title must not be empty
    }

    "findById return None for a non-existent id" in {
      val found = Await.result(repo.findById(99999L), timeout)
      found mustBe None
    }

    "create insert a new book and return it with an id" in {
      val newBook = Book(None, "Test Title", "Test Author", "0000000000", 2023)
      val created = Await.result(repo.create(newBook), timeout)
      created.id mustBe defined
      created.title mustBe "Test Title"
      created.author mustBe "Test Author"
    }
  }
}
