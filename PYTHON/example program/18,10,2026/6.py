#Practical 9: Write a Python program to display the multiplication table of a number using a for loop. [Using def Function]

#Algorithm

#1. Start.
#2. Input a number.
#3. Use a for loop from 1 to 10.
#4. Display the multiplication table.
#5. Stop.

def multiplication_table(n):
    for i in range(1, 11):
        print(n, "x", i, "=", n * i)

num = int(input("Enter a Number: "))
multiplication_table(num)