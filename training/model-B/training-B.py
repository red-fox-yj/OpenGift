import pandas as pd
import datetime
from training.BPNN import nn_model, predict


if __name__ == "__main__":
    # 读取数据
    data_set = pd.read_csv("samples/model-B/B-data.csv", header=None)

    # 第1种取数据方法：
    X = data_set.iloc[:, 0:22].values.T  # 前二十二列是特征，T表示转置
    Y = data_set.iloc[:, 22:].values.T  # 后十六列是标签

    Y = Y.astype("uint8")

    # 开始训练
    start_time = datetime.datetime.now()
    # 输入20个节点，隐层20个节点，输出16个节点，迭代200000次
    parameters = nn_model(
        X, Y, n_h=20, n_input=22, n_output=16, num_iterations=200000, print_cost=True
    )
    end_time = datetime.datetime.now()
    print(
        "用时："
        + str((end_time - start_time).seconds)
        + "s"
        + str(round((end_time - start_time).microseconds / 1000))
        + "ms"
    )

    # 对模型进行测试
    data_test = pd.read_csv("samples/gift_test.csv", header=None)
    x_test = data_test.iloc[:, 0:13].values.T
    y_test = data_test.iloc[:, 13:].values.T
    y_test = y_test.astype("uint8")

    result = predict(parameters, x_test, y_test)
