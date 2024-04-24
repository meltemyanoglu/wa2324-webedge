$(document).ready(function() {
    var contextPath = 'https://exa.dei.unipd.it/crane';
    // var contextPath = 'http://localhost:8080/crane';

    $.ajax({
        url: new URL(contextPath+"/student/total/"),
        type: "GET",
        contentType: 'application/json',
        dataType: 'json',
        success: function (data, status, request) {
            console.log('total', data)
            // var jsonData = JSON.parse(data);
            let data_full = data['data']['total']

            let total_students = document.getElementById("total_id")
            var total = document.createElement("h6");

            var total_text = document.createTextNode("Total count of students: "+data_full.toString());
            total.appendChild(total_text)
            total_students.appendChild(total)

        },
        error: function (request, status, error) {
            console.log(error);


        }
        //
    })


    $.ajax({
        url: new URL(contextPath+"/masterdegree/studentscount"),
        type: "GET",
        contentType: 'application/json',
        dataType: 'json',
        success: function (data, status, request) {
            console.log('data', data)
            // var jsonData = JSON.parse(data);
            let data_full = data['data']
            console.log('data', data_full)

            let table = document.getElementById("table_id")
            table = table.getElementsByTagName('tbody').item(0);
            // console.log(Object.keys(data_full))
            let to_sort = []
            Object.keys(data_full).map(k=>{
                let ind = [k,data_full[k]]
                to_sort.push(ind)
            })
            to_sort = to_sort.sort(function(a,b){return a[0].localeCompare(b[0]);});
            (to_sort).map(k=>{
                console.log(k[0])
                console.log(k[1])
                var tr = document.createElement("tr");
                var m_name = document.createElement("td");
                var m_name_text = document.createTextNode(k[0]);
                m_name.appendChild(m_name_text);
                var m_count = document.createElement("td");
                var m_count_text = document.createTextNode(k[1]);
                m_count.appendChild(m_count_text);
                tr.appendChild(m_name)
                tr.appendChild(m_count)
                table.appendChild(tr)
            })




        },
        error: function (request, status, error) {
            console.log(error);


        }
        //
    })



})