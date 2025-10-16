<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Contact Us | Nova Finance</title>
    <link rel="stylesheet" type="text/css" href="./css/insert.css">
</head>
<body>
    <div class="header-placeholder"></div>
    <div class="container">
        <div class="header">
            
            <h1 class="page-title">Contact Nova Finance</h1>
            <p class="page-subtitle">Our premier banking team is at your service. Experience gold-standard customer support through our secure channels.</p>
        </div>
        
        <div class="contact-container">
            <div class="contact-form">
                <h2 class="form-title">Secure Message</h2>
                <form action="./InsertServlet" method="post">
                    <div class="form-group">
                        <label for="name" class="form-label">Full Name</label>
                        <input type="text" id="name" name="name" class="form-control" placeholder="Enter your full name" required>
                    </div>

                    <div class="form-group">
                        <label for="email" class="form-label">Email Address</label>
                        <input type="email" id="email" name="email" class="form-control" placeholder="Enter your email address" required>
                    </div>

                    <div class="form-group">
                        <label for="phone" class="form-label">Phone Number</label>
                        <input type="tel" id="phone" name="phone" class="form-control" placeholder="Enter your phone number">
                    </div>

                    <div class="form-group">
                        <label for="account" class="form-label">Account Number (Optional)</label>
                        <input type="text" id="account" name="account" class="form-control" placeholder="Enter your account number if applicable">
                    </div>

                    <div class="form-group">
                        <label for="subject" class="form-label">Subject</label>
                        <select id="subject" name="subject" class="form-control" required>
                            <option value="" disabled selected>Select a subject</option>
                            <option value="account">Account Inquiry</option>
                            <option value="loan">Loan Services</option>
                            <option value="investment">Investment Services</option>
                            <option value="card">Credit/Debit Card</option>
                            <option value="digital">Digital Banking</option>
                            <option value="other">Other Inquiry</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="message" class="form-label">Your Message</label>
                        <textarea id="message" name="message" class="form-control" placeholder="Please describe your inquiry in detail..." required></textarea>
                    </div>

                    <button type="submit" class="btn btn-block">Send Secure Message</button>
                </form>
            </div>
            
            <div class="contact-info">
                <h2 class="info-title">Premium Support</h2>
                
                <div class="info-item">
                    <div class="info-icon">📞</div>
                    <div class="info-content">
                        <h4>24/7 Customer Support</h4>
                        <p><a href="tel:+94112345678">+94 11 234 5678</a> (Local Hotline)</p>
                        <p><a href="tel:+94119876543">+94 11 987 6543</a> (International)</p>
                        <p><a href="tel:+94115557777">+94 11 555 7777</a> (Premium Clients)</p>
                    </div>
                </div>
                
                <div class="info-item">
                    <div class="info-icon">✉️</div>
                    <div class="info-content">
                        <h4>Secure Email</h4>
                        <p><a href="mailto:support@novafinance.lk">support@novafinance.lk</a> (General)</p>
                        <p><a href="mailto:premium@novafinance.lk">premium@novafinance.lk</a> (Priority)</p>
                        <p><a href="mailto:wealth@novafinance.lk">wealth@novafinance.lk</a> (Private Banking)</p>
                    </div>
                </div>
                
                <div class="info-item">
                    <div class="info-icon">🏛️</div>
                    <div class="info-content">
                        <h4>Global Headquarters</h4>
                        <p>Nova Finance Tower, 123 Banking Square</p>
                        <p>Colombo 01, Sri Lanka</p>
                        <p>Mon-Fri: 8:30AM - 5:30PM</p>
                    </div>
                </div>
                
                <div class="branches">
                    <h3 class="branches-title">Signature Branches</h3>
                    
                    <div class="branch-card">
                        <div class="branch-name">Colombo Platinum Branch</div>
                        <p class="branch-detail">123 Galle Road, Colombo 03</p>
                        <p class="branch-detail">Mon-Fri: 8:30AM - 5:00PM</p>
                        <p class="branch-detail">Sat: 9:00AM - 2:00PM</p>
                        <p class="branch-detail">Private banking lounge available</p>
                    </div>
                    
                    <div class="branch-card">
                        <div class="branch-name">Kandy Heritage Branch</div>
                        <p class="branch-detail">45 Dalada Veediya, Kandy</p>
                        <p class="branch-detail">Mon-Fri: 8:30AM - 4:30PM</p>
                        <p class="branch-detail">Sat: 9:00AM - 1:30PM</p>
                        <p class="branch-detail">Wealth management center</p>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="map-section">
            <h2 class="section-title">Our Global Presence</h2>
            
            <div class="map-container">
                <div class="map-title">Colombo Platinum Branch</div>
                <iframe 
                    src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3960.9230757566846!2d79.84441541539316!3d6.914657220411325!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x3ae2596b5d5f1f6b%3A0x5d5e1c3e4e5f1f6c!2s123%20Galle%20Road%2C%20Colombo%2003!5e0!3m2!1sen!2slk!4v1620000000000!5m2!1sen!2slk"
                    allowfullscreen="" 
                    loading="lazy">
                </iframe>
            </div>

            <div class="map-container">
                <div class="map-title">Kandy Heritage Branch</div>
                <iframe 
                    src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d3957.7151567566846!2d80.63721541539316!3d7.294657220411325!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x3ae366b5d5f1f6b%3A0x5d5e1c3e4e5f1f6c!2s45%20Dalada%20Veediya%2C%20Kandy!5e0!3m2!1sen!2slk!4v1620000000000!5m2!1sen!2slk"
                    allowfullscreen="" 
                    loading="lazy">
                </iframe>
            </div>
        </div>
    </div>
     <div class="footer-placeholder"></div>
    
    
    <script src="script/headerFooter.js"></script>
</body>
</html>