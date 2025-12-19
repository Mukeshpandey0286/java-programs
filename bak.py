x = input("enter a val :- ")

x = eval(x)

print(type(x))

mean = 0

for i in x:
    mean = i/3
print(mean)

var = 0

for i in x:
    var += ((i - mean) ** 2) /3

print(var)

std = pow(var, 0.5)
print(std)

z = []
for i in x:
    z.append(i - mean)/std
print(z)