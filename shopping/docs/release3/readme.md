
# Documentation release 3 - group 2306
This is the third and final release of the Shopping application project. The main criteria for this sprint was to combine the JSON filehandler with a REST-api, using SpringBoot. There was also a focus on adding more functionality, utilizing Checkstyle, JaCoCo and SpotBugs and improving the overall quality of the software.

This release, similar to the previous releases, allows the user to run an application that simulates the experience of online clothes shopping. The newest additions to this release is a sorting dropdown-menu, that allows the user to sort the items after price, from low to high and high to low, as well as alphabetically by name. The application now has a stylesheet, to better the user experience and overall aesthetics.

Furthermore the user may now click on the image of an item, and a description pane will appear. The pane displays descriptions of the corresponding item, so that the user can learn more about the item. When the user is done reading, they can click the "X" in the corner to close the pane. The last addition of functionality is a new search bar that filters the displayed items to what the user inputs, by checking if the inputted string is found in the item names.

## Development Process
The group started the sprint by making an overview of goals and demands of the project, and then split the project into smaller parts for the group members. Similar to release 2, there was an active use of issues and branches to assign tasks to individuals or parts of the group. There were meetings everyday when the work began, where the group would plan the day and work together during the development process. The next morning all the work of the previous day would be reviewed. This way both code quality and a shared understanding of the progress was ensured.

Whilst some issues and parts of the project were handled individually, and then they were always reviewed in plenum or to partners, most of it was done in pairs. Improvements in respect to commit messages had been made as well. The group started writing the messages in imperative and non personal language, with Co. authors mentioned by name and mail, to reflect professionalism and standardization of the messages.

We also use principles from object-oriented programming, which includes minimal code and separation of methods, to ensure code quality. Code reviews are frequently used, always before committing and pushing work, and before merging to the master branch. The use of issues and branches have been implemented to give the group a greater understanding of the project. By assigning and splitting work into issues there is a clear overview over what needs to be done and what has been done.

Lastly, since release 2 and 1, we have improved our usage of merge requests. For this release, we have made sure that the reviewer of the request is someone other than the authors of the commit. The changes in the commit were first explained in great detail to the reviewer, then the reviewer went through the changes again on their own before eventually approving. The reviewer also had the opportunity to suggest changes before merging to improve code quality further. We made sure to be assembled as a group when merging branches to master.

## Code Quality and Functionality
## Rest-Api
The Rest-Api was built with Spring Boot and Java, and was split into four parts. The Spring application runs the servers, whilst Spring service contains autowired objects, and contains Json handling methods from fxutil. The Spring controller implements the service and links it to the server application. The last part is a java class called RestApiAccess.java in the module fxutil and serves as a bridge between the application and the server. The data is in the server in the form of JSON string, and RestApiAccess.java takes these in the form of a HTTP request and response to the server. This implementation of Rest-API supports PUT and GET.

## Test, Coverage and Quality
Tests have been written for nearly every class, with an average  of around 81% in all modules. The Jacoco report is below, in the form of screenshots of the sites.
![](screenshots/coreTest.png)
![](screenshots/coreTest2.png)
![](screenshots/fxuiTest.png)
![](screenshots/fxutilTest.png)

The Rest API test was written using Mockito and MockMvc, and contains three parts, getReceipt, getItems and putReceipt. Two of the tests were working, the Getters, before the implementation of JPackage and JLink. After that they all crashed and we could no longer get a Jacoco report of the problem. The third test, putReceipt, did not work, as the MockMvc PUT-method crashed. Link to the test: [ShoppingApplicationRestTest.java](shopping/rest/src/test/java/shopping/rest/ShoppingApplicationRestTest.java)

## Problem with setting up JPackage from Eclipse Che
There was a problem with running the required commands to set up JPackage in Eclipse Che. However, it is possible to set up JPackage in other IDEs such as IntelliJ or Visual Studio Code, with the same method described in [repository root readme file](readme.md).

### All functionalities:
1) Start scene where the user can scroll through items of clothing available for purchase.
2) The items can be sorted after different preferences.
3) The search bar in the top right corner can be used to search for items.
4) Each item in the catalogue has a name, price and a "Add to cart"-button.
5) The user can press the picture of an item to read more about it.
6) The "Add to cart" button puts the selected item in the cart. The cart is visible in the right side of the window. If one or more items are in the cart, the user can click the "checkout" button.
7) Items in the cart can be removed with the "delete selected item" - button.
8) After checkout, the purchase can be found by clicking the "Shopping History" button in the top left corner.
9) Shopping History scene, where all previous purchases are accessible, in the form of "date and time" in a table.
10) Receipts in table can be clicked and displayed to the right.

### The added functionalities in this release is:
1) When the user clicks on the image of an item, a description pane appears. The pane displays descriptions of the corresponding item, so that the user can learn more about the item. When the user is done reading, they can click the "X" in the corner to make the pane invisible.
2) Added a sorting dropdown-menu, that allows the user to sort the items after price, from low to high and high to low, as well as alphabetically by name.
3) A new search bar that filters the displayed items to what the user inputs, by checking if the inputted string is found in the item names.

### Styling:
We changed the styling of the entire application, using a CSS file. This allowed us to make the app more inviting and fun to interact with. The colour palette, with bright and pastel pinks and blues, reflect our target users; young people looking for trendy and cute clothing.

### Tools:
We use Jacoco to check the degree of testing, and get a greater overview of the code.
Checkstyle is used to check that the formatting fulfills the standard.
Spotbugs is used to discover bugs/errors in our code, to prevent crashing.
We implement JLink and JPackage, with the help of .NET and Wix to make the application shippable.


## Class Diagram
The class diagram below displays the diagrams for each Java Class in ./rest. The getter and setter methods are removed for the sake of easy display.
![](diagrams-release3/rest-class-diagram-release3.plantuml.png)

## Sequence Diagram
The sequence diagram below is for the loading of all Item objects, and generating images for each of them. The function initializes when the ShoppingApplication.java loads.

![](diagrams-release3/ShoppingController_displayItems.jpg)

## Package Diagram
The package diagram below displays all the imports that has been used for this project, and how they connect to eachother.
![](diagrams-release3/module-info-0.png)

