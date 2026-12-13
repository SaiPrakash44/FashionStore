document.addEventListener("DOMContentLoaded", function () {

    // ----- Show / hide password -----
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

    var emailPattern = /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;
    var phonePattern = /^[6-9][0-9]{9}$/;

    // ----- Login form -----
    var loginForm = document.getElementById("loginForm");
    if (loginForm) {
        loginForm.addEventListener("submit", function (event) {
            var f = loginForm.elements;
            var ok = true;

            ok = check(f["email"], f["email"].value.trim() === "" ? "Please enter your email" : "") && ok;
            ok = check(f["password"], f["password"].value === "" ? "Please enter your password" : "") && ok;

            if (!ok) {
                event.preventDefault();
            }
        });
    }

    // ----- Register form -----
    var registerForm = document.getElementById("registerForm");
    if (registerForm) {
        registerForm.addEventListener("submit", function (event) {
            var f = registerForm.elements;
            var ok = true;

            ok = check(f["fullName"], f["fullName"].value.trim().length < 2 ? "Please enter your full name" : "") && ok;
            ok = check(f["email"], !emailPattern.test(f["email"].value.trim()) ? "Please enter a valid email" : "") && ok;
            ok = check(f["phone"], !phonePattern.test(f["phone"].value.trim()) ? "Enter a valid 10-digit mobile number" : "") && ok;
            ok = check(f["password"], f["password"].value.length < 6 ? "Password must be at least 6 characters" : "") && ok;
            ok = check(f["confirmPassword"], f["confirmPassword"].value !== f["password"].value ? "Passwords do not match" : "") && ok;

            if (!ok) {
                event.preventDefault();
            }
        });
    }
});