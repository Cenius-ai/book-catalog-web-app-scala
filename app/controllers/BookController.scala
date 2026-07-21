package controllers

import javax.inject.{Inject, Singleton}
import scala.concurrent.{ExecutionContext, Future}
import play.api.data._
import play.api.data.Forms._
import play.api.i18n.I18nSupport
import play.api.mvc.{Action, AnyContent, BaseController, ControllerComponents}
import models.Book
import repositories.BookRepository

@Singleton
class BookController @Inject() (
    val controllerComponents: ControllerComponents,
    bookRepository: BookRepository
)(implicit ec: ExecutionContext)
    extends BaseController
    with I18nSupport {

  val bookForm: Form[BookFormData] = Form(
    mapping(
      "title"           -> nonEmptyText(maxLength = 255),
      "author"          -> nonEmptyText(maxLength = 255),
      "isbn"            -> nonEmptyText(maxLength = 20)
        .verifying("ISBN must be 10 or 13 digits", isbn =>
          isbn.replaceAll("[^0-9Xx]", "").length == 10 ||
          isbn.replaceAll("[^0-9Xx]", "").length == 13),
      "publicationYear" -> number(min = 1000, max = 2025)
    )(BookFormData.apply)(BookFormData.unapply)
  )

  def index(): Action[AnyContent] = Action.async { implicit request =>
    bookRepository.listAll().map { books =>
      Ok(views.html.book.list(books))
    }
  }

  def addForm(): Action[AnyContent] = Action { implicit request =>
    Ok(views.html.book.add(bookForm))
  }

  def create(): Action[AnyContent] = Action.async { implicit request =>
    bookForm.bindFromRequest().fold(
      formWithErrors =>
        Future.successful(BadRequest(views.html.book.add(formWithErrors))),
      formData => {
        val book = Book(
          None, formData.title, formData.author,
          formData.isbn, formData.publicationYear
        )
        bookRepository.create(book).map { created =>
          Redirect(routes.BookController.show(created.id.get))
            .flashing("success" -> "Book added successfully!")
        }
      }
    )
  }

  def show(id: Long): Action[AnyContent] = Action.async { implicit request =>
    bookRepository.findById(id).map {
      case Some(book) => Ok(views.html.book.detail(book))
      case None       => NotFound(views.html.book.notFound())
    }
  }
}
