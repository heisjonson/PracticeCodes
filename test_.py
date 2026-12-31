character = ['red', 'yellow', 'blue', 'orange']


guy_tuple = ('Kehinde', [80, 98, 79])
first_name, grades = guy_tuple
print(f'{first_name} {grades}')
for index, value in enumerate(character):
    print(f'{index} : {value}')
numbers = [17, 50, 23, 8, 10, 18]
print('\nCreating a bar chart from numbers:')
print(f'Index{"Values":>8}   Bar')
for index, values in enumerate(numbers):
    print(f'{index:>5}{values:>8}   {"X" * values}')
