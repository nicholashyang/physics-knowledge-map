---
module: "TH2"
domain: "04_HEP_TH_Formal"
title: 共形场论、超对称与可积系统
node_count: 7
core_count: 3
branch_count: 4
interface_count: 0
tags:
  - hep-th
  - cft
  - bootstrap
  - susy
  - integrability
  - positivity
---

# TH2 · 共形场论、超对称与可积系统（CFT, SUSY & Integrability）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块聚焦强耦合量子场论的三大精确解析与非微扰引擎：**共形对称性（CFT 与自举）、超对称（全纯性与电磁对偶）以及可积性与解析 S 矩阵约束**。无论走向弦论/全息对偶，还是现代 EFT 正性边界与统计临界现象，此处的标度维数、OPE、超势全纯性与幺正交叉约束都是绕不过去的核心语言。

---

## 模块内部依赖图

```mermaid
flowchart LR
    TH2_1["TH2.1 共形场论基础"]
    TH2_2["TH2.2 二维 CFT 与 Virasoro 代数"]
    TH2_3["TH2.3 共形自举"]
    TH2_4["TH2.4 N=1 超对称与超空间"]
    TH2_5["TH2.5 Seiberg 对偶与 SW 理论"]
    TH2_6["TH2.6 可积场论与 N=4 SYM"]
    TH2_7["TH2.7 正性边界与 S 矩阵自举"]

    TH2_1 --> TH2_2
    TH2_1 --> TH2_3
    TH2_1 --> TH2_6
    TH2_2 --> TH2_3
    TH2_3 --> TH2_7
    TH2_4 --> TH2_5
    TH2_4 --> TH2_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **TH2.1** | 共形场论基础（任意维 $SO(d,2)$ 与共形块） | `[核心必通]` | `F1.4`, `F1.8`, `F2.7`, `F5.2`, `TH7.2`, `TH7.5`, `TH7.6` | `QCD6.1`, `TH2.2`, `TH2.3`, `TH2.6`, `TH3.1`, `TH3.4`, `TH4.3`, `TH5.2`, `TH5.3`, `TH5.4`, `TH6.2`, `COS5.5` | 待测 | L3 |
| **TH2.2** | 二维 CFT 与 Virasoro 代数 | `[核心必通]` | `F1.2`, `F2.6`, `F2.7`, `F5.2`, `TH1.7`, `TH2.1` | `TH2.3`, `TH3.1`, `TH3.2`, `TH3.7`, `TH5.2`, `TH5.3`, `TH6.2` | 待测 | L3 |
| **TH2.3** | 共形自举（Conformal Bootstrap） | `[分支拓展]` | `F4.3`, `F5.2`, `TH2.1`, `TH2.2`, `TH7.6` | `TH2.7`, `TH3.4`, `TH5.2`, `COS5.5` | 待测 | L2 |
| **TH2.4** | $\mathcal{N}=1$ 超对称场论与超空间 | `[核心必通]` | `F1.3`, `F1.4`, `F1.8`, `F2.6`, `TH1.1` | `TH2.5`, `TH2.6`, `TH3.2`, `TH3.3`, `TH5.5` | 待测 | L3 |
| **TH2.5** | 强耦合超对称规范理论：Seiberg 对偶与 Seiberg-Witten 理论 | `[分支拓展]` | `F2.3`, `F2.5`, `F5.5`, `TH1.1`, `TH1.3`, `TH1.5`, `TH2.4` | `TH3.3`, `TH3.4`, `TH3.5`, `TH5.5` | 待测 | L2 |
| **TH2.6** | 可积场论与 $\mathcal{N}=4$ SYM 可积性 | `[分支拓展]` | `F1.2`, `F4.1`, `TH1.2`, `TH2.1`, `TH2.4` | `TH3.4`, `TH4.2` | 待测 | L2 |
| **TH2.7** | 正性边界与 S 矩阵自举 | `[分支拓展]` | `F1.2`, `QCD3.1`, `TH2.3` | `TH3.6`, `TH4.4`, `COS5.5` | 待测 | L2 |

---

## 节点详细档案

### TH2.1 共形场论基础（任意维 $SO(d,2)$ 与共形块）
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `F1.8`, `F2.7`, `F5.2`, `TH7.2`, `TH7.5`, `TH7.6` | **解锁下游**：`QCD6.1`, `TH2.2`, `TH2.3`, `TH2.6`, `TH3.1`, `TH3.4`, `TH4.3`, `TH5.2`, `TH5.3`, `TH5.4`, `TH6.2`, `COS5.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 任意维（$d \ge 3$）共形群 $SO(d,2)$（欧氏 $SO(d+1,1)$）：平移 $P_\mu$、洛伦兹 $M_{\mu\nu}$、标度变换 $D$ 与特殊共形变换 $K_\mu$ 的对易代数；嵌入空间形式（Embedding Space Formalism）
- 径向量子化（Radial Quantization，映射 $\mathbb{R}^d \to \mathbb{R} \times S^{d-1}$）与态-算符对应（State-Operator Correspondence）
- 共形主算符（Primary Operators，$[K_\mu, \mathcal{O}(0)] = 0$）与后代算符（Descendants）；幺正性下界（Unitarity Bounds：标量 $\Delta \ge \frac{d-2}{2}$，自旋 $\ell \ge 1$ 算符 $\Delta \ge \ell + d - 2$）
- 共形对称性唯一确定 2 点与 3 点函数形式（至多差 OPE 系数 $f_{ijk}$）；4 点函数与共形交比（Cross-ratios $u, v$）
- 算符乘积展开（OPE）在有限收敛半径内的收敛性；共形块（Conformal Blocks $G_{\Delta,\ell}(u,v)$）及其满足的二阶共形 Casimir 微分方程（Dolan-Osborn 闭式解）
- 能动量张量 $T_{\mu\nu}$ 的迹反常（Weyl Anomaly：$a$-定理与 $c$-系数）

#### 硬核自检判据
- **L2 判据**：能立刻读懂任意维 CFT 文献中的 CFT 数据 $\{\Delta_i, \ell_i, f_{ijk}\}$、交比 $(u,v)$ 或 $(z,\bar{z})$ 记号，并能由幺正性下界判断一个给定 $(\Delta,\ell)$ 算符是否为自由场、守恒流或违反幺正性。
- **L3 判据**：合上书用特殊共形变换（或反演 $x^\mu \to x^\mu/x^2$）严格证明不同标度维数的主标量算符 2 点函数正交、唯一确定 3 点函数坐标依赖；在径向量子化中利用 $K_\mu^\dagger = P_\mu$ 推导标量与自旋-$\ell$ 算符的幺正性下界；从二阶 Casimir 算符写出标量 4 点共形块微分方程并求 $d=2, 4$ 维解析解。
- **L4 判据**：能用嵌入空间形式构造带自旋外腿（如 $J_\mu, T_{\mu\nu}$）的 3 点张量结构与微分移位算符，并处理洛伦兹特征下（Lorentzian CFT）光锥奇点与 Regge 极限中的解析延拓。

#### 常见“伪懂陷阱”
1. **混淆“标度不变性（Scale Invariance）”与“共形不变性（Conformal Invariance）”**：标度不变只要求 $T^\mu_\mu = \partial_\mu V^\mu$（维里流），共形不变要求 $T^\mu_\mu = 0$（可改进为无迹）；在 2D 幺正紧致理论中 Polchinski-Zamolodchikov 证明两者等价，而在 $d=4$ 存在非幺正反例（如特定矢量理论）且一般需要额外条件。
2. **把 CFT 的 OPE 当作普通 QFT 中的渐近短距离展开**：在 CFT 中，借由态-算符对应，只要插入的两个算符被一个不包含其他算符的球面包围，OPE 就是**绝对收敛的精确展开**，而非渐近级数。
3. **在洛伦兹时空中盲目套用欧氏因果排序**：欧氏关联函数对称且无支割线，但解析延拓到洛伦兹时空时，不同算符排序对应不同的 $i\varepsilon$ 处方（绕过光锥支点），会导致时间序与非时间序关联函数（OTOC）行为截然不同。

#### 经典教材与综述锚点
- Simmons-Duffin, *TASI Lectures on the Conformal Bootstrap* (Ch. 1–3, Foundations of CFT)
- Qualls, *Lectures on Conformal Field Theory*
- Rychkov, *EPFL Lectures on Conformal Field Theory in $D \ge 3$ Dimensions*
- Dolan & Osborn, *Conformal Partial Waves and the Operator Product Expansion*, Nucl. Phys. B 678 (2004)

---

### TH2.2 二维 CFT 与 Virasoro 代数
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F2.6`, `F2.7`, `F5.2`, `TH1.7`, `TH2.1` | **解锁下游**：`TH2.3`, `TH3.1`, `TH3.2`, `TH3.7`, `TH5.2`, `TH5.3`, `TH6.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 2D 无穷维局部共形对称性：全纯/反全纯坐标 $(z,\bar{z})$、能动量张量 $T(z)$ 的 $TT$ OPE 与中心荷 $c$、Schwarzian 导数与平面-柱面映射（Casimir 能量 $-c/24$）
- Virasoro 代数 $[L_m, L_n] = (m-n)L_{m+n} + \frac{c}{12}m(m^2-1)\delta_{m+n,0}$、Verma 模、Kac 行列式与零态（Null States / Singular Vectors）
- Belavin-Polyakov-Zamolodchikov（BPZ）方程与极小模型（Minimal Models $\mathcal{M}(p,q)$）：幺正离散系列 $c = 1 - \frac{6}{m(m+1)}$（Ising $c=1/2$、Tricritical Ising $c=7/10$、3-state Potts $c=4/5$）与融并规则
- 经典自由与代数构造：自由玻色子（紧化半径 $R$ 与 $T$-对偶 $R \leftrightarrow \alpha'/R$）、自由费米子与玻色化（Bosonization）、$bc/\beta\gamma$ 鬼系统、WZW 模型与 Sugawara 构造
- 环面配分函数与模不变性（Modular Invariance $PSL(2,\mathbb{Z})$：$T: \tau\to\tau+1$，$S: \tau\to -1/\tau$）、Verlinde 公式与高能态密度的 Cardy 公式 $S = 2\pi\sqrt{\frac{c}{6}(L_0 - c/24)}$
- Zamolodchikov $c$-定理（沿 RG 流单调递减的 $c$-函数）与边界 CFT（BCFT / Cardy 态）

#### 硬核自检判据
- **L2 判据**：给定一个 2D 理论（如自由标量、马约拉纳费米子、$bc$ 鬼场或 $SU(N)_k$ WZW 模型），能立刻算出中心荷 $c$ 与基本主算符的共形权重 $(h,\bar{h})$；能解释为何环面 $S$-变换将低温真空主导映射到高温态密度（Cardy 公式）。
- **L3 判据**：合上书用 $T(z)T(w)$ OPE 与围道积分推导 Virasoro 代数；计算第 2 层 Kac 行列式并推出 $c=1/2$（Ising 模型）中 $h=1/16$ 与 $h=1/2$ 算符的零态条件及 4 点函数二阶 BPZ 微分方程；验证自由紧致玻色子在环面上的配分函数满足 $T$ 与 $S$ 模不变性（利用 Poisson 求和），并推导 Cardy 熵公式。
- **L4 判据**：能用 Sugawara 构造和 Knizhnik-Zamolodchikov（KZ）方程求解 WZW 模型关联函数，或在非对角模不变量（ADE 分类）、$W$-代数或 Liouville CFT（DOZZ 三点函数）中处理非有理 CFT 结构。

#### 常见“伪懂陷阱”
1. **混淆“全局主算符（Quasi-primary）”与“Virasoro 主算符（Primary）”**：$T(z)$ 本身在 $SL(2,\mathbb{C})$ 下是准主算符（$h=2$），但在完整 Virasoro 代数下并非主算符（因 $L_2 |T\rangle = \frac{c}{2}|0\rangle \neq 0$），坐标变换时多出 Schwarzian 导数反常项。
2. **忽略 Cardy 公式的适用条件**：Cardy 公式对**所有**紧致幺正 2D CFT 在 $E \to \infty$（固定 $c$）极限下普适成立，但要将其用于大 $c$ 全息黑洞熵的有限能量区（$E \sim c$），还必须额外假设轻态能谱满足稀疏条件（HKS 条件，Hartman-Keller-Stoica）。
3. **认为 $c < 1$ 的极小模型都是幺正的**：只有 $p = m+1, q = m$（$m \ge 3$）满足 Friedan-Qiu-Shenker 幺正性条件，例如描述 Lee-Yang 边缘奇点的 $\mathcal{M}(5,2)$（$c = -22/5$）是极其重要的非幺正 CFT。

#### 经典教材与综述锚点
- Di Francesco, Mathieu, Sénéchal, *Conformal Field Theory*, Ch. 5–10 & Ch. 15
- Ginsparg, *Applied Conformal Field Theory* (Les Houches Lectures)
- Blumenhagen & Plauschinn, *Introduction to Conformal Field Theory*
- Polchinski, *String Theory*, Vol. 1, Ch. 2

---

### TH2.3 共形自举（Conformal Bootstrap）
- **分层**：`[分支拓展]` | **前置依赖**：`F4.3`, `F5.2`, `TH2.1`, `TH2.2`, `TH7.6` | **解锁下游**：`TH2.7`, `TH3.4`, `TH5.2`, `COS5.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 4 点函数的交叉对称性（Crossing Symmetry / OPE 结合律）：$s$-道与 $t$-道共形块展开相等构成无穷维求和规则 $\sum_{\mathcal{O}} \lambda_{\phi\phi\mathcal{O}}^2 F_{\Delta,\ell}(u,v) = 0$
- 幺正性带来的正定性条件（$\lambda_{\phi\phi\mathcal{O}}^2 \ge 0$）与线性泛函排除法（Rattazzi-Rychkov-Tonni-Vichi, RRTV 算法）
- 数值共形自举：多关联函数（Mixed Correlators，如 $\langle \sigma\sigma\sigma\sigma \rangle, \langle \sigma\sigma\epsilon\epsilon \rangle, \langle \epsilon\epsilon\epsilon\epsilon \rangle$）导致的半定规划（Semidefinite Programming, SDPB）问题与 3D Ising / $O(N)$ 临界指数的高精度“孤岛（Islands）”定位
- 极值泛函法（Extremal Functional Method）提取高阶算符谱与 OPE 系数
- 解析共形自举：光锥极限（Lightcone Bootstrap, $z \to 0$ 先于 $\bar{z} \to 1$）与大自旋展开（Large-Spin Expansion），证明任何 $d \ge 3$ CFT 中必存在趋近双迹维数 $\Delta_{\ell} \to 2\Delta_\phi + 2n + \ell + \gamma(n,\ell)$ 的双扭度轨迹（Double-Twist Operators）
- 洛伦兹反演公式（Caron-Huot Lorentzian Inversion Formula）与 Mellin 空间自举（Polyakov Bootstrap）

#### 硬核自检判据
- **L2 判据**：能清晰讲出数值自举如何仅凭对称性、幺正性与少量相关算符个数假设（完全不依赖拉格朗日量或微扰论），把 3D Ising 模型的 $(\Delta_\sigma, \Delta_\epsilon)$ 压缩到 $10^{-6}$ 精度的微小孤岛中；能解释光锥极限下 $t$-道单位算符如何强制要求 $s$-道存在无穷多个大自旋双扭度算符。
- **L3 判据**：在 $d=4$ 或 $d=2$ 维中，针对单个相同标量算符的 4 点函数，写出交叉方程、在对称点 $z=\bar{z}=1/2$ 处按导数基底展开，并利用低阶导数泛函手推（或写简短脚本验证）领头标量算符维数上界 $\Delta_{\epsilon,\max}(\Delta_\phi)$；利用光锥展开导出领头双扭度算符在大自旋 $\ell \gg 1$ 下的反常维度标度 $\gamma_\ell \propto -c_{\mathcal{O}} \ell^{-\tau_{\min}}$（其中 $\tau_{\min} = \Delta_{\min} - \ell_{\min}$ 为最小扭度）。
- **L4 判据**：能用 Caron-Huot 洛伦兹反演公式从关联函数的双不连续性（Double Discontinuity, dDisc）解析重构大自旋 CFT 数据，或结合数值 SDPB 设置带全局对称性（如 $O(N)$、超对称或缺陷/边界）的混合关联函数自举问题。

#### 常见“伪懂陷阱”
1. **误以为数值自举的“扭结（Kink）”本身就是严格证明存在对应 CFT**：数值自举给出的是**严格排除区域**（绝对不可能存在幺正 CFT 的区域），边界上的尖点/孤岛强烈指向真实 CFT（如 3D Ising），但无法单独从有限导数阶数证明孤岛内部一定存在精确解。
2. **忽略洛伦兹反演公式在低自旋（$\ell \le \ell_*$）处的局限**：Caron-Huot 反演公式由于 Regge 行为收敛性只在 $\ell > 1$（对一般幺正 CFT）严格成立，因此领头标量算符（$\ell=0$）通常无法直接由解析反演唯一确定，仍需数值或额外信息。

#### 经典教材与综述锚点
- Simmons-Duffin, *TASI Lectures on the Conformal Bootstrap*
- Poland, Rychkov, Vichi, *The Conformal Bootstrap: Theory, Numerical Techniques, and Applications*, Rev. Mod. Phys. 91 (2019)
- Hartman, Mazáč, Rastelli, *Sphere Packing and Quantum Gravity*, JHEP 12 (2019) (解析泛函视角)
- Caron-Huot, *Analyticity in Spin in Conformal Theories*, JHEP 09 (2017)

---

### TH2.4 $\mathcal{N}=1$ 超对称场论与超空间
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F1.4`, `F1.8`, `F2.6`, `TH1.1` | **解锁下游**：`TH2.5`, `TH2.6`, `TH3.2`, `TH3.3`, `TH5.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Haag-Łopuszański-Sohnius 定理与超庞加莱代数：$\{Q_\alpha^I, \bar{Q}_{\dot{\alpha} J}\} = 2\sigma^\mu_{\alpha\dot{\alpha}} P_\mu \delta^I_J$、中心荷 $Z^{IJ}$ 与 $R$-对称性
- 无质量与有质量超多重态表示：手征多重态（Chiral）、矢量多重态（Vector）、引力超多重态与 BPS 短多重态（Short Multiplets）
- $\mathcal{N}=1$ 超空间（Superspace $(x^\mu, \theta^\alpha, \bar{\theta}^{\dot{\alpha}})$）、超协变导数 $D_\alpha, \bar{D}_{\dot{\alpha}}$、手征超场 $\Phi$、矢量超场 $V$ 与 Wess-Zumino 规范
- $\mathcal{N}=1$ 规范-物质场拉格朗日量：Kähler 势 $K(\Phi^\dagger e^{2V} \Phi)$、全纯超势 $W(\Phi)$、规范动能函数 $f(\Phi) W^\alpha W_\alpha$、辅助场 $F, D$ 消去与标量势 $V = |F|^2 + \frac{1}{2} D^a D^a$
- Seiberg 全纯性论证与超势非重整化定理（Non-Renormalization Theorem）：$W_{\text{eff}}$ 在微扰论任意阶不受重整化，仅可受非微扰效应修正；NSVZ 精确规范 $\beta$ 函数与 Konishi 反常
- 自发超对称破缺（SSB）：真空能量非负性 $E_{\text{vac}} \ge 0$、Goldstino、F-term（O'Raifeartaigh 模型）与 D-term（Fayet-Iliopoulos 项）破缺、Witten 指标 $\text{Tr}(-1)^F$ 与动力学超对称破缺（DSB）判据

#### 硬核自检判据
- **L2 判据**：给定任意 $\mathcal{N}=1$ 模型的场内容、规范群与超势 $W(\Phi)$，能迅速写出标量势（$F$-flat 与 $D$-flat 模空间方程）、分配反常自由的 $R$-荷，并判断微扰层面上是否存在超对称真空或失控方向（Runaway Directions）。
- **L3 判据**：合上书用超对称代数证明任意态能量 $E \ge 0$ 且 $E=0 \iff Q_\alpha|0\rangle = \bar{Q}_{\dot{\alpha}}|0\rangle = 0$；展开 Wess-Zumino 模型超空间作用量 $\int d^4\theta\, \Phi^\dagger\Phi + (\int d^2\theta\, W(\Phi) + \text{h.c.})$ 到分量场并消去辅助场 $F$；用背景场全纯性与 $U(1)_R$ 选律复现 Seiberg 对超势微扰非重整化定理的证明；验证 O'Raifeartaigh 模型中不存在同时满足所有 $\partial W/\partial \Phi_i = 0$ 的解并找出 Goldstino 方向。
- **L4 判据**：能用 Witten 指标分析纯 $\mathcal{N}=1$ $SU(N)$ SYM 的 $N$ 个超对称手征凝聚真空（$\langle \lambda\lambda \rangle \sim \Lambda^3 e^{2\pi i k/N}$），或区分全纯规范耦合 $\tau_{\text{hol}}$ 与正则归一化物理耦合 $g_{\text{can}}$ 之间的 Konishi/Jacobian 差异以推导 NSVZ 精确 $\beta$ 函数。

#### 常见“伪懂陷阱”
1. **误以为“非重整化定理意味着超势完全不变、波函数也不重整化”**：微扰论中 $W(\Phi)$ 确实无反项，但 Kähler 势 $K(\Phi^\dagger, \Phi)$ 存在波函数重整化 $Z_\Phi(\mu)$，将其重新正则归一化后，物理 Yukawa 耦合依然会随能标跑动（由反常维度 $\gamma_\Phi$ 驱动）；且非微扰瞬子/胶微子凝聚可以生成新的动态超势（如 ADS 超势）。
2. **忘记 Wess-Zumino 规范破坏了明显的超对称性**：在 WZ 规范中执行超对称变换后必须附带一个补偿规范变换才能保持在 WZ 规范内，这解释了为何物理分量场的超对称代数在规范理论中只在“模掉规范变换”的意义下闭合。
3. **误用 Witten 指标 $\text{Tr}(-1)^F = 0$ 作为超对称必然破缺的充分条件**：$\text{Tr}(-1)^F \neq 0$ 确凿保证了超对称**不破缺**，但 $\text{Tr}(-1)^F = 0$ 既可能意味着超对称破缺，也可能只是玻色零能态与费米零能态恰好成对抵消。

#### 经典教材与综述锚点
- Wess & Bagger, *Supersymmetry and Supergravity*
- Terning, *Modern Supersymmetry: Dynamics and Duality*, Ch. 1–4
- Weinberg, *The Quantum Theory of Fields*, Vol. 3 (Supersymmetry)
- Argurio, Bertolini, Ferretti, *Introduction to Supersymmetry* / Martin, *A Supersymmetry Primer*

---

### TH2.5 强耦合超对称规范理论：Seiberg 对偶与 Seiberg-Witten 理论
- **分层**：`[分支拓展]` | **前置依赖**：`F2.3`, `F2.5`, `F5.5`, `TH1.1`, `TH1.3`, `TH1.5`, `TH2.4` | **解锁下游**：`TH3.3`, `TH3.4`, `TH3.5`, `TH5.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- $\mathcal{N}=1$ 超对称 QCD（SQCD，$SU(N_c)$ 带 $N_f$ 对基本/反基本手征超场）的经典模空间（Higgs 分支，介子 $M^i_{\tilde{j}}$ 与重子 $B, \tilde{B}$）与量子相图：
  - $N_f < N_c$：Affleck-Dine-Seiberg（ADS）非微扰超势 $W_{\text{ADS}} = (N_c - N_f)\left(\frac{\Lambda^{3N_c - N_f}}{\det M}\right)^{\frac{1}{N_c - N_f}}$（$N_f = N_c - 1$ 来自单瞬子，$N_f < N_c - 1$ 来自胶微子凝聚）导致失控真空
  - $N_f = N_c$：量子形变模空间 $\det M - B\tilde{B} = \Lambda^{2N_c}$（禁闭伴随手征破缺）
  - $N_f = N_c + 1$：无手征破缺禁闭（s-confinement），低能有效超势由 $M, B, \tilde{B}$ 给出并精确满足全部 't Hooft 反常匹配
  - $\frac{3}{2} N_c < N_f < 3 N_c$：共形窗口（Conformal Window），相互作用超共形不动点（IR 强耦合电理论 vs 弱耦合磁理论）
- Seiberg 电-磁对偶（Infrared Duality）：电理论 $SU(N_c)$（$N_f$ 味）与磁理论 $SU(N_f - N_c)$（$N_f$ 味对偶夸克 + 规范单态介子 $M$ 及耦合 $W_{\text{mag}} = M q \tilde{q}$）流向同一红外物理；反常匹配、手征环（Chiral Ring）映射与质量形变检验
- $\mathcal{N}=2$ 超对称与 Seiberg-Witten（SW）精确解：库仑分支（Coulomb Branch）低能 $U(1)$ 有效作用量由单个全纯前势（Prepotential $\mathcal{F}(a)$）决定、特殊 Kähler 几何与 $SL(2,\mathbb{Z})$ 电-磁对偶单值性（Monodromy）
- SW 曲线（椭圆曲线 $y^2 = (x^2 - u)^2 - \Lambda^4$）与周期积分 $(a(u), a_D(u))$：在奇异点 $u = \pm \Lambda^2$ 处磁单极/双荷子变为无质量；加入 $\mathcal{N}=1$ 破缺质量项 $W = m\,\text{Tr}(\Phi^2)$ 触发磁单极凝聚，首次在 4D 连续场论中解析实现**对偶 Meissner 效应禁闭**

#### 硬核自检判据
- **L2 判据**：能完整画出 $\mathcal{N}=1$ $SU(N_c)$ SQCD 随 $N_f$ 变化的全部量子相区，解释为什么 $N_f \le \frac{3}{2} N_c$ 时磁对偶理论变得红外自由（Free Magnetic Phase），以及为什么 Seiberg-Witten 曲线上仅凭渐近单圈对数和极小奇点假设就能唯一锁定全部非微扰多瞬子修正。
- **L3 判据**：合上书利用全部整体对称性（含反常自由 $U(1)_R$）与全纯性，推导 $N_f < N_c$ 的 ADS 超势形式；验证 $N_f = N_c + 1$ 与 Seiberg 磁对偶理论 $SU(N_f - N_c)$ 之间的全部 't Hooft 反常匹配（$[SU(N_f)_L]^3$, $[SU(N_f)_L]^2 U(1)_B$, $[SU(N_f)_L]^2 U(1)_R$, $U(1)_R$, $U(1)_R^3$）；由纯 $SU(2)$ $\mathcal{N}=2$ 理论一圈 $\beta$ 函数算出 $u \to \infty$ 处的 $SL(2,\mathbb{Z})$ 单值矩阵 $M_\infty$，并检验 $M_\infty = M_{\text{monopole}} M_{\text{dyon}}$。
- **L4 判据**：能运用 $a$-最大化（Intriligator-Wecht $a$-maximization）确定超共形 $R$-荷并识别偶然对称性（Accidental Symmetries，如介子触及幺正性下界解耦），或将 SW 理论推广到带物质场 $N_f \le 4$、Argyres-Douglas 非拉格朗日共形点及 Nekrasov 瞬子配分函数定位计算。

#### 常见“伪懂陷阱”
1. **把 Seiberg 对偶当成全能标下的精确等价（像 $\mathcal{N}=4$ S-对偶那样）**：$\mathcal{N}=1$ Seiberg 对偶是**红外对偶（IR Duality）**——电理论与磁理论在紫外具有完全不同的自由度与规范群，只是在低能重整化群流的终点落入同一个红外不动点/有效理论。
2. **误以为 Seiberg-Witten 禁闭证明了真实非超对称 QCD 的禁闭**：SW 理论中的磁单极凝聚依赖于 $\mathcal{N}=2 \to \mathcal{N}=1$ 软破缺下的阿贝尔库仑分支（存在伴随标量场实现 $SU(2) \to U(1)$ 破缺），而将伴随标量质量推向无穷大回到纯 Yang-Mills 时，全纯保护消失且解析控制中断。
3. **混淆全纯前势 $\mathcal{F}(a)$ 的微扰项与瞬子级数**：在 $\mathcal{N}=2$ 理论中，由于高阶超对称保护，微扰修正**仅停在单圈**（两圈及以上微扰修正严格为零），无穷多的高阶项全都是非微扰多瞬子贡献 $\sum_{k=1}^\infty c_k (\Lambda/a)^{4k}$。

#### 经典教材与综述锚点
- Intriligator & Seiberg, *Lectures on Supersymmetric Gauge Theories and Electric-Magnetic Duality*, Nucl. Phys. B Proc. Suppl. 45 (1996)
- Terning, *Modern Supersymmetry: Dynamics and Duality*, Ch. 5–11
- Bilal, *Duality in $\mathcal{N}=2$ SUSY $SU(2)$ Yang-Mills Theory: A Pedagogical Introduction to the Work of Seiberg and Witten*
- Tachikawa, *$\mathcal{N}=2$ Supersymmetric Dynamics for Pedestrians*, Lecture Notes in Physics 890

---

### TH2.6 可积场论与 $\mathcal{N}=4$ SYM 可积性
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `F4.1`, `TH1.2`, `TH2.1`, `TH2.4` | **解锁下游**：`TH3.4`, `TH4.2`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 1+1D 相对论可积量子场论：无穷多个高自旋守恒荷导致无粒子产生（No Particle Production）、动量集合守恒与多体 $S$-矩阵因子化为两体 $S$-矩阵乘积
- Yang-Baxter 方程（YBE）：$S_{12}(\theta_{12}) S_{13}(\theta_{13}) S_{23}(\theta_{23}) = S_{23}(\theta_{23}) S_{13}(\theta_{13}) S_{12}(\theta_{12})$、幺正性、交叉对称性与 CDD 因子；经典范例（Sine-Gordon、$O(N)$ 非线性 $\sigma$ 模型、Gross-Neveu 模型）
- 坐标与代数 Bethe Ansatz（Coordinate / Algebraic Bethe Ansatz）：海森堡 $XXX_{1/2}$ 自旋链的磁振子（Magnon）色散关系、Bethe 方程与热力学 Bethe Ansatz（TBA）
- 平面 $\mathcal{N}=4$ 超杨-米尔斯（Planar $\mathcal{N}=4$ SYM）中的可积性：单迹算符映射到周期自旋链，Minahan-Zarembo 发现单圈标量扇区伸缩算符（Dilatation Operator）等价于 $SO(6)$ 可积自旋链（$SU(2)$ 闭子扇区为 $XXX_{1/2}$）
- 任意 't Hooft 耦合 $\lambda$ 下的全圈渐近 Bethe Ansatz（Beisert $S$-矩阵、BES 穿衣相位 Dressing Phase）与有限长算符包裹修正（Wrapping Corrections）：Y-系统与量子谱曲线（Quantum Spectral Curve, QSC）
- 与全息对偶弦论的衔接：$\text{AdS}_5 \times S^5$ 世界面 Metsaev-Tseytlin 陪集 $\sigma$-模型的经典可积性（Lax 对与无穷单值荷），实现从弱耦合规范场论到强耦合弦论的精确插值

#### 硬核自检判据
- **L2 判据**：能解释为何高自旋守恒荷在 $d \ge 3$ 维平直时空中被 Coleman-Mandula 定理禁止，却在 1+1D 中免受限制并强制 $S$-矩阵因子化；能讲清平面 $\mathcal{N}=4$ SYM 中算符长度 $L$、磁振子激发数 $M$ 与反常维度 $\gamma(\lambda)$ 之间的映射关系。
- **L3 判据**：合上书用坐标 Bethe Ansatz 求解闭合 $XXX_{1/2}$ 自旋链的二磁振子本征态与 Bethe 方程；在 $\mathcal{N}=4$ SYM 的 $SU(2)$ 扇区（算符 $\text{Tr}(Z^{L-M} X^M)$）中，通过单圈标量四点顶点与规范/自能抵消论证伸缩算符 $D_2 = \frac{\lambda}{8\pi^2}\sum_{l=1}^L (1 - P_{l,l+1})$，并算出 Konishi 算符（$L=4, M=2$）的单圈反常维度 $\gamma_{\text{Konishi}}^{(1)} = \frac{12 g^2 N}{16\pi^2}$。
- **L4 判据**：能写出广义 $PSU(2,2|4)$ 中心扩张对称性对巨磁振子（Giant Magnon）色散关系 $\Delta - J = \sqrt{1 + \frac{\lambda}{\pi^2}\sin^2(p/2)}$ 的精确约束，或了解如何用量子谱曲线（QSC）计算高圈乃至强耦合非微扰反常维度。

#### 常见“伪懂陷阱”
1. **认为可积性对非平面 $\mathcal{N}=4$ SYM 也精确成立**：$\mathcal{N}=4$ SYM 的自旋链可积性仅在严格平面极限（$N \to \infty$）下精确；引入 $1/N$ 非平面修正会允许单迹算符分裂和融合（对应弦的相互作用），破坏严格自旋链可积性（尽管衍生出 Hexagon/Octagon 等结构常数计算方法）。
2. **忽略渐近 Bethe Ansatz（ABA）在短算符处的失效**：当微扰圈阶 $l$ 超过算符长度 $L$ 时，相互作用圈会“环绕整个自旋链一圈”（Wrapping Interactions，如 Konishi 算符在四圈处），此时仅靠 ABA 会得出错误结果，必须使用 Lüscher 修正、TBA 或 QSC。

#### 经典教材与综述锚点
- Dorey, *Exact $S$-Matrices* (Eötvös Summer School Lectures)
- Faddeev, *How Algebraic Bethe Ansatz Works for Integrable Model* (Les Houches Lectures)
- Beisert et al., *Review of AdS/CFT Integrability: An Overview*, Lett. Math. Phys. 99 (2012)
- Minahan, *Review of AdS/CFT Integrability, Chapter I.1: Spin Chains in $\mathcal{N}=4$ Super Yang-Mills*

---

### TH2.7 正性边界与 S 矩阵自举
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `QCD3.1`, `TH2.3` | **解锁下游**：`TH3.6`, `TH4.4`, `COS5.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 从紫外完备性到低能有效场论（EFT）的严格约束：并非任意低能 EFT 威尔逊系数都能嵌入局域、因果、洛伦兹不变且幺正的紫外理论
- Adams-Arkani-Hamed-Dubovsky-Nicolis-Rattazzi 经典正性界（Positivity Bounds）：利用前向散射振幅 $\mathcal{A}(s, t=0)$ 的解析性、Froissart-Martin 界（$|\mathcal{A}| < C s \ln^2 s$）、二次减除色散关系与光学定理，证明四导数算符 $\frac{c}{\Lambda^4}(\partial\phi)^4$ 必须满足 $c > 0$（等价于红外不存在超光速传播）
- 超越前向极限：非前向散射（$t$-导数展开）、固定-$t$ 色散关系与完整 $s$-$t$-$u$ 交叉对称性（Null Constraints 零约束）对高阶威尔逊系数给出**双边边界（Two-sided Bounds）**
- 几何视角：EFThedron（由正半定矩问题与全正性定义的多面体几何）与数值 $S$-矩阵自举（S-Matrix Bootstrap：用半定规划极值化耦合常数与检验 2D/4D 强子散射谱，如 Pion Bootstrap）
- 有引力或无质量 $t$-道极点时的推广：规避引力子 $1/t$ 极点的涂抹函数（Smearing over impact parameter $b$ / Caron-Huot 等人方法）及其与 Swampland 猜想的接口

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚为什么低能 EFT 中 $(\partial\phi)^4$ 系数为负会直接违背微观因果性与幺正性，以及为什么结合 $s$-$t$-$u$ 交叉对称性后，不仅能得到正号下界，还能得到高阶威尔逊系数的严格上界（自然性尺度 $c_n \sim \mathcal{O}(1)$）。
- **L3 判据**：合上书对无质量实标量场的 2-to-2 前向振幅 $\mathcal{A}(s,0) = c_2 s^2 + c_4 s^4 + \dots$，利用复 $s$-平面的围道变形、Crossing 对称性 $\mathcal{A}(s,0)=\mathcal{A}(-s,0)$ 和光学定理 $\text{Im}\mathcal{A}(s,0) = s \sigma_{\text{tot}}(s) > 0$，推导 $c_2 = \frac{2}{\pi}\int_{M^2}^\infty \frac{ds}{s^3}\text{Im}\mathcal{A}(s,0) > 0$；同时用非平凡背景场 $\phi = c_\mu x^\mu$ 上的小涨落色散关系验证 $c_2 < 0$ 导致超光速传播。
- **L4 判据**：能利用部分波展开（Gegenbauer 多项式）的 $t$-导数展开构造零约束（Null Constraints），并用半定规划（SDP）推导 8-维及 10-维标量或 SMEFT 算符威尔逊系数的双边闭区域，或处理无质量圈图 IR 对数发散对前向色散关系的修正。

#### 常见“伪懂陷阱”
1. **在存在无质量 $t$-道交换（尤其是引力子自旋-2 交换）时直接套用前向 $t=0$ 正性界**：引力子交换给出 $G_N s^2 / t$ 奇点，不仅在 $t=0$ 发散，而且其高能增长恰好达到二次减除边缘，盲目减除会毁掉严格正性（需要改用有限碰撞参数涂抹泛函，允许微小负值偏移 $\sim -\mathcal{O}(G_N M^2)$）。
2. **忽略树图 EFT 近似中的低能圈图支割线**：当低能理论包含无质量粒子时，支割线一直延伸到 $s=0$，简单泰勒展开 $\mathcal{A}(s) = c_2 s^2 + \dots$ 会被低能对数项 $s^2 \ln(-s)$ 破坏，必须采用有限能标弧段积分（Arc Variables）才能写出严格不含红外发散的正性界。

#### 经典教材与综述锚点
- Adams, Arkani-Hamed, Dubovsky, Nicolis, Rattazzi, *Causality, Analyticity and an IR Obstruction to UV Completion*, JHEP 10 (2006)
- de Rham, Kundu, Reece, Tolley, Zhou, *Snowmass White Paper: UV Constraints on IR Physics*
- Arkani-Hamed, Huang, Huang, *The EFT-Hedron*, JHEP 05 (2021)
- Kruczenski, Penedones, van Rees, *Snowmass White Paper: S-matrix Bootstrap*
