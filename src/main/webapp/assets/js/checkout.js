document.addEventListener("DOMContentLoaded", function () {
    var form = document.getElementById("checkoutForm");
    if (!form) {
        return;
    }

    var address = form.elements["deliveryAddress"];
    var group = address.closest(".form-group");
    var note = group.querySelector(".field-error");
    var button = form.querySelector('button[type="submit"]');

    form.addEventListener("submit", function (event) {
        if (address.value.trim().length < 10) {
            event.preventDefault();
            note.textContent = "Please enter your complete delivery address";
            group.classList.add("has-error");
            address.focus();
            return;
        }

        // Stop a double click from placing the order twice
        button.disabled = true;
        button.textContent = "Placing order...";
    });

    address.addEventListener("input", function () {
        note.textContent = "";
        group.classList.remove("has-error");
    });
});