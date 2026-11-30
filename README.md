# Book Catalog Web App — production-ready Scala book web application starter

Need a self-hosted web application? **Book Catalog Web App** is the open-source answer: a Scala project you can clone, run, and own. A self-contained web application built with Scala and Play Framework, featuring server-rendered Twirl HTML pages. Every Book Catalog Web App line of code is here — no stripped demo, no paywalled features. Apache-2.0-licensed; [remix Book Catalog Web App on cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala) for a bespoke custom version.


[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE) ![Stack](https://img.shields.io/badge/Stack-Scala-3b82f6) [![Built with cenius.ai](https://img.shields.io/badge/Built%20with-cenius.ai-8b5cf6)](https://cenius.ai)

[![Open in cenius.ai](https://img.shields.io/badge/▶%20Open%20%26%20edit%20in-cenius.ai-8b5cf6?style=for-the-badge)](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala)

> **▶ [Open & edit in cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala)** — one click to an editable workspace: describe changes in plain English, get an instant preview, one-click deploy and host. Modifications made on the platform come with full rebrand & relicense rights.

_Local clone? See [Quick start](#quick-start) below. cenius.ai is the zero-setup path._

## Demo

![Book Catalog Web App — book web application](.github/media/poster.png)

![Book Catalog Web App demo — book web application built with Scala](.github/media/hero_flagship.gif)

📽 **[Watch the walkthrough](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala)** — plays on cenius.ai · [MP4 file](.github/media/demo.mp4)

## Screenshots

<img src=".github/media/shot-1.png" width="32%" alt="Book Catalog Web App web application screenshot 1"/> <img src=".github/media/shot-2.png" width="32%" alt="Book Catalog Web App web application screenshot 2"/> <img src=".github/media/shot-3.png" width="32%" alt="Book Catalog Web App web application screenshot 3"/>

## Usage guide

Once the application is running (`sbt run`), you can interact with the book catalog through a web browser or command‑line tools.

### Web Interface

Navigate to the following URLs:

| URL                              | Description                                      |
|----------------------------------|--------------------------------------------------|
| `http://localhost:9000/`         | Home page (book list)                            |
| `http://localhost:9000/books`    | Book list (same as home)                         |
| `http://localhost:9000/books/add`| Form to add a new book                           |
| `http://localhost:9000/books/<id>` | Detail page for a book with the given ID       |
| `http://localhost:9000/books/not-found` | Displayed when a requested book ID does not exist |

#### Actions

- **View all books**: Open `http://localhost:9000/` in your browser. The page lists all books in the catalog.
- **Add a book**: Navigate to `http://localhost:9000/books/add`, fill in the form (fields: `title`, `author`), and submit. You will be redirected to the book list, and the new book will appear.
- **See book details**: Click on a book in the list or directly visit `http://localhost:9000/books/<id>`. If the book does not exist, you will see a "Book not found" message.

### API (curl examples)

You can also interact using `curl`. All responses are HTML (server‑rendered).

#### List books

```bash
curl http://localhost:9000/books
```

#### Add a book

Submit the add‑book form with `title` and `author` parameters (URL‑encoded):

_Full guide: [`USAGE.md`](USAGE.md)_

## Features

- View Book List
- Add New Book
- View Book Detail

## Quick start

```bash
./install.sh   # installs dependencies + seeds demo data
```

See [`INSTALL.md`](INSTALL.md) for full setup and usage instructions.

## Architecture

A self-contained Scala project (33 files): top-level directories include `app/`, `conf/`, `data/`, `project/`, `public/`, `test/`. The setup script (`install.sh`) installs runtime dependencies and loads a starter dataset so the app is immediately usable. Full setup details: [`INSTALL.md`](INSTALL.md).

## FAQ

### What does it take to self-host Book Catalog Web App?

It runs entirely on your own machine. Clone, run `./install.sh`, and follow [`INSTALL.md`](INSTALL.md) — the whole stack is in this repo, no external dependencies required.

### How is Book Catalog Web App built technically?

Scala end-to-end. Every file you need to run the app is here in this repository — code, configuration, seed data. Highlights include add New Book.

### Is white-labeling Book Catalog Web App allowed?

Yes. You can edit the source directly under the MIT license, or [remix it on cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala) — the platform route grants full rebrand and relicense rights over your derivative.

### Can I build a business on Book Catalog Web App?

It is. Apache-2.0 licensing means you can build a product on it, sell it, or use it inside a company with no fees. Details: [LICENSE](LICENSE).

### Can non-developers customise Book Catalog Web App?

The easiest route: [visit the project on cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala), tell the platform what to change, and collect the updated build. No source-editing needed.

## License & rebranding

Released under the [Apache License 2.0](LICENSE) (© 2026 Cenius AI) — free for personal and commercial use. The Cenius name/logo are trademarks (see NOTICE).

**Need a customized version?** [Remix this app on cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala) — modifications made on the platform come with **full rebrand & relicense rights** over your derivative.

## Built with cenius.ai

This entire application — code, design, seeded demo data — was generated on **[cenius.ai](https://cenius.ai)** from a plain-English description.

- 🚀 [Build your own app on cenius.ai](https://cenius.ai)
- 🎛️ [Remix Book Catalog Web App on the marketplace](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala) — open it in a workspace, prompt for changes, and ship your own version.

More open-source apps: [the Cenius-ai catalog](https://github.com/Cenius-ai) · [showcase index](https://github.com/Cenius-ai/showcase)
