package app.components

import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

import app.models.Employee

object AppEmployeeDetails {

  case class EmployeeDetailsProps(
      employee: Option[Employee]
  )

  val EmployeeDetailsComponent = ScalaComponent
    .builder[EmployeeDetailsProps]("EmployeeDetails")
    .render_P(props =>
      <.div(
        props.employee match {
          case Some(employee) =>
            <.div(
              <.h4("Employe selectionne"),
              <.h5(
                s"${(props.employee.get).firstName} ${(props.employee.get).lastName}"
              ),
              <.h5(s"${props.employee.get.jobTitle}"),
              <.small(s"${props.employee.get.department}")
            )
          case None => <.small("Aucun employé sélectionné.")
        }
      )
    )
    .build
}
