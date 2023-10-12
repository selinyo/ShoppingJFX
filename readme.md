## Group gr2306 Shopping-project
This project is an online clothing store application made with Maven in JavaFX, for subject IT1901.
The functions available to the user are as follows:
- Add item to shopping cart.
- Checkout and save the receipt.
- Get an overview of previously stored receipts.

## Running the application
To run the application, user needs to change directory to **shopping** as follows: `cd gr2306/shopping`. Then, execute the command `mvn clean install`. After the project has been built successfully, user can change directory to **fxui**, and run the command `mvn javafx:run`.
To run the tests, user can change directory back to shopping: `cd..` and execute the command `mvn test`.

## Contents
- ./shopping - root directory
    - ./core - core logic of the project
    - ./fxui - all files for the user interface
    - ./fxutil - JSON file handler class and JSON files

The documentation for each release is in the root directory, as well as user stories and this README.md.
./core contains all java classes, as well as classes for serializing and deserializing JSON files.
./fxui contains fxml files and the controller classes. ./fxutil contains the JSON files, and a single class that collects the serializer and deserializer classes located in ./core. **Item.json** contains information about the images that the ShoppingController reads and displays on **shopping.fxml**, while **Receipts.json** is used to serialize and deserialize receipts. 

## Link to project info
- [README](shopping/README.md) - info on the project
- [Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2023/gr2306/gr2306) Link to open the project in Eclipse Che

