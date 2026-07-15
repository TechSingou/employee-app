package app.components
import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

object AppEmployeeItem {
  val EmployeeItemComponent = ScalaComponent
    .builder[EmployeeRowProps]("EmployeeItem")
    .render_P((props) =>
      <.div(
        <.h2(s"${props.employee.firstName} ${props.employee.lastName}"),
        <.h4(s"${props.employee.jobTitle}"),
        <.h4(s"${props.employee.department}"),
        <.small(s"${props.employee.email}")
      )
    )
    .build

  case class Employee(
      id: Int,
      firstName: String,
      lastName: String,
      email: String,
      jobTitle: String,
      department: String
  )

  case class EmployeeRowProps(
      // Core Data
      employee: Employee

      // TODO : add UI & Interaction State (isSelected, isExpanded, isReadOnly)
      // isSelected: Boolean,
      // isExpanded: Boolean,
      // isReadOnly: Boolean,

      // TODO : Permissions Context (canEditPermissions, canDeletePermissions)
      // canEditPermissions: Boolean,

      // TODO : Event Handlers / Callbacks (onSelect,onDelete,onFieldChange)
      // onSelect: String => Unit,
      // onDelete: String => Unit,
      // onFieldChange: (String, Employee) => Unit
  )
}

// To Keep the Employee case class clean by moving the following related information into Props
// UI/Display Preferences: Theme settings (e.g., dark mode), dashboard layouts, pinned status, or grid view configurations.
// Component State: Flags indicating if the employee's card is currently expanded, editing, selected, or hovered.
// Access Control & Permissions: Temporary user roles, UI view restrictions (e.g., canEditSalary: Boolean), or authorized actions for a specific screen.
// Metadata & Logging: Trace identifiers, logging correlation IDs, timestamp of the last data sync, or the session ID of the user viewing the employee.
// Selection Context: Checkbox status, multi-select indices, or drag-and-drop handles tied to a UI list.
