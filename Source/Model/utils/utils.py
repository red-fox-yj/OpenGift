import os
import sys

current_dir = os.getcwd()  # obtain work dir
sys.path.append(current_dir)  # add work dir to sys path

from constant import gift_list
import csv
import json
import time


def print_intuitive(predict, real):
    """提供更为直观的对比输出"""
    # 结果的维度
    n_rows = predict.shape[0]
    n_cols = predict.shape[1]
    for i in range(n_rows):
        temp_predict_dict = {}
        temp_real_list = []
        for j in range(n_cols):
            if predict[i][j] != 0:
                temp_predict_dict[gift_list[j]] = round(predict[i][j], 2)
            if real[i][j] == 1:
                temp_real_list.append(gift_list[j])
        temp_predict_dict = sorted(
            temp_predict_dict.items(), key=lambda x: x[1], reverse=True
        )
        print("预测值：" + str(temp_predict_dict) + "<->真实值：" + "|".join(temp_real_list))


def write_csv(aRow: list, filepath: str):
    """追加行"""
    with open(filepath, "a+", newline="\n") as f:
        csv_write = csv.writer(f)
        csv_write.writerow(aRow)


def save_model_B(data):
    """Writing JSON data"""
    now = time.strftime("%Y%m%d%H%M%S", time.localtime())
    with open("models/model-B/" + now + ".json", "w") as f:
        json.dump(data, f)
