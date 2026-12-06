#Practical 6: Write a Python program to check whether a number is even or odd. [Using def Function]

#Algorithm

#1. Start.
#2. Input a number.
#3. Divide the number by 2 using %.
#4. If the remainder is 0, print Even.
#5. Otherwise, print Odd.

def check_even_odd(n):
    if n % 2 == 0:
        print("Number is Even")
    else:
        print("Number is Odd")

num = int(input("Enter a Number: "))
check_even_odd(num)