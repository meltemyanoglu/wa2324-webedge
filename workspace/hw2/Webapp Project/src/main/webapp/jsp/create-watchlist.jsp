<%-- 
    Document   : create-watchlist
    Created on : Jun 5, 2024, 9:46:41 PM
    Author     : vladislavtihonov
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Movie Showcase</title>
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="../css/style3.css">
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
        <li><a href="#">Sign Up</a></li>
        <li><a href="#">Login</a></li>
    </ul>
</nav>
<main class="container">
    <div class="form">


        <div class="tab-content">
            <div id="login">

                <form action="/movie-webapp-1.00/create-watchlist" method="post">
                     <input type="hidden" id="useremail" name="useremail" value="test@test.com">

                    <div class="top-row">
                        <div class="field-wrap">
                            <label for="title">
                                Movies' Numbers<span class="req">*</span>
                            </label>
                            <input type="text" name="title" required autocomplete="off" />
                        </div>

                    <button type="submit" id="sign-up" class="button button-block"/>Submit</button>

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

