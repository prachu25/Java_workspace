file_path = "/data/stud.txt"

name = input("Enter student name: ")

# store student name
with open(file_path, "a") as file:
    file.write(name + "\n")

choice = input("Do you want to see all student names? (y/n): ")

if choice.lower()  == "y":

    with open(file_path, "r") as file:
        for s in file:
            print(s.strip())


else:
    print("Thank You!")