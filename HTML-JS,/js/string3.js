var sent = "hi this is india, and india is in asia";

var sp = 2;
var ep = 6;

var words = sent.split(" ");
var subsent = "";


for(let i = sp; i <= ep; i++){
    subsent += words[i] + " ";
}

subsent = subsent.trim();
console.log("Extracted substring:", subsent);