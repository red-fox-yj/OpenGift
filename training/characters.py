import numpy as np
from rbm import RBM
import numpy as np
import pandas as pd
from data import _generate_data, _read_csv
import os
import sys
from datetime import datetime


def _character(expect_gifts: list, r: RBM):
    """刻画人物形象"""
    user = np.array([expect_gifts])
    return list(r.run_visible(user)[0])


def _read_model(model_path: str):
    """读取模型"""
    model = np.loadtxt(open(model_path, "rb"), delimiter=",", skiprows=0)
    return model


def _characters(model_path: str):
    """刻画人物形象"""
    r = RBM(num_visible=16, num_hidden=13)
    r.weights = _read_model(model_path)
    training_data = _generate_data(_read_csv("samples\\青年组礼物喜好度调查.csv", "您希望收到的礼物（多选）"))
    temp = []
    for item in training_data:
        temp.append(_character(item, r))
    now = datetime.now().strftime("%Y%m%d%H%M%S")
    np.savetxt("characters/" + now + ".csv", np.array(temp), delimiter=",")
