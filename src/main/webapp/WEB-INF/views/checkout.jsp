<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="Checkout" />
<c:set var="pageCss" value="checkout.css" />
<c:set var="pageJs" value="checkout.js" />
<%@ include file="common/header.jspf" %>

<div class="container">

    <h1 class="page-heading">Checkout</h1>

    <c:if test="${not empty error}">
        <div class="alert alert-error"><c:out value="${error}" /></div>
    </c:if>

    <form id="checkoutForm" action="${ctx}/checkout" method="post" novalidate>
        <div class="checkout-layout">

            <!-- Left: address and payment -->
            <div class="checkout-main">

                <section class="panel">
                    <h2 class="panel-title">Delivery address</h2>
                    <p class="deliver-to">
                        Deliver to: <strong><c:out value="${customer.fullName}" /></strong>
                        <c:if test="${not empty customer.phone}"> &middot; <c:out value="${customer.phone}" /></c:if>
                    </p>

                    <div class="form-group">
                        <label for="deliveryAddress">Full address</label>
                        <textarea id="deliveryAddress" name="deliveryAddress" class="form-control" rows="4"
                                  maxlength="255"
                                  placeholder="House no., street, area, city, state, PIN code"><c:out value="${deliveryAddress}" /></textarea>
                        <p class="field-error"></p>
                    </div>
                </section>

                <section class="panel">
                    <h2 class="panel-title">Payment method</h2>
                    <label class="pay-option">
                        <input type="radio" name="paymentMethod" value="COD" checked>
                        <span>
                            <strong>Cash on Delivery</strong>
                            <small>Pay when your order arrives</small>
                        </span>
                    </label>
                </section>
            </div>

            <!-- Right: order summary -->
            <aside class="order-summary">
                <h3>Order summary (${totalQuantity} items)</h3>

                <ul class="summary-items">
                    <c:forEach var="item" items="${cartItems}">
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
                    <span>Bag total</span>
                    <span>Rs. <fmt:formatNumber value="${cartTotal}" pattern="#,##0" /></span>
                </div>
                <div class="summary-row">
                    <span>Delivery</span>
                    <span class="free">FREE</span>
                </div>
                <div class="summary-row summary-total">
                    <span>Total amount</span>
                    <span>Rs. <fmt:formatNumber value="${cartTotal}" pattern="#,##0" /></span>
                </div>

                <button type="submit" class="btn btn-primary btn-block">Place order</button>
                <a href="${ctx}/cart" class="continue-link">Back to bag</a>
            </aside>

        </div>
    </form>
</div>

<%@ include file="common/footer.jspf" %>