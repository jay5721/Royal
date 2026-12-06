var no1 = 0
var no2 = 1
var sum = 0

console.log(no1, no2)
// 1 1 2 3
for (let i = 1; i <= 10; i++) {
    sum = no1 + no2 
    console.log(sum)
    no1 = no2  
    no2 = sum 
}