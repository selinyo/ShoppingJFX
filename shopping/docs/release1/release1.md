<h3>Documentation for shopping application release #1</h3>
This is our first initial release of our shopping app. Our application concept is a second-hand shopping app, similar to Tise and Finn.<br>

In this iteration, our main goal is to create a simple version of our application which is buildable and testable for later extensions of the app. We chose to start with some easy user functionality. Therefore, we implemented some simple code so that the user can add to cart and remove from cart.<br>

In this release you can open a "template" of our application (see figure 4). Per now, the application consists of three items, add to cart button and a pop-up cart with a delete item button. The backend is mainly basic logic, as well as test files for all classes.<br>

**Code quality**<br>
As mention, we implemented some simple code to that the user can add to and remove from cart. In figure 2, the cart consists of 4 items. In figure 3 the cart is updated after the user decided to delete one of the jeans. The sum updates when items are added to and remove from cart as well. Figure 4 shows the application without the cart pop-up pane.<br>


![](screenshots/release1-first.png)
<br>Figure 1
![](screenshots/release1-second.png)
<br>Figure 2
![](screenshots/release1-third.png)
<br>Figure 3
![](screenshots/release1-fourth.png)
<br>Figure 4

<b>The main files are:</b><br>
The app files: shopping/core/src/main/java/shopping/core/<br>
The test files: shopping/core/src/test/java/shopping/core/<br>
The fxml/css files: shopping/fxui/src/main/resources/shopping/ui/<br>

<b>Userstory:</b><br>
The user has to know where you add to cart, and where you remove it.<br>
Full user history for each iteration: [userhistories.md](shopping/userhistories.md) shopping/userhistories.md<br>






