"""
Descripttion: 一些通用的处理函数
version: 
Author: red-fox-yj
Date: 2021-05-11 10:01:12
LastEditTime: 2021-05-11 14:09:07
filename: utils.py
"""
# 解密
def decrypt_string(message: str):
    decode_result = ""

    # 将message转换为list
    message_list = message.split("|")
    message_list.remove("")  # 移除list中的空元素

    for i in message_list:
        type_ = i[:2]
        char_number = int(i[2:])
        if type_ == "00":
            char_number = int(char_number / 2 - 13)
            decode_result += chr(char_number)
        elif type_ == "01":
            char_number = char_number + 23
            decode_result += chr(char_number)
        else:
            char_number = char_number
            decode_result += str(char_number)

    return decode_result