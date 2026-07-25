package app.components
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

object AppHeader {

  val HeaderComponent = ScalaComponent
    .builder[Unit]("Header")
    .renderStatic(
      <.div(
        <.h2("Employee App")
        // TODO : Nav links
        // TODO : User Profile Menu
        // TODO : Actions
      )
    )
    .build
}
