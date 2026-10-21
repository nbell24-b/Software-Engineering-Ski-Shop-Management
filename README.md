Ski Rental Manager
Installation-----
-[IntelliJ IDEA](https://www.jetbrains.com/idea/) (Community Edition works)
-Java JDK [version, e.g. 17+]
1. Clone the repository:
2. click code -> Download ZIP on GitHub and unzip it.
3. Open IntelliJ choose File -> Open, and select the Ski-Rental-Manager folder.
4. Open Main.java in src/ and click the green arrow


Everything that was implementedCustomer page:
● Ability to add a new Customer by entering all the fields - gets displayed in the left list, but don't enter the customer ID; it should do it automatically
● Implements a search that compares everything in the toString, so it has a broad range and will return multiple skis if they have the same name.
● Has a button that populates a summary list with all of the customers who currently have rented skis
● Implements a recommended ski button that shows a pop-up with all of the customers and recommends a ski, but did not have time to have their recommended ski function actually populate for the DB for skier level/or added a new recommended length
● Switch pages to the other pages.

Rental Page:
● Ability to add new rentals by selecting a customer and a rental and then entering fields - again, don't need to do ID.
● Only the available products that aren't currently being rented will display in the product list. Ability to update so that you can show a date returned- should update the products, and the product will be added back to the list.
● Once a rental is added, it gets added to our product_rental join table; that's all behind the scenes.
● Switch to the other page.

Product Page:
● Ability to enter all new products
● Display all products in the left list with the load all products button. Button-Why I stuck to buttons for all of the loads was to be helpful after updates, so you can press it and see your updates.
● Search that compares to ToString so that we can search by a broad range of things like size, brand, or color - appears in the summary list on the right.
● Ability to switch to other pages
● Has filtering like our most used products button, which populates the summary screen with our most used skis

Challenges:
● There are four tables, and the way I have it set up, there is a massive scale of things that need to get done, as well as things getting confusing with similar names.
● Maintaining single responsibility required a significant amount of work
● Even though a lot of it was plug-and-play, it still ran into very niche issues that required time to figure out
● Trying to figure out the relationship for the join table and how it acts “behind the scenes
● Had to keep it all very separate so that we can maintain accurate data within our database
● Everything has its own separate controller and view
● Not super sure how to handle delete because we do want a record of everything, so we don't need one? Maybe for skis if one breaks, but still might wish to keep a record of who skied them, which leads to a problem. Do we want to delete them everywhere, or just make them unavailable?


Documentation:
WaterWorks document(inClass)
Assessment 3 - started with a lot from this and built on it - the selectable lists are everywhere and are
super helpful in a project like this.
model
Used for just basic refreshing my brain
https://www.datacamp.com/cheat-sheet/sql-basics-cheat-sheet
Model
String sql = "SELECT COUNT(*) AS count FROM Product_Rental WHERE Product_ID = ?";
https://www.tutorialspoint.com/how-to-get-the-row-count-in-jdbc


Features and Technology
Technologies
- Java
- JavaFX / Swing
- SQLite with JDBC
- MVC architecture (separate model, view, and controller for each page)

Notable Features
- Four-table relational database, including a Product_Rental join table that links products to rentals automatically when a rental is created
- Auto-generated IDs using SQLite's last_insert_rowid()
- Real-time availability: rented products are hidden until they are returned
- Broad search on customers and products that matches across all fields
- Usage reporting with a Most Used Products filter based on rental counts




Nathan Bell
Mathematics & Computer Science, Western Colorado University
https://www.linkedin.com/in/nathaniel-j-bell/ (Nathanbell0001@gmail.com)
Model: used for getting the last insert from rental so that we can add it to our join table
"SELECT last_insert_rowid() AS id")) {
https://sqlite.org/c3ref/last_insert_rowid.html
