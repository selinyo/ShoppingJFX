We have changed filehandling, so that we are using JSON and Jackson library. We have extended the application to open another fxml window when looking at earlier purchases.
The CSS of **shopping.fxml** and sizing of item images has also been changed. The shopping cart is no longer a pop up-pane, but is rather a permanent part of **shopping.fxml** that the user has access to whenever.
![](screenshots/Screenshot_2023-10-12_165709.png)

![](screenshots/Screenshot_2023-10-12_165736.png)

![](screenshots/Screenshot_2023-10-12_165820.png)

![](screenshots/Screenshot_2023-10-12_165836.png)

Test classes for Core and FXutil have been made. Test classes in **core** covers **ShoppingCart.java**, **Item.java**, **ItemDeserializeTest.java** and **ItemSerializeTest.java**. The methods in each class have been tested, with the help of sample JSON files in **fxutil**.
The test class in **fxutil** covers **JsonManager.java**, where the file handling is tested.
Test classes for fxui has not been added yet because of lack of time.

