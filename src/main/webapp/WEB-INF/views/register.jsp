<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Register" />
<c:set var="pageCss" value="auth.css" />
<c:set var="pageJs" value="auth.js" />
<%@ include file="common/header.jspf" %>

<div class="auth-wrapper">
    <div class="auth-card">

        <div class="auth-banner">
            <h1>Create account</h1>
            <p>Join FashionStore and start shopping</p>
        </div>

        <div class="auth-body">

            <c:if test="${not empty error}">
                <div class="alert alert-error"><c:out value="${error}" /></div>
            </c:if>

            <form id="registerForm" action="${ctx}/register" method="post" novalidate>

                <div class="form-group">
                    <label for="fullName">Full name</label>
                    <input type="text" class="form-control" id="fullName" name="fullName"
                           value="<c:out value='${fullName}' />" maxlength="100" autofocus>
                    <p class="field-error"></p>
                </div>

                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" class="form-control" id="email" name="email"
                           value="<c:out value='${email}' />" maxlength="100">
                    <p class="field-error"></p>
                </div>

                <div class="form-group">
                    <label for="phone">Mobile number</label>
                    <input type="tel" class="form-control" id="phone" name="phone"
                           value="<c:out value='${phone}' />" maxlength="10" inputmode="numeric">
                    <p class="field-error"></p>
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" class="form-control" id="password" name="password"
                           maxlength="72" data-password>
                    <p class="field-error"></p>
                </div>

                <div class="form-group">
                    <label for="confirmPassword">Confirm password</label>
                    <input type="password" class="form-control" id="confirmPassword" name="confirmPassword"
                           maxlength="72" data-password>
                    <p class="field-error"></p>
                </div>

                <label class="show-password">
                    <input type="checkbox" class="toggle-password"> Show passwords
                </label>

                <button type="submit" class="btn btn-primary">Create account</button>
            </form>

            <p class="auth-switch">Already have an account? <a href="${ctx}/login">Login</a></p>
        </div>
    </div>
</div>

<%@ include file="common/footer.jspf" %>