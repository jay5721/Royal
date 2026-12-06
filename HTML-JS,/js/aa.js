function   providenumber(){
    let promise=new Promise((resolve) {
        setTimeout(() => {
            resolve("10");    
        }, 2000);
    });
    return promise;
}   
async function getnumber(){
    let number=await providenumber();
    console.log(number);
}
getnumber()    