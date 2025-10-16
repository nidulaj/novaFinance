/**
 * 
 */
function filterTable() {
        const input = document.getElementById("searchInput");
        const filter = input.value.toUpperCase();
        const table = document.querySelector("table");
        const rows = table.getElementsByTagName("tr");

        for (let i = 1; i < rows.length; i++) {
            const cells = rows[i].getElementsByTagName("td");
            let match = false;

            for (let j = 0; j < cells.length; j++) {
                if (cells[j]) {
                    const txtValue = cells[j].textContent || cells[j].innerText;
                    if (txtValue.toUpperCase().indexOf(filter) > -1) {
                        match = true;
                        break;
                    }
                }
            }
            rows[i].style.display = match ? "" : "none";
        }
    }

    document.getElementById("searchInput").addEventListener("input", filterTable);
	
	// update, delete buttons
	
	function updateInquiry(inquiryId) {
	        // Redirect to the update page
	        window.location.href = 'UpdateServlet?id=' + inquiryId;
	    }

	    function deleteInquiry(inquiryId) {
	        if (confirm('Are you sure you want to delete this inquiry?')) {
	            // Create a form dynamically and submit it
	            const form = document.createElement('form');
	            form.method = 'POST';
	            form.action = 'DeleteServlet';

	            const hiddenInput = document.createElement('input');
	            hiddenInput.type = 'hidden';
	            hiddenInput.name = 'id';
	            hiddenInput.value = inquiryId;

	            form.appendChild(hiddenInput);
	            document.body.appendChild(form);
	            form.submit();
	        }
	    }