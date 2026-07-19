package app.components
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._
import app.components.AppEmployeeList._
import app.components.AppEmployeeDetails._
import app.data.SampleEmployees
import app.models.Employee

object AppEmployeePage {

  val EmployeePageComponent = ScalaComponent
    .builder[Unit]("EmployeePage")
    .initialState(EmployeePageState(selectedEmployee = None))
    .renderS(($, state) =>
      <.div(
        EmployeeListComponent(props =
          EmployeeListProps(
            employees = SampleEmployees.sampleEmployees,
            onEmployeeSelected = { emp =>
              $.modState(oldState =>
                oldState.copy(selectedEmployee = Some(emp))
              )
            }
          )
        ),
        if (state.selectedEmployee.isDefined) {
          EmployeeDetailsComponent(
            props = EmployeeDetailsProps(employee = state.selectedEmployee.get)
          )
        } else {
          <.small("Aucun employé sélectionné.")
        }
      )
    )
    .build

  case class EmployeePageState(
      selectedEmployee: Option[Employee]
  )
}

// In scala, we can use .map on an Option as a conditionnal tool
