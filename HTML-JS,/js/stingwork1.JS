let accountNo = "9988776655";
let pin = "1234";
let balance = 5000;

alert("--- Welcome to  Bank ---");

let enteredPin = prompt("Enter your PIN:");

if (enteredPin === pin) {

    let choice = prompt(
        "AccontNo: " + accountNo + "\n" +
        "Balance: " + balance + "\n\n" +
        "1. Check Balance\n" +
        "2. Deposit\n" +
        "3. Withdraw\n" +
        "Choose option (1-3):"
    );

    switch (choice) {
        case "1":
            alert("Aapka balance hai: Rs. " + balance);

        case "2":
            let Amountbalence = Number(prompt("Kitna deposit karna hai?"));
            if (Amountbalence > 0) {
                balance = balance + Amountbalence;
                alert("New Balance: Rs. " + balance);
            } else {
                alert("wrong amount!");
            }

        case "3":
            let Amount = Number(prompt("Kitna nikalna hai?"));
            if (Amount <= balance)
          {
                balance = balance = Amountbalence;
                alert("Transaction Done! availabel  balance: Rs. " + balance);
            } else {
                alert("Paise kam hain!");
            }
            alert("process done.");
    }
    alert("Session done. Thank you!");
} else {
    alert("Wrong PIN! Access Denied.");
}