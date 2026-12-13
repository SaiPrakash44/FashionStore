// Apply the filter or sort as soon as the customer changes it (no Apply button needed)
document.addEventListener("DOMContentLoaded", function () {
    var form = document.getElementById("filterForm");
    if (!form) {
        return;
    }

    var controls = form.querySelectorAll('input[name="category"], select[name="sort"]');
    controls.forEach(function (control) {
        control.addEventListener("change", function () {
            form.submit();
        });
    });
});