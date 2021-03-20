import pandas as pd
import datetime
from BPNN import nn_model, predict


if __name__ == "__main__":
    # 读取数据
    data_train = pd.read_csv("samples/model-B/model-B2/B2-train-data.csv", header=None)

    X = data_train.iloc[:, 0:13].values.T  # 前十三列是特征，T表示转置
    Y = data_train.iloc[:, 13:].values.T  # 后面几列是标签

    Y = Y.astype("uint8")

    # 开始训练
    start_time = datetime.datetime.now()
    # 输入13个节点，隐层12个节点，输出16个节点，迭代100000次
    parameters = nn_model(
        X, Y, n_h=12, n_input=13, n_output=16, num_iterations=100000, print_cost=True
    )
    end_time = datetime.datetime.now()
    print(
        "用时："
        + str((end_time - start_time).seconds)
        + "s"
        + str(round((end_time - start_time).microseconds / 1000))
        + "ms"
    )

    # 对训练得到的模型进行测试
    data_test = pd.read_csv("samples/model-B/model-B2/B2-test-data.csv", header=None)
    x_test = data_test.iloc[:, 0:13].values.T
    y_test = data_test.iloc[:, 13:].values.T
    y_test = y_test.astype("uint8")

    result = predict(parameters, x_test, y_test)
