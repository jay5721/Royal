function passwordValidator(password) {
    const length = password.length;

    let numberCount = 0;
    let uppercaseCount = 0;
    let specialCount = 0;

    for (let ch of password) {
        if (/[0-9]/.test(ch)) numberCount++;
        else if (/[A-Z]/.test(ch)) uppercaseCount++;
        else if (/[^a-zA-Z0-9]/.test(ch)) specialCount++;
    }

    if (length < 8) {
        return "weak";
    } else if (length >= 8 && numberCount >= 1 && specialCount >= 1) {
        if (numberCount >= 2 && uppercaseCount >= 1 && specialCount >= 1) {
            if (length >= 12 && numberCount === 4 && specialCount > 3) {
                return "very strong";
            }
            return "strong";
        }
        return "medium";
    } else {
        return "weak";
    }
}


console.log(passwordValidator("abc123!"));      
console.log(passwordValidator("Abc12!xyz"));    
console.log(passwordValidator("Abcdefg1234!!!!"));