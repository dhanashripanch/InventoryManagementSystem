Dhanashri Lab 3 README

1. Your understanding of the difference between the forward and redirect operations.
In Java web applications, the forward operation internally transfers control from one 
servlet to another on the server without changing the URL visible in the browser, while 
the redirect operation involves the client by sending a new URL, triggering a new request 
to the server.

2. How would you be validating user submissions without the Bean Validation API
standard?
without using the Bean Validation API, validation of user submissions can be done through 
custom logic such as conditional statements, regular expressions, or other programming 
constructs available. We can perform validation tests to check the user inputs.

3. How do you think this approach would scale to a real application with 100's of
entities?
Creating custom validation without using the Bean Validation API might get complicated 
and harder to handle as the application grows with lots of different parts, making it 
tough to maintain.

4. Why didn't we need to include any additional dependencies (i.e. Bean Validation,
JDBC) in this project?
Additional dependencies like Bean Validation or JDBC weren't needed in the project 
due to possible use of alternative approaches for validation and database interactions, 
aiming to minimize complexity and overhead.




