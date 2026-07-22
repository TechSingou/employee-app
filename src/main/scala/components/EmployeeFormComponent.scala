package app.components

import app.models.Employee
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

case class EmployeeFormProps(
    onSubmit: Employee => Callback
)

case class EmployeeFormState(
    firstName: String,
    lastName: String,
    email: String,
    jobTitle: String,
    department: String
)

val EmployeeFormComponent = ScalaComponent
  .builder[EmployeeFormProps]("EmployeeForm")
  .initialState(
    EmployeeFormState(
      firstName = "",
      lastName = "",
      email = "",
      jobTitle = "",
      department = ""
    )
  )
  .renderPS(($, props, state) =>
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
        ^.onClick --> (props.onSubmit(
          Employee(
            id = 0,
            firstName = state.firstName,
            lastName = state.lastName,
            email = state.email,
            jobTitle = state.jobTitle,
            department = state.department
          )
        ) >> $.modState { oldState =>
          oldState.copy(
            firstName = "",
            lastName = "",
            email = "",
            jobTitle = "",
            department = ""
          )
        }),
        "Add Employee"
      )
    )
  )
  .build
