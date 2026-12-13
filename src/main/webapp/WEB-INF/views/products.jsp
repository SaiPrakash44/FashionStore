<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="Products" />
<c:set var="pageCss" value="products.css" />
<c:set var="pageJs" value="products.js" />
<%@ include file="common/header.jspf" %>

<%-- Links that remove one filter (used by the chips) --%>
<c:url var="removeCategoryUrl" value="/products">
    <c:param name="q" value="${keyword}" />
    <c:param name="sort" value="${sort}" />
</c:url>
<c:url var="removeSearchUrl" value="/products">
    <c:param name="category" value="${selectedCategoryId}" />
    <c:param name="sort" value="${sort}" />
</c:url>

<div class="container">

    <div class="breadcrumb">
        <a href="${ctx}/home">Home</a> / Products
        <c:if test="${not empty selectedCategory}">
            / <c:out value="${selectedCategory.categoryName}" />
        </c:if>
    </div>

    <form id="filterForm" action="${ctx}/products" method="get">
        <input type="hidden" name="q" value="<c:out value='${keyword}' />">

        <div class="shop-layout">

            <!-- Left: filters -->
            <aside class="filters">
                <h3 class="filter-title">Categories</h3>

                <label class="filter-option">
                    <input type="radio" name="category" value="0" ${selectedCategoryId == 0 ? 'checked' : ''}>
                    <span>All</span>
                </label>

                <c:forEach var="cat" items="${categories}">
                    <label class="filter-option">
                        <input type="radio" name="category" value="${cat.categoryId}"
                               ${selectedCategoryId == cat.categoryId ? 'checked' : ''}>
                        <span><c:out value="${cat.categoryName}" /></span>
                    </label>
                </c:forEach>

                <noscript><button type="submit" class="btn btn-primary btn-block">Apply</button></noscript>
            </aside>

            <!-- Right: heading, sort, chips and products -->
            <section class="shop-main">

                <div class="shop-top">
                    <div>
                        <h1 class="shop-heading">
                            <c:choose>
                                <c:when test="${not empty selectedCategory}">
                                    <c:out value="${selectedCategory.categoryName}" />
                                </c:when>
                                <c:otherwise>All products</c:otherwise>
                            </c:choose>
                        </h1>
                        <span class="result-count">${products.size()} items</span>
                    </div>

                    <div class="sort-box">
                        <label for="sort">Sort by:</label>
                        <select name="sort" id="sort">
                            <option value="newest" ${sort == 'newest' ? 'selected' : ''}>Newest first</option>
                            <option value="price_asc" ${sort == 'price_asc' ? 'selected' : ''}>Price: Low to High</option>
                            <option value="price_desc" ${sort == 'price_desc' ? 'selected' : ''}>Price: High to Low</option>
                        </select>
                    </div>
                </div>

                <c:if test="${selectedCategoryId > 0 or not empty keyword}">
                    <div class="chips">
                        <c:if test="${not empty selectedCategory}">
                            <a class="chip" href="${removeCategoryUrl}">
                                <c:out value="${selectedCategory.categoryName}" /> &times;
                            </a>
                        </c:if>
                        <c:if test="${not empty keyword}">
                            <a class="chip" href="${removeSearchUrl}">
                                Search: <c:out value="${keyword}" /> &times;
                            </a>
                        </c:if>
                        <a class="chip-clear" href="${ctx}/products">Clear all</a>
                    </div>
                </c:if>

                <c:choose>
                    <c:when test="${empty products}">
                        <div class="empty-state">
                            <h2>No products found</h2>
                            <p>Try a different search word or remove some filters.</p>
                            <a href="${ctx}/products" class="btn btn-primary">View all products</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="product-grid">
                            <c:forEach var="p" items="${products}">
                                <%@ include file="common/product-card.jspf" %>
                            </c:forEach>
                        </div>
                    </c:otherwise>
                </c:choose>

            </section>
        </div>
    </form>
</div>

<%@ include file="common/footer.jspf" %>