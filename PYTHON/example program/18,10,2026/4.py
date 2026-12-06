#Practical 5: To write a Python program to find the largest among three numbers using the `if...elif...else` statement. [Using `def` Function]

#Algorithm

#1. Start.
#2. Input three numbers.
#3. Compare the numbers using `if...elif...else`.
#4. Display the largest number.
#5. Stop.

def largest(a, b, c):
    if a >= b and a >= c:
        print("Largest Number =", a)
    elif b >= a and b >= c:
        print("Largest Number =", b)
    else:
        print("Largest Number =", c)

x = int(input("Enter First Number: "))
y = int(input("Enter Second Number: "))
z = int(input("Enter Third Number: "))

largest(x, y, z)