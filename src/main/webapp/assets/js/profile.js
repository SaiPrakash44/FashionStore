document.addEventListener("DOMContentLoaded", function () {

    // Show / hide the password fields
    document.querySelectorAll(".toggle-password").forEach(function (checkbox) {
        checkbox.addEventListener("change", function () {
            var form = checkbox.closest("form");
            form.querySelectorAll("input[data-password]").forEach(function (input) {
                input.type = checkbox.checked ? "text" : "password";
            });
        });
    });

    // Shows (or clears) a message under a field. Returns true when the field is fine.
    function check(input, message) {
        var group = input.closest(".form-group");
        group.querySelector(".field-error").textContent = message;
        group.classList.toggle("has-error", message !== "");
        return message === "";
    }

    var phonePattern = /^[6-9][0-9]{9}$/;

    // ----- Personal details form -----
    var detailsForm = document.getElementById("detailsForm");
    if (detailsForm) {
        detailsForm.addEventListener("submit", function (event) {
            var f = detailsForm.elements;
            var ok = true;

            ok = check(f["fullName"], f["fullName"].value.trim().length < 2 ? "Please enter your full name" : "") && ok;
            ok = check(f["phone"], !phonePattern.test(f["phone"].value.trim()) ? "Enter a valid 10-digit mobile number" : "") && ok;
            ok = check(f["address"], f["address"].value.length > 255 ? "The address is too long" : "") && ok;

            if (!ok) {
                event.preventDefault();
            }
        });
    }

    // ----- Change password form -----
    var passwordForm = document.getElementById("passwordForm");
    if (passwordForm) {
        passwordForm.addEventListener("submit", function (event) {
            var f = passwordForm.elements;
            var ok = true;

            ok = check(f["currentPassword"], f["currentPassword"].value === "" ? "Please enter your current password" : "") && ok;
            ok = check(f["newPassword"], f["newPassword"].value.length < 6 ? "Password must be at least 6 characters" : "") && ok;
            ok = check(f["confirmPassword"], f["confirmPassword"].value !== f["newPassword"].value ? "Passwords do not match" : "") && ok;

            if (!ok) {
                event.preventDefault();
            }
        });
    }
});