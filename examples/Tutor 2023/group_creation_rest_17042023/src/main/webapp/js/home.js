$(document).ready(function() {
    let member_button = document.getElementsByClassName("remove_member");
    let emailform = document.getElementById("email");

    Array.from(member_button).forEach(function(element) {
        element.addEventListener('click', deleteMember);
    });

    function deleteMember(e) {
        e.preventDefault();

        var contextPath = 'https://exa.dei.unipd.it/crane';
        // var contextPath = 'http://localhost:8080/crane1';
        var button_clicked = e.target;
        var email = button_clicked.parentNode.nextElementSibling.textContent;
        email = email.toLowerCase().trim()
        // console.log('email',email)

        $.ajax({
            url: new URL(contextPath + "/group/deletemember/"+email),
            type: "DELETE",
            success: function (data, status, request) {
                console.log('data', data)
                let members = document.getElementsByName('member');
                for (let item of members) {
                    if (item.value.toLowerCase() === email.toLowerCase()) {
                        let tr_el = item.parentElement;
                        tr_el.remove();
                    }
                }
            },
            error: function (request, status, error) {
                let e = document.getElementById("error")
                var alert = document.createElement("div");
                alert.className = "alert alert-danger";
                alert.id = "alertdiv"
                alert.setAttribute("role","alert")
                var textnode_name = document.createTextNode("error");
                alert.appendChild(textnode_name)
                e.appendChild(alert)


            }
            //
        })
    }



})