package app.components
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

object AppFooter {
  val FooterComponent = ScalaComponent
    .builder[Unit]("Footer")
    .renderStatic(
      <.div(
        <.small("© 2026 [Company Name]. All rights reserved.")
      )
    )
    .build
}
