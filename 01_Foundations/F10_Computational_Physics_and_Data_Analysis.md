---
module: "F10"
domain: "01_Foundations"
title: 计算物理与数据分析基础
node_count: 6
core_count: 4
branch_count: 0
interface_count: 2
tags:
  - foundations
  - computational-physics
  - numerical-methods
  - data-analysis
  - monte-carlo
  - statistics
---

# F10 · 计算物理与数据分析基础（Computational Physics & Data Analysis）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构建高能物理、凝聚态与宇宙学研究不可或缺的**数值计算与实验统计数据分析底座**：从 IEEE 754 浮点精度极限与数值微积分出发，经由稠密/稀疏数值线性代数、刚性与守恒结构常偏微分方程积分、快速傅里叶变换（FFT）与马尔可夫链蒙特卡洛（MCMC），进一步打通实验误差传播、最大似然/卡方统计推断以及可复现科研软件工程规范。此处若存在「伪懂」（如用非辛算法长时积分哈密顿系统却把数值耗散当成物理阻尼、忽视 MCMC 自关联时间直接按样本数计算误差棒、或把 $p$-value 误读为原假设为真的概率），会在大规模数值模拟与精密物理参数提取中产生根本性误判。

---

## 模块内部依赖图

```mermaid
flowchart LR
    F10_1["F10.1 浮点算术、数值微积分与根搜索"]
    F10_2["F10.2 数值线性代数与特征值问题"]
    F10_3["F10.3 常微分与偏微分方程数值解法"]
    F10_4["F10.4 FFT、谱方法与蒙特卡洛基础"]
    F10_5["F10.5 实验误差分析、数据拟合与统计检验"]
    F10_6["F10.6 科学计算工具与可复现实践"]

    F10_1 --> F10_2
    F10_1 --> F10_3
    F10_1 --> F10_4
    F10_1 --> F10_5
    F10_2 --> F10_3
    F10_2 --> F10_4
    F10_2 --> F10_5
    F10_3 --> F10_4
    F10_3 --> F10_6
    F10_5 --> F10_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **F10.1** | 浮点算术、数值微积分与根搜索 | `[核心必通]` | `F6.7`, `F7.5`, `F7.6` | `F4.1`, `F4.3`, `F10.2`, `F10.3`, `F10.4`, `F10.5` | 待测 | L3 |
| **F10.2** | 数值线性代数与特征值问题 | `[核心必通]` | `F7.4`, `F10.1` | `F4.2`, `F4.5`, `F5.4`, `F10.3`, `F10.4`, `F10.5`, `CM5.4`, `QP4.4` | 待测 | L3 |
| **F10.3** | 常微分与偏微分方程数值解法 | `[核心必通]` | `F10.1`, `F10.2` | `F4.3`, `F4.7`, `F10.4`, `F10.6`, `COS4.6`, `COS5.3`, `CM1.6`, `QP4.2` | 待测 | L3 |
| **F10.4** | 快速傅里叶变换（FFT）、谱方法与蒙特卡洛基础 | `[核心必通]` | `F10.1`, `F10.2`, `F10.3` | `F4.4`, `F5.4`, `F5.6`, `QCD4.1`, `QCD4.2`, `QCD6.4`, `CM3.1`, `CM5.4`, `QP4.3` | 待测 | L3 |
| **F10.5** | 实验误差分析、数据拟合与统计检验 | `[跨界接口]` | `F10.1`, `F10.2` | `F4.6`, `F10.6`, `QCD6.5`, `EW5.5`, `COS5.3`, `COS5.5` | 待测 | L2 |
| **F10.6** | 科学计算工具与可复现实践 | `[跨界接口]` | `F10.3`, `F10.5` | `F5.6`, `QCD4.2`, `QCD6.5`, `COS5.3`, `QP5.4` | 待测 | L2 |

---

## 节点详细档案

### F10.1 浮点算术、数值微积分与根搜索
- **分层**：`[核心必通]` | **前置依赖**：`F6.7`, `F7.5`, `F7.6` | **解锁下游**：`F4.1`, `F4.3`, `F10.2`, `F10.3`, `F10.4`, `F10.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- IEEE 754 浮点数表示（符号位、指数位、尾数位）、机器精度 $\epsilon_{\text{mach}}$（`float64` 约 $2.22\times 10^{-16}$）、上溢/下溢与非正规数（Subnormals）
- 舍入误差与数值稳定性：灾难性相消（Catastrophic cancellation）、代数等价重排（如求根公式有理化、Log-Sum-Exp 技巧）、Kahan 补偿求和
- 数值微分与外推：前向/中心差分的截断误差与舍入误差权衡（最优步长 $h_{\text{opt}} \sim \epsilon_{\text{mach}}^{1/3}$）、Richardson 外推与复步求导（Complex-step differentiation）
- 数值积分（Quadrature）：Newton-Cotes 规则、自适应 Simpson 法、正交多项式与 Gauss-Legendre / Gauss-Hermite / Gauss-Laguerre 求积、奇异积分变量替换（如 $\tanh$-$\sinh$ 求积）
- 插值与非线性求根：Lagrange/Runge 现象与 Chebyshev 节点、三次样条（Cubic splines）边界条件；二分法、割线法、Brent 法与多维 Newton-Raphson 收敛阶分析

#### 硬核自检判据
- **L2 判据**：面对任意数值微分或求积程序，能从步长与机器精度关系解释为何把有限差分步长缩到 $10^{-15}$ 反而导致精度崩溃；能用 Chebyshev 节点或分段样条解释并规避等距高阶多项式插值的 Runge 振荡。
- **L3 判据**：定量推导中心差分二阶导数的截断误差与舍入误差之和最小化条件，算出最优步长标度 $h_{\text{opt}} \sim \epsilon_{\text{mach}}^{1/4}$；独立证明 $n$ 点 Gauss-Legendre 求积对最高 $2n-1$ 次多项式精确成立（利用 Legendre 多项式正交性与带余除法）；证明一维单根附近 Newton-Raphson 的二阶收敛率以及重根退化为一阶收敛的机制。
- **L4 判据**：能为带端点数可积奇点或振荡核（如费曼参数积分或 Bessel 变换）设计高精度自适应变换求积与误差估计器，并系统控制多维病态非线性方程组中雅可比奇异点处的阻尼步长（Levenberg-Marquardt / 信赖域）。

#### 常见“伪懂陷阱”
1. **认为“步长越小，数值导数越精确”**：忽视浮点舍入误差按 $\epsilon_{\text{mach}}/h$（一阶导）或 $\epsilon_{\text{mach}}/h^2$（二阶导）放大，盲目取 $h=10^{-14}$ 会导致有效数字全部淹没在灾难性相消中。
2. **用高斯求积直接硬算非光滑或奇异被积函数**：Gauss 求积的高指数收敛依赖被积函数在复平面包含积分区间的 Bernstein 椭圆内解析；若被积函数有导数跳变或端点 $\sqrt{x}$ 奇点，收敛阶会骤降至代数阶，必须先做分段或变量替换消除奇异性。
3. **误以为 Newton-Raphson 一定比二分法快且安全**：在存在局部极值点或非凸区域时，未加回溯保护（Safeguarded Newton / Brent）的迭代步可能跳到无穷远或陷入极限环。

#### 经典教材与综述锚点
- Press, Teukolsky, Vetterling & Flannery, *Numerical Recipes: The Art of Scientific Computing*, Ch. 1, 3–5, 9
- Newman, *Computational Physics*, Ch. 4–6
- Trefethen, *Approximation Theory and Approximation Practice*

---

### F10.2 数值线性代数与特征值问题
- **分层**：`[核心必通]` | **前置依赖**：`F7.4`, `F10.1` | **解锁下游**：`F4.2`, `F4.5`, `F5.4`, `F10.3`, `F10.4`, `F10.5`, `CM5.4`, `QP4.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 矩阵分解核心族：部分主元 LU 分解、对称正定矩阵的 Cholesky 分解（$O(N^3/3)$ 半计算量与数值稳定性）、Householder QR 分解与奇异值分解（SVD）
- 条件数与病态系统：矩阵范数诱导的相对误差界 $\frac{\|\delta x\|}{\|x\|} \le \kappa(A)\frac{\|\delta b\|}{\|b\|}$、正规方程 $A^T A$ 平方化条件数灾难（$\kappa(A^T A) = \kappa(A)^2$）与 QR/SVD 最小二乘替代方案
- 稠密矩阵特征值算法：幂法、反幂法（Rayleigh 商加速）、Householder 三对角化与带位移 QR 迭代算法（复杂度与正交保持）
- 稀疏线性系统迭代求解：共轭梯度法（CG，针对对称正定矩阵）、GMRES 与 BiCGSTAB、预条件子（Jacobi / ILU / 多重网格思想）设计
- 大规模稀疏特征值问题：Krylov 子空间投影、Lanczos 算法（厄米矩阵三对角化与幽灵特征值问题）与 Arnoldi / 隐式重启动（IRAM）对角化

#### 硬核自检判据
- **L2 判据**：面对超定最小二乘问题或量子化学/紧束缚哈密顿量对角化，能立即判断何时应避免构造 $A^T A$、何时选用 Cholesky/QR/SVD，以及何时从 $O(N^3)$ 稠密对角化切换到 Lanczos 稀疏求解。
- **L3 判据**：手写基于条件数 $\kappa_2(A) = \sigma_{\max}/\sigma_{\min}$ 的线性方程微扰界证明；推导 $N$ 维对称正定系统中共轭梯度法（CG）在精确算术下至多 $N$ 步收敛的正交残差性质，并给出由 $\sqrt{\kappa}$ 决定的收敛速率上界；从 Krylov 子空间 $\mathcal{K}_m(A, v_1)$ 推导出三项递推的 Lanczos 关系及三对角投影矩阵 $T_m$。
- **L4 判据**：能诊断并解决有限精度算术下 Lanczos 向量的正交性丢失（全重正交化 / 选择性重正交化）与虚特征值（Spurious eigenvalues）问题，并针对病态格点 Dirac 算子或椭圆 PDE 离散矩阵构造高效预条件共轭梯度求解器。

#### 常见“伪懂陷阱”
1. **实际求解 $Ax=b$ 时先调用 `inv(A)` 再乘 $b$**：显式求逆不仅计算代价更高，而且丢失主元三角分解的后向稳定性保证，在近奇异矩阵上引入明显更大的残差误差。
2. **用高斯消去无条件数检查地解最小二乘正规方程**：当设计矩阵条件数 $\kappa(A)\sim 10^8$ 时，$A^T A$ 的条件数达到 $10^{16}$，在双精度下所有有效信息彻底归零，必须用 Householder QR 或 SVD 直接求解。
3. **直接把“残差很小 $\|Ax - b\| \ll 1$”等价于“解误差很小 $\|x - x_{\text{true}}\| \ll 1$”**：对于高条件数矩阵，$\|x - x_{\text{true}}\|$ 可被 $\kappa(A)$ 放大数个数量级。

#### 经典教材与综述锚点
- Trefethen & Bau, *Numerical Linear Algebra*
- Golub & Van Loan, *Matrix Computations*
- Press et al., *Numerical Recipes*, Ch. 2, 11

---

### F10.3 常微分与偏微分方程数值解法
- **分层**：`[核心必通]` | **前置依赖**：`F10.1`, `F10.2` | **解锁下游**：`F4.3`, `F4.7`, `F10.4`, `F10.6`, `COS4.6`, `COS5.3`, `CM1.6`, `QP4.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 显式与自适应 ODE 积分器：Euler 法、Runge-Kutta 家族（RK4）与嵌入式自适应步长控制（RK45 / Dormand-Prince）、局部截断误差与全局误差标度
- 刚性（Stiff）ODE 与隐式方法：绝对稳定域（Stability region）分析、后向欧拉法、Crank-Nicolson 与隐式 Runge-Kutta / BDF 方法、A-稳定性与 L-稳定性
- 保结构几何积分器：哈密顿系统的辛形式保持、Velocity Verlet / Leapfrog、高阶 Ruth-Forest 辛积分器与修正哈密顿量（Modified Hamiltonian）的长期能量有界性
- 偏微分方程（PDE）分类与有限差分/有限元基础：椭圆型（松弛法/多重网格）、抛物型（热传导 FTCS 与 Crank-Nicolson）、双曲型（迎风格式、Lax-Wendroff、守恒律有限体积法思想与有限元 Galerkin 弱形式）
- 数值稳定性核心理论：von Neumann 稳定性分析、Courant-Friedrichs-Lewy（CFL）因果锥条件与 Lax 等价性定理（相容性 + 稳定性 $\iff$ 收敛性）

#### 硬核自检判据
- **L2 判据**：面对多尺度反应网络、哈密顿分子动力学或波动方程模拟，能一眼识别刚性（Stiff）系统为何使 RK4 步长受限于最快衰减模式而非慢演化尺度，并能根据相空间守恒要求选择辛积分器而非高阶非辛 RK。
- **L3 判据**：用测试方程 $y' = \lambda y$ 独立推导显式 Euler、RK4 与隐式后向 Euler 的放大因子 $R(z)$（$z = h\lambda$）及实轴稳定区间；对 1D 平流方程 $u_t + c u_x = 0$（迎风格式与 FTCS 格式）和扩散方程做 von Neumann 傅里叶模稳定性分析，严格导出 CFL 条件 $|c|\Delta t / \Delta x \le 1$ 与 $\alpha \Delta t / \Delta x^2 \le 1/2$；验证 Stormer-Verlet 算法相流映射雅可比行列式严格为 $1$（保面积/辛性）。
- **L4 判据**：能用后向误差分析（Backward error analysis）解释辛积分器为何长期保持一个指数接近真实哈密顿量的影子哈密顿量 $\tilde{H}$，并能处理带激波的双曲守恒律（总变差不增 TVD / 限流器）或非线性椭圆 PDE 有限元离散的误差收敛阶验证。

#### 常见“伪懂陷阱”
1. **认为“四阶 RK4 比二阶蛙跳法（Leapfrog）长时积分更准”**：在行星轨道、分子动力学或 HMC 哈密顿演化中，RK4 存在系统性相空间体积收缩或能量单调漂移，而二阶辛积分器虽局部阶低却能在极长时间内保持能量有界振荡且保持时间反演对称性。
2. **只检查显式 PDE 格式的局部截断误差相容性，不查稳定性**：例如一维线性平流方程用空间中心差分加前向欧拉（FTCS），截断误差看似 $O(\Delta t + \Delta x^2)$，实则放大因子 $|G(k)|^2 = 1 + (c\frac{\Delta t}{\Delta x}\sin k\Delta x)^2 > 1$，对任意时间步长都**无条件不稳定**。
3. **忽视 Crank-Nicolson 在非光滑初值下的伪振荡**：Crank-Nicolson 虽是 A-稳定的，但不是 L-稳定的（高频极限 $R(-\infty) = -1$），遇到阶跃初值会产生不衰减的高频棋盘格振荡。

#### 经典教材与综述锚点
- Hairer, Lubich & Wanner, *Geometric Numerical Integration*, Ch. I, II, VI, IX
- LeVeque, *Finite Difference Methods for Ordinary and Partial Differential Equations*
- Press et al., *Numerical Recipes*, Ch. 17, 19–20

---

### F10.4 快速傅里叶变换（FFT）、谱方法与蒙特卡洛基础
- **分层**：`[核心必通]` | **前置依赖**：`F10.1`, `F10.2`, `F10.3` | **解锁下游**：`F4.4`, `F5.4`, `F5.6`, `QCD4.1`, `QCD4.2`, `QCD6.4`, `CM3.1`, `CM5.4`, `QP4.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 离散傅里叶变换（DFT）与 Cooley-Tukey FFT 分治算法：$O(N\log N)$ 复杂度、采样定理（Nyquist 频率）、频谱混叠（Aliasing）与窗函数（Hann/Hamming）频谱泄漏抑制
- 谱方法（Spectral methods）：周期区域傅里叶谱求导、非周期区域 Chebyshev 谱配置法、指数收敛率（谱精度）与卷积伪谱去混叠（$3/2$ 补零规则 / Orszag $2/3$ 规则）
- 伪随机数生成与基础抽样：Mersenne Twister / PCG 统计性质、反演抽样（Inverse transform sampling）、拒绝抽样（Rejection sampling）与重要性抽样（Importance sampling，VEGAS 自适应网格思想）
- 马尔可夫链蒙特卡洛（MCMC）：细致平衡条件（Detailed balance）、遍历性与各态历经性、Metropolis-Hastings 算法、热化（Burn-in / Thermalization）
- MCMC 误差与收敛诊断：自关联函数 $C(t)$、积分自关联时间 $\tau_{\text{int}}$ 对有效样本数 $N_{\text{eff}} = N / (2\tau_{\text{int}})$ 的修正、Binning（分块）与 Jackknife / Bootstrap 重抽样误差估计

#### 硬核自检判据
- **L2 判据**：能准确把离散数组下标映射到物理频率（含 `fftshift` 与 Nyquist 频率处实信号对称性），并能从 MCMC 观测量时序曲线中识别热化未完成、临界慢化（Critical slowing down）与严重低估误差棒的风险。
- **L3 判据**：手推 2 的幂次 Cooley-Tukey 基-2 FFT 蝶形分解及其 $O(N\log_2 N)$ 运算量递推；验证 Metropolis-Hastings 接受率 $\alpha(x\to x') = \min\left(1, \frac{\pi(x')q(x'\to x)}{\pi(x)q(x\to x')}\right)$ 严格满足细致平衡条件；从方差展开导出关联样本均值方差的修正公式 $\text{Var}(\bar{O}) \approx \frac{2\tau_{\text{int}}}{N}\text{Var}(O)$ 并实现分块误差饱和检验。
- **L4 判据**：能解释非线性的伪谱 PDE 中二次乘积项 $u^2$ 为何触发高频模态折叠混叠并严格证明 $2/3$ 去混叠法则；针对强多峰或临界点附近系统设计团簇算法（Wolff/Swendsen-Wang）、回火（Parallel tempering）或基于梯度的 HMC 加速策略。

#### 常见“伪懂陷阱”
1. **直接对关联的 MCMC 样本套用 $\sigma / \sqrt{N}$ 报告误差**：当 $\tau_{\text{int}} \gg 1$ 时（例如 Ising 相变或格点 QCD 小夸克质量区），天真标准误可低估真实统计不确定度达一个数量级以上；必须计算 $\tau_{\text{int}}$ 或使用足够宽块长的 Binning + Jackknife/Bootstrap。
2. **混淆连续傅里叶变换与 DFT 的归一化与正负频率布局**：忘记乘以物理步长 $\Delta x$ 或 $\Delta t$、或者在伪谱法求奇数阶导数时漏掉 Nyquist 频率分量置零，导致实数场出现虚部污染。
3. **认为 Metropolis 算法必须满足“细致平衡”才是平稳分布唯一必要条件**：细致平衡只是保证目标分布平稳的**充分条件**而非必要条件（如确定性扫描更新或不可逆/Lifted MCMC 只满足全局平衡 Global balance 同样合法）。

#### 经典教材与综述锚点
- Trefethen, *Spectral Methods in MATLAB*
- Press et al., *Numerical Recipes*, Ch. 7, 12–13
- Krauth, *Statistical Mechanics: Algorithms and Computations*
- Sokal, *Monte Carlo Methods in Statistical Mechanics: Foundations and New Algorithms*

---

### F10.5 实验误差分析、数据拟合与统计检验
- **分层**：`[跨界接口]` | **前置依赖**：`F10.1`, `F10.2` | **解锁下游**：`F4.6`, `F10.6`, `QCD6.5`, `EW5.5`, `COS5.3`, `COS5.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 误差分类与传播：统计误差 vs 系统误差（及二者关联处理）、一阶协方差误差传播公式 $\Sigma_f = J \Sigma_x J^T$、非线性映射下的误差不对称与 Monte Carlo 误差传播
- 参数估计方法：最大似然估计（MLE，含未分箱 Unbinned 与分箱 Poisson 似然）、最小二乘法（OLS 与广义协方差加权 GLS）
- $\chi^2$ 拟合与拟合优度：自由度（$\text{dof} = N - p$）、约化卡方 $\chi^2/\text{dof}$ 的统计涨落区间、参数误差椭圆与轮廓似然（$\Delta \chi^2 = 1, \Delta(-2\ln\mathcal{L}) = 1$）
- 假设检验与统计陷阱：Neyman-Pearson 引理与似然比检验、第一类/第二类错误、$p$-value 的精确定义与误读（非 $P(H_0|\text{data})$）、Look-Elsewhere Effect（多重比较校正）与实验盲分析（Blinding）原则

#### 硬核自检判据
- **L2 判据**：能清晰区分“$\chi^2/\text{dof} \gg 1$”（模型失配或误差低估）与“$\chi^2/\text{dof} \ll 1$”（误差高估或数据存在正相关未计入）；能指出把 $5\sigma$ 局域显著度当成全局显著度时忽略 Look-Elsewhere Effect 的严重后果。
- **L3 判据**：推导带全协方差矩阵 $C$ 的线性广义最小二乘解析解 $\hat{\theta} = (X^T C^{-1} X)^{-1} X^T C^{-1} y$ 及其估计协方差 $(X^T C^{-1} X)^{-1}$；推导大样本极限下 $-2\ln(\mathcal{L}(\theta_0)/\mathcal{L}(\hat{\theta})) \sim \chi^2_k$（Wilks 定理）与高斯情形下 MLE 等价于最小二乘的关系；说明 Poisson 小样本计数直方图下用 Neyman/Pearson $\chi^2$ 替代 Baker-Cousins Poisson 似然偏差的原因。
- **L4 判据**：能在存在强关联理论系统误差（如 PDF 格点协方差或近似无信息方向导致 $C$ 近奇异）以及“Peelle Pertinent Puzzle（PPP）”非线性相对误差拟合中构造无偏的迭代重加权或冗余参数（Nuisance parameters）剖面似然模型。

#### 常见“伪懂陷阱”
1. **在具有强关联的系统误差数据上强行只用对角误差做 $\chi^2$ 拟合**：忽略非对角协方差不仅低估参数误差，还会产生错误的 $\chi^2$ 值和偏向性的中心值；相反，直接对样本估计的高维协方差矩阵求逆又会因有限样本噪声引发 D'Agostini 偏差或 PPP 效应。
2. **用高斯近似 $\chi^2$ 拟合每箱计数极少（$n_i < 5$）的直方图**：用观测计数方差 $\sigma_i^2 = n_i$ 做分母会严重偏低估计（尤其 $n_i=0$ 无法除，或 $n_i$ 小处权重畸高），必须使用 Poisson 对数似然拟合。
3. **将 $p$-value $= 0.01$ 误认为“零假设成立的概率只有 $1\%$”**：$p$-value 是假设 $H_0$ 成立时观测到至少同样极端统计量的条件概率 $P(\text{data}\ge T|H_0)$，不等于后验概率 $P(H_0|\text{data})$（检察官谬误）。

#### 经典教材与综述锚点
- Bevington & Robinson, *Data Reduction and Error Analysis for the Physical Sciences*
- Taylor, *An Introduction to Error Analysis*
- Cowan, *Statistical Data Analysis*

---

### F10.6 科学计算工具与可复现实践
- **分层**：`[跨界接口]` | **前置依赖**：`F10.3`, `F10.5` | **解锁下游**：`F5.6`, `QCD4.2`, `QCD6.5`, `COS5.3`, `QP5.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 高性能科学计算范式：数组向量化（Broadcasting / SIMD）、内存局部性与缓存友好布局（Row-major vs Column-major）、性能剖析（Profiling）识别热点与即时编译/编译型后端（NumPy/SciPy + Numba/JAX/Julia/C++）权衡
- 物理代码验证（Verification）与确认（Validation）：量纲一致性与无量纲化、解析极限与渐近行为单元测试、收敛阶测试（Method of Manufactured Solutions 与网格加密测试 $e(h) \propto h^p$）、守恒量与对称性不变量回归断言
- 可复现研究工程化：Git 版本控制与语义化提交、确定性伪随机数种子管理与环境锁定（Conda/uv/Container）、参数与数据谱系追踪（Provenance）、避免“Notebook 隐状态污染”的模块化脚本与数据管线

#### 硬核自检判据
- **L2 判据**：能在不盲目“玄学优化”的前提下，先用性能剖析器（Profiler）定位计算瓶颈（CPU 受限 vs 内存带宽受限），并能为任意物理求解器设计出独立于代码实现的解析极限测试与收敛阶测试。
- **L3 判据**：针对一个耦合 PDE/ODE 或蒙特卡洛模拟管线，实施无量纲化重标度以消除极大/极小数值量纲比例；利用人工构造解（MMS）或精确孤子/本征解执行多分辨率网格加密实验，定量拟合出收敛阶 $p$ 并排查降阶 Bug（如边界条件只达一阶精度导致整体退化）；搭建端到端种子可控、依赖锁定且带自动化 `pytest` 物理不变量检查的可复现仓库。
- **L4 判据**：能在多核共享内存、MPI 分布式内存或 GPU 加速器上分析强/弱扩展性（Strong/Weak scaling）与通信计算比，并保证并行归约（Parallel reduction）在浮点非结合律下的数值一致性与可审计性。

#### 常见“伪懂陷阱”
1. **代码跑出漂亮图像且没有报错就当成物理正确**：数值物理中最危险的 Bug（如少写一个边界幽灵单元系数、时间步差半步、积分权重错位）往往不会触发程序崩溃，唯有收敛阶定量验证与守恒量/对称性检验才能捕获。
2. **在优化前凭直觉重写复杂代码（过早优化）**：90% 的运行时间通常集中在 5% 的核心循环或线性代数调用中；未剖析即手写底层循环不仅易引入 Bug，而且往往慢于底层 BLAS/LAPACK 向量化调用。
3. **默认浮点并行求和具有严格结合律**：由于 $(a+b)+c \neq a+(b+c)$，跨线程/GPU 归约顺序改变会造成位级不可复现，若测试依赖严格位一致而非合理数值容差（`rtol`/`atol`）就会出现间歇性假失败。

#### 经典教材与综述锚点
- Newman, *Computational Physics*, Ch. 1–3
- Wilson, Aruliah, Brown et al., *Best Practices for Scientific Computing* (PLOS Biology)
- Sandve, Nekrutenko, Taylor & Hovig, *Ten Simple Rules for Reproducible Computational Research* (PLOS Computational Biology)
