/**
 * 
 */
document.addEventListener("DOMContentLoaded", function () {
	  const transactionType = document.getElementById("transactionType");
	  const transactionDate = document.getElementById("date");

	  function setTodayDate() {
	    const today = new Date().toISOString().split('T')[0];
	    return today;
	  }

	  function handleTransactionTypeChange() {
	    if (transactionType.value === "now") {
	      transactionDate.value = setTodayDate();
	      transactionDate.readOnly = true; // Use readOnly instead of disabled
	    } else {
	      transactionDate.readOnly = false;
	      transactionDate.value = ""; // Clear when not 'now'
	    }
	  }

	  // Run on page load
	  handleTransactionTypeChange();

	  // Listen for changes
	  transactionType.addEventListener("change", handleTransactionTypeChange);
	});