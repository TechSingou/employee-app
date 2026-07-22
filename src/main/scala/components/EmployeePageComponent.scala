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
    .initialState(
      EmployeePageState(
        selectedEmployee = None,
        employeeList = SampleEmployees.sampleEmployees
      )
    )
    .renderS(($, state) =>
      <.div(
        EmployeeFormComponent(
          EmployeeFormProps(
            onSubmit = { newEmp =>
              val updatedEmp =
                newEmp.copy(id = state.employeeList.length + 1)
              $.modState(oldState =>
                oldState.copy(
                  employeeList = oldState.employeeList :+ updatedEmp
                )
              )
            }
          )
        ),

        EmployeeListComponent(props =
          EmployeeListProps(
            employees = state.employeeList,
            onEmployeeSelected = { emp =>
              $.modState(oldState =>
                oldState.copy(selectedEmployee = Some(emp))
              )
            }
          )
        ),
        EmployeeDetailsComponent(
          props = EmployeeDetailsProps(employee = state.selectedEmployee)
        )
      )
    )
    .build

  case class EmployeePageState(
      selectedEmployee: Option[Employee],
      employeeList: List[Employee]
  )
}

// In scala, we can use .map on an Option as a conditionnal tool
