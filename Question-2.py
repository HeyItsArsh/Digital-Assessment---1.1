arr=[
    ('Sunday', 45, 49, 100),
    ('Monday', 30, 60, 120),
    ('Tuesday', 24, 50, 90),
    ('Wednesday', 25, 53, 100),
    ('Thursday', 32, 47, 80),
    ('Friday', 34, 45, 90),
    ('Saturday', 37, 50, 110)
]

hottest_index=0
hottest=arr[0][1]
for i in range(0, 7):
    if(arr[i][1]>hottest):
        hottest_index=i
print("Hottest Day (Day, Temperature): ", arr[hottest_index][0], arr[hottest_index][1])

coldest_index = 0
coldest = arr[0][1]
for i in range(0, 7):
    if arr[i][1] < coldest:
        coldest = arr[i][1]
        coldest_index = i

print("\nColdest Day (Day, Temperature):", arr[coldest_index][0], arr[coldest_index][1])

tot=0
for i in range(0, 7):
    tot=tot+arr[i][1]
avg=tot/7
print("\nAverage Temperature: ", avg)

count=0
for i in range(0, 7):
    if(arr[i][3]>=100):
        count=count+1
print("\nNumber of Rainy Days (Rainfall More than or Equal to 100 cm): ", count)

print("\nThe Heat Wave Days are: ")
for i in range(0, 7):
    if(arr[i][1]>40):
        print(arr[i][0])

print("\nData Sorted in Ascending Order by Rainfall: ")
for i in range(0, 7):
    for j in range(0, 7):
        if(arr[i][3]<arr[j][3]):
            temp=arr[i]
            arr[i]=arr[j]
            arr[j]=temp
print(arr)
