window.addEventListener("DOMContentLoaded", callback => {
    const colors = ["red", "green", "yellow", "blue", "pink", "orange"]
    window.addEventListener("DOMContentLoaded", () => {
        const box = document.getElementById("box")
        window.addEventListener("scroll", () => {
            const randomIndex = Math.floor(Math.random() * colors.length)
            box.style.backgroundColor = colors[randomIndex]
        })
    })
})
