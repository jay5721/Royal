let word = "python";

let result = word.match(aeiou);

if (result) {
    console.log("Vowel found: " + result); 
} else {
    console.log("Vowel not found!");
}