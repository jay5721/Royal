const sales = [100,200,300,400,500,600,700]

const filtSales = []

for(let i=0;i<sales.length;i++){
    if(sales[i] > 500){
        filtSales.push(sales[i])
    }
}

console.log(filtSales)