<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>500 - Server Error</title>
</head>
<body>
    <h2>500 - Internal Server Error</h2>
    <p>Something went wrong on our side.</p>

<!--    For debug-->

<!--    <%-->
<!--    Throwable exception = (Throwable) request.getAttribute("jakarta.servlet.error.exception");-->
<!--    <% if (exception != null) { %>-->
<!--    <p><strong>Exception:</strong> <%= exception.getMessage() %></p>-->
<!--    <% } %>-->

    <a href="${pageContext.request.contextPath}/">Back to Home</a>
</body>
</html>