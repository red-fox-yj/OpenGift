import os
import sys

current_dir = os.getcwd()  # obtain work dir
sys.path.append(current_dir)  # add work dir to sys path

from Source.Pc.constant import gift_list


def print_intuitive(predict, real):
    """提供更为直观的对比输出"""
    # 结果的维度
    n_rows = predict.shape[0]
    n_cols = predict.shape[1]
    for i in range(n_rows):
        temp_predict = []
        temp_real = []
        for j in range(len(gift_list)):
            if predict[i][j] == 1:
                temp_predict.append(gift_list[j])
            if real[i][j] == 1:
                temp_real.append(gift_list[j])
        print("|".join(temp_predict) + "<->" + "|".join(temp_real))