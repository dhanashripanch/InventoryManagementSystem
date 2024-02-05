<%-- 
    Document   : confirmation
    Created on : Feb 4, 2024, 8:43:13 PM
    Author     : me
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Confirmation Page</title>
    </head>
    <body>
        <h1>Country Confirmation Page</h1>
        <ul>
            <li>${requestScope.country.code}</li>
            <li>${requestScope.country.name}</li>
            <li>${requestScope.country.continent}</li>
            <li>${requestScope.country.region}</li>
            <li>${requestScope.country.surfaceArea}</li>
            <li>${requestScope.country.indepYear}</li>
            <li>${requestScope.country.population}</li>
            <li>${requestScope.country.lifeExpectancy}</li>
            <li>${requestScope.country.gnp}</li>
            <li>${requestScope.country.gnpOld}</li>
            <li>${requestScope.country.localName}</li>
            <li>${requestScope.country.govtForm}</li>
            <li>${requestScope.country.headOfState}</li>
            <li>${requestScope.country.capital}</li>
            <li>${requestScope.country.code2}</li>
        </ul>
    </body>
</html>
