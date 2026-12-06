const root = document.getElementById("root")
const h1tag = document.createElement("h1")
root.appendChild(h1tag)
h1tag.innerHTML = "hi i am dynamic h1 from js"

const boxdiv = document.createElement("div")
boxdiv.style.height = "200px"
boxdiv.style.width = "200px"
boxdiv.style.backgroundColor = "red"
root.appendChild(boxdiv)

var users = ["amit", "sumit", "shyam", "parth", "raj"]
for (let i = 0; i < users.length; i++) {
    const userH1 = document.createElement("h1") //<h1>,<h1>
    userH1.innerHTML = users[i] //<h1>amit</h1>
    root.appendChild(userH1)
}
