---
module: "F4"
domain: "01_Foundations"
title: 数学方法与随机物理
node_count: 7
core_count: 4
branch_count: 2
interface_count: 1
tags:
  - foundations
  - asymptotics
  - functional-analysis
  - nonlinear-dynamics
  - stochastic-physics
  - rmt
  - hydrodynamics
---

# F4 · 数学方法与随机物理（Mathematical Methods & Stochastic Physics）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块补全理论物理博士生在渐近解析、算子谱论、非线性可积/混沌系统、非平衡随机过程、随机矩阵、现代统计推断以及耗散流体力学中的核心数学物理工具箱。此处若存在「伪懂」（如把渐近级数的最佳截断当成收敛级数、忽略 Itô 与 Stratonovich 积分的坐标变换差异、或将有界对称算子直接当作自伴算子使用），会在处理 WKB 穿隧指数、非微扰孤子与瞬子、非平衡涨落耗散以及相对论流体力学因果性时引发本质性计算错误。

---

## 模块内部依赖图

```mermaid
flowchart LR
    F4_1["F4.1 渐近分析与奇异微扰"]
    F4_2["F4.2 泛函分析与算子谱论"]
    F4_3["F4.3 非线性动力学与孤子可积"]
    F4_4["F4.4 随机过程与 MSRJD 场论"]
    F4_5["F4.5 随机矩阵与自由概率"]
    F4_6["F4.6 统计推断与物理机器学习"]
    F4_7["F4.7 连续介质与相对论流体"]

    F4_1 --> F4_3
    F4_1 --> F4_4
    F4_1 --> F4_5
    F4_2 --> F4_3
    F4_2 --> F4_4
    F4_2 --> F4_5
    F4_2 --> F4_7
    F4_3 --> F4_5
    F4_3 --> F4_7
    F4_4 --> F4_6
    F4_4 --> F4_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **F4.1** | 渐近分析、微扰展开与奇异微扰 | `[核心必通]` | `F1.2`, `F6.3`, `F6.5`, `F6.6`, `F6.7`, `F7.6`, `F10.1` | `F4.3`, `F4.4`, `F4.5`, `QCD1.6`, `TH1.6`, `TH2.6`, `COS2.4`, `QP1.3`, `QP2.3` | 待测 | L3 |
| **F4.2** | 泛函分析、算子谱论与分布理论 | `[核心必通]` | `F1.2`, `F2.1`, `F6.1`, `F6.3`, `F6.6`, `F10.2` | `F4.3`, `F4.4`, `F4.5`, `F4.7`, `F5.1`, `TH1.1`, `CM1.2`, `QP1.1`, `QP1.2`, `QP1.3` | 待测 | L3 |
| **F4.3** | 非线性动力学、孤子方程与经典混沌 | `[核心必通]` | `F3.1`, `F4.1`, `F4.2`, `F6.4`, `F7.3`, `F7.4`, `F7.5`, `F7.6`, `F10.1`, `F10.3` | `F4.5`, `F4.7`, `TH2.3`, `TH5.2`, `COS2.5`, `CM1.5`, `QP2.4`, `QP4.2` | 待测 | L3 |
| **F4.4** | 随机过程、福克-普朗克与朗之万动力学 | `[核心必通]` | `F3.4`, `F3.5`, `F4.1`, `F4.2`, `F6.4`, `F9.7`, `F10.4` | `F4.6`, `F4.7`, `F5.6`, `QCD4.7`, `COS2.6`, `CM1.6`, `CM4.3`, `QP2.2`, `QP4.1` | 待测 | L3 |
| **F4.5** | 随机矩阵理论（RMT）与自由概率 | `[分支拓展]` | `F1.1`, `F4.1`, `F4.2`, `F4.3`, `F6.1`, `F10.2` | `QCD4.3`, `TH3.7`, `TH5.4`, `TH6.2`, `CM4.4`, `QP2.4`, `QP4.5` | 待测 | L2 |
| **F4.6** | 统计推断、贝叶斯分析与机器学习物理接口 | `[跨界接口]` | `F1.1`, `F4.4`, `F10.5` | `F5.6`, `QCD7.6`, `EW5.5`, `EW6.6`, `COS5.3`, `COS5.5`, `CM5.4`, `QP5.4` | 待测 | L2 |
| **F4.7** | 连续介质力学与相对论流体力学基础 | `[分支拓展]` | `F2.2`, `F3.6`, `F4.2`, `F4.3`, `F4.4`, `F6.2`, `F6.4`, `F7.7`, `F9.7`, `F10.3` | `QCD4.7`, `TH3.3`, `COS1.5`, `COS3.5`, `COS6.1`, `COS6.4`, `CM1.6`, `CM4.1` | 待测 | L2 |

---

## 节点详细档案

### F4.1 渐近分析、微扰展开与奇异微扰
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F6.3`, `F6.5`, `F6.6`, `F6.7`, `F7.6`, `F10.1` | **解锁下游**：`F4.3`, `F4.4`, `F4.5`, `QCD1.6`, `TH1.6`, `TH2.6`, `COS2.4`, `QP1.3`, `QP2.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 渐近级数（Asymptotic expansions）严格定义、Poincaré 渐近性、最佳截断（Optimal truncation）与超渐近（Hyperasymptotics）
- 复积分渐近方法：Laplace 方法、驻相近似（Stationary phase）、鞍点法与最速下降法（Steepest descent），以及 Stokes 线/反 Stokes 线上的 Stokes 现象（Stokes phenomenon）
- 奇异微扰理论（Singular perturbation）：最高阶导数含小参数 $\varepsilon$ 的边界层分析（Matched asymptotic expansions / Prandtl 匹配条件）
- 多尺度分析（Multiple-scale analysis）与 Poincaré-Lindstedt 方法消除久期项（Secular terms）
- WKBJ 近似与转折点（Turning point）连接公式（Airy 函数匹配与单值性条件）、Langer 修正（$l(l+1) \to (l+1/2)^2$）

#### 硬核自检判据
- **L2 判据**：面对含小参数 $\varepsilon$ 的微分方程或积分，能一眼判断属于正则微扰还是奇异微扰（根消失/边界层/久期发散/快速振荡），并说出最速下降路径为什么必须穿过鞍点且保持相角不变。
- **L3 判据**：合上书用最速下降法推导 $\Gamma(z+1)$ 的 Stirling 公式至 $\mathcal{O}(1/z)$ 修正项；对带 $\varepsilon y'' + a(x)y' + b(x)y = 0$ 的边界层问题完成内外解渐近匹配；使用 Airy 函数连接公式推导一维双势阱 WKB 基态隧穿劈裂 $\Delta E$ 与 Bohr-Sommerfeld 量子化条件（含 Maslov 指标修正）。
- **L4 判据**：能处理带合并鞍点（Coalescing saddles，导致 Airy/Pearcey 突变积分）的均匀渐近展开，或在复平面 Borel 变换框架下把 Stokes 跃迁系数与复瞬子/复苏（Resurgence）结构联系起来。

#### 常见“伪懂陷阱”
1. **在 Stokes 线两侧直接解析延拓渐近表达式**：忽略指数压低项（Subdominant exponential）在跨过反 Stokes 线或 Stokes 线时的跳变系数，导致 WKB 反射/透射系数或能级虚部丢掉关键因子 $1/2$ 或 $i$。
2. **混淆 $\varepsilon \to 0$ 的收敛性与渐近性**：误以为多算几阶微扰就能改善特定参数点的精度，或把 WKB 高阶项当作收敛级数求和而忽略转折点附近奇异性导致的阶乘发散。

#### 经典教材与综述锚点
- Bender & Orszag, *Advanced Mathematical Methods for Scientists and Engineers*
- Hinch, *Perturbation Methods*
- Kevorkian & Cole, *Multiple Scale and Singular Perturbation Methods*
- Bleistein & Handelsman, *Asymptotic Expansions of Integrals*

---

### F4.2 泛函分析、算子谱论与分布理论
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F2.1`, `F6.1`, `F6.3`, `F6.6`, `F10.2` | **解锁下游**：`F4.3`, `F4.4`, `F4.5`, `F4.7`, `F5.1`, `TH1.1`, `CM1.2`, `QP1.1`, `QP1.2`, `QP1.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Banach 空间与 Hilbert 空间完备性、弱收敛 vs 强收敛、Riesz 表示定理与有界/紧算子（Compact operators）谱理论
- 无界算子（Unbounded operators）定义域问题：对称（Symmetric）vs 本质自伴（Essentially self-adjoint）vs 自伴（Self-adjoint）、亏指数（Deficiency indices $(n_+, n_-)$）与 von Neumann 自伴延拓理论
- 谱分解定理（Spectral theorem）、点谱/连续谱/奇异连续谱，以及预解算子（Resolvent）$R(z) = (H - z)^{-1}$ 与格林函数的谱表示
- Sturm-Liouville 理论、Fredholm 择一性（Fredholm alternative）与零模存在下的广义格林函数（Modified Green's function）
- Schwartz 广义函数（分布）理论：检验函数空间 $\mathcal{D}, \mathcal{S}$、缓增分布的 Fourier 变换、Plemelj-Sokhotski 公式与分布乘积的紫外奇异性问题

#### 硬核自检判据
- **L2 判据**：能清晰解释为什么量子力学中对称算子未必有完备实本征态（必须检查自伴性及边界条件），并能说出预解式割线与物理散射连续谱的对应关系。
- **L3 判据**：独立计算径向动量算子 $-i\partial_r$ 在 $L^2(\mathbb{R}_+)$ 上的亏指数以证明其无自伴延拓，而一维箱中 $-d^2/dx^2$ 在不同 Robin 边界条件 $\psi'(0)=\alpha\psi(0)$ 下对应一族自伴延拓（甚至可出现负能量束缚态）；在有零模的算子下利用 Fredholm 正交条件构造广义格林函数。
- **L4 判据**：能运用 Friedrichs 延拓、Kato-Rellich 定理判断奇异势（如 $1/r^2$ 或三维 $\delta(\mathbf{r})$ 点相互作用）的哈密顿量自伴性与重整化需求，或使用 rigged Hilbert space（Gelfand 三元组）严格表述散射平面波态。

#### 常见“伪懂陷阱”
1. **把“厄米（Hermitian/Symmetric）”直接等同于“可观测量（Self-adjoint）”**：在有边界或奇异势区域，不指定定义域的微分算子（如无限深方势阱中的 $p = -i\partial_x$）根本不是自伴算子，直接套用“厄米算子本征函数正交完备”会导出悖论。
2. **分布直接相乘**：在微扰论位置空间计算中随意写 $\delta(x)^2$ 或 $\theta(x)\delta'(x)$，忽略了广义函数空间没有良定义的逐点乘法（需通过波前集 Hörmander 判据或正则化/重整化处理）。

#### 经典教材与综述锚点
- Reed & Simon, *Methods of Modern Mathematical Physics*, Vol. I–II
- Rudin, *Functional Analysis*
- Hörmander, *The Analysis of Linear Partial Differential Operators I*
- Byron & Fuller, *Mathematics of Classical and Quantum Physics*

---

### F4.3 非线性动力学、孤子方程与经典混沌
- **分层**：`[核心必通]` | **前置依赖**：`F3.1`, `F4.1`, `F4.2`, `F6.4`, `F7.3`, `F7.4`, `F7.5`, `F7.6`, `F10.1`, `F10.3` | **解锁下游**：`F4.5`, `F4.7`, `TH2.3`, `TH5.2`, `COS2.5`, `CM1.5`, `QP2.4`, `QP4.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 自治动力系统相平面、稳定性、中心流形约化与分岔理论（Saddle-node, Pitchfork, Hopf 分岔及倍周期通向混沌路径）
- 哈密顿系统可积性（Liouville-Arnold 定理）、弱不可积微扰与 KAM（Kolmogorov-Arnold-Moser）定理、共振岛与 Poincaré-Birkhoff 定理
- 经典混沌定量刻画：Poincaré 截面、Lyapunov 指数谱、KS（Kolmogorov-Sinai）熵与奇异吸引子分形维数
- 非线性偏微分方程与孤子：KdV、非线性 Schrödinger（NLS）与 Sine-Gordon 方程，孤立波稳定性与拓扑孤子（Kink/Antikink）
- 经典可积系统解析工具：Lax 对（Lax pair）$[L, P]$、无穷多守恒律、Bäcklund 变换与反散射变换（Inverse Scattering Transform, IST）

#### 硬核自检判据
- **L2 判据**：能区分耗散混沌（存在吸引子、相体积收缩）与哈密顿混沌（Liouville 守恒、KAM 环面破裂），并能解释为什么孤子碰撞后只产生相移而不改变波形与速度。
- **L3 判据**：推导 Lorenz 或 Duffing 系统的线性化稳定性与分岔临界条件；从 Sine-Gordon 或 KdV 方程构造 Lax 对并验证零曲率/等谱演化给出无穷多守恒量（或用双线性/反散射法导出单孤子与双孤子解）；使用 Poincaré 截面与数值轨道发散率计算单摆受驱系统的最大 Lyapunov 指数。
- **L4 判据**：能运用 Whitham 调制理论分析色散激波（Dispersive shock waves），或在场论背景下构造 Yang-Baxter 经典 $r$-矩阵结构以验证经典可积场论的对合守恒荷。

#### 常见“伪懂陷阱”
1. **认为“存在正 Lyapunov 指数就是真正混沌”**：有限维可积系统在双曲不动点（分界线）附近也会出现短暂的局域指数发散，或者某些坐标变换下非自治线性系统会出现假性指数行为，必须结合遍历性与长时间极限（Oseledec 乘性遍历定理）。
2. **混淆孤立波（Solitary wave）与可积孤子（Soliton）**：并非所有非线性局域行波都能弹性穿过彼此（如 $\phi^4$ 理论的扭结碰撞会产生共振与湮灭辐射，它不是严格可积系统，仅 Sine-Gordon 才是）。

#### 经典教材与综述锚点
- Strogatz, *Nonlinear Dynamics and Chaos*
- Ott, *Chaos in Dynamical Systems*
- Arnold, *Mathematical Methods of Classical Mechanics*
- Ablowitz & Segur, *Solitons and the Inverse Scattering Transform*
- Faddeev & Takhtajan, *Hamiltonian Methods in the Theory of Solitons*

---

### F4.4 随机过程、福克-普朗克与朗之万动力学
- **分层**：`[核心必通]` | **前置依赖**：`F3.4`, `F3.5`, `F4.1`, `F4.2`, `F6.4`, `F9.7`, `F10.4` | **解锁下游**：`F4.6`, `F4.7`, `F5.6`, `QCD4.7`, `COS2.6`, `CM1.6`, `CM4.3`, `QP2.2`, `QP4.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Markov 过程、Chapman-Kolmogorov 方程、Kramers-Moyal 展开与主方程（Master Equation）
- 随机微分方程（SDE）：Wiener 过程、Itô 引理与 Stratonovich 积分规则的转换关系（特别是乘性噪声下的漂移修正）
- Fokker-Planck 方程（前向与后向 Kolmogorov 方程）、细致平衡条件（Detailed balance）、稳态分布与 Kramers 势垒逃逸率（均值首次通过时间 MFPT）
- 大偏差理论（Large Deviation Theory）：Cramér 定理、Gärtner-Ellis 定理、速率函数（Rate function）与 Freidlin-Wentzell 最小作用量路径（Instanton）
- 随机场论形式：Martin-Siggia-Rose-Janssen-De Dominicis（MSRJD）泛函路径积分与响应场（Response field）、涨落耗散定理（FDT）及 Jarzynski/Crooks 非平衡涨落恒等式

#### 硬核自检判据
- **L2 判据**：面对带有乘性白噪声 $\dot{x} = f(x) + g(x)\xi(t)$ 的方程，能立刻指出必须声明 Itô 还是 Stratonovich 离散化约定才能给出唯一的 Fokker-Planck 方程，并说明物理上热浴极限（Wong-Zakai 定理）对应 Stratonovich 积分。
- **L3 判据**：合上书应用 Itô 引理推导噪声驱动非线性变量的随机演化；从带有加性白噪声的 Langevin 方程导出对应的 Fokker-Planck 方程及 MSRJD 响应场作用量（含离散化 Jacobian 在 Itô/Stratonovich 下的不同表现）；用鞍点近似推导一维双稳势的 Kramers 逃逸率。
- **L4 判据**：能用 Freidlin-Wentzell 大偏差理论求解非平衡定态（打破细致平衡）中罕见事件的瞬子轨迹与准势（Quasi-potential），或在 Keldysh/MSRJD 形式下处理随机动力学重整化群（如 KPZ 方程或 Model A/B 临界动力学）。

#### 常见“伪懂陷阱”
1. **在 Itô 积分下做变量代换仍用普通微积分链式法则**：乘性噪声项会产生额外的二阶导数漂移项 $\frac{1}{2}g(x)g'(x)$，忽略该项在弯曲流形或极坐标变换下会破坏概率守恒或稳态分布。
2. **忘记 MSRJD 路径积分中的 Jacobian 行列式**：在 Stratonovich 约定下时间步进 Jacobian 依赖场构型，若省略不写会导致响应函数 $\langle x(t)\tilde{x}(t)\rangle$ 出现非因果自圈发散，必须与 $\theta(0)=1/2$ 精确抵消。

#### 经典教材与综述锚点
- van Kampen, *Stochastic Processes in Physics and Chemistry*
- Gardiner, *Stochastic Methods: A Handbook for the Natural and Social Sciences*
- Risken, *The Fokker-Planck Equation*
- Touchette, *The large deviation approach to statistical mechanics* (Physics Reports)
- Kamenev, *Field Theory of Non-Equilibrium Systems*

---

### F4.5 随机矩阵理论（RMT）与自由概率
- **分层**：`[分支拓展]` | **前置依赖**：`F1.1`, `F4.1`, `F4.2`, `F4.3`, `F6.1`, `F10.2` | **解锁下游**：`QCD4.3`, `TH3.7`, `TH5.4`, `TH6.2`, `CM4.4`, `QP2.4`, `QP4.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- Wigner-Dyson 古典系综（GOE, GUE, GSE, $\beta=1,2,4$）与 Altland-Zirnbauer 手征/超导十大分类（Tenfold way）
- 联合本征值分布与 Vandermonde 行列式 $\prod_{i<j}|\lambda_i-\lambda_j|^\beta$、对数气体（Coulomb/Log-gas）图像与能级排斥（Level repulsion）
- 宏观与微观普适性：Wigner 半圆律（Semicircle law）、Marchenko-Pastur 分布、正交多项式方法（Sine kernel、Airy kernel 与 Tracy-Widom 分布）
- 谱统计诊断工具：最近邻能级间距分布 $P(s)$（Wigner surmise vs Poisson）、相邻能级间距比 $\langle r \rangle$、谱形式因子（Spectral Form Factor, SFF）的 Dip-Ramp-Plateau 结构
- 自由概率论（Free probability）基础：非交换随机变量的自由独立性、$R$-变换与 $S$-变换（自由加性/乘性卷积）、平面图与大 $N$ 矩阵积分

#### 硬核自检判据
- **L2 判据**：能通过 $P(s)$ 和 SFF 的斜坡（Ramp）特征判断一个量子多体哈密顿量或 Dirac 算子谱是处于可积相还是量子混沌（ETH/BGS 猜想）相，并解释 $\beta=1,2,4$ 分别对应什么时间反演与自旋旋转对称性。
- **L3 判据**：对 $2\times 2$ GOE/GUE 矩阵手算 Wigner surmise；用对数气体鞍点法（带预解式 $G(z)$ 割线）或大 $N$ 平面图展开独立导出 Wigner 半圆律，并推导随机矩阵 SFF 在连结两点关联中的线性增长斜坡 $\propto t$。
- **L4 判据**：能用自由概率的 $R$-变换计算两个随机算符之和（如随机哈密顿量加局域势）的极限谱密度，或利用复本技巧（Replica trick）/ 超对称方法（Efetov supersymmetry）分析手征 RMT 中的 QCD 狄拉克算符微观谱。

#### 常见“伪懂陷阱”
1. **未做能谱展开（Unfolding）就直接拟合 $P(s)$**：如果不先消除全局态密度 $\bar{\rho}(E)$ 的非普适变化，直接比较原始能级间距会严重扭曲短程能级关联统计，此时应先进行 Unfolding 或改用无需展开的间距比 $r_n$。
2. **混淆 SFF 中的系综平均与单实现（Single realization）行为**：Ramp 与 Plateau 在单个哈密顿量实现中存在 $\mathcal{O}(1)$ 强烈振荡（非自平均，Non-self-averaging），必须经过系综平均或时间窗平滑才能清晰显现线性斜坡。

#### 经典教材与综述锚点
- Mehta, *Random Matrices*
- Forrester, *Log-Gases and Random Matrices*
- Tao, *Topics in Random Matrix Theory*
- Mingo & Speicher, *Free Probability and Random Matrices*
- Guhr, Müller-Groeling & Weidenmüller, *Random-matrix theories in quantum physics: common concepts* (Physics Reports)

---

### F4.6 统计推断、贝叶斯分析与机器学习物理接口
- **分层**：`[跨界接口]` | **前置依赖**：`F1.1`, `F4.4`, `F10.5` | **解锁下游**：`F5.6`, `QCD7.6`, `EW5.5`, `EW6.6`, `COS5.3`, `COS5.5`, `CM5.4`, `QP5.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 频率学派 vs 贝叶斯学派推断：最大似然估计（MLE）、Fisher 信息矩阵与 Cramér-Rao 下界、Wilks 定理与剖面似然比（Profile likelihood ratio）
- 贝叶斯模型选择：先验（Prior）敏感性、边缘似然（Bayesian evidence $\mathcal{Z}$）与 Bayes 因子
- 高维后验采样算法：Metropolis-Hastings、Hamiltonian Monte Carlo (HMC / NUTS)、嵌套抽样（Nested sampling）与仿真基推断（Simulation-Based Inference / Normalizing Flows）
- 几何深度学习与物理对称性：群等变神经网络（Equivariant NNs，如 $E(3)/SO(3)$ 球谐不可约表示、规范等变网络）
- 物理约束机器学习：哈密顿/拉格朗日神经网络（HNN/LNN）、符号回归（Symbolic regression）与物理信息可微编程（PINNs / Differentiable physics）

#### 硬核自检判据
- **L2 判据**：面对多维参数全局拟合（如 CMB 宇宙学参数或 SMEFT 威尔逊系数拟合），能解释为什么最大后验点（MAP）与边缘化后验均值可能存在体积效应（Volume effect）偏差，并能区分“嵌套抽样算 Evidence”与“MCMC 算后验分布”。
- **L3 判据**：手写一个带有效样本量（ESS）与 Gelman-Rubin $\hat{R}$ 诊断的 HMC 采样器完成非高斯多峰后验抽样；针对给定的群表示（如洛伦兹或 $SO(3)$ 矢量/张量特征），构造严格满足 $f(g\cdot x) = \rho(g)f(x)$ 的等变网络层并验证其精确不变性。
- **L4 判据**：能设计结合不可逆/归一化流（Normalizing Flows）的加速采样方案或可微物理仿真器，在存在强多模态退化与隐参数边缘化的高能/宇宙学逆问题中避免先验体积偏倚并控制覆盖率（Coverage）。

#### 常见“伪懂陷阱”
1. **将均匀先验（Flat prior）误认为“无信息先验”**：参数非线性重参数化（如从 $m$ 换到 $\ln m$ 或 $m^2$）会完全改变“平坦”体积测度，在数据约束较弱的维度上导致截然不同的置信区间（此时需考察 Jeffreys 先验或进行频率学派剖面似然交叉检验）。
2. **用 MSE 损失软约束替代严格对称性/守恒律**：仅在损失函数里加物理残差惩罚项（如 PINN）无法在分布外泛化时保证规范不变性或动量守恒，必须将对称性直接硬编码进架构（如等变层、辛积分器或势函数参数化）。

#### 经典教材与综述锚点
- MacKay, *Information Theory, Inference, and Learning Algorithms*
- Gelman et al., *Bayesian Data Analysis*
- Bishop, *Pattern Recognition and Machine Learning*
- Bronstein et al., *Geometric Deep Learning: Grids, Groups, Graphs, Geodesics, and Gauges*
- Cranmer, Brehmer & Louppe, *The frontier of simulation-based inference* (PNAS)

---

### F4.7 连续介质力学与相对论流体力学基础
- **分层**：`[分支拓展]` | **前置依赖**：`F2.2`, `F3.6`, `F4.2`, `F4.3`, `F4.4`, `F6.2`, `F6.4`, `F7.7`, `F9.7`, `F10.3` | **解锁下游**：`QCD4.7`, `TH3.3`, `COS1.5`, `COS3.5`, `COS6.1`, `COS6.4`, `CM1.6`, `CM4.1`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 连续介质运动学：Euler 描述 vs Lagrange 描述、应变率张量、本构关系与 Navier-Stokes 方程、雷诺数与边界层
- 流体湍流基础：Richardson 级串、Kolmogorov 1941（K41）局域各向同性假说、$k^{-5/3}$ 能谱律与 4/5 精确关系
- 相对论流体力学框架：Eckart 框架 vs Landau-Lifshitz 框架、相对论理想流体与相对论一阶耗散（Navier-Stokes）理论（剪切粘滞 $\eta$、体粘滞 $\zeta$、热导率 $\kappa$）
- 相对论耗散流体的非因果与不稳定危机（Hiscock-Lindblom 不稳定性）及二阶理论：Müller-Israel-Stewart（MIS）弛豫方程与 BDNK 因果一阶框架
- 流体力学作为长波有效场论（Hydrodynamic EFT）：梯度展开（Derivative expansion）、Kubo 公式与 Schwinger-Keldysh（CTP）闭时间路径作用量构造

#### 硬核自检判据
- **L2 判据**：能讲清楚为什么相对论一阶 Navier-Stokes 方程会导致超光速群速度与平衡态失稳，而引入弛豫时间 $\tau_\pi$ 的 MIS 理论或 BDNK 广义流体架如何恢复因果性与线性稳定性。
- **L3 判据**：从 $\partial_\mu T^{\mu\nu} = 0$ 与熵流非负要求 $\partial_\mu s^\mu \ge 0$ 独立推导 Landau 框架下的一阶本构方程及线性化声波/剪切扩散模的色散关系 $\omega(k)$；利用线性响应与 Kubo 公式把 $\eta$ 表示为能动张量推迟格林函数的低频极限 $\lim_{\omega\to 0} \frac{1}{\omega}\text{Im}\,G_R^{xy,xy}(\omega, \mathbf{0})$。
- **L4 判据**：能从非线性微观理论通过梯度展开或 Schwinger-Keldysh 流体有效作用量导出包含反常输运项（手征磁效应/手征涡旋效应）或随机流体涨落（长时尾 $\sim t^{-d/2}$）的流体方程。

#### 常见“伪懂陷阱”
1. **认为“粘滞系数越小，一阶相对论 Navier-Stokes 就越安全”**：恰恰相反！Hiscock-Lindblom 不稳定模式的增长率反比于粘滞系数 $\eta$（即在 $\eta \to 0$ 极限下不稳定性反而越快发散，因为梯度展开在紫外被误当成精确动力学）。
2. **把理想流体方程在流体坐标系之外直接按非相对论压强加能量密度处理**：在相对论极限下，惯性质量密度由焓密度 $w = \varepsilon + p$ 而非静止质量密度决定，且温度/化学势与流速的“流体框架选择（Hydrodynamic frame）”本身在微扰意义下是场重定义自由度。

#### 经典教材与综述锚点
- Landau & Lifshitz, *Fluid Mechanics* (Course of Theoretical Physics, Vol. 6)
- Frisch, *Turbulence: The Legacy of A. N. Kolmogorov*
- Rezzolla & Zanotti, *Relativistic Hydrodynamics*
- Romatschke & Romatschke, *Relativistic Fluid Dynamics In and Out of Equilibrium*
- Kovtun, *Lectures on hydrodynamic fluctuations in relativistic theories*
