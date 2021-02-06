import pandas as pd


def _read_csv(filepath: str, col_name: str):
    """读取csv文件"""
    csv_data = pd.read_csv(filepath, encoding="GB18030")  # 读取训练数据
    train_data = []
    for item in list(csv_data[col_name]):
        train_data.append(list(item))
    return train_data
