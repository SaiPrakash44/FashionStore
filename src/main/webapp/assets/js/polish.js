// ----- Small shared tools, available to every page script as FS.toast() and FS.setCartCount() -----
window.FS = (function () {

    // Slides a message in at the top right and removes it after a few seconds.
    // type: "success" or "error".  linkText and linkUrl are optional (for example "View bag").
    function toast(message, type, linkText, linkUrl) {
        var holder = document.getElementById("toastHolder");
        if (!holder) {
            holder = document.createElement("div");
            holder.id = "toastHolder";
            holder.className = "toast-holder";
            document.body.appendChild(holder);
        }

        var box = document.createElement("div");
        box.className = "toast toast-" + (type || "success");

        var text = document.createElement("span");
        text.textContent = message;          // textContent keeps it safe from HTML injection
        box.appendChild(text);

        if (linkText && linkUrl) {
            var link = document.createElement("a");
            link.href = linkUrl;
            link.textContent = linkText;
            box.appendChild(link);
        }

        holder.appendChild(box);

        setTimeout(function () {
            box.classList.add("hide");
            setTimeout(function () { box.remove(); }, 300);
        }, 3500);
    }

    // Updates the number on the Bag icon in the header
    function setCartCount(count) {
        var cart = document.querySelector('.header-actions a[href$="/cart"]');
        if (!cart) {
            return;
        }

        var badge = cart.querySelector(".badge");
        if (count > 0) {
            if (!badge) {
                badge = document.createElement("span");
                badge.className = "badge";
                cart.appendChild(badge);
            }
            badge.textContent = count;
            badge.classList.remove("bump");
            void badge.offsetWidth;          // restart the animation
            badge.classList.add("bump");
        } else if (badge) {
            badge.remove();
        }
    }

    return { toast: toast, setCartCount: setCartCount };
})();

document.addEventListener("DOMContentLoaded", function () {

    // ----- Back-to-top button: appears after scrolling down -----
    var topButton = document.getElementById("backToTop");
    if (topButton) {
        window.addEventListener("scroll", function () {
            topButton.classList.toggle("show", window.scrollY > 400);
        });
        topButton.addEventListener("click", function () {
            window.scrollTo({ top: 0, behavior: "smooth" });
        });
    }

    // ----- Product page: zoom the picture around the mouse (only on devices with a mouse) -----
    var box = document.querySelector(".pd-image");
    if (box && window.matchMedia("(hover: hover)").matches) {
        var image = box.querySelector("img");

        box.addEventListener("mousemove", function (event) {
            var area = box.getBoundingClientRect();
            var x = ((event.clientX - area.left) / area.width) * 100;
            var y = ((event.clientY - area.top) / area.height) * 100;
            image.style.transformOrigin = x + "% " + y + "%";
            box.classList.add("zooming");
        });

        box.addEventListener("mouseleave", function () {
            box.classList.remove("zooming");
        });
    }
});