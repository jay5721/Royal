var x = parseInt(prompt("Enter Your No1 : "))
var y = parseInt(prompt("Enter Your No2 : "))

var choice = parseInt(prompt("\n1. Add \n2. Sub \n3. Mul \n4. Div"))

switch(choice)
{
    case 1:
        document.writeln("Addition : "+(x+y))
        break;
    case 2:
        document.writeln("Subtraction : "+(x-y))
        break;
    case 3:
        document.writeln("Multiply : "+(x*y))
        break;
    case 4:
        document.writeln("Division : "+(x/y))
        break;
    default :
        document.writeln("Please Enter Between 1 to 4..!!")
        break;
}
