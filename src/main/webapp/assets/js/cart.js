document.addEventListener("DOMContentLoaded", function () {

    // Quantity buttons: change the number, then send the form straight away
    document.querySelectorAll(".qty-form").forEach(function (form) {
        var input = form.querySelector('input[name="quantity"]');
        var min = parseInt(input.min, 10) || 1;
        var max = parseInt(input.max, 10) || 10;

        form.querySelectorAll(".qty-btn").forEach(function (button) {
            button.addEventListener("click", function () {
                var next = parseInt(input.value, 10) + parseInt(button.dataset.step, 10);
                if (next >= min && next <= max) {
                    input.value = next;
                    form.submit();
                }
            });
        });
    });

    // Ask before removing an item
    document.querySelectorAll("form[data-confirm]").forEach(function (form) {
        form.addEventListener("submit", function (event) {
            if (!window.confirm(form.dataset.confirm)) {
                event.preventDefault();
            }
        });
    });
});