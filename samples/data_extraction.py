import numpy as np
import pandas as pd

import os
import sys

current_dir = os.getcwd()  # obtain work dir
sys.path.append(current_dir)  # add work dir to sys path

from constant import label_list


def B(filepath: str, col_list: list, n_input: int, n_output: int):
    """完成模型B的数据提取工作"""
    temp = B_extract_csv(
        "samples\model-B\礼物好感度调查.csv",
        ["您的爱好（可多选）", "您喜欢的颜色（至少选择一个，至多选择三个）", "您的性别", "您希望收到的礼物（可多选)"],
    )
    training_data = np.array(B_generate_data(temp, n_input, n_output))
    np.savetxt("samples\model-B\B-data.csv", training_data, delimiter=",", fmt="%d")
    print("B done!")


def B_extract_csv(filepath: str, col_list: list):
    """从CSV中提取数据到编号二维list"""
    csv_data = pd.read_csv(filepath, encoding="GB18030")  # 读取训练数据
    temp_1 = csv_data[col_list].values.tolist()
    temp_4 = []
    for item in temp_1:
        temp_2 = ("┋".join(item)).split("┋")
        temp_3 = []
        for jtem in temp_2:
            temp_3.append(label_list[jtem])
        temp_4.append(temp_3)
    print("B_extract_csv done!")
    return temp_4


def B_generate_data(temp_4: list, n_input: int, n_output: int):
    """从编号二维list中生成训练矩阵,并保存为CSV"""
    training_data = []
    for k in range(len(temp_4)):
        training_data.append([0] * (n_input + n_output))
    for i in range(len(temp_4)):
        for item in temp_4[i]:
            training_data[i][item] = 1
    print("B_generate_data done!")
    return training_data


def main(model_name: str):
    """统一入口"""
    if model_name == "A":
        pass
    elif model_name == "B":
        B(
            "samples\model-B\礼物好感度调查.csv",
            ["您的爱好（可多选）", "您喜欢的颜色（至少选择一个，至多选择三个）", "您的性别", "您希望收到的礼物（可多选)"],
            22,
            16,
        )
    pass


main("B")