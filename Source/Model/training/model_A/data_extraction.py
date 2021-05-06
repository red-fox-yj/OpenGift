import numpy as np
import pandas as pd
import os
import sys

current_dir = os.getcwd()  # obtain work dir
sys.path.append(current_dir)  # add work dir to sys path

from constant import (
    A_label_list,
    num_output_neurons,
)


def A(
    filepath: str,
    col_name: str,
):
    """完成模型A的数据提取工作"""
    # 读取CSV到二维编号列表
    temp = A_extract_csv(filepath, col_name)
    # 根据二维编号列表激活单元
    # 训练数据
    train_data = np.array(A_generate_data(temp))
    # 测试数据
    # 保存训练集数据
    np.savetxt(
        "samples\model-A\A-train-data.csv",
        train_data,
        delimiter=",",
        fmt="%d",
    )
    print("A done!")


def A_extract_csv(filepath: str, col_name: str):
    """从CSV中提取数据到：编号二维list"""
    csv_data = pd.read_csv(filepath, encoding="GB18030")  # 读取训练数据
    temp_1 = csv_data[col_name].values
    temp_4 = []
    for item in temp_1:
        temp_2 = item.split("┋")
        temp_3 = []
        for jtem in temp_2:
            temp_3.append(A_label_list[jtem])
        temp_4.append(temp_3)
    print("A_extract_csv done!")
    return temp_4


def A_generate_data(temp: list):
    """从编号二维list中激活生成：输入输出单元"""
    training_data = []
    for k in range(len(temp)):
        training_data.append([0] * num_output_neurons)
    for i in range(len(temp)):
        for item in temp[i]:
            training_data[i][item] = 1
    print("A_generate_data done!")
    return training_data


# 提取CSV生成模型A的训练数据
# A
A("samples\model-A\送礼习惯调查.csv", "你觉得自己的送礼习惯是什么（至少选择两项）")
