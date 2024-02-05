<%-- 
    Document   : country
    Created on : Feb 4, 2024, 3:40:12 PM
    Author     : me
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Country Form</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                background-color: #f0f0f0;
                margin: 20px;
                padding: 20px;
            }
            .container {
                max-width: 600px;
                margin: 50px auto;
                padding: 20px;
                background-color: #fff;
                border-radius: 8px;
                box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
            }
            h1 {
                text-align: left;
                color: #333;
            }
            form {
                display: flex;
                flex-wrap: wrap;
                /* justify-content: space-between; */
            }
            label {
                width: 30%;
                margin-bottom: 8px;
                color: #555;
            }
            input[type="text"],
            input[type="number"],
            button {
                width: 45%; /* Adjust width to maintain total 98% width with label */
                padding: 10px;
                margin-bottom: 20px;
                border: 1px solid #ccc;
                border-radius: 4px;
                box-sizing: border-box;
                font-size: 16px;
            }
            button {
                background-color: #007bff;
                color: #fff;
                font-weight: bold;
                cursor: pointer;
            }
            button:hover {
                background-color: #0056b3;
            }
        </style>
    </head>
    <body>
        <h1>Create a new World Sample Database Country</h1>
        <c:if test="${not empty violations}">
            <h2>Constraint Violations</h2>
            <table border=1>
                <tr>
                    <th>Name</th>
                    <th>Value</th>
                </tr>
                <c:forEach var="v" items="${requestScope.violations}">
                    <tr>
                        <td><c:out value="${v.propertyPath}" /></td>
                        <td><c:out value="${v.message}" /></td>
                    </tr>
                </c:forEach>
            </table>
            <br><br>
        </c:if>
        <form method="post" action="/dpanchputre-fp/country">
            <label for="code">Code:</label>
            <input type="text" id="code" name="code" value="${requestScope.country.code}"><br>

            <label for="name">Name:</label>
            <input type="text" id="name" name="name" value="${requestScope.country.name}"><br>

            <label for="continent">Continent:</label>
            <input type="text" id="continent" name="continent" value="${requestScope.country.continent}"><br>

            <label for="region">Region:</label>
            <input type="text" id="region" name="region" value="${requestScope.country.region}"><br>

            <label for="surfaceArea">Surface Area:</label>
            <input type="number" id="surfaceArea" name="surfaceArea" value="${requestScope.country.surfaceArea}"><br>

            <label for="indepYear">Independence Year:</label>
            <input type="number" id="indepYear" name="indepYear" value="${requestScope.country.indepYear}"><br>

            <label for="population">Population:</label>
            <input type="number" id="population" name="population" value="${requestScope.country.population}"><br>

            <label for="lifeExpectancy">Life Expectancy:</label>
            <input type="number" id="lifeExpectancy" name="lifeExpectancy" value="${requestScope.country.lifeExpectancy}"><br>

            <label for="gnp">GNP:</label>
            <input type="number" id="gnp" name="gnp" value="${requestScope.country.gnp}"><br>

            <label for="gnpOld">Old GNP:</label>
            <input type="number" id="gnpOld" name="gnpOld" value="${requestScope.country.gnpOld}"><br>

            <label for="localName">Local Name:</label>
            <input type="text" id="localName" name="localName" value="${requestScope.country.localName}"><br>

            <label for="govtForm">Government Form:</label>
            <input type="text" id="govtForm" name="govtForm" value="${requestScope.country.govtForm}"><br>

            <label for="headOfState">Head of State:</label>
            <input type="text" id="headOfState" name="headOfState" value="${requestScope.country.headOfState}"><br>

            <label for="capital">Capital:</label>
            <input type="number" id="capital" name="capital" value="${requestScope.country.capital}"><br>

            <label for="code2">Code 2:</label>
            <input type="text" id="code2" name="code2" value="${requestScope.country.code2}"><br>

            <button type="submit">Create</button>
        </form>
    </body>
</html>
