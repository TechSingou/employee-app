package app.data
import app.models.Employee

object SampleEmployees {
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
}
