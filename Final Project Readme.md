Project Summary

My Inventory Management System project prospered from using different technologies that enabled it to be a reliable application. The primary objective of this project was constructing the infrastructure based on thorough research and according to the specifications, which included layers such as persistence layer, service layer, and presentation layer. I used Maven for project management, and for deployment, the application server of Payara was applied. The persistence layer, which was constructed based on my domain model in addition to EJBs or service components, became the service layer. To my credit, I also applied the stipulated security components and configurations. In summary, the project was geared towards developing an indepth enterprise application which makes the entire inventory management efficient and applies the latest technologies and practices.


Design

For my Inventory Management System operating in the E-commerce domain, the major components are Managing Users, Orders, Products, Inventory, and Stores. Orders can be placed by customers and it can be linked with the product. The system keeps a many-to-many relationship between customers and orders, and one-to-many relationship between orders and products as well. Moreover, I've built user roles and groups to manage the access control. Admin users hold ADMIN_ROLE and they can manage users by role assigning. Owners, with the role of OWNER_ROLE, can create orders for customers and also add products to customer request. The navigation flows cohesively, where user management affairs are segregated from admin functionalities and owner functionalities dedicated to order creation and product management.


Requirements

Installation:

Java Development Kit (JDK):
Make sure, JDK version 8 or later installed on your platform system.

NetBeans IDE:
Obtain and install NetBeans from their official site.
Adhere to the installation guidelines provided for your operating system version.

Payara Server:
Go to the Payara official website and find Payara Server download.
Get the Payara Server archive from download page and copy it to the directory you have created.

Database:
For instance, choose one database system such as MySQL, PostgreSQL, or H2.
Install the selected database system that is appropriate for your operating system by following specified instructions.
For implementing your application build a database and collect the proper credentials and connect.

Open NetBeans:
Start the 'NetBeans IDE' on your system.

Import Project:
"File" > "Open Project" from the menu where you can pick the project.
Step in to the main or root directory of your project using the user interface.
Type "Open" to import the project into NetBeans by hitting the Enter button.

Resolve Dependencies:
Netbeans will automatically recognize the project as a Maven project and the dependencies will be resolved automatically by NetBeans.
If any dependencies may be absent, this IDE notifies you that something needs to be downloaded.

Configure Payara Server:
On "Services" tab, find NetBeans.
Select the "Servers" node, then right-clicking on "Payara Server" will do.
Click "Add Server" and proceed with the instructions for adding the directory where you have installed Payara Server.

Deploy the Application:
Right-click on the project name in the "Projects" tab.
Select "Properties" and navigate to the "Run" category.
Choose "Payara Server" as the server to deploy to.
Click "OK" to save the settings.

Run the Application:
Right-click on the project name in the "Projects" tab.
Select "Run" or "Debug" to deploy and run the application on Payara Server.
NetBeans will build the project, deploy it to Payara Server, and open a web browser with the application URL.
Accessing the Application:
Once the application is deployed and running, you can access it through the web browser using the application URL.


Screen Captures 
1. Logged in as Dhanashri with password dhanashri. She has Admin and Owner role.
   
![LoginByDhanashri](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/7b29386c-ddd6-45b2-92ca-5d06edf80c7a)

Dhanashri's Welcome Home Page

![WelcomeHomeDhanashri](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/65ecb1cb-b5ff-4062-bdda-eddf791db398)

Dhanashri's Welcome Admin Page

![WelcomeAdminDhanashri](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/a4781d75-c5b1-40b7-aa3e-44999b3a5d1d)

Creating a new user Demo as she has Admin role and admin can create users by adding the user in group INV_GROUP to give the Inventory user role to the Demo user.

![CreateUserByDhanashri](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/e792ec14-a059-43f2-8a65-80c6eb2098f1)

Demo user has been created as shown in Database below

![CreatedDemoUserDb](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/0de33aaa-2df6-45f1-8037-70858436f39c)

Dhanashri's Welcome Owner Page

![WelcomeOwnerDhanashri](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/200c2359-4551-4ab5-b241-eab88f4c8d77)

Creating a new order by clicking Create a new order for Demo User as she has Owner role and owner can create orders and add products to the orders

![CreatedOrderForDemoUser](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/48ca13c0-5681-4945-b1b5-5b4bc8f0bab5)

Created order is shown in below screenshot as Order by Demo User which does not have any products added to the order. Next, we will add product.

![OrderCreatedWithNoProducts](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/5b16e9e7-632d-4d3a-8b00-0a947fcb0096)

Adding product to the newly created Order with id 4 by clicking on Add Product button. We can add multiple products for a single order.

![AddProductToNewlyCreatedOrder](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/5fe32890-e26e-4901-9122-a294ae1a0256)

Added product Mango with id as 6 having quantity=10 is shown in below screenshot. Also, order id 4 showing that the product Mango is added to the order.

![ProductAddedToNewlyCreatedOrder](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/c7ddbf45-4fa9-4d05-8a77-566d51a75e1e)

We can view the order by clicking the View button on the order

![ViewOrder](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/86764eaf-5c2b-4fae-8c3f-c6c189f3e1e8)

We can modify our order by clicking on Edit button on the order. We are editing our order name as 'Order by Demo User Modified'

![EditOrderNameModified](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/9b2a9ff7-5219-4c36-a9d3-071f0e36e268)

Below you can see the order name has been changed

![ShowModifiedOrderName](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/be14d6c1-a7df-4230-83e6-753013d7382a)

We can view the product by clicking the view button on the product. We will view for product ID=6

![ViewProduct](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/e7c43ae5-abab-48df-97ca-e30d3287ae15)

We can modify our product by clicking on Edit button for thr product ID=6. We are changing our product quantity for product Mango as 20

![EditProductModifiedQuantity](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/2addf253-43d9-4b36-8a25-60ca0b9736a9)

Below Screenshots shows that the quantity for the product Mango has been changed to 20

![ShowProductQuantityUpdated](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/b603a855-5c96-4307-ac4b-54e6d7155265)

We can delete the order which does not have any products added to it. We will delete order with ID=5

![DeleteOrderId5](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/e0b7137e-c4c9-432b-a745-fb2417373b47)

Order ID=5 has been deleted from database

![OrderDeletedFromDb](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/8b20b208-5af9-4ed8-9564-1d76f2dbdf3c)

We are trying to delete the product Mango with ID=6

![DeleteProduct](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/e4aaefc0-a098-43b1-b900-67965e438cfc)

Getting error while deleting the product because it has foreign key with the order table and it can't be deleted

![DeleteProductError](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/ebea5951-ed47-4536-ba47-cfceb05a64e9)



Expected Results/Known Issues

I have implemented the Create New User functionality for the Users with Admin role. This is creating the user as expected in the database. It is just showing the recently created user and not showing the other users. 
Also, delete functionality is little complex because there are foreign keys associated with the order, products, users and groups. Deleting order is working fine if products are not created in the order. Deleting anything which consists foreign key is not working as expected because it is not handled properly. Also, newly created users with owner role cannot see the contents on the owner welcome page. I could have achieved this but this will require more time to complete.

Working test script 1:
▪ Login as Dhanashri with password dhanashri
▪ As Dhanashri has Admin and Owner roles, she can create Users as well as Orders and add products to those orders.

Working test script 2:
▪ Login as Antho with password antho
▪ As Antho has Inventory user role, she can see what all customers are there and what their orders are. She can't add orders, products or users as she don't have access or role to do these things.

Working test script 3:
▪ Login as Jeremy with password jeremy
▪ As Jeremy is just an Admin user, he can only see himself in the user table with his assigned roles. But, he can add users and assign roles to the user.


Development Insights

I gained a lot of knowledge through this project. Initially, I developed skills in constructing a multilayer enterprise application that includes persistence layer, service layer, and presentation layer. Maven was the project management tool I utilized and Payara that was utilized for deployment taught me about an efficient project organization as well as deployment strategies. Using EJBs and service components in the service layer helped me to design secure and scalable services. Besides, organizing user roles and security structures helped in apprehending principles of access control.

I would like to investigate how access rights and security settings can be further modified for the purpose of getting better security and flexibility. Also, getting more into databases such as database design and performance optimization will develop the scalability and efficiency of my projects.

The process of designing and developing the project was particularly fulfilling for me with the aspects that were very exciting. Another practice was Domain Driven Design, ensuring the project’s close resemblance to a real business situation. However, this also entailed the mastering of the new technologies and the few complications that were experienced during system maintenance and upgrading.
