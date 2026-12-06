var user = "amit";
var upperUser = "";

for (var i = 0; i < user.length; i++) {
    var ascii = user.charCodeAt(i); 
        if (ascii >= 97 && ascii <= 122) { 
        upperUser += String.fromCharCode(ascii - 32);
    } else {
        upperUser += user[i]; 
    }
}

console.log(upperUser);