
let salary = 60000;
let experience = 5;

if (salary >= 75000 && experience >= 5) {
    console.log("Loan Status: Approved ✅");
    console.log("Aapki salary aur experience criteria ke hisaab se aap loan le sakte hain.");
} else {
    console.log("Loan Status: Rejected ❌");
    
    if (salary < 75000) {
        console.log("Wajah: Salary 75,000 se kam hai.");
    }
    if (experience < 5) {
        console.log("Wajah: Experience 5 saal se kam hai.");
    }
}