package app
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._
import app.components.AppHeader._
import app.components.AppFooter._
import app.components.AppEmployeePage._

object MyMainLayout {
  val MainLayout = ScalaComponent
    .builder[Unit]("MainLayout")
    .render(_ =>
      <.div(
        HeaderComponent(),
        EmployeePageComponent(),
        FooterComponent()
      )
    )
    .build
}
