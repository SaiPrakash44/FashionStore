<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="My Bag" />
<c:set var="pageCss" value="cart.css" />
<c:set var="pageJs" value="cart.js" />
<%@ include file="common/header.jspf" %>

<div class="container">

    <!-- Messages from the servlet (?message=...) -->
    <c:choose>
        <c:when test="${param.message == 'added'}">
            <div class="alert alert-success" data-autohide>Item added to your bag.</div>
        </c:when>
        <c:when test="${param.message == 'removed'}">
            <div class="alert alert-success" data-autohide>Item removed from your bag.</div>
        </c:when>
        <c:when test="${param.message == 'stock'}">
            <div class="alert alert-error">Quantity adjusted to the maximum available for this item.</div>
        </c:when>
        <c:when test="${param.message == 'limit'}">
            <div class="alert alert-error">You already have the maximum available quantity of this item.</div>
        </c:when>
        <c:when test="${param.message == 'invalid'}">
            <div class="alert alert-error">Sorry, that item could not be added. Please choose a size and try again.</div>
        </c:when>
    </c:choose>

    <c:choose>

        <%-- Empty bag --%>
        <c:when test="${empty cartItems}">
            <div class="empty-state">
                <h2>Your bag is empty</h2>
                <p>Add something you like and it will show up here.</p>
                <a href="${ctx}/products" class="btn btn-primary">Continue shopping</a>
            </div>
        </c:when>

        <%-- Bag with items --%>
        <c:otherwise>
            <h1 class="page-heading">My bag <span>(${totalQuantity} items)</span></h1>

            <div class="cart-layout">

                <!-- Left: items -->
                <div class="cart-items">
                    <c:forEach var="item" items="${cartItems}">
                        <div class="cart-item">

                            <a class="item-image" href="${ctx}/product?id=${item.productId}">
                                <img src="${ctx}/${item.imageUrl}" alt="<c:out value='${item.productName}' />"
                                     onerror="this.style.display='none'">
                            </a>

                            <div class="item-details">
                                <a class="item-name" href="${ctx}/product?id=${item.productId}">
                                    <c:out value="${item.productName}" />
                                </a>
                                <p class="item-size">Size: <strong><c:out value="${item.size}" /></strong></p>

                                <form class="qty-form" action="${ctx}/cart" method="post">
                                    <input type="hidden" name="action" value="update">
                                    <input type="hidden" name="cartId" value="${item.cartId}">
                                    <div class="qty-box">
                                        <button type="button" class="qty-btn" data-step="-1">&minus;</button>
                                        <input type="number" name="quantity" value="${item.quantity}" min="1" max="10" readonly>
                                        <button type="button" class="qty-btn" data-step="1">+</button>
                                    </div>
                                </form>

                                <p class="item-unit">Rs. <fmt:formatNumber value="${item.price}" pattern="#,##0" /> each</p>
                            </div>

                            <div class="item-end">
                                <div class="item-total">Rs. <fmt:formatNumber value="${item.subtotal}" pattern="#,##0" /></div>

                                <form action="${ctx}/cart" method="post" data-confirm="Remove this item from your bag?">
                                    <input type="hidden" name="action" value="remove">
                                    <input type="hidden" name="cartId" value="${item.cartId}">
                                    <button type="submit" class="remove-btn">Remove</button>
                                </form>
                            </div>
                        </div>
                    </c:forEach>
                </div>

                <!-- Right: price summary -->
                <aside class="cart-summary">
                    <h3>Price details (${totalQuantity} items)</h3>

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

                    <a href="${ctx}/checkout" class="btn btn-primary btn-block">Place order</a>
                    <a href="${ctx}/products" class="continue-link">Continue shopping</a>
                </aside>

            </div>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="common/footer.jspf" %>