
		function filterTable() {
		    var input, filter, table, tr, td, i, txtValue;
		    input = document.getElementById("searchInput");
		    filter = input.value.toUpperCase(); // Fixed typo
		
		    table = document.querySelector("table");
		    tr = table.getElementsByTagName("tr");
		
		    for (i = 1; i < tr.length; i++) { // Start from 1 if there's a header row
		        td = tr[i].getElementsByTagName("td");
		        let rowVisible = false;
		
		        for (var j = 0; j < td.length; j++) {
		            if (td[j]) {
		                txtValue = td[j].textContent || td[j].innerText; // Fixed typo
		                if (txtValue.toUpperCase().indexOf(filter) > -1) {
		                    rowVisible = true;
		                    break;
		                }
		            }
		        }
		        tr[i].style.display = rowVisible ? "" : "none"; // Set row visibility
		    }
		}
		
		document.getElementById("searchInput").addEventListener("input", filterTable);
