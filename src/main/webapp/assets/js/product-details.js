document.addEventListener("DOMContentLoaded", function () {
    var form = document.getElementById("addForm");
    if (!form) {
        return;
    }

    // --- Quantity buttons ---
    var qtyInput = document.getElementById("qtyInput");
    var max = parseInt(qtyInput.getAttribute("max"), 10) || 1;

    document.getElementById("qtyMinus").addEventListener("click", function () {
        var value = parseInt(qtyInput.value, 10);
        if (value > 1) {
            qtyInput.value = value - 1;
        }
    });

    document.getElementById("qtyPlus").addEventListener("click", function () {
        var value = parseInt(qtyInput.value, 10);
        if (value < max) {
            qtyInput.value = value + 1;
        }
    });

    // --- A size must be chosen before adding to the bag ---
    var sizeError = document.getElementById("sizeError");

    form.addEventListener("submit", function (event) {
        if (!form.querySelector('input[name="size"]:checked')) {
            event.preventDefault();
            sizeError.classList.add("show");
        }
    });

    form.querySelectorAll('input[name="size"]').forEach(function (radio) {
        radio.addEventListener("change", function () {
            sizeError.classList.remove("show");
        });
    });
});