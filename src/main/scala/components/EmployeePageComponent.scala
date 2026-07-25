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
        employeeList = SampleEmployees.sampleEmployees,
        draftEmployee = Employee(
          id = 0,
          firstName = "",
          lastName = "",
          email = "",
          jobTitle = "",
          department = ""
        )
      )
    )
    .renderS(($, state) => {
      // KEY VARIABLE
      // If the id is 0, we are creating a new employee. Otherwise, we use the unique ID.
      val formKey: String =
        if (state.draftEmployee.id == 0) "add-new"
        else s"edit-${state.draftEmployee.id}"
      <.div(
        EmployeeFormComponent.withKey(formKey)(
          EmployeeFormProps(
            newEmployee = state.draftEmployee,
            onSubmit = { submittedEmp =>
              $.modState(oldState =>
                val updatedList = if (submittedEmp.id == 0) {
                  // ADDING MODE: Generate a new ID and append to the list
                  val newId =
                    oldState.employeeList.map(.id).maxOption.getOrElse(0) + 1
                  val newEmp = submittedEmp.copy(id = newId)
                  oldState.employeeList :+ newEmp
                } else {
                  // EDITING MODE: Immutably update the matching item using .map
                  oldState.employeeList.map { currentEmp =>
                    if (currentEmp.id == submittedEmp.id) submittedEmp
                    else currentEmp

                  }
                }
                oldState.copy(
                  employeeList = updatedList,
                  draftEmployee = Employee(0, "", "", "", "", "")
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
            },
            onEmployeeEdit = { emp =>
              $.modState(oldState =>
                oldState.copy(
                  draftEmployee = emp
                )
              )
            }
          )
        ),
        EmployeeDetailsComponent(
          props = EmployeeDetailsProps(employee = state.selectedEmployee)
        )
      )
    })
    .build

  case class EmployeePageState(
      selectedEmployee: Option[Employee],
      employeeList: List[Employee],
      draftEmployee: Employee
  )
}

// In scala, we can use .map on an Option as a conditionnal tool
