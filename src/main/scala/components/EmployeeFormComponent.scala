package app.components

import app.models.Employee
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

case class EmployeeFormProps(
    newEmployee: Employee,
    onSubmit: Employee => Callback
)

case class EmployeeFormState(
    id: Int,
    firstName: String,
    lastName: String,
    email: String,
    jobTitle: String,
    department: String
)

val EmployeeFormComponent = ScalaComponent
  .builder[EmployeeFormProps]("EmployeeForm")
  .initialStateFromProps(props =>
    EmployeeFormState(
      id = props.newEmployee.id,
      firstName = props.newEmployee.firstName,
      lastName = props.newEmployee.lastName,
      email = props.newEmployee.email,
      jobTitle = props.newEmployee.jobTitle,
      department = props.newEmployee.department
    )
  )
  .renderPS(($, props, state) =>
    dom.console
      .log(s"Submitting form for: ${state.firstName} ${state.lastName}")
    dom.console
      .log(
        s"Submitting form for: ${props.newEmployee.firstName} ${props.newEmployee.lastName}"
      )
    val isValid =
      state.firstName.nonEmpty && state.lastName.nonEmpty && state.email.nonEmpty
    <.div(
      <.h3("Nouveau Employe"),
      <.label("First Name"),
      <.input(
        ^.tpe := "text",
        ^.value := state.firstName,
        ^.onChange ==> { (e: ReactEventFromInput) =>
          $.modState { oldState =>
            oldState.copy(firstName = e.target.value)
          }
        }
      ),
      <.label("Last Name"),
      <.input(
        ^.tpe := "text",
        ^.value := state.lastName,
        ^.onChange ==> { (e: ReactEventFromInput) =>
          $.modState { oldState =>
            oldState.copy(lastName = e.target.value)
          }
        }
      ),
      <.label("Email"),
      <.input(
        ^.tpe := "email",
        ^.value := state.email,
        ^.onChange ==> { (e: ReactEventFromInput) =>
          $.modState { oldState =>
            oldState.copy(email = e.target.value)
          }
        }
      ),
      <.label("Job Title"),
      <.input(
        ^.tpe := "text",
        ^.value := state.jobTitle,
        ^.onChange ==> { (e: ReactEventFromInput) =>
          $.modState { oldState =>
            oldState.copy(jobTitle = e.target.value)
          }
        }
      ),
      <.label("Department"),
      <.input(
        ^.tpe := "text",
        ^.value := state.department,
        ^.onChange ==> { (e: ReactEventFromInput) =>
          $.modState { oldState =>
            oldState.copy(department = e.target.value)
          }
        }
      ),
      <.button(
        ^.disabled := !isValid,
        ^.onClick --> props.onSubmit(
          Employee(
            id = state.id,
            firstName = state.firstName,
            lastName = state.lastName,
            email = state.email,
            jobTitle = state.jobTitle,
            department = state.department
          )
        ),
        "Add Employee"
      )
    )
  )
  .build
