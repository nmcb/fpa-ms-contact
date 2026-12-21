import sbt.*

object Dependencies:

  /** Language dependencies */
  val ScalaLanguageVersion = "3.10.1"

  /** Platform dependencies */
  val Http4sVersion        = "0.23.39"
  val DoobieVersion        = "1.0.0-RC14"
  val CirceVersion         = "0.14.17"
  val PureConfigVersion    = "0.17.12"
  val LogbackVersion       = "1.6.10"

  /** Test dependencies */
  val ScalaTestVersion     = "3.2.20"
  val H2Version            = "2.6.260"
  val FlywayVersion        = "13.15.0"
  val CatsEffectTestKit    = "1.8.0"

  /** Build dependencies */
  val KindProjectorVersion = "0.13.2"

  val platformDependencies: Seq[ModuleID] = Seq(
    "org.http4s"             %% "http4s-ember-server"  % Http4sVersion,
    "org.http4s"             %% "http4s-circe"         % Http4sVersion,
    "org.http4s"             %% "http4s-dsl"           % Http4sVersion,
    "org.typelevel"          %% "doobie-core"          % DoobieVersion,
    "org.typelevel"          %% "doobie-h2"            % DoobieVersion,
    "org.typelevel"          %% "doobie-hikari"        % DoobieVersion,
    "org.flywaydb"           %  "flyway-core"          % FlywayVersion,
    "io.circe"               %% "circe-generic"        % CirceVersion,
    "com.github.pureconfig"  %% "pureconfig-core"      % PureConfigVersion,
    "ch.qos.logback"         %  "logback-classic"      % LogbackVersion,
  )

  val testDependencies: Seq[ModuleID] = Seq(
    "org.scalatest"         %% "scalatest"                      % ScalaTestVersion,
    "org.http4s"            %% "http4s-ember-client"            % Http4sVersion,
    "com.h2database"        %  "h2"                             % H2Version,
    "io.circe"              %% "circe-literal"                  % CirceVersion,
    "org.typelevel"         %% "cats-effect-testing-scalatest"  % CatsEffectTestKit,
  ).map(_ % "it,test")
