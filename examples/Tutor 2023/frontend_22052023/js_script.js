document.addEventListener("DOMContentLoaded", function () {
  var FILMS_LIST;
  var url = "https://my.api.mockaroo.com/films.json?key=9baae720";
  // AJAX REQUEST TO RETRIEVE ALL THE FILMS
  /*var xhr = new XMLHttpRequest();
  xhr.open("GET", url);
  xhr.onload = function () {
    if (xhr.status === 200) {
      var items = JSON.parse(xhr.responseText);
      items = items.splice(3, 25);
      FILMS_LIST = items.map((it) => it);
      generate_entire_list_of_films(FILMS_LIST);

      // fill the options
      var select_films = document.getElementById("tv_select");
      FILMS_LIST.map((film) => {
        var opt = document.createElement("option");
        opt.value = film.title;
        opt.text = film.title;
        select_films.appendChild(opt);
      });
    } else {
      console.log("Request failed.  Returned status of " + xhr.status);
    }
  };
  xhr.send();*/

  // ajax fecth
  /*fetch(url)
    .then((response) => response.json())
    .then((data) => {
      let items = data;
      console.log("items", items);
      items = items.splice(3, 25);
      FILMS_LIST = items.map((it) => it);
      generate_entire_list_of_films(FILMS_LIST);

      // fill the options
      var select_films = document.getElementById("tv_select");
      FILMS_LIST.map((film) => {
        var opt = document.createElement("option");
        opt.value = film.title;
        opt.text = film.title;
        select_films.appendChild(opt);
      }).catch(error=>console.log(error));
    });*/

  //ajax async fetch
  async function logFilms() {
    const response = await fetch(url);
    if (response.ok) {
      const data = await response.json();
      console.log(data);
      let items = data;
      console.log("items", items);
      items = items.splice(3, 25);
      FILMS_LIST = items.map((it) => it);
      generate_entire_list_of_films(FILMS_LIST);

      // fill the options
      var select_films = document.getElementById("tv_select");
      FILMS_LIST.map((film) => {
        var opt = document.createElement("option");
        opt.value = film.title;
        opt.text = film.title;
        select_films.appendChild(opt);
      });
    } else {
      console.log(response);
    }
  }
  logFilms();

  // FILM GENERATION ---------------------------------------------------------------------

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
    //all the columns will be appended here. hence this is my anchor I will use to append all thedynamically generated elements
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
    image.className = "image-lst";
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
    button.addEventListener("click", function (event) {
      item.image = image.src;
      addTofavourites(event, item);
    });

    // Add the image, title, and button elements to the div
    div.appendChild(image);
    div.appendChild(title);
    div.appendChild(rating);
    div.appendChild(button);
    col.append(div);
    return col;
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

  // END FILM GENERATION----------------------------------------------------------------------------

  //-------------------------------FILTER BARS--------------------------------------------------

  // handle the input of the user who searches for a film: first the user select a number which is the million viewers
  // then the list is updated and the user can choose in the filtered select
  const myInputSelect = document.getElementById("searchbar");
  myInputSelect.addEventListener("input", function () {
    console.log(parseInt(myInputSelect.value));
    var selectbar = document.getElementById("tv_select");
    const value = parseInt(myInputSelect.value);
    var options = Array.from(document.getElementById("tv_select").children);

    options = options.filter((option) => option.value !== "");

    var options_values = options.map((film) => film.value); // keep only the values
    console.log(options_values);
    console.log(value);
    FILMS_LIST.map((film, index_film) => {
      console.log(film);
      var viewers = parseInt(film.num_viewers.split()[0]); // take the number
      console.log("viewers", viewers);
      if (viewers < value && options_values.indexOf(film.title) >= 0) {
        // remove
        console.log("remove");
        var option_to_remove = options[index_film];
        console.log(option_to_remove);
        selectbar.removeChild(option_to_remove);
        //        options.splice(index_film, 1);
        options_values.splice(index_film, 1);
      } else if (
        viewers >= value &&
        options_values.indexOf(film.title) === -1
      ) {
        // add a film to the list
        console.log("add");
        var option = document.createElement("option");
        option.value = film.title;
        option.text = film.title;
        selectbar.appendChild(option);
        options_values.push(film.title);
      }
    });
  });

  var confirm_but = document.getElementById("confirm");
  confirm_but.addEventListener("click", function () {
    var myInput = document.getElementById("tv_select");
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
    // reset form
    var searchbar = document.getElementById("searchbar");
    searchbar.value = "";
    var tv_select = document.getElementById("tv_select");
    tv_select.value = "";
    remove_children();
    generate_entire_list_of_films(FILMS_LIST);
  });

  // END FILTER BASRS-------------------------------------------------------------------------------
  // ----------------------------------------FILMS LOVED THE MOST---------------------------------------
  // if i move this fragment after the definition of the button nothing will open! Js follows the order of the code
  //this fragment allows the alert to appear and disappear after 2 seconds
  const showAlert = (type) => {
    // Create the alert element
    const alertElement = document.createElement("div");
    console.log("type", type);
    if (type === "success") {
      alertElement.classList.add(
        "alert",
        "alert-success",
        "alert-dismissible",
        "fade",
        "show"
      );
      alertElement.role = "alert";
      alertElement.innerHTML = "Successfully removed from list";
    } else {
      alertElement.classList.add(
        "alert",
        "alert-danger",
        "alert-dismissible",
        "fade",
        "show"
      );
      alertElement.role = "alert";
      alertElement.innerHTML = "Something went wrong.";
    }

    // Append the alert element to the document body
    document.getElementById("alerts").appendChild(alertElement);
    // Set a timeout to remove the alert after 2 seconds
    setTimeout(() => {
      alertElement.remove();
    }, 2000);
  };

  // populates the series I liked most
  function addTofavourites(event, item) {
    event.preventDefault();
    console.log("item", item);
    const title = item.title;
    var films_liked = document.getElementById("film_best_container");
    var wrapper = document.createElement("div");
    wrapper.id = "best_" + item.id;
    wrapper.innerHTML = [
      `<div class="card"  style="width: 18rem;">` +
        `<img src=${item.image} class="card-img-top" alt=${item.image}>` +
        `<div class="card-body">` +
        `<h5 class="card-title">${title}</h5>` +
        `<p class="card-text" style="height:20vh">${item.plot}</p>` +
        `<p class="rate-text">` +
        `<div><input type="text" id="comment_${item.id}" class="form-control" placeholder="comment here"></div>` +
        `<button id="rate" class="btn btn-primary btn-sm">Comment</button>` +
        `</p><hr/>` +
        `<button id="rem_from_list" class="btn btn-danger btn-sm">Remove</button>` +
        "</div></div>"
    ].join("");
    films_liked.appendChild(wrapper);
    var film = document.getElementById("best_" + item.id);
    console.log("film", film);

    film.style.float = "left";
    film.style.margin = "4%";

    // remove from list
    var rem_button = document.getElementById("rem_from_list");
    console.log("rem_button", rem_button);
    rem_button.addEventListener("click", function () {
      console.log("remove!");
      var to_rem = document.getElementById("best_" + item.id);
      console.log("to_rem", to_rem);
      films_liked.removeChild(to_rem);
      showAlert("success");
    });

    // comment
    var rate_button = document.getElementById("rate");
    console.log("rate_button", rate_button);
    var text_value = document.getElementById("comment_" + item.id).value;
    rate_button.addEventListener("click", function () {
      console.log("rate!");
      text_value = "";
      var xhr = new XMLHttpRequest();
      var url = "https://my.api.mockaroo.com/films.json?key=d60f1c40";
      var data = JSON.stringify({ comment: text_value });
      xhr.open("POST", url);
      xhr.onload = function () {
        if (xhr.status === 200) {
          console.log("Request success. Returned status of " + xhr.status);
          showAlert("success");
        } else {
          console.log("Request failed. Returned status of " + xhr.status);
          showAlert("danger");
        }
      };
      xhr.send(data);
    });
  }

  // ENDFILMS LOVED THE MOST---------------------------------------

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
