# G-Lab Project Presentation Outline

This document provides a slide-by-slide outline for the presentation and defense of the G-Lab application.

---

## Slide 1: Title & Project Context
- **Title**: G-Lab - Inventory and Resource Management Application
- **Context**: Designed for a university technology laboratory.
- **Problem**: Managing a heterogeneous stock of equipment (drones, PLCs, technical documents) efficiently.
- **Solution**: A robust Java application utilizing Object-Oriented Principles (OOP), graphical interfaces (Swing), and relational databases (SQLite).

---

## Slide 2: Object-Oriented Architecture
- **Core Concept**: Inheritance and Abstraction.
- **The Hierarchy**:
  - Abstract base class: `Ressource`.
  - Subclasses: `EquipementAutomate`, `EquipementDrone`, `DocumentationTechnique`.
- **Key Feature**: Polymorphism. Allows the application to process different types of equipment uniformly using the same abstract references, simplifying the core logic.

---

## Slide 3: Database Design & SQLite Integration
- **Technology Choice**: SQLite. It provides a lightweight, serverless relational database embedded directly within the application via JDBC.
- **Inheritance Mapping**: "Single Table Strategy".
  - One unified `ressources` table for all subclasses.
  - Uses a `type` discriminator column to reconstruct the specific Java objects correctly upon extraction.
- **Security**: Implementation of `PreparedStatement` to prevent SQL Injection attacks.

---

## Slide 4: User Interface & MVC Separation
- **MVC Pattern**:
  - **Model**: Data structures and business rules (`Ressource` subclasses).
  - **View**: Swing interface containing `JTable`, `JComboBox`, and dynamic forms. Contains NO business logic.
  - **Controller**: Central hub that listens to View events and coordinates with the Database and Models.
- **Dynamic UX**: Form fields adapt automatically based on the selected resource type.

---

## Slide 5: Robustness & Exception Handling
- **Data Integrity**: Preventing application crashes from bad user input.
- **Input Validation**: Capturing `NumberFormatException` when users type text into numeric fields (Quantity, Pages, etc.).
- **User Feedback**: Utilizing `JOptionPane` to intercept aberrant inputs (e.g., negative quantities) and deliver clear, targeted error alerts to the operator.
- **Resource Management**: Using `try-with-resources` blocks to ensure safe database connections and prevent "database locked" errors.

---

## Slide 6: Conclusion & Live Demo Transition
- **Summary**: G-Lab successfully fulfills the technical specifications, delivering a clean, scalable, and secure application.
- **Future Improvements**: Potential additions like authentication, data export to Excel/PDF, or a web-based dashboard.
- **Transition**: "We will now proceed with a live demonstration of the application's capabilities."
