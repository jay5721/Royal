#Practical 3: Write a Python program to calculate Simple Interest. [Using `def` Function]

#Algorithm

#1. Start.
#2. Accept Principal, Rate and Time.
#3. Calculate Simple Interest.
#4. Display the result.
#5. Stop.


def simple_interest(p, r, t):
    si = (p * r * t) / 100
    print("Simple Interest =", si)

p = float(input("Enter Principal Amount: "))
r = float(input("Enter Rate of Interest: "))
t = float(input("Enter Time in Years: "))

simple_interest(p, r, t)