let input = "JAY PATEL";
let count = 0;

let vowels = "aAeEiIoOuU";

for (let i = 0; i < input.length; i++) {
    if (vowels.includes(input[i])) {
        console.log(input[i]);
        count++;
    }
}

console.log(count);
console.log(input);
