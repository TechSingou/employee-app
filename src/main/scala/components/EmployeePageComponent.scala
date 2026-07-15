package app.components
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._
import app.components.AppEmployeeList._
import app.data.SampleEmployees

object AppEmployeePage {
  val EmployeePageComponent = ScalaComponent
    .builder[Unit]("EmployeePage")
    .render(_ =>
      <.div(
        EmployeeListComponent(SampleEmployees.sampleEmployees)
      )
    )
    .build
}
