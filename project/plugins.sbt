addSbtPlugin("com.typesafe.play" % "sbt-plugin" % "2.8.20")

// Resolve scala-xml version conflict between sbt 1.9.7 and Play 2.8.20 plugin
dependencyOverrides += "org.scala-lang.modules" %% "scala-xml" % "2.1.0"
