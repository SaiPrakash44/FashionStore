document.addEventListener("DOMContentLoaded", function () {
    var carousel = document.getElementById("heroCarousel");
    if (!carousel) {
        return;
    }

    var slides = carousel.querySelectorAll(".slide");
    if (slides.length < 2) {
        return;
    }

    var index = 0;
    var timer = null;

    // One dot per slide
    var dotBox = document.createElement("div");
    dotBox.className = "car-dots";
    carousel.appendChild(dotBox);

    slides.forEach(function (slide, i) {
        var dot = document.createElement("button");
        dot.type = "button";
        dot.className = "car-dot";
        dot.setAttribute("aria-label", "Go to slide " + (i + 1));
        dot.addEventListener("click", function () { show(i); start(); });
        dotBox.appendChild(dot);
    });

    var dots = dotBox.querySelectorAll(".car-dot");

    // Shows slide number i (wraps around at both ends)
    function show(i) {
        index = (i + slides.length) % slides.length;

        slides.forEach(function (slide, n) { slide.classList.toggle("active", n === index); });
        dots.forEach(function (dot, n) { dot.classList.toggle("active", n === index); });
    }

    // Moves to the next slide every 5 seconds
    function start() {
        stop();
        timer = setInterval(function () { show(index + 1); }, 5000);
    }

    function stop() {
        clearInterval(timer);
    }

    carousel.querySelector(".car-prev").addEventListener("click", function () { show(index - 1); start(); });
    carousel.querySelector(".car-next").addEventListener("click", function () { show(index + 1); start(); });

    // Pause while the mouse is over the banner
    carousel.addEventListener("mouseenter", stop);
    carousel.addEventListener("mouseleave", start);

    // Swipe left or right on a touch screen
    var startX = null;

    carousel.addEventListener("touchstart", function (event) {
        startX = event.touches[0].clientX;
    }, { passive: true });

    carousel.addEventListener("touchend", function (event) {
        if (startX === null) {
            return;
        }
        var distance = event.changedTouches[0].clientX - startX;
        if (Math.abs(distance) > 50) {
            show(index + (distance < 0 ? 1 : -1));
            start();
        }
        startX = null;
    });

    show(0);
    start();
});