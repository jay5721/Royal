const add = () => {
    console.log("addition called...")
    return 100
}

//var ans = add() // function -- ()
//var ans = add // no ()
var ans1 = add
console.log("ans..", ans)
ans()

const avg = (a, b) => (a + b) / 2
var ans1=avg(10, 20)
console.log("ans1..", ans1)

