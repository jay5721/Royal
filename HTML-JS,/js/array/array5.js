const marks = [22, 23, 18, 21, 20, 24];

let allAbove20 = true;  

for (let i = 0; i < marks.length; i++) {
  if (marks[i] <= 20) {
    allAbove20 = false; 
  }
}

console.log(allAbove20);