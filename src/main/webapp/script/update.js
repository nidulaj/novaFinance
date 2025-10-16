/**
 * 
 */
// Show confirmation when form is submitted
document.querySelector("form").addEventListener("submit", function(e) {
    if (!confirm("Are you sure you want to update this application?")) {
        e.preventDefault(); // Stop form submission if user clicks "Cancel"
    }
});