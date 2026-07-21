# Book Catalog Web App — production-ready Scala book web application starter

**Book Catalog Web App** is a free, open-source book web application built with Scala. A self-contained web application built with Scala and Play Framework, featuring server-rendered Twirl HTML pages. Run it locally, deploy it as a self-hosted web application, or [remix it on cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala) to make it your own — the whole application (code, design, seeded demo data) ships in this repository under the Apache-2.0 license.

[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE) ![Stack](https://img.shields.io/badge/Stack-Scala-3b82f6) [![Built with cenius.ai](https://img.shields.io/badge/Built%20with-cenius.ai-8b5cf6)](https://cenius.ai)

[![Open in cenius.ai](https://img.shields.io/badge/▶%20Open%20%26%20edit%20in-cenius.ai-8b5cf6?style=for-the-badge)](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala)

> **▶ [Open & edit in cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala)** — one click to an editable workspace: describe changes in plain English, get an instant preview, one-click deploy and host. Modifications made on the platform come with full rebrand & relicense rights.

_Local clone? See [Quick start](#quick-start) below. cenius.ai is the zero-setup path._

## Demo

![Book Catalog Web App — book web application](.github/media/poster.png)

![Book Catalog Web App demo — book web application built with Scala](.github/media/hero_flagship.gif)

▶ **[Watch the full demo video](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala)** — the complete walkthrough, playing on the project's cenius.ai page · [MP4 file](.github/media/demo.mp4)

## Screenshots

<img src=".github/media/shot-1.png" width="32%" alt="Book Catalog Web App web application screenshot 1"/> <img src=".github/media/shot-2.png" width="32%" alt="Book Catalog Web App web application screenshot 2"/> <img src=".github/media/shot-3.png" width="32%" alt="Book Catalog Web App web application screenshot 3"/>

## Features

- View Book List
- Add New Book
- View Book Detail

## Quick start

```bash
./install.sh   # installs dependencies + seeds demo data
```

See [`INSTALL.md`](INSTALL.md) for full setup and usage instructions.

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

## Architecture

Scala application, delivered as a complete, runnable project (100 files). Top-level layout: `app/`, `conf/`, `data/`, `project/`, `public/`, `test/`. `install.sh` provisions dependencies and seeds demo data, so the app boots with something to show. Setup details live in [`INSTALL.md`](INSTALL.md).

## FAQ

### What does it take to self-host Book Catalog Web App?

`git clone` + `./install.sh` gets you a running instance — the install script provisions dependencies and demo data. Full steps live in [`INSTALL.md`](INSTALL.md); nothing external is needed to try it.

### Is Book Catalog Web App free for commercial use?

It is. Apache-2.0 licensing means you can build a product on it, sell it, or use it inside a company with no fees. Details: [LICENSE](LICENSE).

### Is white-labeling Book Catalog Web App allowed?

Yes. You can edit the source directly under the MIT license, or [remix it on cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala) — the platform route grants full rebrand and relicense rights over your derivative.

### Can I change Book Catalog Web App without writing code?

Describe what you want changed on [cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala) — no code editing needed; the platform produces a fresh build you can download and deploy.

### What powers Book Catalog Web App under the hood?

Scala. The full source in this repository is exactly what the app runs. Highlights include add New Book.

## License & rebranding

Released under the [Apache License 2.0](LICENSE) (© 2026 Cenius AI) — free for personal and commercial use. The Cenius name/logo are trademarks (see NOTICE).

**Need a customized version?** [Remix this app on cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala) — modifications made on the platform come with **full rebrand & relicense rights** over your derivative.

## Built with cenius.ai

This entire application — code, design, seeded demo data — was generated on **[cenius.ai](https://cenius.ai)** from a plain-English description.

- 🚀 [Build your own app on cenius.ai](https://cenius.ai)
- 🎛️ [Remix Book Catalog Web App on the marketplace](https://cenius.ai/marketplace/p/book-catalog-web-app?ref=gh&utm_campaign=book-catalog-web-app-scala) — open it in a workspace, prompt for changes, and ship your own version.

More open-source apps: [the Cenius-ai catalog](https://github.com/Cenius-ai) · [showcase index](https://github.com/Cenius-ai/showcase)
