arr=[
    ('Arsh', 'Fridge', 2, 10000.0),
    ('Vallabh', 'Stove', 3, 1500.0),
    ('Rishit', 'TV', 4, 2000.0),
    ('Afif', 'TV', 1, 500.0)
]

revenue=0
for i in range(0, 3):
    revenue=revenue+arr[i][3]
print("Total Revenue: ", revenue, "\n")

most_expensive_index=0
most_expensive=arr[0][3]
for i in range(0, 3):
    if(arr[i][3]>most_expensive):
        most_expensive=arr[i][3]
        most_expensive_index=i
print("Most Expensive Order [Name, Price]: ", arr[most_expensive_index][0], most_expensive, "\n")

print("Customers Spending More than $1000: ")
for i in range(0, 3):
    if(arr[i][3]>1000):
        print(arr[i])
print("\n")

qty_fridge=0
qty_stove=0
qty_TV=0
for i in range(0, 4):
    if(arr[i][1]=='Fridge'):
        qty_fridge=qty_fridge+arr[i][2]
    elif(arr[i][1]=='Stove'):
        qty_stove=qty_stove+arr[i][2]
    elif(arr[i][1]=='TV'):
        qty_TV=qty_TV+arr[i][2]
    else:
        print("Invalid Input")
print("Total Quantity of Fridges Sold: ", qty_fridge)
print("Total Quantity of Stoves Sold: ", qty_stove)
print("Total Quantity of TVs Sold: ", qty_TV)

best_selling='TV'
if(qty_fridge>qty_stove):
    best_selling='Fridge'
elif(qty_stove>qty_TV):
    best_selling='Stove'
print("\nBest Selling Product: ", best_selling)
