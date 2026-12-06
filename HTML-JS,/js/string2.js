var data = "naman"
var reverse = ""

for(let i = data.length - 1; i >= 0; i--){
    reverse = reverse + data[i]
}

console.log(reverse)

if(reverse == data){
    console.log("palindrome name..")
}
else{
    console.log("not palindrome..")
}