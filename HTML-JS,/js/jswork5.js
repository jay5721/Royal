let hour = 14; // 2:00 PM
let isWeekend = false;

// If it's between 9am and 5pm AND it's not the weekend
if (hour >= 9 && hour <= 17 && !isWeekend) {
  console.log("The office is open.");
} else {
  console.log("The office is closed.");
}