/**
 * 
 */
document.querySelector('form').addEventListener('submit', function(event) {
    // Check if terms are accepted
    if (!document.getElementById('terms').checked) {
        alert("Please agree to the terms and conditions!");
        event.preventDefault(); // Stop form submission
    } else {
        alert("Form submitted successfully!");
    }
});