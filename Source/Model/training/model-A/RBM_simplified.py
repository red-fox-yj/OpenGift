from __future__ import print_function
import numpy as np


class RBM_simplified:
    def __init__(self, num_visible, num_hidden):
        self.num_hidden = num_hidden
        self.num_visible = num_visible
        self.debug_print = True

        # 初始化一个权值矩阵，维数(num_visible , num_hidden)，使用
        # 一个在-sqrt(6./ (num_hidden + num_visible))和sqrt(6./ (num_hidden + num_visible))之间
        # 的均匀分布。我们可以用适当的值乘以区间来改变标准差。
        # 在这里，我们用均值0和标准差0.1初始化权重。
        # Reference:理解训练深度前馈的困难
        np_rng = np.random.RandomState(1234)

        self.weights = np.asarray(
            np_rng.uniform(
                low=-0.1 * np.sqrt(6.0 / (num_hidden + num_visible)),
                high=0.1 * np.sqrt(6.0 / (num_hidden + num_visible)),
                size=(num_visible, num_hidden),
            )
        )

        # 可见层到隐藏层的偏置,初始时全为0
        self.a = np.zeros((1, num_hidden))
        # 隐藏层到可见层的偏置,初始时全为0
        self.b = np.zeros((1, num_visible))

    def train(self, data, max_epochs=1000, learning_rate=0.1):
        """
        Train the machine.

        Parameters
        ----------
        data: 一个矩阵，其中每一行都是由可见单位的状态组成的训练示例.
        """

        num_examples = data.shape[0]

        for epoch in range(max_epochs):
            # 固定到隐藏单元中的数据和样本。
            # （这是“正CD阶段”，又称现实阶段）
            # 计算隐藏单元关于可见单元的激活能量
            pos_hidden_activations = np.dot(data, self.weights) + self.a
            # 计算隐藏单元关于可见单元的激活概率（已知可见单元情况下隐藏单元的概率分布）
            pos_hidden_probs = self._logistic(pos_hidden_activations)
            # 根据激活概率从均匀分布中采样
            pos_hidden_states = pos_hidden_probs > np.random.rand(
                num_examples, self.num_hidden
            )
            # Note that we're using the activation *probabilities* of the hidden states, not the hidden states
            # themselves, when computing associations. We could also use the states; see section 3 of Hinton's
            # "A Practical Guide to Training Restricted Boltzmann Machines" for more.
            # 对比散度更新权重规则
            pos_associations_weights = np.dot(data.T, pos_hidden_probs)
            pos_associations_a = np.dot(np.ones((1, num_examples)), pos_hidden_probs)
            pos_associations_b = np.dot(np.ones((1, num_examples)), data)

            # 重建可见单位，并从隐藏单位再次采样。
            # (这是“消极CD阶段”，又名白日梦阶段)
            # 计算可见单元关于隐藏单元的激活能量
            neg_visible_activations = np.dot(pos_hidden_states, self.weights.T) + self.b
            # 计算可见单元关于隐藏单元的激活概率（已知隐藏单元情况下可见单元的概率分布）
            neg_visible_probs = self._logistic(neg_visible_activations)
            # 计算隐藏单元关于可见单元的激活能量
            neg_hidden_activations = np.dot(neg_visible_probs, self.weights) + self.a
            # 计算隐藏单元关于可见单元的激活概率（已知可见单元情况下隐藏单元的概率分布）
            neg_hidden_probs = self._logistic(neg_hidden_activations)

            # Note, again, that we're using the activation *probabilities* when computing associations, not the states
            # themselves.
            # 对比散度更新权重规则
            neg_associations_weights = np.dot(neg_visible_probs.T, neg_hidden_probs)
            neg_associations_a = np.dot(np.ones((1, num_examples)), neg_hidden_probs)
            neg_associations_b = np.dot(np.ones((1, num_examples)), neg_visible_probs)

            # 对比散度更新权重规则
            self.weights += learning_rate * (
                (pos_associations_weights - neg_associations_weights) / num_examples
            )
            self.a += learning_rate * (
                (pos_associations_a - neg_associations_a) / num_examples
            )
            self.b += learning_rate * (
                (pos_associations_b - neg_associations_b) / num_examples
            )

            # print("RBM_simplified Epoch %s: error is %s" % (epoch, "null"))

    def run_visible(self, data):
        """
        Assuming the RBM has been trained (so that weights for the network have been learned),
        run the network on a set of visible units, to get a sample of the hidden units.

        Parameters
        ----------
        data: A matrix where each row consists of the states of the visible units.

        Returns
        -------
        hidden_states: A matrix where each row consists of the hidden units activated from the visible
        units in the data matrix passed in.
        """

        num_examples = data.shape[0]
        # Create a matrix, where each row is to be the hidden units
        # sampled from a training example.
        hidden_states = np.ones((num_examples, self.num_hidden))

        # Calculate the activations of the hidden units.
        hidden_activations = np.dot(data, self.weights) + self.a
        # Calculate the probabilities of turning the hidden units on.
        hidden_probs = self._logistic(hidden_activations)
        # Turn the hidden units on with their specified probabilities.
        hidden_states[:, :] = hidden_probs > np.random.rand(
            num_examples, self.num_hidden
        )
        return hidden_states

    # TODO: Remove the code duplication between this method and `run_visible`?
    def run_hidden(self, data):
        """
        Assuming the RBM has been trained (so that weights for the network have been learned),
        run the network on a set of hidden units, to get a sample of the visible units.

        Parameters
        ----------
        data: A matrix where each row consists of the states of the hidden units.

        Returns
        -------
        visible_states: A matrix where each row consists of the visible units activated from the hidden
        units in the data matrix passed in.
        """

        num_examples = data.shape[0]

        # Create a matrix, where each row is to be the visible units
        # sampled from a training example.
        visible_states = np.ones((num_examples, self.num_visible))

        # Calculate the activations of the visible units.
        visible_activations = np.dot(data, self.weights.T) + self.b
        # Calculate the probabilities of turning the visible units on.
        visible_probs = self._logistic(visible_activations)
        # Turn the visible units on with their specified probabilities.
        visible_states[:, :] = visible_probs > np.random.rand(
            num_examples, self.num_visible
        )
        return visible_states

    # def daydream(self, num_samples):
    #     """
    #     随机初始化可见单位一次，并开始运行交替吉布斯采样步骤
    #     (每一步都包含更新所有隐藏单元，然后更新所有可见单元)，
    #     在每个步骤中抽取可见单元的样本。
    #     注意，我们只初始化网络*一次*，所以这些样本是相关的。

    #     Returns
    #     -------
    #     samples: A matrix, where each row is a sample of the visible units produced while the network was
    #     daydreaming.
    #     """

    #     # Create a matrix, where each row is to be a sample of of the visible units
    #     # (with an extra bias unit), initialized to all ones.
    #     samples = np.ones((num_samples, self.num_visible + 1))

    #     # Take the first sample from a uniform distribution.
    #     samples[0, 1:] = np.random.rand(self.num_visible)

    #     # Start the alternating Gibbs sampling.
    #     # Note that we keep the hidden units binary states, but leave the
    #     # visible units as real probabilities. See section 3 of Hinton's
    #     # "A Practical Guide to Training Restricted Boltzmann Machines"
    #     # for more on why.
    #     for i in range(1, num_samples):
    #         visible = samples[i - 1, :]

    #         # Calculate the activations of the hidden units.
    #         hidden_activations = np.dot(visible, self.weights)
    #         # Calculate the probabilities of turning the hidden units on.
    #         hidden_probs = self._logistic(hidden_activations)
    #         # Turn the hidden units on with their specified probabilities.
    #         hidden_states = hidden_probs > np.random.rand(self.num_hidden + 1)
    #         # Always fix the bias unit to 1.
    #         hidden_states[0] = 1

    #         # Recalculate the probabilities that the visible units are on.
    #         visible_activations = np.dot(hidden_states, self.weights.T)
    #         visible_probs = self._logistic(visible_activations)
    #         visible_states = visible_probs > np.random.rand(self.num_visible + 1)
    #         samples[i, :] = visible_states

    #     # Ignore the bias units (the first column), since they're always set to 1.
    #     return samples[:, 1:]

    def _logistic(self, x):
        """激活函数"""
        return 1.0 / (1 + np.exp(-x))
