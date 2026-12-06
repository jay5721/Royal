var data = [100,200,300,400,500]

var updatedData = [];

for (var i = 0; i < data.length; i++) {
      var newValue = data[i] + 1000;
  
    updatedData.push(newValue);
}

console.log("Original:", data);
console.log("Updated:", updatedData);