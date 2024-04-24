$(document).ready(function(){

    var contextPath = 'https://exa.dei.unipd.it/crane';
    // var contextPath = 'http://localhost:8080/crane-1.0';
    // var url_new = new URL(contextPath+"/evaluation/update/")
    var url_new = new URL(contextPath+"/homeworkscore/group/")

    var publishbutton = document.getElementsByName("publish_scores");
    publishbutton.forEach(item=>item.addEventListener("click",publisheEvaluation));
    var confirmButtons = document.getElementsByName("submitscore");
    confirmButtons.forEach(item=>item.addEventListener("click",submitScoes));

    $.ajax({
        url: url_new,
        type: "GET",
        contentType: 'application/json',
        dataType: 'json',
        success: function (data, status, request) {
            console.log('data', data)
            // var jsonData = JSON.parse(data);
            if(data['data']['homeworks']){
                let evals = data['data']['homeworks']
                evals.map(ev=>{

                    let comment = document.getElementById("comment_"+ev.groupname);
                    comment.value = comment.value !== null ? ev.comment : "";
                    let score = document.getElementById("score_"+ev.groupname);
                    score.value = score.value !== null ? ev.score : "";
                    let type = document.getElementById("type_"+ev.groupname);
                    type.value = type.value !== null ? ev.type : "";
                })
            }


        },
        error: function (request, status, error) {
            console.log(error);


        }
        //
    })



});

function submitScoes(e){
    e.preventDefault();
    let group = e.target.id.split("confirm_")[1]
    var contextPath = 'https://exa.dei.unipd.it/crane';

    // get form data
    //
    let form = document.getElementById("groupForm_"+group.toString())
    form = $(form).serialize()
    // send form data to server
    $.ajax({
        url: new URL(contextPath+"/homeworkscore/insert/"),
        type: 'POST',
        data: form,
        success: function(response) {
            // handle success response from server
            // return false
            let alert_div = document.getElementById("alert_div_"+group)
            alert_div.textContent = "SAVED AND NOT PUBLISHED"
            alert_div.style.fontWeight = "bold"
            alert_div.style.margin = "20px"
            alert_div.style.textDecoration = "underline";
            alert_div.className = "alert alert-success"
            },
        error: function(xhr, status, error) {
            // handle error response from server
            let alert_div = document.getElementById("alert_div_"+group)
            alert_div.textContent = "ERROR - make sure you filled all the fields"
            alert_div.style.fontWeight = "bold"
            alert_div.style.margin = "20px"
            alert_div.style.textDecoration = "underline";
            alert_div.className = "alert alert-danger"
        },

    });
}

function publisheEvaluation(e){
    e.preventDefault();
    let group = e.target.id.split("publish_scores_")[1]
    var contextPath = 'https://exa.dei.unipd.it/crane';

    // let form = document.getElementsByName("groupEvalSubmit").item(0)
    //
    let form = document.getElementById("groupForm_"+group.toString())
    form = $(form).serialize()
    // form = $("groupForm_"+group.toString()).serialize();

    $.ajax({
        url: new URL(contextPath+"/homeworkscore/publish/"),
        type: "POST",
        data:form,
        success: function (data, status, request) {
            // return false
            let alert_div = document.getElementById("alert_div_"+group)
            alert_div.textContent = "PUBLISHED"
            alert_div.style.fontWeight = "bold"
            alert_div.style.margin = "20px"
            alert_div.style.textDecoration = "underline";
            alert_div.className = "alert alert-success"


        },
        error: function (request, status, error) {
            console.log(request);
            let alert_div = document.getElementById("alert_div_"+group)
            alert_div.textContent = "ERROR - CONFIRM BEFORE PUBLISHING"
            alert_div.style.fontWeight = "bold"
            alert_div.style.margin = "20px"
            alert_div.style.textDecoration = "underline";
            alert_div.className = "alert alert-danger"

        }
        //
    })
}