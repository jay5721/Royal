
const road = document.getElementById("road");
const player = document.getElementById("player");
const scoreText = document.getElementById("score");
const speedText = document.getElementById("speed");
const bestText = document.getElementById("best");
const menu = document.getElementById("menu");

let lane = 1;
let playerX = 50;
let cars = [];
let score = 0;
let speed = 230;
let running = false;
let lastTime = 0;
let spawnTimer = 0;
let best = 0;

// Load high score

try {
    best = Number(
        localStorage.getItem("highwayRushBest")
    ) || 0;
}
catch (error) {
    best = 0;
}

bestText.textContent = best;


// Start Game

function startGame() {

    cars.forEach(car => car.element.remove());

    cars = [];

    lane = 1;
    playerX = 50;
    score = 0;
    speed = 230;
    spawnTimer = 0;
    lastTime = 0;
    running = true;

    player.style.left = "50%";

    scoreText.textContent = score;

    menu.classList.add("hidden");

    road.classList.add("running");

    requestAnimationFrame(gameLoop);
}


// Move Player Car

function move(direction) {

    if (!running) {
        return;
    }

    lane = Math.max(
        0,
        Math.min(2, lane + direction)
    );
}


// Create Opponent Cars

function createCar() {

    const car = document.createElement("div");

    car.className = "car traffic";

    const windowElement =
        document.createElement("div");

    windowElement.className = "window";

    car.appendChild(windowElement);

    const carLane =
        Math.floor(Math.random() * 3);

    const x = (carLane + 0.5) * 100 / 3;

    const colors = [
        "#e74b59",
        "#41bce8",
        "#eeeeee",
        "#44c49a"
    ];

    car.style.background =
        colors[Math.floor(
            Math.random() * colors.length
        )];

    car.style.left = x + "%";

    car.style.top = "-90px";

    road.appendChild(car);

    cars.push({
        element: car,
        x: x,
        y: -90
    });
}


// Game Over

function gameOver() {

    running = false;

    road.classList.remove("running");

    if (score > best) {

        best = score;

        try {
            localStorage.setItem(
                "highwayRushBest",
                String(best)
            );
        }
        catch (error) {}
    }

    bestText.textContent = best;

    document.getElementById("title")
        .textContent = "GAME OVER";

    document.getElementById("message")
        .textContent =
        "Score: " + score + " | Best: " + best;

    document.getElementById("start")
        .textContent = "PLAY AGAIN";

    menu.classList.remove("hidden");
}


// Main Game Loop

function gameLoop(time) {

    if (!running) {
        return;
    }

    const dt = lastTime
        ? Math.min((time - lastTime) / 1000, 0.05)
        : 0;

    lastTime = time;


    // Smooth Player Movement

    const targetX =
        (lane + 0.5) * 100 / 3;

    playerX += (targetX - playerX)
        * Math.min(1, dt * 15);

    player.style.left = playerX + "%";


    // Increase Speed

    speed = Math.min(
        540,
        230 + score * 7
    );

    spawnTimer += dt;

    const interval =
        Math.max(0.65, 1.35 - score * 0.015);


    // Generate Traffic

    if (spawnTimer >= interval) {

        createCar();

        spawnTimer = 0;
    }


    // Display Speed

    speedText.textContent =
        Math.round(speed / 2.4) + " km/h";


    const playerTop =
        road.clientHeight
        - 25
        - player.offsetHeight;


    // Move Opponent Cars

    for (let i = cars.length - 1; i >= 0; i--) {

        const car = cars[i];

        car.y += speed * dt;

        car.element.style.top = car.y + "px";


        // Collision Detection

        const horizontalOverlap =
            Math.abs(car.x - playerX) < 12;

        const verticalOverlap =
            car.y + car.element.offsetHeight
                > playerTop + 8
            &&
            car.y < playerTop
                + player.offsetHeight - 8;


        if (horizontalOverlap && verticalOverlap) {

            gameOver();

            return;
        }


        // Update Score

        if (car.y > road.clientHeight) {

            car.element.remove();

            cars.splice(i, 1);

            score++;

            scoreText.textContent = score;
        }
    }

    requestAnimationFrame(gameLoop);
}


// Start Button

document.getElementById("start")
    .addEventListener("click", startGame);


// Left Button

document.getElementById("left")
    .addEventListener("click", function () {

        move(-1);
    });


// Right Button

document.getElementById("right")
    .addEventListener("click", function () {

        move(1);
    });


// Keyboard Controls

document.addEventListener("keydown", function (event) {

    if (event.key === "ArrowLeft" ||
        event.key.toLowerCase() === "a") {

        event.preventDefault();

        if (!event.repeat) {
            move(-1);
        }
    }

    if (event.key === "ArrowRight" ||
        event.key.toLowerCase() === "d") {

        event.preventDefault();

        if (!event.repeat) {
            move(1);
        }
    }
});
