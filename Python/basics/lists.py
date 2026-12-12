employees = ["Rahul", "Priya", "Aman", "Sneha"]

print(employees[0])    # Rahul
print(employees[-1])   # Sneha
print(employees[1:3])  # ['Priya', 'Aman']


employees.append("Neha")
employees.insert(1, "Karan")
print(employees)

employees.remove("Priya")
employees.pop()

print(employees)

print("----------Sorting Lists----------")
salaries = [50000, 30000, 65000, 45000]

salaries.sort()
print(salaries)
# [30000, 45000, 50000, 65000]

salaries.sort(reverse=True)
print(salaries)
# [65000, 50000, 45000, 30000]

salaries = [50000, 30000, 65000]

new_list = sorted(salaries)