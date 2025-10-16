/**
 * 
 */
document.addEventListener("DOMContentLoaded", function () {
            document.getElementById("loginForm").addEventListener("submit", function (event) {
                event.preventDefault(); // wrong form submission after not access

                const username = document.getElementById("username").value;
                const password = document.getElementById("password").value;

                // Dummy credential check
                if ((username === "admin" && password === "admin123") ||
                    (username === "cus" && password === "cus123") ||
                    (username === "user" && password === "user123")) {
                    window.location.href = "Adminpage.jsp";
                } else {
                    alert("Invalid staff credentials");
                    
                }
            });
        });