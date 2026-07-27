package app.components

import app.models.Employee
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

case class EmployeeFormProps(
    employee: Employee,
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
      id = props.employee.id,
      firstName = props.employee.firstName,
      lastName = props.employee.lastName,
      email = props.employee.email,
      jobTitle = props.employee.jobTitle,
      department = props.employee.department
    )
  )
  .renderPS(($, props, state) => {
    val isValid =
      state.firstName.nonEmpty && state.lastName.nonEmpty && state.email.nonEmpty;
    val isEditing = state.id != 0
    <.div(
      <.h3(if (isEditing) "Modifier un employé" else "Ajouter un employé"),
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
        if (isEditing)
          "Update Employee"
        else
          "Add Employee"
      )
    )
  })
  .build
