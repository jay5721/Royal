function FreqCount(str) {
    for (let i = 0; i < str.length; i++) { 
                let count = 1;

        for (let j = 0; j < i; j++) {
            if (str[i] == str[j]) {
                count = 0;
                break;
            }
        }

        if (count == 0) continue;
        for (let k = i + 1; k < str.length; k++) {
            if (str[i] === str[k]) count++;
        }

        console.log(str[i], " : ", count);
    }
}

let string = "Programming";
FreqCount(string);
