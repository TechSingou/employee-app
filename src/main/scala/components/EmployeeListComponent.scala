package app.components
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._
import app.components.AppEmployeeItem._
import app.models.Employee

object AppEmployeeList {

  val EmployeeListComponent = ScalaComponent
    .builder[List[Employee]]("EmployeeList")
    .render_P(employees =>
      <.div(
        state.employees.toVdomArray { employee =>
          // Wrap sibling elements inside a div so they don't break syntax
          <.div(
            ^.key := employee.id,
            <.hr,
            EmployeeItemComponent(props = EmployeeRowProps(employee = employee))
          )
        }
      )
    )
    .build
}
