# Project Overview

**This project defines a base class `Cars` representing general car attributes, and two subclasses:**

- **`GasolinePoweredCars`** – Represents gasoline cars.
- **`GasPoweredCars`** – Represents gas/LPG cars.

**Key concepts demonstrated:**

- **Inheritance:** `GasolinePoweredCars` and `GasPoweredCars` inherit from `Cars`.
- **Method overriding:** `cars()` method is overridden in each subclass to show the car type.
- **Final methods:** `display()` method is `final` in the base class and cannot be overridden.
- **Polymorphism:** All objects are referenced using `Cars` type to demonstrate polymorphic behavior.