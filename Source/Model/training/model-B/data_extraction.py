import numpy as np
import pandas as pd
import os
import sys

current_dir = os.getcwd()  # obtain work dir
sys.path.append(current_dir)  # add work dir to sys path

from constant import (
    B1_label_list,
    B2_label_list,
    B3_label_list,
    B1_num_input_neurons,
    B2_num_input_neurons,
    B3_num_input_neurons,
    num_output_neurons,
)


def B(
    filepath: str,
    symbol: str,
    col_list: list,
    train_divide_test: int,
):
    """完成模型B的数据提取工作"""
    # 读取CSV到二维编号列表
    temp = B_extract_csv(filepath, col_list, symbol)
    # 根据二维编号列表激活单元
    # 训练数据
    train_data = np.array(B_generate_data(temp, symbol)[:train_divide_test])
    # 测试数据
    test_data = np.array(B_generate_data(temp, symbol)[train_divide_test:])
    # 保存训练集和测试集数据
    np.savetxt(
        f"samples\model-B\model-B{symbol}\B" + symbol + "-train-data.csv",
        train_data,
        delimiter=",",
        fmt="%d",
    )
    np.savetxt(
        f"samples\model-B\model-B{symbol}\B" + symbol + "-test-data.csv",
        test_data,
        delimiter=",",
        fmt="%d",
    )
    print(f"B{symbol} done!")


def B_extract_csv(filepath: str, col_list: list, symbol: str):
    """从CSV中提取数据到：编号二维list"""
    csv_data = pd.read_csv(filepath, encoding="GB18030")  # 读取训练数据
    temp_1 = csv_data[col_list].values.tolist()
    temp_4 = []
    label_list = []
    if symbol == "1":
        label_list = B1_label_list
    elif symbol == "2":
        label_list = B2_label_list
    elif symbol == "3":
        label_list = B3_label_list
    for item in temp_1:
        temp_2 = ("┋".join(item)).split("┋")
        temp_3 = []
        for jtem in temp_2:
            temp_3.append(label_list[jtem])
        temp_4.append(temp_3)
    print(f"B{symbol}_extract_csv done!")
    return temp_4


def B_generate_data(temp_4: list, symbol: str):
    """从编号二维list中激活生成：输入输出单元"""
    training_data = []
    num_input_neurons = 0
    if symbol == "1":
        num_input_neurons = B1_num_input_neurons
    elif symbol == "2":
        num_input_neurons = B2_num_input_neurons
    elif symbol == "3":
        num_input_neurons = B3_num_input_neurons
    for k in range(len(temp_4)):
        training_data.append([0] * (num_input_neurons + num_output_neurons))
    for i in range(len(temp_4)):
        for item in temp_4[i]:
            training_data[i][item] = 1
    print(f"B{symbol}_generate_data done!")
    return training_data


# 提取CSV生成模型B的训练和测试数据
# B1
B(
    "samples\model-B\礼物喜好度调查.csv",
    "1",
    ["您的性别", "您的年龄段", "您的爱好（可多选）", "您希望收到的礼物（可多选)"],
    450,
)

# B2
B(
    "samples\model-B\礼物喜好度调查.csv",
    "2",
    ["您的性别", "您的年龄段", "您喜欢的颜色（至少选择一个，至多选择三个）", "您希望收到的礼物（可多选)"],
    450,
)

# B3
B(
    "samples\model-B\礼物喜好度调查.csv",
    "3",
    ["您的性别", "您的年龄段", "您的爱好（可多选）", "您喜欢的颜色（至少选择一个，至多选择三个）", "您希望收到的礼物（可多选)"],
    450,
)
