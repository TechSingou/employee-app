package app.components
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._
import app.components.AppEmployeeItem._

object AppEmployeeList {

  val sampleEmployees: List[Employee] = List(
    Employee(
      id = 1,
      firstName = "Alice",
      lastName = "Smith",
      email = "alice.smith@company.com",
      jobTitle = "Software Engineer",
      department = "Engineering"
    ),
    Employee(
      id = 2,
      firstName = "Bob",
      lastName = "Johnson",
      email = "bob.johnson@company.com",
      jobTitle = "Product Manager",
      department = "Product"
    ),
    Employee(
      id = 3,
      firstName = "Charlie",
      lastName = "Brown",
      email = "charlie.brown@company.com",
      jobTitle = "UX Designer",
      department = "Design"
    ),
    Employee(
      id = 4,
      firstName = "Diana",
      lastName = "Prince",
      email = "diana.prince@company.com",
      jobTitle = "DevOps Engineer",
      department = "Engineering"
    ),
    Employee(
      id = 5,
      firstName = "Evan",
      lastName = "Wright",
      email = "evan.wright@company.com",
      jobTitle = "HR Specialist",
      department = "Human Resources"
    )
  )

  val EmployeeListComponent = ScalaComponent
    .builder[Unit]("EmployeeList")
    // .initialState(EmployeesListState(employees = Nil)) // This initializes the state with an empty list of employees
    .initialState(
      EmployeesListState(employees = sampleEmployees)
    ) // This initializes the state with sampleEmployees
    .renderS(($, state) =>
      <.div(
        state.employees.zipWithIndex.toVdomArray {
          case (employee, index) => {
            // Wrap sibling elements inside a div so they don't break syntax
            <.div(
              ^.key := employee.id,
              <.hr,
              EmployeeItemComponent(props =
                EmployeeRowProps(employee = employee)
              )
            )
          }
        }
      )
    )
    .build

  case class EmployeesListState(
      employees: List[Employee]
  )
}
