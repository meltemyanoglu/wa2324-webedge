$(document).ready(function(){

    // var contextPath = 'http://localhost:8080/crane-1.0';
    var contextPath = 'https://exa.dei.unipd.it/crane';
    // let email = document.getElementById("email").value;
    // console.log('email',email)

    $.ajax({
        url: new URL(contextPath+"/evaluation/update/"),
        type: "GET",
        contentType: 'application/json',
        dataType: 'json',
        success: function (data, status, request) {
            console.log('data', data)
            // var jsonData = JSON.parse(data);
            if(data['data']['evaluations']){
                let evals = data['data']['evaluations']
                evals.map(ev=>{
                    let radio_form = document.getElementsByName(ev.tgtid);
                    for (let item of radio_form) {
                        if (item.value.toString() === ev.score.toString()){
                            item.checked = true;
                        }
                    }
                    let comment = document.getElementsByName("comment_"+ev.tgtid).item(0);
                    comment.value = comment.value !== null ? ev.comment : "";
                })
            }


        },
        error: function (request, status, error) {
            console.log(error);


        }
        //
    })

    // /* 1. Visualizing things on Hover - See next part for action on click */
    // $('#stars li').on('mouseover', function(){
    //     var onStar = parseInt($(this).data('value'), 10); // The star currently mouse on
    //
    //     // Now highlight all the stars that's not after the current hovered star
    //     $(this).parent().children('li.star').each(function(e){
    //         if (e < onStar) {
    //             $(this).addClass('hover');
    //         }
    //         else {
    //             $(this).removeClass('hover');
    //         }
    //     });
    //
    // }).on('mouseout', function(){
    //     $(this).parent().children('li.star').each(function(e){
    //         $(this).removeClass('hover');
    //     });
    // });
    //
    //
    // /* 2. Action to perform on click */
    // $('#stars li').on('click', function(){
    //     var onStar = parseInt($(this).data('value'), 10); // The star currently selected
    //     var stars = $(this).parent().children('li.star');
    //
    //     for (i = 0; i < stars.length; i++) {
    //         $(stars[i]).removeClass('selected');
    //     }
    //
    //     for (i = 0; i < onStar; i++) {
    //         $(stars[i]).addClass('selected');
    //     }
    //
    //
    // });


});

