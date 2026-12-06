let student={
    name:"Rocky",   
    course:"Bca",
    marks:{
        cpp:80, 
        java:90,
        python:88,
    }
};
let totalMarks = Object.values(student.marks).reduce((sum, val) => sum + val, 0);

console.log("Total Marks:", totalMarks);

