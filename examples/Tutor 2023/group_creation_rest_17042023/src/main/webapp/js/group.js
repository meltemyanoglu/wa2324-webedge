$(document).ready(function() {
    let member_button = document.getElementById("add_new_member");
    let emailform = document.getElementById("email");


    member_button.addEventListener('click',addMember)

    emailform.addEventListener('click',function(e){
        e.preventDefault();
        let error_log = document.getElementById('error_log')

        // onclick remove the alert div shown if a student does not exist or belongs ot another group

        let child = document.getElementById('alertdiv')
        if(child){
            error_log.removeChild(child)

        }

    })



})


function removeFromList(student){
    let members = document.getElementsByName('member');
    let table = document.getElementById("members_table");
    for (let item of members) {
        if (item.value === student.email){
            let tr_el = document.getElementById(student.id);
            tr_el.remove();
        }
    }
}

function addMember(e){
    e.preventDefault();

    var contextPath = 'https://exa.dei.unipd.it/crane';
    // var contextPath = 'http://localhost:8080/crane';
    let email = document.getElementById("email").value;
    email = email.toLowerCase().trim()
    // console.log('email',email)

    $.ajax({
            url: new URL(contextPath+"/student/info/"),
            type: "GET",
            data:{'email':email},
            contentType: 'application/json',
            dataType: 'json',
            success: function (data, status, request) {
                console.log('data', data)
                let error_log = document.getElementById('error_log')
                // var jsonData = JSON.parse(data);
                if(data['data']['error']){
                    // let error_log = document.getElementById('error_log')
                    var alert = document.createElement("div");
                    alert.className = "alert alert-danger";
                    alert.id = "alertdiv"
                    alert.setAttribute("role","alert")
                    var textnode_name = document.createTextNode(data['data']['error']);
                    alert.appendChild(textnode_name)
                    error_log.appendChild(alert)
                    document.getElementById("email").value = "";
                }else if(data['data']['student']){
                    var student = data['data']['student'];

                    let members_table = document.getElementById('members_table')
                    members_table = members_table.getElementsByTagName('tbody').item(0);

                    console.log("last child",members_table)
                    var tr = document.createElement("tr");
                    tr.id = student.id;
                    var td_button_container = document.createElement("td");
                    var td_button = document.createElement("button");
                    td_button.className = "btn btn-danger btn-sm";
                    td_button.setAttribute("type","button");
                    td_button.addEventListener('click',function (e){
                        e.preventDefault();
                        let members = document.getElementsByName('member');
                        for (let item of members) {
                            if (item.value.toLowerCase() === student.email.toLowerCase()){
                                let tr_el = document.getElementById(student.id);
                                tr_el.remove();
                            }
                        }
                    })
                    td_button_container.appendChild(td_button)

                    var textnode_btn = document.createTextNode("Remove");
                    td_button.appendChild(textnode_btn);

                    var td_email = document.createElement("td");
                    var input_email = document.createElement("input");
                    input_email.setAttribute("type","hidden");
                    input_email.value = email;
                    input_email.name = "member";
                    tr.appendChild(input_email)
                    var textnode_email = document.createTextNode(student.email);
                    td_email.appendChild(textnode_email);

                    var td_name = document.createElement("td");
                    var textnode_name = document.createTextNode(student.name);
                    td_name.appendChild(textnode_name);

                    var td_surname = document.createElement("td");
                    var textnode_surname = document.createTextNode(student.surname);
                    td_surname.appendChild(textnode_surname);

                    // var td_badge = document.createElement("td");
                    // var textnode_badge = document.createTextNode(student.badge);
                    // td_badge.appendChild(textnode_badge);

                    tr.appendChild(td_button_container)
                    tr.appendChild(td_email)
                    tr.appendChild(td_name)
                    tr.appendChild(td_surname)
                    // tr.appendChild(td_badge)
                    if(!document.getElementById(tr.id)){
                        members_table.appendChild(tr)
                    }

                    document.getElementById("email").value = "";
                }


            },
            error: function (request, status, error) {
                console.log(request['data']);


            }
    //
    })
}

