/**
 * 
 */
function validatePassword() {
        const newPassword = document.getElementById('newPassword').value;
        const confirmPassword = document.getElementById('confirmPassword').value;
        let isValid = true;

        // Clear previous errors
        document.getElementById('newPasswordError').textContent = '';
        document.getElementById('confirmPasswordError').textContent = '';

        // Validate new password
        if (newPassword.length < 8) {
            document.getElementById('newPasswordError').textContent = "Password must be at least 8 characters long.";
            isValid = false;
        }

        // Check for at least one number and one special character
        if (!/\d/.test(newPassword) || !/[!@#$%^&*]/.test(newPassword)) {
            document.getElementById('newPasswordError').textContent = "Password must contain at least one number and one special character (!@#$%^&*).";
            isValid = false;
        }

        // Validate password match
        if (newPassword !== confirmPassword) {
            document.getElementById('confirmPasswordError').textContent = "Passwords do not match.";
            isValid = false;
        }

        return isValid;
    }

    function togglePassword(fieldId) {
        const field = document.getElementById(fieldId);
        field.type = field.type === 'password' ? 'text' : 'password';
        const toggle = field.nextElementSibling;
        toggle.textContent = toggle.textContent === 'Show' ? 'Hide' : 'Show';
    }