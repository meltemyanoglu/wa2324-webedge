$(document).ready(function(){
    var checkbox = document.getElementsByName("mg_list");

    for(var i = 0; i < checkbox.length; i++) {
        let c = checkbox.item(i)
        c.addEventListener('change', function(e) {
                let id = e.target.id.split("mdegree_")
                id = id[1]
                var cfu = document.getElementById("cfu_mg_"+id.toString())

                if (c.checked) {
                    cfu.disabled = false;
                } else {
                    cfu.disabled = true;
                    cfu.value = "";
                }
            })
    }


});

