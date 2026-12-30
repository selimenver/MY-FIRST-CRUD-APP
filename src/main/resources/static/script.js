
function showUsers() {

    let textIndex = document.getElementById("index").value;
    let url;

    if (textIndex === "") {
        url = "/user";
    } else {
        url = `/user/${textIndex}`;
    }

    fetch(url)
        .then(response => {
            if (!response.ok) {
                throw new Error("kullanıcı bulunamadı");
            }
            return response.json();
        })
        .then(data => console.log(data))
        .catch(error => console.error(error));
}


function addUser() {

    let name = document.getElementById("name").value;
    let age = document.getElementById("age").value;

    let user = {
        name: name,
        age: Number(age)
    };

    fetch("/user", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(user)
    })
        .then(response => response.json())
        .then(data => console.log(data));
}

function updateUsers(){
    let index = document.getElementById("index").value;
    let name = document.getElementById("name").value;
    let age = document.getElementById("age").value;

    let user = {
        name: name,
        age: Number(age)
    };

    let url = `/user/${index}`;

    fetch(url,{
        method: "PUT",
        headers:{
            "Content-Type": "application/json"
        },
        body: JSON.stringify(user)
    })
        .then(response => response.json())
        .then(data => {
            console.log(data);
            alert("Kullanıcı güncellendi.");
        });

}

function deleteUsers(){
    let index = document.getElementById("index").value;

    let url = `/user/${index}`;

    fetch(url,{
        method: "DELETE"
    })
        .then(response => {
            if (!response.ok) {
                throw new Error("kullanıcı silinemedi hocam");
            }

            alert("Kullanıcıyı sildim hocam.");
        })
        .catch(error => {
            console.error(error);
            alert("insallah bir hata olmamıstır");
        });
}