<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="pageTitle" value="My Profile" />
<c:set var="pageCss" value="profile.css" />
<c:set var="pageJs" value="profile.js" />
<%@ include file="common/header.jspf" %>

<div class="container">

    <h1 class="page-heading">My profile</h1>

    <c:choose>
        <c:when test="${param.message == 'saved'}">
            <div class="alert alert-success" data-autohide>Your details have been updated.</div>
        </c:when>
        <c:when test="${param.message == 'password'}">
            <div class="alert alert-success" data-autohide>Your password has been changed.</div>
        </c:when>
    </c:choose>

    <div class="profile-layout">

        <!-- Left: account summary -->
        <aside class="account-card">
            <div class="avatar">${fn:toUpperCase(fn:substring(profile.fullName, 0, 1))}</div>
            <h2 class="account-name"><c:out value="${profile.fullName}" /></h2>
            <p class="account-email"><c:out value="${profile.email}" /></p>
            <p class="account-since">
                Member since <fmt:formatDate value="${profile.createdAt}" pattern="MMM yyyy" />
            </p>
            <nav class="account-links">
                <a href="${ctx}/orders">My orders</a>
                <a href="${ctx}/cart">My bag</a>
                <a href="${ctx}/logout">Logout</a>
            </nav>
        </aside>

        <!-- Right: two forms -->
        <div class="profile-main">

            <section class="panel">
                <h2 class="panel-title">Personal details</h2>

                <c:if test="${not empty detailsError}">
                    <div class="alert alert-error"><c:out value="${detailsError}" /></div>
                </c:if>

                <form id="detailsForm" action="${ctx}/profile" method="post" novalidate>
                    <input type="hidden" name="action" value="details">

                    <div class="form-group">
                        <label for="fullName">Full name</label>
                        <input type="text" class="form-control" id="fullName" name="fullName"
                               value="<c:out value='${profile.fullName}' />" maxlength="100">
                        <p class="field-error"></p>
                    </div>

                    <div class="form-group">
                        <label for="email">Email</label>
                        <input type="email" class="form-control" id="email"
                               value="<c:out value='${profile.email}' />" disabled>
                        <p class="field-note">Your email address can't be changed.</p>
                    </div>

                    <div class="form-group">
                        <label for="phone">Mobile number</label>
                        <input type="tel" class="form-control" id="phone" name="phone"
                               value="<c:out value='${profile.phone}' />" maxlength="10" inputmode="numeric">
                        <p class="field-error"></p>
                    </div>

                    <div class="form-group">
                        <label for="address">Delivery address</label>
                        <textarea class="form-control" id="address" name="address" rows="3" maxlength="255"
                                  placeholder="House no., street, area, city, state, PIN code"><c:out value="${profile.address}" /></textarea>
                        <p class="field-note">This address is suggested at checkout.</p>
                        <p class="field-error"></p>
                    </div>

                    <button type="submit" class="btn btn-primary">Save changes</button>
                </form>
            </section>

            <section class="panel">
                <h2 class="panel-title">Change password</h2>

                <c:if test="${not empty passwordError}">
                    <div class="alert alert-error"><c:out value="${passwordError}" /></div>
                </c:if>

                <form id="passwordForm" action="${ctx}/profile" method="post" novalidate>
                    <input type="hidden" name="action" value="password">

                    <div class="form-group">
                        <label for="currentPassword">Current password</label>
                        <input type="password" class="form-control" id="currentPassword" name="currentPassword"
                               maxlength="72" data-password>
                        <p class="field-error"></p>
                    </div>

                    <div class="form-group">
                        <label for="newPassword">New password</label>
                        <input type="password" class="form-control" id="newPassword" name="newPassword"
                               maxlength="72" data-password>
                        <p class="field-error"></p>
                    </div>

                    <div class="form-group">
                        <label for="confirmPassword">Confirm new password</label>
                        <input type="password" class="form-control" id="confirmPassword" name="confirmPassword"
                               maxlength="72" data-password>
                        <p class="field-error"></p>
                    </div>

                    <label class="show-password">
                        <input type="checkbox" class="toggle-password"> Show passwords
                    </label>

                    <button type="submit" class="btn btn-primary">Change password</button>
                </form>
            </section>

        </div>
    </div>
</div>

<%@ include file="common/footer.jspf" %>