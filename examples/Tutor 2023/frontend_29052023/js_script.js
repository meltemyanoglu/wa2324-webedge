$(document).ready(function () {
  console.log("funziono");
  var FILMS_LIST;
  var url = "https://my.api.mockaroo.com/films.json?key=9baae720";
  console.log("funziono");
  $.get(url).done(function (response) {
    const data = response;
    let items = data;
    items = items.splice(3, 25);
    FILMS_LIST = items.map((it) => it);
    console.log("items", FILMS_LIST);

    var select_films = $("#tv_select");
    FILMS_LIST.map((film) => {
      var opt = $("<option>").attr("value", film.title);
      opt.text(film.title);
      select_films.append(opt);
    });
  });

  $("#reset").click(function () {
    console.log("clicked");
    $("#resetModal").modal("show");
  });

  var confirm_button = $("#confirm");
  confirm_button.on("click", function () {
    var title_selected = $("#tv_select").val();
    console.log(title_selected);
    generate_instance_movie(title_selected);
  });

  function generate_instance_movie(movie_title) {
    // get the movie in json (also retrievable with a ajax call)
    console.log("clcik");
    var movie_json = FILMS_LIST.filter((x) => x.title === movie_title)[0];
    var plot = movie_json.plot;
    var avg_ratings = movie_json.average_rating;
    var num_viewers = movie_json.num_viewers;

    var film_container = $("#film_container");
    console.log(film_container);

    var container = $("<div>");

    var img = $("<img>");
    img.attr("src", "./images/" + movie_json["id"].toString() + ".jpg");
    img.attr("id", "img_" + movie_json["id"]);
    img.addClass("image-lst");

    var plot_el = $("<div>");
    var plot_title = $("<h5>");
    plot_title.text("Plot");
    plot_el.text(plot);
    plot_el.css("width", "100%");
    container.addClass("container_film_class");
    var hr = $("<hr/>");
    var num_view = $("<h5>");
    num_view.text("Number of viewers");
    var num_view_div = $("<div>");
    num_view_div.text(num_viewers);

    container.append(img);
    container.append(num_view);
    container.append(num_view_div);

    container.append(hr);

    container.append(plot_title);
    container.append(plot_el);
    film_container.append(container);
  }
});
