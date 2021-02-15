import pandas as pd
import numpy as np


def _read_csv(filepath: str, col_name: str):
    """读取csv文件"""
    csv_data = pd.read_csv(filepath, encoding="GB18030")  # 读取训练数据
    train_data = []
    for item in list(csv_data[col_name]):
        train_data.append(item.split("┋"))
    return train_data


def _generate_data(index: list):
    """生成训练数据"""
    train_data = []
    # 生成初始样本数据
    for i in range(len(index)):
        train_data.append([0] * 16)
    # 导入样本数据
    for i in range(len(index)):
        for item in index[i]:
            train_data[i][int(item)] = 1
    return train_data


training_data = np.array(
    _generate_data(_read_csv("samples\\青年组礼物喜好度调查.csv", "您希望收到的礼物（多选）"))
)
np.savetxt("ooooo.csv", training_data, delimiter=",")