/**
 * 
 */
function filterTransactions() {
  const input = document.getElementById("accountInput").value.toLowerCase();
  const rows = document.getElementsByClassName("custom-row");

  for (let i = 0; i < rows.length; i++) {
    // Skip header row
    if (rows[i].classList.contains("header-row")) continue;

    const accNumCell = rows[i].querySelector("#accNum");

    if (accNumCell) {
      const accNum = accNumCell.textContent.toLowerCase();
      rows[i].style.display = accNum.includes(input) ? "" : "none";
    }
  }
}

// Call filter on every key press
document.getElementById("accountInput").addEventListener("keyup", filterTransactions);
