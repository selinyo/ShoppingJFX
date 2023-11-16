## Group gr2306 Shopping-project
This project is an online clothing store application made with Maven in JavaFX, for subject IT1901.
The functions available to the user are as follows:
- Add item to shopping cart.
- Checkout and save the receipt.
- Get an overview of previously stored receipts.

## Running the application
There are primarily two ways to run the application, the first is locally from the terminal or externally with an installed version of the Application.

## Eclipse Che Run:
To run the application, the user needs to be located in the **gr2306/shopping** directory. 
Then in the terminal run the command `mvn clean install -DskipTests`. After the build is successful the user should write the commands
directory to `shopping/rest`. 
To run the Spring Boot Server the command `mvn spring-boot:run` must be launched. Then the user must relocate themselves to the **fxui** directory, by running the commands `cd ..` & `cd fxui`. 
The application is launched by writing in the terminal `mvn javafx:run`. 
To run the tests the user must be in the **shopping** directory and run the command `mvn test`. 
The tests will only work if you have launched the springboot server from the **rest** directory beforehand, with the command `mvn spring-boot:run`.

## Shippable Application Run:
To run the application, the user needs to be located in the **shopping** directory. If they already are they may skip this step, if not;
run the given command `cd gr2306/shopping` in the terminal.
Then in the terminal run the command `mvn clean install -DskipTests`. After the build is successful the user should then run the two commands
`mvn javafx:jlink -f ./fxui/pom.xml` and after the build is successful the given command should be run `mvn jpackage:jpackage -f ./fxui/pom.xml`.
Now the installer of the application has been made and the code has been compiled. The location of the installer is in **shopping/fxui/target/dist/shoppingFx-1.0.0.exe**. 
Run the installer, and let it finish the installation. After the installation is successful an application with the name **shoppingFx** should be runnable.
In order to run the Application successfully, the Spring Boot Server must be run.
To run the server, the user must be in the **rest** and the command `mvn spring-boot:run` to launch the server.
Then the user must relocate themselves to the **fxui** directory, by running the commands `cd ..` & `cd fxui`.

## Contents
- ./shopping - root directory
    - ./core - core logic of the project
    - ./fxui - all files for the user interface
    - ./fxutil - JSON file handler class and JSON files and Rest Api logic to access server files.
    - ./rest - Springboot Server Application launcher and Controller over GET and POST/PUT Mappings in the server.

The documentation for each release is in the root directory, as well as user stories and this README.md.
./core contains all java classes, as well as classes for serializing and deserializing JSON files.
./fxui contains fxml files and the controller classes. ./fxutil contains the JSON files, and a single class that collects the serializer and deserializer classes located in ./core. **Item.json** contains information about the images that the ShoppingController reads and displays on **shopping.fxml**, while **Receipts.json** is used to serialize and deserialize receipts. 

## Link to project info
- [README](shopping/README.md) - info on the project
- [Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2023/gr2306/gr2306) Link to open the project in Eclipse Che

