<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="Home" />
<c:set var="pageCss" value="home.css" />
<c:set var="pageJs" value="home.js" />
<%@ include file="common/header.jspf" %>

<!-- Rotating banner -->
<section class="carousel" id="heroCarousel" aria-label="Featured offers">

    <div class="slide slide-a active">
        <div class="slide-text">
            <p class="slide-tag">New season</p>
            <h1>Fresh styles for everyone</h1>
            <p class="slide-copy">Clothing for men, women and kids at honest prices.</p>
            <div class="slide-buttons">
                <a href="${ctx}/products" class="btn btn-white">Shop all</a>
                <a href="#new-arrivals" class="btn btn-ghost">New arrivals</a>
            </div>
        </div>
        <div class="slide-photo">
            <img src="${ctx}/assets/images/women-dress-1.jpg" alt="" onerror="this.style.display='none'">
        </div>
    </div>

    <div class="slide slide-b">
        <div class="slide-text">
            <p class="slide-tag">For him</p>
            <h1>Smart looks, every day</h1>
            <p class="slide-copy">Shirts, jeans, jackets and more for the modern man.</p>
            <div class="slide-buttons">
                <a href="${ctx}/products?category=1" class="btn btn-white">Shop men</a>
            </div>
        </div>
        <div class="slide-photo">
            <img src="${ctx}/assets/images/men-jacket-1.jpg" alt="" onerror="this.style.display='none'">
        </div>
    </div>

    <div class="slide slide-c">
        <div class="slide-text">
            <p class="slide-tag">For her</p>
            <h1>Dress up, stand out</h1>
            <p class="slide-copy">Dresses, kurtis, sarees and everyday favourites.</p>
            <div class="slide-buttons">
                <a href="${ctx}/products?category=2" class="btn btn-white">Shop women</a>
            </div>
        </div>
        <div class="slide-photo">
            <img src="${ctx}/assets/images/women-saree-1.jpg" alt="" onerror="this.style.display='none'">
        </div>
    </div>

    <div class="slide slide-d">
        <div class="slide-text">
            <p class="slide-tag">For little ones</p>
            <h1>Small people, big style</h1>
            <p class="slide-copy">Comfy, colourful clothes that keep up with the fun.</p>
            <div class="slide-buttons">
                <a href="${ctx}/products?category=3" class="btn btn-white">Shop kids</a>
            </div>
        </div>
        <div class="slide-photo">
            <img src="${ctx}/assets/images/kids-frock-1.jpg" alt="" onerror="this.style.display='none'">
        </div>
    </div>

    <button type="button" class="car-btn car-prev" aria-label="Previous slide">&#8249;</button>
    <button type="button" class="car-btn car-next" aria-label="Next slide">&#8250;</button>
</section>

<!-- Perks strip -->
<div class="perks-wrap">
    <div class="perks">
        <div class="perk">
            <svg viewBox="0 0 24 24" width="28" height="28" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round">
                <rect x="1" y="3" width="15" height="13"></rect>
                <polygon points="16 8 20 8 23 11 23 16 16 16 16 8"></polygon>
                <circle cx="5.5" cy="18.5" r="2.5"></circle>
                <circle cx="18.5" cy="18.5" r="2.5"></circle>
            </svg>
            <div><strong>Free delivery</strong><span>On every order</span></div>
        </div>
        <div class="perk">
            <svg viewBox="0 0 24 24" width="28" height="28" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round">
                <rect x="1" y="4" width="22" height="16" rx="2" ry="2"></rect>
                <line x1="1" y1="10" x2="23" y2="10"></line>
            </svg>
            <div><strong>Cash on Delivery</strong><span>Pay when it arrives</span></div>
        </div>
        <div class="perk">
            <svg viewBox="0 0 24 24" width="28" height="28" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round">
                <path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"></path>
            </svg>
            <div><strong>Secure checkout</strong><span>Your details stay safe</span></div>
        </div>
        <div class="perk">
            <svg viewBox="0 0 24 24" width="28" height="28" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round">
                <polygon points="12 2 15.09 8.26 22 9.27 17 14.14 18.18 21.02 12 17.77 5.82 21.02 7 14.14 2 9.27 8.91 8.26 12 2"></polygon>
            </svg>
            <div><strong>Fresh arrivals</strong><span>New styles often</span></div>
        </div>
    </div>
</div>

<div class="container">

    <!-- Category tiles -->
    <div class="section-head">
        <h2 class="section-title">Shop by category</h2>
    </div>
    <div class="category-tiles">
        <c:forEach var="cat" items="${categories}">
            <a href="${ctx}/products?category=${cat.categoryId}" class="category-tile">
                <span class="tile-name"><c:out value="${cat.categoryName}" /></span>
                <span class="tile-link">Shop now &rarr;</span>
            </a>
        </c:forEach>
    </div>

    <!-- Featured products -->
    <c:if test="${not empty featuredProducts}">
        <div class="section-head home-section">
            <h2 class="section-title">Featured</h2>
            <a href="${ctx}/products" class="view-all">View all &rarr;</a>
        </div>
        <div class="product-grid">
            <c:forEach var="p" items="${featuredProducts}">
                <%@ include file="common/product-card.jspf" %>
            </c:forEach>
        </div>
    </c:if>

    <!-- Promo band -->
    <div class="promo-band">
        <div>
            <h3>Try it, love it, then pay</h3>
            <p>Every order comes with Cash on Delivery and free delivery.</p>
        </div>
        <a href="${ctx}/products" class="btn btn-white">Start shopping</a>
    </div>

    <!-- New arrivals -->
    <c:if test="${not empty newArrivals}">
        <div class="section-head home-section" id="new-arrivals">
            <h2 class="section-title">New arrivals</h2>
            <a href="${ctx}/products" class="view-all">View all &rarr;</a>
        </div>
        <div class="product-grid">
            <c:forEach var="p" items="${newArrivals}">
                <%@ include file="common/product-card.jspf" %>
            </c:forEach>
        </div>
    </c:if>

</div>

<%@ include file="common/footer.jspf" %>