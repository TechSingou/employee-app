package app
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

val MainLayout = ScalaComponent
  .builder[Unit]("MainLayout")
  .render(_ =>
    <.div(
      "Hello world"
    )
  )
  .build

def main(args: Array[String]): Unit = {
  val container =
    dom.document.getElementById("app")

  val root =
    ReactDOMClient.createRoot(container)

  // On affiche le composant parent qui contient tous les autres
  root.render(MainLayout())
}
