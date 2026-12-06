function countCapitals() {
    var text = "Select code capital Worrds";
    var count = 0;

    for (var i = 0; i < text.length; i++) {
        var ch = text.charAt(i);
        if (ch >= 'A' && ch <= 'Z') {
            count++;
        }
    }

    console.log("Capital letters count = " + count);
}

countCapitals();