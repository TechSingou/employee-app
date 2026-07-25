package app.components
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._
import app.components.AppEmployeeItem._
import app.models.Employee

object AppEmployeeList {

  case class EmployeeListProps(
      employees: List[Employee],
      onEmployeeSelected: Employee => Callback,
      onEmployeeEdit: Employee => Callback
  )

  val EmployeeListComponent = ScalaComponent
    .builder[EmployeeListProps]("EmployeeList")
    .render_P(props =>
      <.div(
        props.employees.toVdomArray { employee =>
          // Wrap sibling elements inside a div so they don't break syntax
          <.div(
            ^.key := employee.id,
            <.hr,
            EmployeeItemComponent(
              props = EmployeeRowProps(
                employee = employee,
                onSelected = props.onEmployeeSelected,
                onEdit = props.onEmployeeEdit
              )
            )
          )
        },
        <.hr
      )
    )
    .build
}
