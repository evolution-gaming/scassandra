import sbt.*

object Dependencies {

  val `cassandra-driver` = "com.datastax.cassandra" % "cassandra-driver-core" % "3.11.5"

  // Java driver 4, used by scassandra-v4
  val `java-driver-core` = "org.apache.cassandra" % "java-driver-core" % "4.19.4"
  // Override the version coming with the Cassandra driver (both 3 and 4, via jnr-posix) to the version,
  // which doesn't use JDK's `Unsafe`:
  // https://github.com/jnr/jffi/issues/165#issuecomment-3444932263
  //
  // when updating, make sure it is compatible with the driver versions used
  // TODO: remove explicit dependency when both drivers come with a version not using `Unsafe`
  val jffi = "com.github.jnr" % "jffi" % "1.3.14"

  // The Cassandra driver 3 pulls in outdated Netty, Jackson and Guava versions with known CVEs.
  // Pin them explicitly so both this build and downstream consumers resolve the patched ones.
  //
  // when updating, make sure they stay compatible with the driver version used
  // TODO: remove explicit dependencies when driver 3 support dropped
  object Netty {
    private val version = "4.2.22.Final"
    val common = "io.netty" % "netty-common" % version
    val codec = "io.netty" % "netty-codec" % version
    val handler = "io.netty" % "netty-handler" % version
  }

  object Jackson {
    private val version = "2.23.1"
    val core = "com.fasterxml.jackson.core" % "jackson-core" % version
    val databind = "com.fasterxml.jackson.core" % "jackson-databind" % version
  }

  val guava = "com.google.guava" % "guava" % "33.8.0-jre"

  val scalatest = "org.scalatest" %% "scalatest" % "3.2.20"
  val `executor-tools` = "com.evolutiongaming" %% "executor-tools" % "1.0.5"
  val `config-tools` = "com.evolutiongaming" %% "config-tools" % "1.0.5"
  val nel = "com.evolutiongaming" %% "nel" % "1.3.5"
  val `testcontainers-cassandra` = "com.dimafeng" %% "testcontainers-scala-cassandra" % "0.44.1"
  val `cats-helper` = "com.evolutiongaming" %% "cats-helper" % "3.13.2"
  val sstream = "com.evolutiongaming" %% "sstream" % "1.3.0"

  object Logback {
    private val version = "1.6.10"
    val core = "ch.qos.logback" % "logback-core" % version
    val classic = "ch.qos.logback" % "logback-classic" % version
  }

  object Slf4j {
    private val version = "2.0.20"
    val api = "org.slf4j" % "slf4j-api" % version
    val `log4j-over-slf4j` = "org.slf4j" % "log4j-over-slf4j" % version
  }

  object Cats {
    val core = "org.typelevel" %% "cats-core" % "2.13.0"
    private val effectVersion = "3.7.1"
    val effect = "org.typelevel" %% "cats-effect" % effectVersion
    val effectTestkit = "org.typelevel" %% "cats-effect-testkit" % effectVersion
  }

  object Pureconfig {
    private val version = "0.17.12"

    val core = "com.github.pureconfig" %% "pureconfig-core" % version
    val pureconfig = "com.github.pureconfig" %% "pureconfig" % version
    val cats = "com.github.pureconfig" %% "pureconfig-cats" % version
  }
}
