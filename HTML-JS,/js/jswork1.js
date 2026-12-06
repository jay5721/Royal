let age = 15;
let day = "Sunday";

if (age < 12) {
    console.log("Ticket Price: ₹150 (Child Discount)");
} else if (age >= 12 && age <= 60) {
    if (day === "Sunday") {
        console.log("Ticket Price: ₹300 (Weekend Rates)");
    } else {
        console.log("Ticket Price: ₹250 (Standard Rate)");
    }
} else {
    console.log("Ticket Price: ₹200 (Senior Citizen)");
}