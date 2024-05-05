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