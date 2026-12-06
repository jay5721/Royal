function addAdmission(percentage, callback) {
    let stream;

    if (percentage >= 60 && percentage < 70) {
        stream = "Arts";
    } else if (percentage >= 70 && percentage < 80) {
        stream = "Commerce";
    } else if (percentage >= 80) {
        stream = "Science";
    } else {
        stream = "Not eligible";
    }

    if (typeof callback === "function") {
        callback(stream);
    }
}

// Example usage
addAdmission(65, function(stream) {
    console.log("Admission granted to: " + stream);
});

addAdmission(75, function(stream) {
    console.log("Admission granted to: " + stream);
});

addAdmission(85, function(stream) {
    console.log("Admission granted to: " + stream);
});

addAdmission(50, function(stream) {
    console.log("Admission result: " + stream);
});