def calculate_grade(marks, total_marks):
    percentage = (marks / total_marks) * 100

    if percentage >= 90:
        grade = "A+"
    elif percentage >= 80:
        grade = "A"
    elif percentage >= 70:
        grade = "B"
    elif percentage >= 60:
        grade = "C"
    elif percentage >= 50:
        grade = "D"
    elif percentage >= 40:
        grade = "E"
    else:
        grade = "F (Fail)"

    return percentage, grade


obtained = float(input("Enter obtained marks: "))
total = float(input("Enter total marks: "))

percent, result_grade = calculate_grade(obtained, total)


print(f"\nPercentage: {percent:.2f}%")
print(f"Grade: {result_grade}")