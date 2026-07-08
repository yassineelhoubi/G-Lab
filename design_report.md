# G-Lab Object-Oriented Design Report

## 1. UML Class Diagram (Textual Representation)

The object-oriented architecture is based on a robust inheritance hierarchy centered around a generic abstract class `Ressource`. 

```text
+-------------------------------------------------------------+
|                     <<abstract>>                            |
|                       Ressource                             |
+-------------------------------------------------------------+
| # id : int                                                  |
| # designation : String                                      |
| # emplacement : String                                      |
| # quantite : int                                            |
+-------------------------------------------------------------+
| + getId() : int                                             |
| + getDesignation() : String                                 |
| + getEmplacement() : String                                 |
| + getQuantite() : int                                       |
| + getType() : String <<abstract>>                           |
| + diagnostic() : String                                     |
+-------------------------------------------------------------+
              ^                  ^                  ^
              |                  |                  |
      +-------+                  |                  +---------+
      |                          |                            |
+-----+-------------------+ +----+--------------------+ +-----+-------------------------+
|  EquipementAutomate     | |   EquipementDrone       | |  DocumentationTechnique       |
+-------------------------+ +-------------------------+ +-------------------------------+
| - marque : String       | | - masse : double        | | - auteurConstructeur : String |
| - nbEntreesSorties: int | | - autonomieVol : int    | | - nbPages : int               |
| - protocoleReseau:String| | - typeCapteur : String  | | - lienPdf : String            |
+-------------------------+ +-------------------------+ +-------------------------------+
| + getType() : String    | | + getType() : String    | | + getType() : String          |
| + diagnostic() : String | | + diagnostic() : String | | + diagnostic() : String       |
+-------------------------+ +-------------------------+ +-------------------------------+
```

## 2. Design Choices

### 2.1 Polymorphism and Inheritance
The system heavily relies on **Polymorphism**. By defining the common characteristics inside the abstract class `Ressource`, the application can manipulate arrays or lists of generic `Ressource` objects without needing to know their specific types at compile time. 
For instance, the `MainController` fetches a `List<Ressource>` from the database and calls `r.diagnostic()` or dynamically determines the attributes for the View's table. 
The `getType()` method is declared abstract in `Ressource` to force every subclass to explicitly declare its type (e.g., "AUTOMATE", "DRONE", "DOCUMENTATION").

### 2.2 Model-View-Controller (MVC) Pattern
The application implements strict MVC separation:
- **Model** (`com.glab.model.*`): Contains pure Java objects representing the business logic and state. Models do not know anything about the database or the user interface.
- **View** (`com.glab.view.MainView`): A completely passive Swing interface. It initializes the UI components and exposes them through getters, but contains zero logic regarding database interaction or data processing. 
- **Controller** (`com.glab.controller.MainController`): The orchestrator. It listens to events from the View (like button clicks or keystrokes), calls the `DatabaseManager` to retrieve or persist data, and instructs the View to update its presentation.

This separation of concerns makes the application easily maintainable and highly testable.

### 2.3 Database Schema Choice: Single Table Strategy
To persist the polymorphic object hierarchy, the **Single Table Strategy** was selected. 
Instead of creating a separate table for each subclass (which would require complex SQL `JOIN` operations to rebuild the list), a unified `ressources` table is created.

This table contains:
1. **Shared Attributes**: `id`, `type`, `designation`, `emplacement`, `quantite`.
2. **Specific Attributes**: `marque`, `nb_entrees_sorties`, `protocole_reseau`, `masse`, `autonomie_vol`, `type_capteur`, `auteur_constructeur`, `nb_pages`, `lien_pdf`.

The `type` column acts as the **discriminator column**. When reading a row from the database (READ operation), the application checks the `type` column and instantiates the correct Java subclass, filling in only the relevant specific attributes. This provides immense performance benefits and simplifies the data layer at the cost of having a few `NULL` values in the database for non-applicable fields.
