function registerUser() {

    const email = document.getElementById("remail").value;
    const password = document.getElementById("rpass").value;

    fetch("http://localhost:8080/auth/register", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            email: email,
            password: password
        })
    })
    .then(response => response.text())
    .then(data => {
        document.getElementById("regMessage").textContent = data;
    })
    .catch(error => {
        console.error("Error:", error);
    });

}
function loginUser() {

    const email = document.getElementById("lemail").value;
    const password = document.getElementById("lpass").value;

    fetch("http://localhost:8080/auth/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            email: email,
            password: password
        })
    })
    .then(response => response.json())
    .then(data => {

        if (data.Token) {

            // ✅ Store token in browser
            localStorage.setItem("token", data.Token);
            

            document.getElementById("loginMessage").textContent = "Login Successful";
             document.getElementById("registerCard").style.display = "none";
            document.getElementById("loginCard").style.display = "none";
            document.getElementById("todoSection").style.display = "block";

        } else {
            document.getElementById("loginMessage").textContent = "Login Failed";
        }

    })
    .catch(error => {
        console.error("Error:", error);
    });
}
function getTodos() {

    const token = localStorage.getItem("token");

    fetch("http://localhost:8080/todo", {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Not authorized or error fetching todos");
        }
        return response.json();
    })
    .then(data => {
         console.log(data);

        const todoList = document.getElementById("todoList");
        todoList.innerHTML = "";

        data.forEach(todo => {
            const li = document.createElement("li");
          li.innerHTML = `
    <strong>${todo.title}</strong> - ${todo.description}
    (${todo.completed ? "Completed" : "Not Completed"})
    <button onclick="completeTodo(${todo.id})">Complete</button>
<button onclick="deleteTodo(${todo.id})">Delete</button>
`;
            todoList.appendChild(li);
        });

    })
    .catch(error => {
        console.error("Error:", error);
    });

}
function createTodo() {

    const token = localStorage.getItem("token");
    const title = document.getElementById("todoTitle").value;
    const description = document.getElementById("todoDescription").value;

    fetch("http://localhost:8080/todo/create", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + token
        },
        body: JSON.stringify({
            title: title,
            description: description,
            completed: false
        })
    })
    .then(response => response.json())
    .then(data => {
        document.getElementById("todoMessage").textContent = "Todo Created Successfully";
    })
    .catch(error => {
        console.error("Error:", error);
    });
}
function completeTodo(id) {

    const token = localStorage.getItem("token");

    fetch(`http://localhost:8080/todo/complete/${id}`, {
        method: "PUT",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => response.json())
    .then(data => {
        getTodos(); // reload list
    })
    .catch(error => {
        console.error("Error:", error);
    });

}
function deleteTodo(id) {

    const token = localStorage.getItem("token");

    fetch(`http://localhost:8080/todo/${id}`, {
        method: "DELETE",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Delete failed");
        }
        getTodos(); // reload list
    })
    .catch(error => {
        console.error("Error:", error);
    });
}
function showLogin() {
    document.getElementById("registerCard").style.display = "none";
    document.getElementById("loginCard").style.display = "block";
}

function showRegister() {
    document.getElementById("loginCard").style.display = "none";
    document.getElementById("registerCard").style.display = "block";
}