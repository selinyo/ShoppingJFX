<h3>Documentation for shopping application release #2</h3><br>
This is our second initial of the shopping app. The architecture of the project as per release 2 can be seen in the file shopping/docs/release2/diagrams-release2/<br>

For this iteration, our main goal was to expand file handling so that our application can read from and write to JSON files. Furthermore, the group aimed towards improving development process.<br>


**Development process**<br>
To improve development process, we made a thorough plan with an overview of everything that needs to be done in this iteration. We also improved our time management by focusing our effort where it is needed from start. We also decided who and how many of us who were going to be working with what task. Lastly, we made sure that everyone understood what the other person was doing by for example explaining how we solved an issue.<br>

**Code quality**<br>
In this release you can open det primary window of the application which shows the shopping page. What differs from release 1 is that the shopping cart is now always displayed to the user. Additionally, we have added a separate fxml window which includes receipts of all the previous purchases made by the user.<br>

We have extended the application to open a new fxml window **Receipt.fxml** when clicking "Shopping history" in **Shopping.fxml**. **Receipt.fxml** displays all the previous cart purchases as seen in the left tableview in figure 3. When you click on a specific receipt, the tableview to the right displays the item from the purchased cart (see figure 4).<br>

The css of **Shopping.fxml**, and sizing of item images has also been modified since the previous iteration. The shopping cart is no longer a pop-up pane, but is a permanent part of **Shopping.fxml** that the user has access to whenever (see figure 1).

**Data storage**<br>
We have changed file handling. Instead of using txt files, we are using JSON and Jackson library. We have a class called **JsonManager.java**, which contains two classes: **ItemSerializer.java** and **ItemDeserializer.java**. ItemSerializer.java stores ShoppingCart objects in a HashMap, and serializes said HashMap to JSON files. ItemDeserializer.java deserializes JSON files, so that the output is a Map. The Map keys are instances of LocalDateTime, and Map values are items stored in ShoppingCart objects. The serializing and deserializing is done using the ObjectMapper in the Jackson library.<br>

![](screenshots/Screenshot_2023-10-12_165709.png)
<br>Figure 1

![](screenshots/Screenshot_2023-10-12_165736.png)
<br>Figure 2

![](screenshots/Screenshot_2023-10-12_165820.png)
<br>Figure 3

![](screenshots/Screenshot_2023-10-12_165836.png)
<br>Figure 4

<b>The main files are:</b><br>
The app files: shopping/fxui/src/main/java/shopping/ui/<br>
The json files: shopping/core/src/main/java/shopping/json/<br>
The json test files: shopping/core/src/test/java/shopping/json/<br>
The fxutil files: shopping/fxutil/src/main/java/shopping/util/<br>
The fxutil test files: shopping/fxutil/src/test/java/shopping/util/<br>
The fxml/css files: shopping/fxui/src/main/resources/shopping/ui/<br>

Test classes for core and fxutil have been made. Test classes in **core** covers **ShoppingCart.java**, **Item.java**, **ItemDeserializeTest.java** and **ItemSerializeTest.java**. The methods in each class have been tested with the help of sample JSON files in **fxutil**.
The test class in **fxutil** covers **JsonManager.java**, where the file handling is tested.
Test classes for fxui has not been added yet because of lack of time.

<b>User story:</b><br>
The user wants to see all previous purchases to keep track of all the receipts.<br>
Full user history for each iteration: [userhistories.md](shopping/userhistories.md) shopping/userhistories.md<br>

