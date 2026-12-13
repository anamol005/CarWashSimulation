# Car Wash Simulation

## About the Project

Car Wash Simulation is a Java project developed as part of our Object-Oriented Programming course.

The main idea is to simulate how a car wash works. Cars arrive at different times, wait in queues and go through different services depending on the package they choose.

We developed this project using Java and JavaFX. It also has a graphical interface where users can control the simulation and see what is happening.

## Technologies Used

- Java
- JavaFX
- IntelliJ IDEA
- Git and GitHub

## How Our Car Wash Works

Our simulation has four service points:

1. **Payment** – The customer pays for the selected package.
2. **Washing** – The car gets an external wash.
3. **Interior Cleaning** – The inside of the car is cleaned.
4. **Waxing** – The car receives a waxing service.

Each service point has its own queue. We use FIFO (First In, First Out), which means the car that arrives first gets served first.

Each service point can serve one car at a time.

## Available Packages

Customers can choose between three packages:

| Package | Service route |
|---|---|
| Basic | Payment → Washing → Exit |
| Interior | Payment → Washing → Interior Cleaning → Exit |
| Wax | Payment → Washing → Waxing → Exit |

The package for each customer is selected randomly based on the percentages set by the user.

## Main Features

Our application includes:

- Random customer arrivals.
- Adjustable arrival intervals.
- Adjustable service times.
- Changeable package percentages.
- Four service points with separate queues.
- FIFO queue management.
- A JavaFX graphical user interface.
- Start, Pause, Resume and Reset controls.
- Simulation speed control.
- Live visualisation of cars and service points.
- Performance statistics.
- Saving simulation results to a text file.

## What Does the Simulation Measure?

After running the simulation, users can see different results:

- **Total cars finished:** How many cars completed the services.
- **Average waiting time:** How long cars waited in queues.
- **Average service time:** How long cars spent receiving services.
- **Average response time:** Waiting time plus service time.
- **Utilization:** How busy each service point was.
- **Throughput:** How many cars were completed per simulation minute.
- **Maximum queue length:** The highest number of cars waiting at one time.
- **Average total time:** The average time cars spent in the car wash.

These results help us understand how the car wash performs and identify possible bottlenecks.

## Project Structure

```text
CarWashSimulation/
└── src/
    └── simu/
        ├── Main.java
        ├── controller/
        │   └── SimulationController.java
        ├── framework/
        │   ├── ArrivalProcess.java
        │   ├── Clock.java
        │   ├── Engine.java
        │   ├── Event.java
        │   ├── EventList.java
        │   └── SimulationListener.java
        ├── model/
        │   ├── Customer.java
        │   ├── EventType.java
        │   ├── MyEngine.java
        │   ├── ServicePoint.java
        │   ├── SimulationReport.java
        │   └── SimulationSettings.java
        └── view/
            ├── PackageChart.java
            ├── SettingsForm.java
            ├── SimulationView.java
            └── WashDisplay.java
```

## Requirements

To run the project, you need:

- Java JDK 27
- JavaFX SDK 27.0.1
- IntelliJ IDEA or another Java IDE

## How to Run

1. Download or clone the project from GitHub.
2. Open the project in IntelliJ IDEA.
3. Add the JavaFX SDK `lib` folder under Project Structure → Libraries.
4. Open Run → Edit Configurations.
5. Select the Main application.
6. Add the following VM options. Change the path to match your own JavaFX SDK location:

```text
--module-path "PATH_TO_JAVAFX_SDK/lib" --add-modules javafx.controls --enable-native-access=javafx.graphics
```

7. Run `Main.java`.

## Saving Results

When the simulation finishes, users can click the **Save Results** button to save a report.

The report contains the simulation settings and final performance results. It is saved as a text file that can be opened later.

We use file-based storage for saving reports. Our project does not use a database.

## Group Members

- Sandesh
- Sudhir
- Anamol
- Manik

## Project Goal

Through this project, we wanted to understand how a real car wash system works using simulation.

We also got practical experience with Java, object-oriented programming, event handling, queues, JavaFX and working together as a group.
