<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>404 - Not Found</title>
</head>
<body>
    <h2>404 - Page Not Found</h2>
    <p>The requested page doesn't exist.</p>

    <%
    Throwable exception = (Throwable) request.getAttribute("jakarta.servlet.error");
    %>
    <% if (exception != null) { %>
    <p><strong>Exception:</strong> <%= exception.getMessage() %></p>
    <% } %>

    <a href="${pageContext.request.contextPath}/controller">Back to Home</a>
</body>
</html>