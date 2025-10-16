/**
 * 
 */
function filterTransactions() {
    const input = document.getElementById("transactionInput").value.toLowerCase();
    const rows = document.getElementsByClassName("custom-row");

    for (let i = 0; i < rows.length; i++) {
      const accNumCell = rows[i].querySelector("#accNum");

      if (accNumCell) {
        const accNum = accNumCell.textContent.toLowerCase();
        rows[i].style.display = accNum.includes(input) ? "" : "none";
      }
    }
  }
  
  function filterBills() {
	    const input = document.getElementById("billInput").value.toLowerCase();
	    const rows = document.getElementsByClassName("custom-row");

	    for (let i = 0; i < rows.length; i++) {
	      const billNumCell = rows[i].querySelector("#BillNum");

	      if (billNumCell) {
	        const billNum = billNumCell.textContent.toLowerCase();
	        rows[i].style.display = billNum.includes(input) ? "" : "none";
	      }
	    }
	  }

  // Call filter on every key press
  document.getElementById("transactionInput").addEventListener("keyup", filterTransactions);
  document.getElementById("billInput").addEventListener("keyup", filterBills);