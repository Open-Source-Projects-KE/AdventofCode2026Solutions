from collections import Counter

list1 = [int(x) for x in open("input.txt").read().split()]

count = Counter(list1)

most_common = count.most_common(3)

elements = [i[0] for i in most_common]

total = 1

for i in elements:
    total *= i

print(total)


# This is the solution to the second part of the problem which is just the reverse of the first solution

# from collections import Counter
#
# list1 = [int(x) for x in open("input.txt").read().split()]
#
# count = Counter(list1)
#
# least_common = count.most_common()[-3:]
#
# elements = [i[0] for i in least_common]
#
# total = 1
#
# for i in elements:
#     total *= i
#
# print(total)
