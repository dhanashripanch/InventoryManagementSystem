Dhanashri Lab 4 README

I have selected an E-commerce business domain to work on. I am working on the 
Inventory of Store. I have worked on an Inventory Management System in the ITMD-510
as my final project. I thought working on the same concept in ITMD4515 too.

One entity I added is Products categories such as Drinks, Snacks, Gadgets and Personal 
for the Inventory in this lab. I am thinking other entity as Transactions such as sales, 
purchases, adjustments, returns, etc. It includes details like transaction ID, type 
(sale/purchase/adjustment), date, products involved, quantities, prices, etc.


JPA Tests:

    @Test
    public void createTest(){
        
        Inventory i2 = new Inventory("Orange Juice",LocalDate.of(2023, 12, 11), InventoryType.DRINKS);
        
        tx.begin();
        em.persist(i2);
        tx.commit();
        
        Inventory readBackFromDatabaseForAssertion = em.find(Inventory.class, i2.getId());
        
        assertEquals(i2.getId(), readBackFromDatabaseForAssertion.getId());
    }

Create Test: This test method checks if we can successfully create and save an inventory item in 
our Inventory Management System. We create a new inventory item. In this case, it's "Orange Juice" 
with an expiration date of December 11, 2023, and it belongs to the category of drinks. Then, 
we save the newly created inventory item to the database. We retrieve the saved item from the 
database to make sure it was saved correctly. We check if the ID of the item we saved matches the 
ID of the item we retrieved from the database. If they match, it means our save operation was successful.
    
    @Test
    public void readTest(){
        Inventory i3 = em.createQuery("select i from Inventory i where i.name = 'Coke'", 
                Inventory.class).getSingleResult();
        Inventory readBackFromDatabaseForAssertion = em.find(Inventory.class, i3.getId());
        
        assertEquals(i3.getId(), readBackFromDatabaseForAssertion.getId());
    }
    
Read Test: This test method focuses on retrieving an inventory item from the database.
We use a query to find an inventory item named "Coke" in the database. We then retrieve the same 
inventory item from the database using its ID. We use JUnit's assertEquals() method to compare the 
ID of the inventory item we found with the query (i3.getId()) and the ID of the inventory item we 
retrieved directly from the database (readBackFromDatabaseForAssertion.getId()). If the IDs match, 
it confirms that the correct item was retrieved from the database.

    @Test
    public void updateTest(){
        Inventory i4 = em.createQuery("select i from Inventory i where i.name = 'Coke'", 
                Inventory.class).getSingleResult();
        
        LocalDate purchaseDate = LocalDate.of(2023, 12, 30);
        
        tx.begin();
        i4.setDateOfPurchase(purchaseDate);
        tx.commit();
        
        Inventory readBackFromDatabaseForAssertion = em.find(Inventory.class, i4.getId());
        
        assertEquals(purchaseDate, readBackFromDatabaseForAssertion.getDateOfPurchase());
    }

Update Test: This method updates the purchase date of an inventory item named "Coke" in the 
database and checks if the update was successful. Find the "Coke" inventory item in the database.
Define a new purchase date. Update the purchase date of the item, and commit the transaction.
Retrieve the updated item from the database (readBackFromDatabaseForAssertion). Check if the 
purchase date of the retrieved item matches the new purchase date.
    
    @Test
    public void deleteTest(){
        Inventory i = em.createQuery("select i from Inventory i where i.name = 'Orange Juice'", 
                Inventory.class).getSingleResult();
        tx.begin();
        em.remove(i);
        tx.commit();
    
    }

Delete Test: This method deletes an inventory item named "Orange Juice" from the database. Find the 
inventory item named "Orange Juice" in the database. Begin a transaction. Remove the inventory item (i) 
from the database. Commit the transaction.


JUnit Tests:

    @Test
    public void validInventory() {
        Inventory i = new Inventory("Coke", LocalDate.of(2023, 12, 11), InventoryType.DRINKS);
        Set<ConstraintViolation<Inventory>> constraintViolations = validator.validate(i);

        assertEquals(0, constraintViolations.size());
    }

validInventory Test: This method tests the validity of an inventory item object. Create a new inventory 
item object named "Coke" with an expiration date of December 11, 2023, and an inventory type of DRINKS (i).
Validate the inventory item object using a validator. Check if there are no constraint violations (i.e., if 
the inventory item object is valid). Ensure that the size of the set of constraint violations is zero.

    @Test
    public void InventoryIsBlank() {
        Inventory i = new Inventory("", LocalDate.of(2023, 12, 11), InventoryType.DRINKS);
        Set<ConstraintViolation<Inventory>> constraintViolations = validator.validate(i);

        assertEquals(1, constraintViolations.size());
    }

InventoryIsBlank Test: This method tests whether an inventory item object with a blank name violates 
validation constraints. Create a new inventory item object with an empty name, an expiration date of 
December 11, 2023, and an inventory type of DRINKS (i). Validate the inventory item object using a 
validator. Check if there is exactly one constraint violation (i.e., the inventory item object fails 
validation due to the blank name). Ensure that the size of the set of constraint violations is one.

    @Test
    public void PurchaseDateNotInFuture() {
        // Create an inventory object with a future date
        Inventory inventory = new Inventory("Coke", LocalDate.of(2025, 12, 10), InventoryType.DRINKS);

        // Validate the inventory object
        Set<ConstraintViolation<Inventory>> constraintViolations = validator.validate(inventory);

        // Assert that there is one constraint violation
        assertEquals(1, constraintViolations.size());

    }

PurchaseDateNotInFuture Test: This method tests whether an inventory item object with a purchase date 
in the future violates validation constraints. Create a new inventory item object named "Coke" with a 
purchase date set to December 10, 2025, and an inventory type of DRINKS (inventory). Validate the inventory 
item object using a validator. Check if there is exactly one constraint violation (i.e., the inventory item 
object fails validation due to the purchase date being in the future). Ensure that the size of the set of 
constraint violations is one.


Output:

![BuildSuccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/3972774b-eca8-4435-9f69-5378970dcd17)


As all tests are passed, I am adding a Test Results screenshot here.

![TestResults](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/a13f65db-7077-4fa2-b62e-763ff2e78d53)

