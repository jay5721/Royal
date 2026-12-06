
const upipayment = () => {
    console.log("pay via upi")
}

const creditcardpayment = () => {
    console.log("pay via cc")
}

const cashpayment = () => {
    console.log("pay via cash")
}

var payment = (cb) => {
    console.log("payment is processing")
    cb() // upipayment
}

var choice = "cash"
if(choice=="UPI"){
    payment(upipayment)
}
else if(choice=="cash"){
    payment(cashpayment)
}
else if(choice=="card"){
    payment(creditcardpayment)
}