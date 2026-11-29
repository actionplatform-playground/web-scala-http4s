ThisBuild / scalaVersion := "3.3.6"
ThisBuild / organization := "actionplatform-playground"
ThisBuild / version := "0.0.0"
ThisBuild / scalafmtConfig := baseDirectory.value / ".code_quality" / "scalafmt.conf"

lazy val root = (project in file("."))
  .enablePlugins(JavaAppPackaging)
  .settings(
    name := "web-scala-http4s",
    Compile / mainClass := Some("web_scala_http4s.Main"),
    scalacOptions ++= Seq("-deprecation", "-feature", "-Wunused:imports"),
    libraryDependencies ++= Seq(
      "org.http4s" %% "http4s-ember-server" % "0.23.39",
      "org.http4s" %% "http4s-dsl" % "0.23.39",
      "org.http4s" %% "http4s-circe" % "0.23.39",
      "io.circe" %% "circe-generic" % "0.14.10",
      "ch.qos.logback" % "logback-classic" % "1.5.18",
      "org.scalameta" %% "munit" % "1.1.1" % Test,
      "org.typelevel" %% "munit-cats-effect" % "2.1.0" % Test
    ),
    dependencyOverrides += "org.typelevel" %% "jawn-parser" % "1.7.0",
    Test / fork := true
  )
