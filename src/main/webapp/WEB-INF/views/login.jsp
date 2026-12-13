<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Login" />
<c:set var="pageCss" value="auth.css" />
<c:set var="pageJs" value="auth.js" />
<%@ include file="common/header.jspf" %>

<div class="auth-wrapper">
    <div class="auth-card">

        <div class="auth-banner">
            <h1>Login</h1>
            <p>Welcome back to FashionStore</p>
        </div>

        <div class="auth-body">

            <c:if test="${param.registered == 'true'}">
                <div class="alert alert-success" data-autohide>Account created successfully. Please log in.</div>
            </c:if>
            <c:if test="${param.loggedout == 'true'}">
                <div class="alert alert-success" data-autohide>You have been logged out.</div>
            </c:if>
            <c:if test="${not empty error}">
                <div class="alert alert-error"><c:out value="${error}" /></div>
            </c:if>

            <form id="loginForm" action="${ctx}/login" method="post" novalidate>

                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" class="form-control" id="email" name="email"
                           value="<c:out value='${email}' />" autofocus>
                    <p class="field-error"></p>
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" class="form-control" id="password" name="password" data-password>
                    <p class="field-error"></p>
                </div>

                <label class="show-password">
                    <input type="checkbox" class="toggle-password"> Show password
                </label>

                <button type="submit" class="btn btn-primary">Login</button>
            </form>

            <p class="auth-switch">New to FashionStore? <a href="${ctx}/register">Create an account</a></p>

            <%-- Test account hint: we will remove this line in the final cleanup step --%>
            <p class="demo-note">Demo account: rahul@example.com / Test@123</p>
        </div>
    </div>
</div>

<%@ include file="common/footer.jspf" %>