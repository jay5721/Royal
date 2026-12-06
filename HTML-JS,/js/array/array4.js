const marks = [22, 23, 24, 21, 20, 24,];

var flag = true;

for (i = 0; i < marks.length; i++) {
    console.log('Enter marks :', marks[i]);
    if (marks[i] > 25) {
        flag = true;
        break;
    } else {
        flag = false;
    }
}
console.log(flag);