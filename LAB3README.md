Dhanashri Lab 3 README

Screenshots

Build Output
![Output](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/ea16510f-b6ee-4aa9-8df3-6e6df9527824)

Payara Success
![PayaraSuccess](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/f0c9571a-6f73-4ced-9340-4c7b9ae88d8a)

Submit Confirmation Page
![CountryConfirmationPage](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/82bec210-e9e8-4315-83d0-78839c33f104)

Database Entry
![DatabaseEntry](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/3203f435-62f9-4cea-85e8-0683703dfce5)

Constraint Violations
![ConstraintViolations](https://github.com/itmd4515/itmd4515-s24-fp-dhanashripanch/assets/142954209/b89f0687-d55b-421a-9f18-b40a4152352e)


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




