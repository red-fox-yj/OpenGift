# a = [128, 64, 32, 16, 8, 4, 2, 1]


# def _and(ip: str, web: str):
#     """二进制数与运算"""
#     result = ""
#     for i in range(32):
#         if ip[i] == "1" and web[i] == "1":
#             result += "1"
#         else:
#             result += "0"
#     return result


# def _ten_to_two(data: str):
#     """十进制转二进制入口"""
#     temp = data.split(".")
#     result = ""
#     for item in temp:
#         result += _reslove(int(item))
#     return result


# def _reslove(data: int):
#     """十进制转二进制"""
#     temp_result = [
#         "0",
#         "0",
#         "0",
#         "0",
#         "0",
#         "0",
#         "0",
#         "0",
#     ]
#     temp_data = data
#     for i in range(len(a)):
#         if a[i] > temp_data:
#             pass
#         else:
#             temp_data = temp_data - a[i]
#             temp_result[i] = "1"
#             if temp_data == 0:
#                 break
#     result = ""
#     for item in temp_result:
#         result += item
#     return result


# def _two_to_ten(data: str):
#     p = 8
#     num = 0
#     result = ""
#     for i in range(32):
#         p -= 1
#         if data[i] == "1":
#             num += 2 ** p
#         if p == 0:
#             result += str(num) + "."
#             p = 8
#             num = 0
#     return result


# def main():
#     data = input()
#     result = "0"
#     temp = data.split(" ")
#     ip1 = temp[0]
#     ip2 = temp[1]
#     web = temp[2]
#     answer = _and(_ten_to_two(ip1), _ten_to_two(web))
#     if answer == _and(_ten_to_two(ip2), _ten_to_two(web)):
#         result = "1"
#     print(result + " " + _two_to_ten(answer)[:-1])


# main()


def _ten_to_r(data: str, r):
    """十进制转r进制(除k取余数法)"""
    data_int = int(data)
    result = ""
    while data_int != 0:
        result = str(int(data_int % r)) + result
        data_int = int(data_int / r)
    return result


def main():
    """统一入口"""
    data = "500"
    temp_result = []
    for i in range(2, 17):
        temp = _ten_to_r(data, i)
        if _judge_circle(temp):
            temp_result.append(i)
            print(i)
        else:
            pass
    if temp_result == []:
        print(-1)


def _judge_circle(data: str):
    """判断回文串"""
    head = 0
    tail = len(data) - 1
    result = True
    while head < tail:
        if data[head] != data[tail]:
            result = False
            break
        else:
            head += 1
            tail -= 1
    return result


# main()
print(4 * [(4 * [0])])
