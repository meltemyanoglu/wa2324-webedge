document.addEventListener("DOMContentLoaded", function () {
  var FILMS_LIST;

  // AJAX REQUEST TO RETRIEVE ALL THE FILMS
  var xhr = new XMLHttpRequest();
  xhr.open("GET", "https://my.api.mockaroo.com/films.json?key=d60f1c40");
  xhr.onload = function () {
    if (xhr.status === 200) {
      var items = JSON.parse(xhr.responseText);
      items = items.splice(3, 25);
      console.log(items);

      FILMS_LIST = items.map((it) => it);
      generate_entire_list_of_films(FILMS_LIST);
    } else {
      console.log("Request failed.  Returned status of " + xhr.status);
    }
  };
  xhr.send();

  // This function removes all the films from the container Series list
  function remove_children() {
    const film_container = document.getElementById("film_container"); // Get reference to the div element
    while (film_container.firstChild) {
      // While the div has children
      film_container.removeChild(film_container.firstChild); // Remove the first child element
    }
  }
  // This function populates the container Series list with all the films
  // The container is organized in rows
  function generate_entire_list_of_films(lista) {
    var row = "";
    var film_container = document.getElementById("film_container");
    for (let i = 0; i < lista.length; i++) {
      // Create a new div element for each item

      if (lista[i]["title"]) {
        if (i % 4 === 0 || i === 0) {
          row = document.createElement("div");
          row.classList.add("row");
        }

        var col = createFilmElement(lista[i]);
        row.appendChild(col);

        if ((i + 1) % 4 === 0 || i === lista.length - 1) {
          film_container.appendChild(row);
        }
      }
    }
  }

  // This function create a film to put in in the film container.- Each
  // film is a column md 3
  function createFilmElement(item) {
    // create column element
    const col = document.createElement("div");
    col.classList.add("col-md-3");

    const div = document.createElement("div");
    div.classList.add("film");
    div.id = item["id"];

    // Create an image element and set its src attributes
    const image = document.createElement("img");
    image.src = "./images/" + item["id"].toString() + ".jpg";
    image.id = "img_" + item["id"];
    // this is to open the modal
    image.setAttribute("data-bs-toggle", "modal");
    image.setAttribute("data-bs-target", "#filmModal");

    image.addEventListener("click", function (event) {
      fillModalData(event, item["title"], item["num_viewers"], item["plot"]);
    });

    // Create an h6 element and set its text content
    const title = document.createElement("h6");
    title.textContent = item.title;

    const rating = document.createElement("div");
    rating.classList.add("rating");
    var stars = parseInt(item["average_rating"] / 2);
    for (let i = 0; i < stars; i++) {
      const star = document.createElement("i");
      star.classList.add("fas", "fa-star");
      rating.appendChild(star);
    }
    // Create a button element and set its text content
    var button = document.createElement("button");
    button.classList = ["btn btn-danger btn-sm"];
    button.id = "like_button";
    const heart = document.createElement("i");
    heart.classList.add("fas", "fa-heart");
    button.appendChild(heart);
    button.addEventListener("click", handleClick);

    // Add the image, title, and button elements to the div
    div.appendChild(image);
    div.appendChild(title);
    div.appendChild(rating);
    div.appendChild(button);
    col.append(div);
    return col;
  }

  // handle the input of the user who searches for a film
  const myInput = document.getElementById("searchbar");
  myInput.addEventListener("change", function () {
    const value = myInput.value;
    remove_children();
    var row = "";
    var i = 0;
    var film_container = document.getElementById("film_container");

    FILMS_LIST.map((film) => {
      if (film["title"].toLowerCase().includes(value.toLowerCase())) {
        console.log("titolo", i, value);
        if (i % 4 === 0 || i === 0) {
          row = document.createElement("div");
          row.classList.add("row");
        }

        var col = createFilmElement(film);
        row.appendChild(col);

        if ((i + 1) % 4 === 0 || i + 1 === 0 || i === FILMS_LIST.length - 1) {
          film_container.appendChild(row);
        }
        i = i + 1;
      }
    });
    if (row !== "") {
      film_container.appendChild(row);
    }
    console.log("Input value changed to:", value);
  });

  // reset the film form and restore the original list
  var reset = document.getElementById("reset");
  reset.addEventListener("click", function () {
    remove_children();
    generate_entire_list_of_films(FILMS_LIST);
  });

  // populates the series I liked most
  function handleClick(event) {
    var films_liked = document.getElementById("film_best_container");
    // Get the id of the parent element
    const parent = event.target.closest("div");

    const clone = parent.cloneNode(true);
    clone.style.float = "left";
    films_liked.appendChild(clone);
  }

  // fill modal with film data
  function fillModalData(event, title, viewers, plot) {
    event.preventDefault();
    console.log("modal open", viewers, plot);
    var title_data = document.getElementById("filmTitle");
    title_data.textContent = title;
    var viewers_data = document.getElementById("viewers");

    viewers_data.textContent = viewers;
    var plot_data = document.getElementById("plot");

    plot_data.textContent = plot;
  }

  // scroll to top
  const scrollToTopBtn = document.getElementById("scroll-to-top");
  function scrollToTop() {
    window.scrollTo({
      top: 0,
      behavior: "smooth"
    });
  }
  scrollToTopBtn.addEventListener("click", function () {
    scrollToTop();
  });
});
