---
module: "TH1"
domain: "04_HEP_TH_Formal"
title: 非微扰量子场论与现代对称性
node_count: 7
core_count: 5
branch_count: 2
interface_count: 0
tags:
  - hep-th
  - non-perturbative
  - anomalies
  - generalized-symmetries
  - confinement
  - tqft
---

# TH1 · 非微扰量子场论与现代对称性（Non-Perturbative QFT & Modern Symmetries）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构建形式量子场论（Formal QFT）的非微扰骨架：从经典的拓扑孤子、磁单极与瞬子半经典展开，到大 $N$ 平面图极限，再跃升至现代高能理论的核心范式——**'t Hooft 反常匹配、广义整体对称性（Higher-form / Non-invertible）与禁闭相的序参量刻画**，并向复现理论（Resurgence）与拓扑场论（TQFT）延伸。此处若停留在「只听过名词、不会算零模/反常系数/线算符编织」，在阅读当代 JHEP/SciPost 形式场论文献时会彻底失明。

---

## 模块内部依赖图

```mermaid
flowchart LR
    TH1_1["TH1.1 拓扑孤子、磁单极与瞬子"]
    TH1_2["TH1.2 大 N 展开与矩阵模型"]
    TH1_3["TH1.3 反常进阶与反常流入"]
    TH1_4["TH1.4 广义整体对称性"]
    TH1_5["TH1.5 禁闭机制与对偶图像"]
    TH1_6["TH1.6 渐近级数与复现理论"]
    TH1_7["TH1.7 拓扑场论与 Chern-Simons"]

    TH1_1 --> TH1_3
    TH1_1 --> TH1_5
    TH1_1 --> TH1_6
    TH1_2 --> TH1_5
    TH1_3 --> TH1_4
    TH1_3 --> TH1_7
    TH1_4 --> TH1_5
    TH1_4 --> TH1_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **TH1.1** | 拓扑孤子、磁单极与瞬子非微扰力学 | `[核心必通]` | `F1.1`, `F1.3`, `F1.7`, `F2.3`, `F3.1`, `F4.2`, `F5.1`, `F6.7`, `F7.5`, `F7.7`, `TH7.2`, `TH7.3`, `TH7.4`, `TH7.6` | `TH1.3`, `TH1.5`, `TH1.6`, `TH2.4`, `TH2.5`, `TH3.3`, `COS5.6` | 待测 | L3 |
| **TH1.2** | 大 $N$ 展开、平面图与矩阵模型 | `[核心必通]` | `F1.1`, `F1.3`, `F1.4`, `F2.4`, `F2.5`, `F3.4`, `F5.5` | `TH1.5`, `TH2.6`, `TH3.1`, `TH3.4`, `TH4.6`, `TH6.3`, `TH6.5` | 待测 | L3 |
| **TH1.3** | 反常进阶：'t Hooft 反常匹配与混合/全局反常 | `[核心必通]` | `F1.7`, `F2.3`, `F2.4`, `F2.5`, `F5.3`, `F5.5`, `TH1.1`, `TH7.6` | `EW5.3`, `TH1.4`, `TH1.7`, `TH2.5`, `TH3.2`, `TH5.1`, `TH5.3` | 待测 | L3 |
| **TH1.4** | 广义整体对称性（Higher-form 与非可逆对称性） | `[核心必通]` | `F1.3`, `F2.7`, `TH1.3`, `TH7.3`, `TH7.4` | `EW5.3`, `TH1.5`, `TH1.7`, `TH3.6`, `TH4.3`, `TH5.1`, `TH5.7` | 待测 | L3 |
| **TH1.5** | 禁闭机制与对偶图像 | `[核心必通]` | `F1.6`, `F3.5`, `TH1.1`, `TH1.2`, `TH1.4` | `QCD4.6`, `TH2.5`, `TH3.5`, `TH5.7` | 待测 | L3 |
| **TH1.6** | 渐近级数与复现理论（Resurgence） | `[分支拓展]` | `F1.2`, `F1.6`, `F3.5`, `F4.1`, `TH1.1` | `TH4.6` | 待测 | L2 |
| **TH1.7** | 拓扑量子场论（TQFT）与 Chern-Simons 理论 | `[分支拓展]` | `F1.3`, `TH1.3`, `TH1.4` | `TH2.2`, `TH4.6`, `TH5.1`, `TH5.7`, `QP4.3` | 待测 | L2 |

---

## 节点详细档案

### TH1.1 拓扑孤子、磁单极与瞬子非微扰力学
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F1.3`, `F1.7`, `F2.3`, `F3.1`, `F4.2`, `F5.1`, `F6.7`, `F7.5`, `F7.7`, `TH7.2`, `TH7.3`, `TH7.4`, `TH7.6` | **解锁下游**：`TH1.3`, `TH1.5`, `TH1.6`, `TH2.4`, `TH2.5`, `TH3.3`, `COS5.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Derrick 定理与孤子稳定性的同伦分类：$\pi_0(\mathcal{M})$（1+1D $\phi^4$/Sine-Gordon 扭结 Kink）、$\pi_1(G/H)$（2+1D Abrikosov-Nielsen-Olesen 涡旋 Vortex）、$\pi_2(G/H)$（3+1D 't Hooft-Polyakov 磁单极）
- Bogomol'nyi-Prasad-Sommerfield（BPS）能量下界与一阶自对偶方程；Julia-Zee 双荷子（Dyon）与 Witten 效应（$\theta$-项赋予磁单极分数电荷 $q_e = n_e + \frac{\theta}{2\pi} n_m$）
- 欧氏 4D Yang-Mills BPST 瞬子：$F_{\mu\nu} = \pm \tilde{F}_{\mu\nu}$、作用量 $S_E = \frac{8\pi^2}{g^2}|k|$、ADHM 构造思想与模空间维数（$SU(N)$ 单瞬子 $4N$ 个玻色集体坐标）
- 集体坐标量子化（Collective Coordinates）、零模雅可比行列式、稀薄瞬子气近似（DIGA）与 QCD 瞬子红外尺寸发散问题
- Atiyah-Singer 指标定理在瞬子背景下的费米子零模计数、't Hooft 有效顶点（$2N_f$-费米子相互作用）与真空能 $\theta$-依赖 $E(\theta)$

#### 硬核自检判据
- **L2 判据**：能用同伦群准确判断给定对称性破缺模式 $G \to H$ 下是否支持孤子、涡旋或磁单极；能解释为何无质量夸克存在时 QCD 物理观测量与 $\theta$ 无关，以及为何纯 Yang-Mills 中稀薄瞬子气在红外大尺寸 $\rho \to \infty$ 处失效。
- **L3 判据**：合上教材独立写出 1+1D $\phi^4$ Kink 解及其 BPS 质量，并求出小涨落谱的零模与束缚态；从 $SU(2) \to U(1)$ Georgi-Glashow 模型推导 BPS 磁单极质量 $M_M = \frac{4\pi v}{g}$ 与磁荷量子化；写出 BPST 单瞬子解并由指标定理推出 $N_f$ 味基本表示费米子的 't Hooft 顶点结构。
- **L4 判据**：能计算带集体坐标积分的半经典瞬子测度（含 Pauli-Villars 正规化下与一圈 $\beta_0$ 的精确组合 $\mu^{b_0} e^{-8\pi^2/g^2(\mu)} = \Lambda^{b_0}$），或处理有限温 Calorons（KvBLL 解）分裂为分数荷瞬子单极的物理。

#### 常见“伪懂陷阱”
1. **混淆 Dirac 磁单极与 't Hooft-Polyakov 磁单极**：Dirac 磁单极是 $U(1)$ 理论中带奇异核心（外加源）的奇点解，而 't Hooft-Polyakov 磁单极是紫外完备的紧致非阿贝尔规范理论中能量有限、处处光滑的动力学激发态。
2. **把瞬子当作时空中的“粒子”而非隧穿历史**：瞬子是欧氏时空中的局域鞍点（连接不同 Chern-Simons 绕数经典真空的量子隧穿路径），其作用量 $S_E \sim 1/g^2$ 给出 $e^{-8\pi^2/g^2}$ 的非解析因子，而真正的空间局域粒子是高一维理论中的孤子（如 4+1D 中的瞬子粒子）。
3. **误以为瞬子模空间积分直接给出精确真空能**：在 QCD 中由于渐近自由，大尺寸瞬子 $\rho \sim \Lambda_{\text{QCD}}^{-1}$ 处耦合发散且瞬子彼此重叠，DIGA 仅在弱耦合 Higgs 相、有限温高 $T$ 或紧化小半径 $S^1$ 上严格可控。

#### 经典教材与综述锚点
- Coleman, *Aspects of Symmetry*, Ch. 6–7 (Classical Lumps; The Uses of Instantons)
- Shifman, *Advanced Topics in Quantum Field Theory*, Part I (Ch. 1–5)
- Tong, *TASI Lectures on Solitons* & *Lectures on Gauge Theory*, Ch. 2

---

### TH1.2 大 $N$ 展开、平面图与矩阵模型
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F1.3`, `F1.4`, `F2.4`, `F2.5`, `F3.4`, `F5.5` | **解锁下游**：`TH1.5`, `TH2.6`, `TH3.1`, `TH3.4`, `TH4.6`, `TH6.3`, `TH6.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 't Hooft 双线记号（Double-line Notation）、固定 't Hooft 耦合 $\lambda \equiv g^2 N$ 下的大 $N$ 极限
- 费曼图的拓扑亏格展开（Genus Expansion）：连通真空图按 $N^{\chi} = N^{2-2g-b}$ 组织，平面图（Planar Diagrams, $g=0$）领头，非平面图受 $1/N^2$ 压低，基本表示夸克圈（边界 $b$）受 $N_f/N$ 压低
- 大 $N$ 因子化（Large-$N$ Factorization）：$\langle \mathcal{O}_1 \mathcal{O}_2 \rangle = \langle \mathcal{O}_1 \rangle \langle \mathcal{O}_2 \rangle + \mathcal{O}(1/N^2)$ 与主域（Master Field）的经典化图像
- 大 $N$ QCD 唯象推论：窄共振介子谱（宽度 $\sim 1/N$）、OZI 规则、胶球与介子混合压低、重子作为手征孤子（Skyrmion，质量 $\sim N$）及 Witten-Veneziano $\eta'$ 质量公式 $m_{\eta'}^2 \sim \chi_{\text{top}} / f_\pi^2 \sim 1/N$
- $0D/1D$ 厄米单矩阵模型（Hermitian Matrix Models）：Vandermonde 行列式排斥、鞍点积分方程、Wigner 半圆分布（Resolvent 与单割解）、双标度极限（Double-Scaling Limit）与 2D 量子引力联系

#### 硬核自检判据
- **L2 判据**：能用双线记号迅速判定任意给定费曼图的亏格 $g$ 与边界数 $b$，并读出其在 't Hooft 极限与 Veneziano 极限（$N_f/N$ 固定）下的 $N$ 幂次；能解释为什么平面图极限自然导向弦微扰展开（$g_s \sim 1/N$）。
- **L3 判据**：合上书用欧拉特征公式 $\chi = V - E + F = 2 - 2g - b$ 严格推导 $SU(N)$ 纯规范理论自由能与单迹关联函数的 $1/N$ 展开；求解高斯及四次势 0D 厄米矩阵模型的本征值密度 $\rho(\lambda)$（导出 Wigner 半圆律）；推导 1+1D 't Hooft 模型（大 $N$ $\text{QCD}_2$）在光锥规范下的介子束缚态积分方程结构。
- **L4 判据**：能分析 Gross-Witten-Wadia 三阶相变（酉矩阵模型本征值分布开裂），或在矩阵量子力学/拓扑递推（Topological Recursion）中计算次领头亏格 $g \ge 1$ 自由能贡献。

#### 常见“伪懂陷阱”
1. **认为大 $N$ 极限等价于弱耦合微扰论**：保持 $\lambda = g^2 N$ 固定时，即使 $g \to 0$，任意阶平面图都携带 $\lambda^L$ 因子，当 $\lambda \gtrsim 1$ 时大 $N$ 理论依然是强耦合且包含全部平面图的非微扰重求和。
2. **忽略单迹与双迹算符的 $N$ 标度差异**：直接套用大 $N$ 因子化时忘记将单迹算符按 $1/N$ 适当归一化，导致混淆连通关联函数与非连通乘积的相对阶数；同时在存在瞬子时，因子 $e^{-8\pi^2 N / \lambda}$ 在大 $N$ 下呈指数压低，但这并不意味着 $\theta$-依赖消失（拓扑磁化率 $\chi_{\text{top}} \sim \mathcal{O}(N^0)$ 来自多支真空切换）。
3. **把向量模型（$O(N)$ Vector Model）的简单可解性套到矩阵模型上**：向量模型在大 $N$ 下只保留仙人掌/气泡图（Bubble Chains）因而轻易可解，而规范场与矩阵模型的平面图数量仍按指数增长（$C^L$），4D 大 $N$ Yang-Mills 至今尚未解析求解。

#### 经典教材与综述锚点
- Coleman, *Aspects of Symmetry*, Ch. 8 ($1/N$)
- 't Hooft, *A Planar Diagram Theory for Strong Interactions*, Nucl. Phys. B 72 (1974)
- Marino, *Instantons and Large $N$: An Introduction to Non-Perturbative Methods in Quantum Field Theory*, Ch. 3–4
- Manohar, *Large $N$ QCD* (Les Houches Lectures)

---

### TH1.3 反常进阶：'t Hooft 反常匹配与混合/全局反常
- **分层**：`[核心必通]` | **前置依赖**：`F1.7`, `F2.3`, `F2.4`, `F2.5`, `F5.3`, `F5.5`, `TH1.1`, `TH7.6` | **解锁下游**：`EW5.3`, `TH1.4`, `TH1.7`, `TH2.5`, `TH3.2`, `TH5.1`, `TH5.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 严格区分三类反常：ABJ（整体-规范混合，破坏经典整体对称性）、规范反常（破坏理论自洽性，必须精确抵消）、't Hooft 反常（纯整体对称性规范化障碍，RG 流下严格不变量）
- 't Hooft 反常匹配（Anomaly Matching）的“旁观者费米子”（Spectator Fermions）论证及其对低能红外相的三选一约束（自发对称破缺出现 Goldstone 玻色子 / 无质量复合费米子或非平凡 CFT / 存在非平凡低能 TQFT，排除平凡能隙相）
- 反常多项式（Anomaly Polynomial $I_{d+2}$）、Stora-Zumino 下降方程（Descent Equations）与 Wess-Zumino-Witten（WZW）拓扑项
- 全局（非微扰）反常：Witten $SU(2)$ 全局反常（$\pi_4(SU(2)) = \mathbb{Z}_2$，奇数个基本表示 Weyl 费米子在 4D 不自洽）、2+1D 宇称反常（Parity Anomaly）与 Dai-Freed 定理 / $\eta$-不变量
- 混合 't Hooft 反常（如纯 $SU(N)$ Yang-Mills 在 $\theta=\pi$ 时的时间反演 $T$ 与 1-form 中心对称性 $\mathbb{Z}_N^{(1)}$ 混合反常）
- 反常流入（Anomaly Inflow）：$d$ 维反常理论作为 $(d+1)$ 维可逆拓扑相（SPT 态）的边界，体 SPT 作用量（由配边群 Bordism Group 分类）的规范变分精确抵消边界反常

#### 硬核自检判据
- **L2 判据**：给出任意手征规范理论的费米子表示列表，能立即区分哪些反常系数必须为零（规范自洽性），哪些非零系数构成 RG 不变的 't Hooft 反常，并判断低能下是否允许存在单一有能隙平凡真空（Trivially Gapped Phase）。
- **L3 判据**：合上书用旁观者费米子论证推导 't Hooft 反常匹配；计算 $N_f$ 味手征 QCD 的 $[SU(N_f)_L]^3$ 与 $[SU(N_f)_L]^2 U(1)_B$ 反常系数，验证当 $N_c=3$ 时由 WZW 项（手征对称破缺）精确匹配，并分析无手征破缺时重子复合态能否匹配；用光谱流（Spectral Flow）解释 Witten $SU(2)$ 全局反常。
- **L4 判据**：能用 $d+1$ 维 SPT 拓扑作用量（如 $\frac{i\pi}{N}\int \mathcal{P}(B_2)$ 或 $\eta$-不变量）推导离散对称性与高形式对称性之间的混合反常，进而证明 4D $SU(N)$ 规范理论在 $\theta=\pi$ 处必然发生自发 $CP$ 破缺、解禁闭或保持无能隙。

#### 常见“伪懂陷阱”
1. **认为有 't Hooft 反常的理论“有病”或不自洽**：恰恰相反，'t Hooft 反常属于未被规范化的整体对称性，理论完全自洽，且该反常是强耦合动力学的最锋利探针——它只是禁止你直接将此整体对称性耦合到动态规范场。
2. **以为微扰三角图反常为零就万事大吉**：忽略全局反常（如 Witten $SU(2)$ 反常或离散对称性混合反常）会导致写出表面满足所有 $\text{Tr}(T^a\{T^b,T^c\})=0$ 却根本无法定义配分函数符号的不自洽理论。
3. **误认为 't Hooft 反常只能由无质量粒子（Goldstone 或复合费米子）匹配**：在 $d \ge 3$ 维中，对于离散或高形式对称性的反常，对称性保持（Symmetry-preserving）的非平凡有能隙 TQFT 同样可以饱和反常（但在特定连续对称性或 4D 手征对称性中可进一步排除 TQFT）。

#### 经典教材与综述锚点
- Weinberg, *The Quantum Theory of Fields*, Vol. 2, Ch. 22
- Harvey, *TASI 2003 Lectures on Anomalies*
- Witten, *An $SU(2)$ Anomaly*, Phys. Lett. B 117 (1982); *Fermion Path Integrals and Topological Phases*, Rev. Mod. Phys. 88 (2016)
- Gaiotto, Kapustin, Komargodski, Seiberg, *Theta, Time Reversal, and Temperature*, JHEP 05 (2017)

---

### TH1.4 广义整体对称性（Higher-form 与非可逆对称性）
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F2.7`, `TH1.3`, `TH7.3`, `TH7.4` | **解锁下游**：`EW5.3`, `TH1.5`, `TH1.7`, `TH3.6`, `TH4.3`, `TH5.1`, `TH5.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 现代对称性定义：对称性即拓扑缺陷算符（Topological Defect Operators, TDO），$p$-form 对称性由余维数 $p+1$ 的拓扑算符 $U_g(M_{d-p-1})$ 生成，作用于 $p$ 维带电延展算符（$p=0$ 为点算符，$p=1$ 为 Wilson/'t Hooft 线算符）
- 1-form 对称性核心范例：4D 纯 $SU(N)$ Yang-Mills 的电 $\mathbb{Z}_N^{(1)}$ 中心对称性（由 Gukov-Witten 拓扑面算符生成，对 Wilson 圈作链环 Linking 相位作用）、4D 自由麦克斯韦理论的 $U(1)_e^{(1)} \times U(1)_m^{(1)}$ 1-form 对称性
- 广义对称性的自发破缺与相分类：Wilson 圈周长律（Perimeter Law）等价于 $\mathbb{Z}_N^{(1)}$ 自发破缺（解禁闭相）；面积律（Area Law）等价于 $\mathbb{Z}_N^{(1)}$ 保持（禁闭相）；麦克斯韦光子作为 $U(1)_e^{(1)}$ 自发破缺的 Goldstone 玻色子
- 规范化（Gauging）广义对称性与对偶对称性：在 $d$ 维规范化离散 $p$-form 对称性 $A^{(p)}$ 涌现出 $(d-p-2)$-form 量子对偶对称性 $\hat{A}^{(d-p-2)}$（如 4D $SU(N)$ 规范化 $\mathbb{Z}_N^{(1)}$ 得到 $PSU(N) = SU(N)/\mathbb{Z}_N$ 并改变全局线算符谱）
- Higher-group 结构（如 2-group 中背景场满足 $dB_3 = \frac{\kappa}{2\pi} c_2(F)$）与非可逆对称性（Non-invertible Symmetries / Categorical Symmetries）：融并规则 $U_a \times U_b = \sum_c N_{ab}^c U_c$（如 2D Ising Kramers-Wannier 对偶线、4D QED 中 ABJ 反常导致的 $\mathbb{Q}/\mathbb{Z}$ 非可逆手征对称性）

#### 硬核自检判据
- **L2 判据**：能立刻读出任意给定规范群 $G$ 与物质场表示下的电/磁 1-form 对称性（例如为何加入基本表示夸克会显式破缺 $SU(N)$ 的 $\mathbb{Z}_N^{(1)}$，而加入伴随表示物质场保留 $\mathbb{Z}_N^{(1)}$）；能区分具有相同李代数但不同全局形式的规范理论（如 $SU(N)$ vs $PSU(N)_n$）。
- **L3 判据**：对 4D 自由麦克斯韦理论，写出电、磁 1-form 对称性的守恒 2-form 流 $J_e = \frac{2}{e^2} \star F, J_m = \frac{1}{2\pi} F$，验证其混合 't Hooft 反常 $\frac{i}{2\pi}\int B_e^{(2)} \wedge d B_m^{(2)}$，并由此证明光子无质量受到广义 Goldstone 定理保护；写出 4D $SU(N)$ 与 $PSU(N)$ 允许的互局域（Mutually Local）Wilson/'t Hooft 线算符格点。
- **L4 判据**：能在存在 ABJ 反常的 4D 无质量 QED 中构造堆叠了分数量子霍尔 TQFT 的非可逆轴矢对称性缺陷 $\mathcal{D}_{p/N}(M_3)$，计算其对 't Hooft 线的非可逆作用（产生 Witten 效应膜），或利用 Symmetry TFT（SymTFT）分析全局拓扑结构。

#### 常见“伪懂陷阱”
1. **把“规范对称性”和“广义整体对称性”混为一谈**：规范冗余不是对称性，但规范理论的拓扑结构会产生真正的整体高形式对称性（如电中心对称性与磁通对称性），它们作用于规范不变的延展算符（Wilson/'t Hooft 圈）并有严格的 Ward 恒等式。
2. **以为 $SU(N)$ 和 $SU(N)/\mathbb{Z}_N$ 是“完全相同的物理理论”**：两者具有相同的局域关联函数与微扰费曼规则，但在非平凡时空流形上的配分函数、允许的线算符谱（以及相应的全局相变与 $\theta$ 周期性：$2\pi$ vs $2\pi N$）截然不同。
3. **误解非可逆对称性为“被显式破坏的近似对称性”**：非可逆对称性缺陷仍然是严格拓扑的（在时空形变下关联函数不变）并给出精确选择定则，只是其算符代数不再是群而是融合范畴（Fusion Category），算符没有逆元（$U \times U^\dagger$ 产生凝聚缺陷而非单位元）。

#### 经典教材与综述锚点
- Gaiotto, Kapustin, Seiberg, Willett, *Generalized Global Symmetries*, JHEP 02 (2015)
- McGreevy, *Generalized Symmetries in Condensed Matter*, Annu. Rev. Condens. Matter Phys. 14 (2023)
- Brennan & Hong, *Introduction to Generalized Global Symmetries in QFT and Particle Physics* (Lecture Notes)
- Shao, *What's Done Cannot Be Undone: TASI Lectures on Non-Invertible Symmetries*

---

### TH1.5 禁闭机制与对偶图像
- **分层**：`[核心必通]` | **前置依赖**：`F1.6`, `F3.5`, `TH1.1`, `TH1.2`, `TH1.4` | **解锁下游**：`QCD4.6`, `TH2.5`, `TH3.5`, `TH5.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 禁闭的严格序参量：纯 Yang-Mills 中 Wilson 圈面积律 $\langle W(C) \rangle \sim e^{-\sigma \text{Area}(C)}$、Polyakov 圈期望值与有限温退禁闭相变（$\mathbb{Z}_N^{(1)}$ 破缺）；Fredenhagen-Marcu 判据与存在动力学基本夸克时的“弦断裂”（String Breaking，Higgs 相与禁闭相连续性 Fradkin-Shenker 定理）
- 't Hooft 对偶算符代数：$W(C) T(C') = e^{2\pi i k/N} T(C') W(C)$ 及其对 4D 规范理论红外相的穷举分类（Higgs 相、禁闭相、库仑相、斜禁闭相 Oblique Confinement）
- 对偶超导图像（Dual Meissner Effect）：磁单极凝聚挤压色电通量管（Flux Tube）形成线性势 $V(R) = \sigma R$；Abelian 投影（Maximal Abelian Gauge）与中心涡旋（Center Vortices）图像
- Polyakov 3D 紧致 QED（2+1D Georgi-Glashow 模型）的严格半经典禁闭证明：磁单极-瞬子等离子体 Debye 屏蔽对偶光子，产生质量间隙 $m_\gamma \sim e^{-S_0/2}$ 与 Wilson 圈面积律
- 紧化形变机制（Deformed Yang-Mills on $\mathbb{R}^3 \times S^1$）：双迹形变稳定中心对称性，利用单极-瞬子与 Bions 在弱耦合解析实现禁闭与手征破缺

#### 硬核自检判据
- **L2 判据**：能清晰区分纯胶子规范理论中的“严格禁闭（线性势到无穷远）”与真实 QCD（含轻夸克）中的“弦断裂 + 色单态强子谱”，并解释 Fradkin-Shenker 定理为何说明基本表示 Higgs 相与禁闭相之间不存在局域或 1-form 序参量相变。
- **L3 判据**：合上书完整复现 Polyakov 2+1D 紧致 QED 的禁闭推导：将对偶光子写为周期标量 $\sigma$，对稀薄磁单极-瞬子气求和得到 Sine-Gordon 有效作用量 $S_{\text{eff}} = \int d^3x \left[\frac{g^2}{32\pi^2}(\partial\sigma)^2 - 2\zeta \cos\sigma\right]$，并利用畴壁孤子解算出 Wilson 圈的弦张力 $\sigma_{\text{string}} \propto \sqrt{\zeta}$。
- **L4 判据**：能将 't Hooft 圈与 Wilson 圈的对偶代数推广到斜禁闭（双荷子凝聚）情形，或分析 $k$-弦张力（$k$-string tension）的 Casimir 标度 vs Sine 标度与格点 QCD / 全息计算的对比。

#### 常见“伪懂陷阱”
1. **认为“渐近自由 = 必然禁闭”或“跑动耦合红外发散就证明了禁闭”**：一圈微扰 $\beta$ 函数发散只表明微扰论失效，理论在红外完全可能落入非平凡 Banks-Zaks 共形不动点（如较多味数 $N_f$ 的 QCD）而不禁闭。
2. **用 Wilson 圈面积律作为真实含轻夸克 QCD 的禁闭定义**：在真实 QCD 中，当静态夸克-反夸克间距 $R$ 足够大时，真空会激发出轻夸克对扯断通量管，大 Wilson 圈最终服从**周长律**而非面积律！
3. **混淆普通超导体（电凝聚）与禁闭真空（磁凝聚）**：普通超导体排斥磁场并将磁通量挤压成 Abrikosov 涡旋（导致磁单极被线性势禁闭，而电荷被屏蔽）；QCD 禁闭需要其**电磁对偶**——磁荷凝聚并将**色电**通量挤压成强子弦。

#### 经典教材与综述锚点
- Greensite, *An Introduction to the Confinement Problem*, Lecture Notes in Physics
- Tong, *Lectures on Gauge Theory*, Ch. 2 & Ch. 5 (Confinement & Polyakov's Mechanism)
- Polyakov, *Gauge Fields and Strings*, Ch. 4
- Shifman, *Advanced Topics in Quantum Field Theory*, Ch. 10

---

### TH1.6 渐近级数与复现理论（Resurgence）
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `F1.6`, `F3.5`, `F4.1`, `TH1.1` | **解锁下游**：`TH4.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 渐近级数、Poincaré 展开与大阶行为（Large-order Behavior）：由鞍点作用量决定 $c_n \sim A^{-n} \Gamma(n+b)$（Lipatov 瞬子大阶分析 vs IR/UV Renormalon 的 $n!$ 增长）
- Borel 变换与 Borel-Écalle 重求和：Borel 平面奇点结构（瞬子-反瞬子分支点、Renormalon 极点）、Stokes 射线与左右侧向 Borel 和 $\mathcal{S}_{\pm}$ 的虚部模糊度（Ambiguity）
- 跨级数（Trans-series）结构：微扰级数、指数非微扰扇区 $e^{-k S_I/g^2}$ 与对数项 $\ln(1/g^2)$ 的统一形式
- 复现关系（Resurgent Relations）与模糊度抵消：微扰扇区侧向 Borel 和的虚部与瞬子-反瞬子双峰（Bion）鞍点在 Bogomol'nyi-Zinn-Justin（BZJ）处方下的虚部精确相消
- Lefschetz 顶针（Lefschetz Thimbles）与复化路径积分中的鞍点贡献（Stokes 现象）

#### 硬核自检判据
- **L2 判据**：能从 Borel 平面上奇点的位置 $t_*$ 立即读出对应非微扰效应的指数压低因子 $e^{-t_*/g^2}$，并解释为何存在实正轴奇点时单纯微扰 Borel 求和是不唯一的（必须与非微扰跨级数配对）。
- **L3 判据**：对 0D $\phi^4$ 积分或量子力学双阱势（Double-well Potential），独立计算微扰级数的 Borel 变换与侧向积分虚部，并验证其与双瞬子（Instanton-Anti-instanton）BZJ 积分的虚部在领头阶精确抵消；对一维 Airy 积分画出其 Stokes 射线与 Lefschetz 顶针变化。
- **L4 判据**：能在 2D $\mathbb{CP}^{N-1}$ 模型或 $\mathbb{R}^3 \times S^1$ 形变 Yang-Mills 中构建跨级数并检验红外 Renormalon 奇点与中性 Bion（Neutral Bion）半经典构型之间的复现对应关系。

#### 常见“伪懂陷阱”
1. **认为“微扰级数发散说明微扰论丢失了全部非微扰信息”**：复现理论的核心洞见恰恰相反——在许多量子力学与 QFT 系统中，微扰级数的高阶系数的精细渐近行为精确编码了瞬子扇区周围的微扰涨落系数（Perturbative/Non-perturbative resurgence）。
2. **把 Renormalon 与瞬子混为一谈**：在 4D QCD 中，瞬子-反瞬子奇点位于 Borel 平面 $t = 16\pi^2$（对应 $e^{-16\pi^2/g^2} \sim (\Lambda/Q)^{2\beta_0}$），而领头 IR Renormalon 位于离原点近得多的位置 $t = 2/\beta_0$（对应 $(\Lambda/Q)^4$），两者在 4D $\mathbb{R}^4$ 上来源与位置均不同。

#### 经典教材与综述锚点
- Dunne & Ünsal, *New Nonperturbative Methods in Quantum Mechanics: From Large-N Orbifold Equivalence to Bions and Resurgence*, Annu. Rev. Nucl. Part. Sci. 66 (2016)
- Mariño, *Lectures on Non-Perturbative Effects in Large $N$ Gauge Theories, Matrix Models and Strings*, Fortsch. Phys. 62 (2014)
- Dorigoni, *An Introduction to Resurgence, Trans-Series and Alien Calculus*, Annals Phys. 409 (2019)

---

### TH1.7 拓扑量子场论（TQFT）与 Chern-Simons 理论
- **分层**：`[分支拓展]` | **前置依赖**：`F1.3`, `TH1.3`, `TH1.4` | **解锁下游**：`TH2.2`, `TH4.6`, `TH5.1`, `TH5.7`, `QP4.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- Atiyah-Segal 公理化 TQFT：从配边范畴（Cobordism Category）到希尔伯特空间范畴的函子（$Z(M_{d-1}) = \mathcal{H}(M_{d-1})$，胶合公理与 $Z(M_{d-1}\times S^1) = \dim \mathcal{H}(M_{d-1})$）；Schwarz 型（无度规依赖）与 Witten 上同调型 TQFT
- 3D Chern-Simons 理论：$S_{\text{CS}} = \frac{k}{4\pi}\int \text{Tr}\left(A\wedge dA + \frac{2}{3} A\wedge A\wedge A\right)$、大规范变换下的能级量子化（$k \in \mathbb{Z}$ for $SU(N)$）、框架反常（Framing Anomaly）
- Abelian $U(1)_k$ 与 $BF$ 理论：环面 $T^2$ 上的基态简并度、Wilson 圈的统计自旋 $h = q^2/(2k)$ 与分数编织相位（Anyons 任意子）、$K$-矩阵形式与分数量子霍尔效应
- Non-Abelian $SU(N)_k$ Chern-Simons 与 2D WZW 共形场论的体-边对应（CS/WZW 对应）：环面希尔伯特空间维数等于手征仿射 Kac-Moody 可积表示数、Verlinde 公式、模 $S, T$ 矩阵
- Wilson 圈期望值与三维纽结不变量（Jones 多项式、HOMFLY-PT 多项式、绞结关系 Skein Relation）

#### 硬核自检判据
- **L2 判据**：能解释为何 Chern-Simons 作用量虽然在局域规范变换下只变一个边界项，但仍要求能级 $k$ 为整数；能区分阿贝尔任意子（一维编织表示）与非阿贝尔任意子（如 $SU(2)_2$ Ising 任意子 / $SU(2)_3$ Fibonacci 任意子），并说清 CS 与 2D 手征边缘态的对应。
- **L3 判据**：独立推导 $U(1)_k$ Chern-Simons 理论在 $T^2 \times \mathbb{R}$ 上的正则量子化，求出 Wilson 圈代数 $W_1 W_2 = e^{2\pi i/k} W_2 W_1$ 与 $k$ 重基态简并；验证大规范变换下 $S_{\text{CS}}[A^g] - S_{\text{CS}}[A] = 2\pi k \cdot w(g)$；用 2D 边界条件从 3D CS 作用量导出 2D 手征玻色子/WZW 作用量。
- **L4 判据**：能计算给定 3D 阿贝尔/非阿贝尔 CS-物质场理论的 Level-Rank 对偶（如 $SU(N)_k \leftrightarrow U(k)_{-N}$ 精确带 Spin 结构形式），或利用外科手术（Surgery）与模 $S, T$ 矩阵计算 $S^3$ 或 Lens 空间上的配分函数与链环不变量。

#### 常见“伪懂陷阱”
1. **认为 Chern-Simons 理论的观测量完全与时空度规无关、没有任何量子修正**：虽然经典作用量不含度规，但量子化中的规范固定引入了度规依赖，产生依赖于三维流形标架（Framing）的引力 Chern-Simons 抵消项；且非阿贝尔 $SU(N)_k$ 的一圈重整化会将物理能级平移为 $k \to k + N$（在正则化方案下）。
2. **忽略自旋结构（Spin TQFT）的必要性**：以为 $U(1)_k$ 在任意定向三维流形上都对任意整数 $k$ 良定义；实际上当 $k$ 为奇数时，大规范不变性要求流形带有自旋结构（理论包含透明费米子线），只有偶数 $k$ 才是纯玻色 TQFT。

#### 经典教材与综述锚点
- Witten, *Quantum Field Theory and the Jones Polynomial*, Commun. Math. Phys. 121 (1989)
- Dunne, *Aspects of Chern-Simons Theory* (Les Houches Lectures)
- Tong, *Lectures on the Quantum Hall Effect*, Ch. 5 (Chern-Simons Theory)
- Atiyah, *Topological Quantum Field Theories*, Publ. Math. IHES 68 (1988)
