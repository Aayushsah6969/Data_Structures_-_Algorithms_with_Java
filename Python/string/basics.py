name = "Aayush"
print(name)
print(name[0])
print(name[1])
print(name[-1])
print(name[0:6])
print(len(name))

print("----------String methods----------")
print(name.upper())
print(name.lower())
print(name.strip())
print(name.replace("Aayush", "Aayush Kumar"))
print(name.split("u"))


print("----------String methods----------")

sentence = "Python is powerful"

print(sentence.startswith("Python"))  # True
print(sentence.endswith("powerful"))  # True
print(sentence.find("is"))            # 7
print(sentence.count("o"))            # 2

print("----------f-string----------")

name = "Aayush"
age = 25
print(f"My name is {name} and I am {age} years old. and i have ${age * 2} money")
