# SpendWise – Personal Expense Tracker

SpendWise is a web-based Personal Expense Tracker developed using **Java and Spring Boot**. It helps users record, manage, and monitor their daily expenses through a clean and interactive dashboard.

## Features

- Add new expenses with title, category, amount, date, and description.
- View all recorded transactions.
- Update and delete existing expenses.
- Calculate total and average expenses.
- Filter expenses by category.
- Visualise category-wise spending through a dashboard chart.
- Store expense records using an H2 database.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot | Application development |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| H2 Database | Data storage |
| HTML | Dashboard structure |
| CSS | Dashboard styling |
| JavaScript | Frontend functionality |
| Maven | Dependency management |
| Postman | API testing |
| Eclipse IDE | Development environment |

## Project Structure

```text
expense-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/expensetracker/expense_tracker/
│   │   │   ├── controller/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── ExpenseTrackerApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   │           └── index.html
│   └── test/
├── pom.xml
└── README.md
```

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/expenses` | Add an expense |
| GET | `/api/expenses` | View all expenses |
| GET | `/api/expenses/{id}` | View expense by ID |
| PUT | `/api/expenses/{id}` | Update an expense |
| DELETE | `/api/expenses/{id}` | Delete an expense |
| GET | `/api/expenses/total` | Calculate total expenses |
| GET | `/api/expenses/category/{category}` | Filter by category |

## How to Run the Project

1. Clone or download this repository.
2. Open the project in Eclipse IDE.
3. Make sure Java 17 or a compatible newer version is installed.
4. Allow Maven to download the required dependencies.
5. Run `ExpenseTrackerApplication.java`.
6. Open your browser and visit:

   `http://localhost:8080`

## Database

The project uses an H2 file-based database to store expense records.

H2 Console:

`http://localhost:8080/h2-console`

## Testing

The REST API endpoints were tested using Postman for adding, retrieving, updating, deleting, and filtering expenses.

## Future Enhancements

- User authentication and personal accounts.
- Monthly expense reports.
- Budget planning and spending limits.
- Data visualisation and analytics.

## Author

**Ankita Das**

## License

This project is developed for educational purposes.