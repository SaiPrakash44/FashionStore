<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="Order placed" />
<c:set var="pageCss" value="checkout.css" />
<%@ include file="common/header.jspf" %>

<div class="container">

    <div class="success-box">
        <div class="success-icon">&#10003;</div>
        <h1>Order placed successfully</h1>
        <p>Thank you for shopping with FashionStore. Your order number is <strong>#${order.orderId}</strong>.</p>
    </div>

    <div class="success-grid">

        <section class="panel">
            <h2 class="panel-title">Order details</h2>

            <div class="detail-line">
                <span>Order date</span>
                <span><fmt:formatDate value="${order.orderDate}" pattern="dd MMM yyyy, hh:mm a" /></span>
            </div>
            <div class="detail-line">
                <span>Status</span>
                <span class="status status-${order.orderStatus}"><c:out value="${order.orderStatus}" /></span>
            </div>
            <div class="detail-line">
                <span>Payment</span>
                <span><c:out value="${order.paymentMethod == 'COD' ? 'Cash on Delivery' : order.paymentMethod}" /></span>
            </div>
            <div class="detail-line">
                <span>Deliver to</span>
                <span class="address-text"><c:out value="${order.deliveryAddress}" /></span>
            </div>
        </section>

        <section class="panel">
            <h2 class="panel-title">Items</h2>

            <ul class="summary-items">
                <c:forEach var="item" items="${order.items}">
                    <li>
                        <span>
                            <c:out value="${item.productName}" />
                            <small>Size <c:out value="${item.size}" /> &times; ${item.quantity}</small>
                        </span>
                        <span>Rs. <fmt:formatNumber value="${item.subtotal}" pattern="#,##0" /></span>
                    </li>
                </c:forEach>
            </ul>

            <div class="summary-row">
                <span>Delivery</span>
                <span class="free">FREE</span>
            </div>
            <div class="summary-row summary-total">
                <span>Total paid on delivery</span>
                <span>Rs. <fmt:formatNumber value="${order.totalAmount}" pattern="#,##0" /></span>
            </div>
        </section>
    </div>

    <div class="success-actions">
        <a href="${ctx}/order?id=${order.orderId}" class="btn btn-outline">View order details</a>
        <a href="${ctx}/products" class="btn btn-primary">Continue shopping</a>
    </div>
</div>

<%@ include file="common/footer.jspf" %>