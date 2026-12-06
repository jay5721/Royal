function countconsonants(str) {
    const vowels = "aeiou";
    let count = 0;

    for (const ch of str) {
        if (!vowels.includes(ch)) {
            count++;
        }
    }

    return count;
}

let str =
    "hellow world";

console.log(
    "Number of consonants in",
    str,
    "is",
    countconsonants(str.toLowerCase())
);