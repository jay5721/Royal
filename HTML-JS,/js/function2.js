function countCapitals(str) 
{
    var count = 0
    for (var i = 0; i < str.length; i++) 
    {
        var ch = str.charAt(i)
        if (ch >= 'A' && ch <= 'Z') 
        {
            count++
        }
    }
    return count
}


var text = "Select code capital Word"
console.log("Capital letters count = " + countCapitals(text))

// with arguments and with return value