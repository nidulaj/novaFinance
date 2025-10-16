/**
 * 
 */

// Function to validate the form before submission
function validateForm() {
    // Get password and confirm password values
    const pw = document.getElementById('password').value;
    const cpw = document.getElementById('confirmPassword').value;
    let valid = true; // Flag to track validation status

    // Clear previous error messages
    document.getElementById('passwordError').textContent = '';
    document.getElementById('confirmPasswordError').textContent = '';

    // Check password length (minimum 8 characters)
    if (pw.length < 8) {
        document.getElementById('passwordError').textContent = "Password must be at least 8 characters long.";
        valid = false;
    } 
    // Check if password contains at least one number and one special character
    else if (!/\d/.test(pw) || !/[!@#$%^&*]/.test(pw)) {
        document.getElementById('passwordError').textContent = "Password must contain a number and special character.";
        valid = false;
    }

    // Check if password and confirm password match
    if (pw !== cpw) {
        document.getElementById('confirmPasswordError').textContent = "Passwords do not match.";
        valid = false;
    }

    // Return validation status (true if valid, false if invalid)
    return valid;
}

// Function to toggle password visibility
function togglePassword(id) {
    // Get the password field and the button next to it
    const field = document.getElementById(id);
    const btn = field.nextElementSibling;
    
    // Toggle between password and text type
    field.type = field.type === 'password' ? 'text' : 'password';
    
    // Toggle button text between Show/Hide
    btn.textContent = btn.textContent === 'Show' ? 'Hide' : 'Show';
}

// Function to calculate password strength score
function checkPasswordStrength(pw) {
    let s = 0; // Initialize strength score
    
    // Add points based on password characteristics:
    if (pw.length >= 8) s++; // Minimum length
    if (pw.length >= 12) s++; // Longer length
    if (/\d/.test(pw)) s++; // Contains a number
    if (/[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/.test(pw)) s++; // Contains special char
    if (/(?=.*[a-z])(?=.*[A-Z])/.test(pw)) s++; // Contains both lowercase and uppercase
    
    return s; // Return total score (0-5)
}

// Function to update the password strength meter display
function updatePasswordMeter() {
    // Get password value and calculate strength
    const pw = document.getElementById("password").value;
    const strength = checkPasswordStrength(pw);
    
    // Get meter and text elements
    const meter = document.getElementById("password-strength-meter");
    const text = document.getElementById("password-strength-text");

    // Define strength levels and corresponding colors
    const levels = ["Weak", "Weak", "Moderate", "Strong", "Very Strong", "Very Strong"];
    const colors = ["red", "red", "orange", "blue", "green", "green"];

    // Update meter and text display
    meter.value = strength;
    text.textContent = levels[strength];
    text.style.color = colors[strength];
}