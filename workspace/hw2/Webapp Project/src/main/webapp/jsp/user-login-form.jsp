<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Movie Showcase</title>
  <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="css/userhomestyle.css">
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js">
  
  $(document).ready(function(){
	  $("#loginform").submit(function(event){
	    event.preventDefault(); // Prevent default form submission

	    var email = $("#email").val();
	    var password = $("#password").val();

	    login(email, password);
	  });
	});

	function login(email, password) {
	  $.ajax({
	    url: "/movie-webapp/user-login",
	    method: "POST",
	    data: { email: email, password: password },
	    dataType: "text",
	    success: function(data) {
	      if (data === "success") {
	    	  sessionStorage.setItem("email", email);
	        // Login successful - Redirect to user home page (replace with your URL)
	        window.location.href = "/user-home";
	      } else {
	        $("#login-error").text(data); // Display error message
	      }
	    },
	    error: function(jqXHR, textStatus, errorThrown) {
	      console.error("Error logging in:", textStatus, errorThrown);
	      $("#login-error").text("An error occurred. Please try again.");
	    }
	  });
	}
    
  </script>
</head>
<body>
<header>
  <div class="header-content">
    <h1>Movie Database</h1>
    <p>Discover the latest movies !</p>
  </div>
</header>
<nav>
  <button class="nav-toggle" aria-label="toggle navigation">&#9776;</button>
  <ul class="nav-list">
    <li><a href="#">Home</a></li>
    <li><a href="#">Movies</a></li>
    <li><a href="#">About</a></li>
    <li><a href="#">Contact</a></li>
    <li><a href="#">Sign Up</a></li>
    <li><a href="#">Login</a></li>
  </ul>
</nav>
<body>
<main class="container">
  <div class="form">


    <div class="tab-content">

      <div id="login">

        <form name="loginform" id="loginform" action="/user-login" method="post" >

          <div class="field-wrap">
            <input type="text" name="email" id="email" required autocomplete="off" placeholder="Email Address*"/>
          </div>

          <div class="field-wrap">
            <input type="password" name="password" id="password" required autocomplete="off" placeholder="Password*"/>
          </div>
          <br>
          <p class="forgot"><a href="#">Forgot Password?</a></p>

          <button type="submit" id="log-in" class="button button-block" >Log In</button>

        </form>

      </div>

    </div><!-- tab-content -->
  </div> <!-- /form -->
  

  
  
</main>
</body>
<footer>
  <p>&copy; 2024 Movie Database. All rights reserved.</p>
</footer>
<script>
  document.querySelector('.nav-toggle').addEventListener('click', () => {
    document.querySelector('.nav-list').classList.toggle('expanded');
  });
</script>
</body>
</html>
