/**
 * 
 */
// Load header
       fetch('header.jsp')
           .then(response => response.text())
           .then(data => {
               document.querySelector('.header-placeholder').innerHTML = data;
           });

       // Load footer
       fetch('footer.jsp')
           .then(response => response.text())
           .then(data => {
               document.querySelector('.footer-placeholder').innerHTML = data;
           });
