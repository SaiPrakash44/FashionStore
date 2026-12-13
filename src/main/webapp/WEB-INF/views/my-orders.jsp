<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="My Orders" />
<c:set var="pageCss" value="orders.css" />
<%@ include file="common/header.jspf" %>

<div class="container">

    <h1 class="page-heading">My orders</h1>

    <c:choose>

        <c:when test="${empty orders}">
            <div class="empty-state">
                <h2>No orders yet</h2>
                <p>When you place an order, it will show up here.</p>
                <a href="${ctx}/products" class="btn btn-primary">Start shopping</a>
            </div>
        </c:when>

        <c:otherwise>
            <c:forEach var="order" items="${orders}">
                <div class="order-card">

                    <div class="order-head">
                        <div>
                            <span class="order-no">Order #${order.orderId}</span>
                            <span class="order-date">
                                Placed on <fmt:formatDate value="${order.orderDate}" pattern="dd MMM yyyy, hh:mm a" />
                            </span>
                        </div>
                        <span class="status status-${order.orderStatus}"><c:out value="${order.orderStatus}" /></span>
                    </div>

                    <div class="order-body">
                        <ul class="order-items">
                            <c:forEach var="item" items="${order.items}">
                                <li>
                                    <a href="${ctx}/product?id=${item.productId}"><c:out value="${item.productName}" /></a>
                                    <small>Size <c:out value="${item.size}" /> &times; ${item.quantity}</small>
                                </li>
                            </c:forEach>
                        </ul>

                        <div class="order-side">
                            <span class="order-total-label">Total</span>
                            <span class="order-total">Rs. <fmt:formatNumber value="${order.totalAmount}" pattern="#,##0" /></span>
                            <a href="${ctx}/order?id=${order.orderId}" class="btn btn-outline">View details</a>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </c:otherwise>

    </c:choose>
</div>

<%@ include file="common/footer.jspf" %>