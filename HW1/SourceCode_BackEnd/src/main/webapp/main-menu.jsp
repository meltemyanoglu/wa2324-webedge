<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Main Menu</title>
</head>
<body>
    <h1>Welcome to the Main Menu</h1>

    <h2>Movies</h2>
    <ul>
        <% for (Movie movie : (List<Movie>) request.getAttribute("movies")) { %>
            <li><%= movie.getTitle() %></li>
        <% } %>
    </ul>

    <h2>Awards</h2>
    <ul>
        <% for (webapp.resource.Award award : (List<Award>) request.getAttribute("awards")) { %>
            <li><%= award.getName() %></li>
        <% } %>
    </ul>

    <h2>Top Rated Movies</h2>
    <ul>
        <% for (Movie topRatedMovie : (List<Movie>) request.getAttribute("topRatedMovies")) { %>
            <li><%= topRatedMovie.getTitle() %></li>
        <% } %>
    </ul>
</body>
</html>
