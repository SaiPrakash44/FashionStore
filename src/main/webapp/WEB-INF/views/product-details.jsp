<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="${product.productName}" />
<c:set var="pageCss" value="product-details.css" />
<c:set var="pageJs" value="product-details.js" />
<%@ include file="common/header.jspf" %>

<%-- Customers can buy at most 10 at a time, or whatever is left in stock --%>
<c:set var="maxQty" value="${product.stock < 10 ? product.stock : 10}" />

<div class="container">

    <div class="breadcrumb">
        <a href="${ctx}/home">Home</a> /
        <a href="${ctx}/products?category=${product.categoryId}"><c:out value="${product.categoryName}" /></a> /
        <c:out value="${product.productName}" />
    </div>

    <div class="pd-layout">

        <!-- Left: image -->
        <div class="pd-image">
            <span class="pd-placeholder"><c:out value="${product.categoryName}" /></span>
            <img src="${ctx}/${product.imageUrl}" alt="<c:out value='${product.productName}' />"
                 onerror="this.style.display='none'">
        </div>

        <!-- Right: details -->
        <div class="pd-info-col">
            <h1 class="pd-title"><c:out value="${product.productName}" /></h1>
            <p class="pd-category"><c:out value="${product.categoryName}" /></p>

            <div class="pd-price-row">
                <span class="pd-price">Rs. <fmt:formatNumber value="${product.price}" pattern="#,##0" /></span>
                <span class="pd-tax">inclusive of all taxes</span>
            </div>

            <form id="addForm" action="${ctx}/cart" method="post">
                <input type="hidden" name="action" value="add">
                <input type="hidden" name="productId" value="${product.productId}">

                <div class="option-block">
                    <div class="option-head">Select size</div>
                    <div class="size-options">
                        <c:forEach var="s" items="${sizes}">
                            <label class="size-pill">
                                <input type="radio" name="size" value="${s}" ${sizes.size() == 1 ? 'checked' : ''}>
                                <span><c:out value="${s}" /></span>
                            </label>
                        </c:forEach>
                    </div>
                    <p class="field-error" id="sizeError">Please select a size</p>
                </div>

                <div class="option-block">
                    <div class="option-head">Quantity</div>
                    <div class="qty-box">
                        <button type="button" class="qty-btn" id="qtyMinus">&minus;</button>
                        <input type="number" name="quantity" id="qtyInput" value="1" min="1" max="${maxQty}" readonly>
                        <button type="button" class="qty-btn" id="qtyPlus">+</button>
                    </div>
                    <c:if test="${product.stock > 0 and product.stock <= 10}">
                        <p class="low-stock">Only ${product.stock} left</p>
                    </c:if>
                </div>

                <c:choose>
                    <c:when test="${product.stock > 0}">
                        <button type="submit" class="btn btn-primary btn-add">Add to bag</button>
                    </c:when>
                    <c:otherwise>
                        <button type="button" class="btn btn-add" disabled>Out of stock</button>
                    </c:otherwise>
                </c:choose>
            </form>

            <div class="pd-delivery">
                <strong>Delivery:</strong> Cash on Delivery available
            </div>

            <div class="pd-info">
                <h3>Product details</h3>
                <p><c:out value="${product.description}" /></p>
            </div>
        </div>
    </div>

    <!-- You may also like -->
    <c:if test="${not empty relatedProducts}">
        <section class="related">
            <h2 class="section-title">You may also like</h2>
            <div class="product-grid">
                <c:forEach var="p" items="${relatedProducts}">
                    <%@ include file="common/product-card.jspf" %>
                </c:forEach>
            </div>
        </section>
    </c:if>
</div>

<%@ include file="common/footer.jspf" %>