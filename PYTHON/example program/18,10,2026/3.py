#Practical 4: Write a Python program to calculate the percentage and grade of a student using the if...elif...else statement. [Using def Function]

#Algorithm

#1. Start.
#2. Accept marks for five subjects.
#3. Calculate total and percentage.
#4. Determine the grade.
#5. Display the result.
#6. Stop.

def calculate_grade():
    m1 = float(input("Enter marks for Subject 1: "))
    m2 = float(input("Enter marks for Subject 2: "))
    m3 = float(input("Enter marks for Subject 3: "))
    m4 = float(input("Enter marks for Subject 4: "))
    m5 = float(input("Enter marks for Subject 5: "))

    total = m1 + m2 + m3 + m4 + m5
    percentage = total / 5

    print("Total Marks =", total)
    print("Percentage =", percentage, "%")

    if percentage >= 90:
        print("Grade = A+")
    elif percentage >= 80:
        print("Grade = A")
    elif percentage >= 70:
        print("Grade = B")
    elif percentage >= 60:
        print("Grade = C")
    elif percentage >= 40:
        print("Grade = D")
    else:
        print("Grade = Fail")

calculate_grade()