// ===== 1. Success and error messages (marked with data-autohide) fade away after 4 seconds =====
document.addEventListener("DOMContentLoaded", function () {
    var alerts = document.querySelectorAll(".alert[data-autohide]");

    alerts.forEach(function (box) {
        setTimeout(function () {
            box.style.transition = "opacity 0.5s";
            box.style.opacity = "0";
            setTimeout(function () { box.remove(); }, 500);
        }, 4000);
    });
});

// ===== 2. Live search suggestions under the search box =====
document.addEventListener("DOMContentLoaded", function () {
    var form = document.querySelector(".search-box");
    if (!form) {
        return;
    }

    var input = form.querySelector('input[name="q"]');
    var ctx = form.getAttribute("action").replace(/\/products$/, "");   // e.g. /FashionStore

    var box = document.createElement("div");
    box.className = "suggest-box";
    form.appendChild(box);

    var timer = null;
    var requestId = 0;      // lets us ignore answers that arrive late
    var items = [];         // the links in the dropdown, for the arrow keys
    var active = -1;        // which one is highlighted

    function close() {
        box.classList.remove("open");
        requestId++;
    }

    function highlight(index) {
        items.forEach(function (item, i) {
            item.classList.toggle("active", i === index);
        });
        active = index;
    }

    // Builds the dropdown from the list sent by the server (using textContent, so it is safe)
    function render(list, query) {
        box.innerHTML = "";
        items = [];
        active = -1;

        if (list.length === 0) {
            var none = document.createElement("div");
            none.className = "suggest-empty";
            none.textContent = 'No products found for "' + query + '"';
            box.appendChild(none);
        } else {
            list.forEach(function (p) {
                var link = document.createElement("a");
                link.className = "suggest-item";
                link.href = ctx + "/product?id=" + p.id;

                var thumb = document.createElement("span");
                thumb.className = "suggest-thumb";
                var img = document.createElement("img");
                img.src = ctx + "/" + p.image;
                img.alt = "";
                img.onerror = function () { img.style.display = "none"; };
                thumb.appendChild(img);

                var text = document.createElement("span");
                text.className = "suggest-text";
                var name = document.createElement("strong");
                name.textContent = p.name;
                var category = document.createElement("small");
                category.textContent = p.category;
                text.appendChild(name);
                text.appendChild(category);

                var price = document.createElement("span");
                price.className = "suggest-price";
                price.textContent = "Rs. " + Number(p.price).toLocaleString("en-IN");

                link.appendChild(thumb);
                link.appendChild(text);
                link.appendChild(price);
                box.appendChild(link);
                items.push(link);
            });

            var all = document.createElement("a");
            all.className = "suggest-all";
            all.href = ctx + "/products?q=" + encodeURIComponent(query);
            all.textContent = 'See all results for "' + query + '"';
            box.appendChild(all);
            items.push(all);
        }

        box.classList.add("open");
    }

    function search(query) {
        var id = ++requestId;

        fetch(ctx + "/search-suggest?q=" + encodeURIComponent(query), {
            headers: { "X-Requested-With": "fetch" },
            credentials: "same-origin"
        })
        .then(function (response) { return response.json(); })
        .then(function (list) {
            if (id === requestId) {      // ignore the answer if the customer has typed more since
                render(list, query);
            }
        })
        .catch(function () { /* suggestions are a bonus: if it fails, stay quiet */ });
    }

    // Wait 250 ms after the last key press, so we don't ask the server for every letter
    input.addEventListener("input", function () {
        var query = input.value.trim();
        clearTimeout(timer);

        if (query.length < 2) {
            close();
            return;
        }
        timer = setTimeout(function () { search(query); }, 250);
    });

    input.addEventListener("keydown", function (event) {
        if (!box.classList.contains("open") || items.length === 0) {
            return;
        }

        if (event.key === "ArrowDown") {
            event.preventDefault();
            highlight((active + 1) % items.length);
        } else if (event.key === "ArrowUp") {
            event.preventDefault();
            highlight(active <= 0 ? items.length - 1 : active - 1);
        } else if (event.key === "Enter" && active >= 0) {
            event.preventDefault();
            window.location.href = items[active].href;
        } else if (event.key === "Escape") {
            close();
        }
    });

    input.addEventListener("focus", function () {
        if (box.children.length > 0 && input.value.trim().length >= 2) {
            box.classList.add("open");
        }
    });

    // Click anywhere outside the search box: close the dropdown
    document.addEventListener("click", function (event) {
        if (!form.contains(event.target)) {
            close();
        }
    });
});