## Group gr2306 Shopping-project
This project is an online clothing store application made with Maven in JavaFX, for subject IT1901.
The functions available to the user are as follows:
- Add item to shopping cart.
- Checkout and save the receipt.
- Get an overview of previously stored receipts.
- Search for items in the search bar.
- Get a description of each item by clicking on their respective images.

## Running the application
There are primarily two ways to run the application, the first is locally from the terminal or externally with an installed version of the Application.

## Eclipse Che Run:
To run the application, the user needs to be located in the **gr2306/shopping** directory. 
Then, in the terminal, run the command `mvn clean install -DskipTests`. After the build is successful, the user should change directory to `shopping/rest`. 
To run the Spring Boot Server, the command `mvn spring-boot:run` must be launched. Then, while the server is running, the user must split terminal into two and relocate back to **gr2306/shopping** in the second terminal. From there, execute the command `cd fxui` to change directory to the fxui module. 
The application is then launched by running the command `mvn javafx:run` in this terminal. 
To run the tests, the user must still have the server running, change directory back to **gr2306/shopping** and then run the command `mvn test` in the second terminal. 
The tests will only work if you have launched the springboot server from the **rest** directory beforehand. This also applies to checking unit test coverage with JaCoCo; the user must build the project as previously mentioned, and run the Springboot server. Then, the user must split the terminal and execute the command `mvn clean verify site` before `mvn test` in the second terminal to see the test coverage. The test coverage is found in the **site** file in **target** package that is generated for each module. Inside **site**, user must open **index.html** in the IDE or in a browser.

## Shippable Application Run:
To run the application, the user needs to be located in the **shopping** directory. If they already are they may skip this step, if not;
run the given command `cd gr2306/shopping` in the terminal.
Then, in the terminal, run the command `mvn clean install -DskipTests`. After the build is successful, the user should then run the two commands
`mvn javafx:jlink -f ./fxui/pom.xml`. Then, after the build is successful, the command `mvn jpackage:jpackage -f ./fxui/pom.xml` must be executed.
Now the installer of the application has been made and the code has been compiled. The location of the installer is in **shopping/fxui/target/dist/shoppingFx-1.0.0.exe**. 
Run the installer, and let it finish the installation. After the installation is successful, an application with the name **shoppingFx** should be runnable.
In order to run the Application successfully, the Spring Boot Server must be running.
To do so, the user must change directory to **rest** and execute the command `mvn spring-boot:run` to launch the server.
Then the user must split the terminal in two, and relocate themselves to the **shopping/fxui** directory in the second terminal, by running the commands `cd fxui`.

## Contents
- ./shopping - root directory
    - ./core - core logic of the project
    - ./fxui - all files for the user interface
    - ./fxutil - JSON file handler class and JSON files and Rest Api logic to access server files.
    - ./rest - Springboot Server Application launcher and Controller for GET and POST/PUT Mappings in the server.

The documentation for each release is in the root directory, as well as user stories and this README.md.
./core contains all java classes, as well as classes for serializing and deserializing JSON files.
./fxui contains fxml files, the controller classes, and images used for the user interface. It also contains TestFX unit tests for the user interface. ./fxutil contains the JSON files, and a class that collects the serializer and deserializer classes located in ./core. It also has a client class for the REST API called RestApiAccess.java, that accesses server-related classes located in ./rest. **Item.json** contains information about the images that the ShoppingController reads and displays on **shopping.fxml**, while **Receipts.json** is used to serialize and deserialize receipts. **ItemDeserializeTest.json, ItemDeserializeTest2.json,** and **ItemSerializeTest.json** are JSON files stricly meant for testing.

## Link to project info
- [README](shopping/README.md) - info on the project
- [Eclipse Che](https://che.stud.ntnu.no/#https://gitlab.stud.idi.ntnu.no/it1901/groups-2023/gr2306/gr2306) Link to open the project in Eclipse Che

