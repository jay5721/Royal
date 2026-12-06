const marks = [10, 20, 30, 40, 50, 55, 43, 78]

marks.forEach((m) => {
    console.log(m);
});

let total = 0;
marks.forEach((m) => {
    total += m;
});

console.log("Total marks =", total);