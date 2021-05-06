import sys
import os

sys.path.append(os.getcwd())  # 当前项目的根目录加入搜索路径中
from training.model_A.A_training import _train_RBM_simplified
from training.model_B.B3_training import _train_BPNN
from utils.utils import save_model_params

w1, b1, w2, b2 = _train_BPNN()
w, a, b = _train_RBM_simplified()
parameters = {"w1": w1, "b1": b1, "w2": w2, "b2": b2, "w": w, "a": a, "b": b}
save_model_params(parameters, "models/combination/")
