name = "harsh";

console.log(name.replace("h", "vasu"));
console.log(name.replaceAll("h", "vasu"));

console.log(name.repeat(1));

age = 12;

console.log("My name is " + name + " My age is " + age);
console.log(`My name is ${name} and my age is ${age}`);


console.log(name.padStart(10, "0"));
console.log(name.padEnd(10, "*@"));

num = 123;
console.log(typeof num);
console.log(num.toString().padStart(5, "*"));