package app.components

import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

import app.models.Employee

object AppEmployeeDetails {

  case class EmployeeDetailsProps(
      employee: Employee
  )

  val EmployeeDetailsComponent = ScalaComponent
    .builder[EmployeeDetailsProps]("EmployeeDetails")
    .render_P(props =>
      <.div(
        <.h4("Employe selecltionne"),
        <.h5(s"${props.employee.firstName} ${props.employee.lastName}"),
        <.h5(s"${props.employee.jobTitle}"),
        <.small(s"${props.employee.department}")
      )
    )
    .build
}
