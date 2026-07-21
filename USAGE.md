# USAGE

Once the application is running (`sbt run`), you can interact with the book catalog through a web browser or command‑line tools.

## Web Interface

Navigate to the following URLs:

| URL                              | Description                                      |
|----------------------------------|--------------------------------------------------|
| `http://localhost:9000/`         | Home page (book list)                            |
| `http://localhost:9000/books`    | Book list (same as home)                         |
| `http://localhost:9000/books/add`| Form to add a new book                           |
| `http://localhost:9000/books/<id>` | Detail page for a book with the given ID       |
| `http://localhost:9000/books/not-found` | Displayed when a requested book ID does not exist |

### Actions

- **View all books**: Open `http://localhost:9000/` in your browser. The page lists all books in the catalog.
- **Add a book**: Navigate to `http://localhost:9000/books/add`, fill in the form (fields: `title`, `author`), and submit. You will be redirected to the book list, and the new book will appear.
- **See book details**: Click on a book in the list or directly visit `http://localhost:9000/books/<id>`. If the book does not exist, you will see a "Book not found" message.

## API (curl examples)

You can also interact using `curl`. All responses are HTML (server‑rendered).

### List books

```bash
curl http://localhost:9000/books
```

### Add a book

Submit the add‑book form with `title` and `author` parameters (URL‑encoded):

```bash
curl -X POST http://localhost:9000/books/add \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "title=Example+Book&author=Jane+Smith"
```

A successful submission redirects to `/books`. The new book will be visible in the listing.

### View book details

```bash
curl http://localhost:9000/books/1
```

### Book not found

```bash
curl http://localhost:9000/books/999
```
Returns the "Book not found" page.

## Templates

All views are Twirl templates located under `app/views/`:

- `main.scala.html` – main layout with common HTML structure, fonts, and stylesheet.
- `book/list.scala.html` – renders the book listing.
- `book/add.scala.html` – the add‑book form.
- `book/detail.scala.html` – the detail page for a single book.
- `book/notFound.scala.html` – the 404‑like not‑found page.

Stylesheets and fonts are served from the `public/` directory.