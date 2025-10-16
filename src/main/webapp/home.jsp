<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Online Banking | Nova Finance</title>
     <link rel="stylesheet" href="css/home.css">
</head>
<body>
    <div class="header-placeholder"></div>
    

<div class="nova-banking">
  <p class="banking-description">
    NovaFinance Online Banking offers a secure and convenient way to manage your finances anytime, anywhere. 
    With our user-friendly platform, you can easily check balances, transfer funds, pay bills, and monitor 
    transactions in real-time. Our advanced encryption technology ensures your data remains protected while 
    you enjoy 24/7 access to your accounts. Whether you're using our web portal or mobile app, NovaFinance 
    provides seamless banking solutions tailored to your needs, helping you stay in control of your financial 
    life with just a few clicks.
  </p>
</div>

    <% if (session.getAttribute("name") != null) { %>
        <div class="video-container">
        <video autoplay muted loop class="background-video">
          <source src="videos/backgroundVideo.mp4" type="video/mp4">
      </div>
      <div class="middle-content">
        <div class="packages">
          <div class="packages-title">Accounts</div>
          <div class="packages-content">
            <div class="container" id="package1">
              <div class="card">
                <div class="front">
                  <h1>Savings</h1>
                  <p class="card-subtitle">Grow your money securely</p>
                </div>
                <div class="back">
                  <h1>Savings</h1>
                  <p>A savings account is designed for individuals to save money while earning interest. It offers easy access to funds and is ideal for everyday saving needs. Typically, it has limits on the number of withdrawals per month.
                  </p>
                </div>
              </div>
            </div>
            <div class="container" id="package2">
              <div class="card">
                <div class="front">
                  <h1>Fixed Deposit</h1>
            <p class="card-subtitle">Higher returns guaranteed</p>
                </div>
                <div class="back">
                  <h1>Fixed Deposit</h1>
                  <p>A fixed deposit account is a type of term deposit where money is locked in for a specified period at a fixed interest rate. It offers higher interest returns compared to savings accounts but does not allow premature withdrawal without penalty.
                  </p>
                </div>
              </div>
            </div>
            <div class="container" id="package3">
              <div class="card">
                <div class="front">
                  <h1>Current</h1>
                  <p class="card-subtitle">Business banking made easy</p>
                </div>
                <div class="back">
                  <h1>Current</h1>
                  <p>A current account is meant for businesses and individuals with frequent banking transactions. It allows unlimited withdrawals and deposits, usually does not earn interest, and often includes overdraft facilities to support cash flow needs.
                  </p>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="main-scroll-div">
          <div></div>
          <div class="cover">
            <div class="scroll-reviews">
              <div class="review" id="review1">
                <div class="review-header">
                  <div class="user-img">
                    <img class="review-user-img" src="images/4.jpg" alt="" />
                  </div>
                  <div class="user-name">Omindu Amarasinghe</div>
                </div>
                <div class="review-body">
                  <div class="review-discription">
                    "Omindu reported significant difficulties withdrawing funds from Nova Funding. After a prolonged period of unsuccessful attempts, he sought assistance from Dizette.com, which eventually helped him recover his money. He described the experience as stressful and challenging."
                  </div>
                  <div class="star-rating">
                    <span class="filled">&#9733;</span>
                    <span class="filled">&#9733;</span>
                    <span class="filled">&#9733;</span>
                    <span>&#9733;</span>
                    <span>&#9733;</span>
                  </div>
                </div>
              </div>
              <div class="review" id="review2">
                <div class="review-header">
                  <div class="user-img">
                    <img class="review-user-img" src="images/32.jpg" alt="" />
                  </div>
                  <div class="user-name">Chenuka Mudannayake</div>
                </div>
                <div class="review-body">
                  <div class="review-discription">
                    "Chenuka expressed frustration with Nova Home Loans, highlighting issues with misapplied early payments and difficulties in resolving these problems. Despite making timely payments, she faced credit reporting issues and late fees, leading to a negative experience overall."
                  </div>
                  <div class="star-rating">
                    <span class="filled">&#9733;</span>
                    <span class="filled">&#9733;</span>
                    <span class="filled">&#9733;</span>
                    <span>&#9733;</span>
                    <span>&#9733;</span>
                  </div>
                </div>
              </div>
              <div class="review" id="review3">
                <div class="review-header">
                  <div class="user-img">
                    <img class="review-user-img" src="images/26.jpg" alt="" />
                  </div>
                  <div class="user-name">Madushika Dewduni</div>
                </div>
                <div class="review-body">
                  <div class="review-discription">
                    "An employee working as a System Analyst at Nova Bank described the workplace as moderate, citing a heavy workload that isn't matched by adequate compensation. They also mentioned the absence of fixed working hours, leading to extended work periods without proportional remuneration."
                  </div>
                  <div class="star-rating">
                    <span class="filled">&#9733;</span>
                    <span class="filled">&#9733;</span>
                    <span class="filled">&#9733;</span>
                    <span>&#9733;</span>
                    <span>&#9733;</span>
                  </div>
                </div>
              </div>
              <div class="review" id="review4">
                <div class="review-header">
                  <div class="user-img">
                    <img class="review-user-img" src="images/4.jpg" alt="" />
                  </div>
                  <div class="user-name">Nidula Jayalath</div>
                </div>
                <div class="review-body">
                  <div class="review-discription">
                    "Nidula shared a similar experience, facing delays in processing her withdrawal requests. After over a month of constant follow-ups, she successfully received her funds with the help of Retraceguard.com."
                  </div>
                  <div class="star-rating">
                    <span class="filled">&#9733;</span>
                    <span class="filled">&#9733;</span>
                    <span class="filled">&#9733;</span>
                    <span>&#9733;</span>
                    <span>&#9733;</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
          <div></div>
        </div>
      </div><script src="script/headerFooter.js"></script>
    <% } else { %>
        <div class="login-required">
            <h2>Please login to access your dashboard</h2>
            <a href="login.jsp" class="login-btn">Login Now</a>
        </div>
    <% } %>
    
    <div class="footer-placeholder"></div>
    
    
    
</body>
</html>