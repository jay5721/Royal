#Practical 11: Write a Python program to calculate the factorial of a number using a `for` loop. [Using `def` Function]

#Algorithm

#1. Start.
#2. Input a number.
#3. Initialize `fact = 1`.
#4. Multiply numbers from 1 to N.
#5. Display factorial.
#6. Stop.		


def factorial(n):
    fact = 1
    for i in range(1, n + 1):
        fact = fact * i
    print("Factorial =", fact)

num = int(input("Enter a Number: "))
factorial(num)