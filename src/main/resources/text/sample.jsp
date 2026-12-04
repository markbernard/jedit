<%@ page import="java.time.LocalDate" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<html>
<body>
    <%! 
        // Declaration tag: defines class-level variables or methods
        String appName = "JSP Demo"; 
    %>

    <% 
        // Scriptlet tag: executes Java statements on each request
        String user = request.getParameter("username");
        if (user == null || user.isEmpty()) {
            user = "Guest";
        }
    %>

    <!-- Expression tag: evaluates and prints the result to HTML -->
    <h1><%= appName %></h1>
    <p>Welcome, <%= user %>!</p>
    <p>Today's server date: <%= LocalDate.now() %></p>
</body>
</html>
