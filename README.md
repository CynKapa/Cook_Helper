# Cook Helper (Java, Swing)

A desktop app that helps you organise and cook recipes. It reads recipes written in the **Cooklang** (`.cook`) format and shows their ingredients, utensils, total time and steps. It can scale a recipe to more servings, build one shopping list for several recipes, and guide you step by step with a timer.

The app is written in **Java 17** with a **Swing** graphical interface and is built with **Maven**.

---

## Table of contents

- [Features](#features)
- [Screens](#screens)
- [The .cook format](#the-cook-format)
- [Project structure](#project-structure)
- [Requirements](#requirements)
- [Running the app](#running-the-app)
- [Building the JAR](#building-the-jar)
- [Included recipes](#included-recipes)

---

## Features

- **Load recipes**: choose one or more `.cook` files from your computer.
- **Select recipes**: pick which of the loaded recipes you want to work with.
- **Show recipe**: ingredients with amounts, utensils, total cooking time and numbered steps.
- **Adjust servings**: scale every ingredient amount for 1 to 6 servings.
- **List ingredients**: see only the ingredients of a recipe.
- **Execute recipe**: go through the steps one by one with a countdown timer for the timed steps, using **Pause**, **Resume**, **Skip** and **Continue**.
- **Shopping list**: combine the ingredients of all selected recipes into one list. The same ingredients are added up and units are converted (kg to gr, L to ml, tablespoons and teaspoons to gr).

---

## Screens

### 1. Welcome
A short guide to the app with two buttons:
- **Load Recipes**: opens a file chooser (filtered to `.cook` files, multi-select) that starts in `src/main/resources/recipes`.
- **Exit**: closes the app.

### 2. Available Files
A checkbox for every loaded file. Tick the recipes you want and press **Submit**. If none is ticked, the message "No files uploaded" appears.

### 3. Uploaded Files (working recipes)
Each selected recipe has a drop-down menu with these options:
- **Show recipe**: opens the recipe window, where you can change the servings and press **Adjust recipe**.
- **List ingredients**: opens a window with only the ingredients.
- **Execute recipe**: opens the timer window.

At the bottom of the screen:
- **List All Ingredients**: opens the shopping list for all selected recipes.
- **Edit Current Recipes**: goes back to the recipe selection.

### 4. Timer (Enhanced Recipe Timer)
Shows the current step. When a step has a time such as `~{10%minutes}`, a countdown starts. You can pause it, resume it, skip the step or continue to the next one.

---

## The .cook format

Recipes are plain text files. Every paragraph is one step. The special symbols are:

| Symbol | Meaning | Example |
|---|---|---|
| `@name{amount%unit}` | Ingredient | `@flour{500%gr}` |
| `@name` | Ingredient with no amount (one word) | `@salt` |
| `#name{}` | Utensil | `#frying pan{}` |
| `~{amount%unit}` | Time | `~{30%minutes}` |

Multi-word names end with `{}`, for example `@olive oil{}`.

---

## Project structure

```
Cook_Helper/
├── pom.xml
└── src/main/
    ├── java/org/example/
    │   ├── Main.java                  # Entry point, keeps the loaded files
    │   ├── WelcomeScreenFrame.java    # Welcome screen and file chooser
    │   ├── LoadedFilesFrame.java      # Choose which recipes to use
    │   ├── WorkingRecipesFrame.java   # Options per recipe and shopping list
    │   ├── ShowRecipeWindow.java      # Full recipe and servings adjustment
    │   ├── IngredientsListWindow.java # Ingredients only
    │   ├── TimerWindow.java           # Step-by-step execution with timer
    │   ├── Ingredient.java            # Parsing and scaling of ingredients
    │   ├── Utensil.java               # Parsing of utensils
    │   ├── Time.java                  # Parsing and total of times
    │   └── UIManager.java             # Shared styling of the windows
    └── resources/recipes/             # Example .cook recipes
```

---

## Requirements

- **Java 17** or newer (JDK). Check with `java -version`.
- **Maven** (optional, only for building from source). IntelliJ IDEA includes it.

---

## Running the app

### Option A: the ready JAR

Open a terminal (Command Prompt or PowerShell on Windows) in the project folder and run:

```
java -jar target/Cook_Helper-1.0-SNAPSHOT.jar
```

Run it from the project folder, so the file chooser opens directly in `src/main/resources/recipes`.

### Option B: Maven

```
mvn compile exec:java
```

### Option C: IntelliJ IDEA

1. **File > Open** and choose the `Cook_Helper` folder (the one with `pom.xml`).
2. Wait for Maven to load the project.
3. Open `src/main/java/org/example/Main.java` and press **Run**.

### Using the app

1. Press **Load Recipes** and choose one or more `.cook` files.
2. Tick the recipes you want and press **Submit**.
3. Use the drop-down of a recipe to show it, list its ingredients or execute it with the timer.
4. Press **List All Ingredients** for a shopping list of all selected recipes.

---

## Building the JAR

```
mvn clean package
```

The executable JAR is created at `target/Cook_Helper-1.0-SNAPSHOT.jar`.

---

## Included recipes

The folder `src/main/resources/recipes` contains 10 example recipes (in Greek):

Churros, Eggplant souffle, Kebab souvlaki, Muffin, Open caramel apple tart, Pancakes, Panorama triangles, Pasta with Mussels, Porridge milk, Potato Corndog.
