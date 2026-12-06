var no = 12345  // Define the number to count digits
var digit = 0
while(no > 0){
    digit++
    no = Math.floor(no / 10)
}
console.log("digit..", digit)