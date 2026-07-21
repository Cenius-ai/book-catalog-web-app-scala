name := "book-catalog"

version := "1.0.0"

scalaVersion := "2.13.12"

ThisBuild / libraryDependencySchemes += "org.scala-lang.modules" %% "scala-xml" % VersionScheme.Always

lazy val root = (project in file("."))
  .enablePlugins(PlayScala)

libraryDependencies ++= Seq(
  guice,
  "com.typesafe.play" %% "play-slick"            % "5.0.2",
  "com.typesafe.play" %% "play-slick-evolutions"  % "5.0.2",
  "com.h2database"     % "h2"                     % "2.1.214",
  "org.scalatestplus.play" %% "scalatestplus-play" % "5.1.0" % Test
)

TwirlKeys.templateImports ++= Seq(
  "models._",
  "controllers._"
)

// Java 21 compatibility — open modules required by Guice/cglib used in Play
javaOptions ++= Seq(
  "--add-opens=java.base/java.lang=ALL-UNNAMED",
  "--add-opens=java.base/java.util=ALL-UNNAMED",
  "--add-opens=java.base/java.lang.reflect=ALL-UNNAMED",
  "--add-opens=java.base/java.text=ALL-UNNAMED",
  "--add-opens=java.base/sun.nio.ch=ALL-UNNAMED",
  "--add-opens=java.base/java.io=ALL-UNNAMED"
)

Test / javaOptions ++= javaOptions.value
