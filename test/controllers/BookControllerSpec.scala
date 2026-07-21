package controllers

import org.scalatestplus.play._
import org.scalatestplus.play.guice.GuiceOneAppPerTest
import play.api.test.Helpers._
import play.api.test._

class BookControllerSpec extends PlaySpec with GuiceOneAppPerTest {

  "BookController GET /" should {
    "render the index page with a list of books" in {
      val controller = app.injector.instanceOf[BookController]
      val result     = controller.index().apply(FakeRequest(GET, "/"))

      status(result) mustBe OK
      contentType(result) mustBe Some("text/html")
      val body = contentAsString(result)
      body must include("All Books")
      body must include("Book Catalog")
    }
  }

  "BookController GET /books/add" should {
    "render the add book form" in {
      val controller = app.injector.instanceOf[BookController]
      val result     = controller.addForm().apply(FakeRequest(GET, "/books/add"))

      status(result) mustBe OK
      contentType(result) mustBe Some("text/html")
      val body = contentAsString(result)
      body must include("Add Book")
      body must include("Title")
    }
  }

  "BookController POST /books" should {
    "create a book with valid data and redirect to its detail page" in {
      val controller = app.injector.instanceOf[BookController]
      val request = FakeRequest(POST, "/books")
        .withFormUrlEncodedBody(
          "title"           -> "Test Book",
          "author"          -> "Test Author",
          "isbn"            -> "1234567890",
          "publicationYear" -> "2020"
        )
      val result = controller.create().apply(request)

      status(result) mustBe SEE_OTHER
      redirectLocation(result) mustBe defined
    }

    "re-display the form with errors when submitting empty fields" in {
      val controller = app.injector.instanceOf[BookController]
      val request = FakeRequest(POST, "/books")
        .withFormUrlEncodedBody(
          "title"           -> "",
          "author"          -> "",
          "isbn"            -> "",
          "publicationYear" -> ""
        )
      val result = controller.create().apply(request)

      status(result) mustBe BAD_REQUEST
      val body = contentAsString(result)
      body must include("Add Book")
    }
  }

  "BookController GET /books/:id" should {
    "render the detail page for a valid book id" in {
      val controller = app.injector.instanceOf[BookController]
      val result     = controller.show(1L).apply(FakeRequest(GET, "/books/1"))

      status(result) mustBe OK
      contentType(result) mustBe Some("text/html")
      val body = contentAsString(result)
      body must include("ISBN")
    }

    "return 404 for a non-existent book id" in {
      val controller = app.injector.instanceOf[BookController]
      val result     = controller.show(99999L).apply(FakeRequest(GET, "/books/99999"))

      status(result) mustBe NOT_FOUND
      val body = contentAsString(result)
      body must include("Not Found")
    }
  }
}
