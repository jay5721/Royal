#Practical 1: Write a Python program to perform arithmetic operations using variables.
#[Using def Function]

#Algorithm

#1. Start.
#2. Accept two numbers.
#3. Perform addition, subtraction, multiplication, division, modulo division, floor division, and exponentiation.
#4. Display all results.
#5. Stop.

def arithmetic(a, b):
    print("Addition =", a + b)
    print("Subtraction =", a - b)
    print("Multiplication =", a * b)
    print("Division =", a / b)
    print("Modulo Division =", a % b)
    print("Floor Division =", a // b)
    print("Exponentiation =", a ** b)

x = int(input("Enter First Number: "))
y = int(input("Enter Second Number: "))

arithmetic(x, y)