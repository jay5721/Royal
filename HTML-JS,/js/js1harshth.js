name="harsh Patel";
console.log(name.trim());

Coffe=" black coffe";
console.log(Coffe.trim());

fruits="o r a n g e - a p p l e";
console.log(fruits.split(" "));

name="Jay Patel";
console.log(name.split(" "));

ans=name.split(" ");
console.log(ans[0]);
let nm=[];
nm[0]="misbah rathod";
nm[1]="harsh patel";
nm[2]="jay patel";
nm[3]="naiya patel";
nm[4]="simran malek";

let full_name=[];

for(let i=0; i<5; i++)
{
    full_name[i]=nm[i].split(" ");
}
console.log(full_name);

let first_name=[];
let last_name=[];

for(let i=0; i<5; i++)
{
    first_name[i]=full_name[i][0];
    last_name[i]=full_name[i][1];
}
console.log(first_name);
console.log(last_name);