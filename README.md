# Fitness Management System

A comprehensive Java-based desktop application for managing fitness facilities, including clients, employees, classes, and equipment.

## Features

- **User Authentication**: Secure login system for employees
- **Client Management**: Register and manage client information and personal training status
- **Employee Management**: Manage employee profiles, specialties, and credentials
- **Class Management**: Create and manage fitness classes with enrollment tracking
- **Equipment Management**: Track equipment availability and inventory
- **Data Persistence**: All data is stored in local text files for easy backup and management

## Technology Stack

- **Language**: Java 19
- **Build Tool**: Maven
- **GUI Framework**: Swing (NetBeans GUI Builder)
- **Architecture**: MVC (Model-View-Controller)

## Project Structure

```
src/
├── main/java/
│   ├── controller/
│   │   ├── appControl.java       # Main application controller
│   │   └── fileAccess.java       # File I/O operations
│   ├── model/
│   │   ├── Classes.java          # Classes data model
│   │   ├── Client.java           # Client data model
│   │   ├── Employee.java         # Employee data model
│   │   ├── Equipment.java        # Equipment data model
│   │   └── readClasses.java      # Class enrollment data model
│   └── view/
│       ├── WelcomeFrame.java     # Welcome screen
│       ├── LoginFrame.java       # Login screen
│       ├── GymManagerFrame.java  # Main management dashboard
│       ├── ClientInfoFrame.java  # Client information management
│       ├── EmployeeFrame.java    # Employee management
│       └── EquipmentFrame.java   # Equipment management
└── test/java/                     # Unit tests
```

## Getting Started

### Prerequisites

- Java JDK 19 or higher
- Maven 3.6 or higher

### Building the Project

```bash
mvn clean compile
```

### Running the Application

```bash
mvn exec:java
```

Or compile and run directly:

```bash
mvn clean package
java -jar target/FitnessManagement-1.0-SNAPSHOT.jar
```

## Data Files

The application uses text files for persistent storage:

- `employees.txt` - Employee records
- `clients.txt` - Client information
- `classes.txt` - Available fitness classes
- `equipment.txt` - Equipment inventory
- `readclasses.txt` - Client class enrollments

## Usage

1. **Launch the Application**: Start the WelcomeFrame
2. **Login**: Use employee credentials to access the system
3. **Manage Data**: Navigate through the different management frames to:
   - Add/view clients
   - Add/view employees
   - Add/manage classes
   - Track equipment availability

## Architecture

### MVC Pattern

- **Model**: Data classes (Client, Employee, Classes, Equipment)
- **View**: Swing GUI components (JFrames and JPanels)
- **Controller**: appControl and fileAccess classes handle business logic and persistence

### File Access

All file operations are managed through the `fileAccess` class, providing a centralized approach to data persistence.

## Future Enhancements

- Database integration (replace text files with SQL database)
- User role-based access control
- Advanced reporting and analytics
- Client progress tracking
- Integration with payment systems

## License

This project is part of a Software Applications and Design course.

## Author

Created as a final project for Software Applications and Design

## Support

For issues or questions, please refer to the project documentation or contact the development team.
