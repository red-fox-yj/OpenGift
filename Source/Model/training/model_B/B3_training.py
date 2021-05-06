import pandas as pd
import datetime

from .BPNN import nn_model, predict
from utils.utils import save_model_params, write_csv


def _train_BPNN():
    # 读取数据
    data_train = pd.read_csv("samples/model-B/model-B3/B3-train-data.csv", header=None)

    X = data_train.iloc[:, 0:25].values.T  # 前25列是特征，T表示转置
    Y = data_train.iloc[:, 25:].values.T  # 后面几列是标签

    Y = Y.astype("uint8")

    # 开始训练
    start_time = datetime.datetime.now()
    # 初始化参数
    num_hide_layer = 1
    num_hide = 20
    num_input = 25
    num_output = 16
    num_iterations = 160000
    mlearning_rate = 1
    # 开始训练
    parameters = nn_model(
        X,
        Y,
        n_h=num_hide,
        n_input=num_input,
        n_output=num_output,
        n_iterations=num_iterations,
        learning_rate=mlearning_rate,
    )
    end_time = datetime.datetime.now()
    time = (
        str((end_time - start_time).seconds)
        + "s"
        + str(round((end_time - start_time).microseconds / 1000))
        + "ms"
    )
    # 矩阵转二维列表便于输出保存
    for item in parameters:
        parameters[item] = parameters[item].tolist()
    # 保存模型参数
    save_model_params(parameters, "models/model-B/")

    # 对训练得到的模型进行测试
    data_test = pd.read_csv("samples/model-B/model-B3/B3-test-data.csv", header=None)
    x_test = data_test.iloc[:, 0:25].values.T
    y_test = data_test.iloc[:, 25:].values
    y_test = y_test.astype("uint8")
    result = predict(parameters, x_test, y_test)
    addRow = [
        num_hide_layer,
        num_input,
        num_hide,
        num_output,
        num_iterations,
        mlearning_rate,
        "y=0.8*x",
        time,
    ]
    write_csv(addRow + result, "models/BP参数调整记录.csv")
    return parameters["w1"], parameters["b1"], parameters["w2"], parameters["b2"]
