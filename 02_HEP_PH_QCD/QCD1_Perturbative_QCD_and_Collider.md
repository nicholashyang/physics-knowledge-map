---
module: "QCD1"
domain: "02_HEP_PH_QCD"
title: 微扰 QCD 与对撞机物理
node_count: 9
core_count: 6
branch_count: 3
interface_count: 0
tags:
  - hep-ph
  - qcd
  - pqcd
  - collider
---

# QCD1 · 微扰 QCD 与对撞机物理（Perturbative QCD & Collider Physics）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块是 **hep-ph QCD** 的核心腹地：覆盖从全过程截面（$e^+e^-$、DIS）到强子对撞机共线因子化、喷注物理、软共线大对数重求和，以及 TMD、小 $x$ 饱和与部分子簇射等主力方向。

---

## 模块内部依赖图

```mermaid
flowchart LR
    QCD1_1["QCD1.1 e+e- 湮灭与经典观测量"]
    QCD1_2["QCD1.2 DIS、部分子模型与 OPE"]
    QCD1_3["QCD1.3 DGLAP 演化与 PDF"]
    QCD1_4["QCD1.4 强子对撞机共线因子化"]
    QCD1_5["QCD1.5 喷注物理与喷注子结构"]
    QCD1_6["QCD1.6 软共线大对数与重求和"]
    QCD1_7["QCD1.7 横动量依赖因子化 TMD"]
    QCD1_8["QCD1.8 小 x 物理与胶子饱和"]
    QCD1_9["QCD1.9 部分子簇射与强子化模型"]

    QCD1_1 --> QCD1_5
    QCD1_1 --> QCD1_6
    QCD1_2 --> QCD1_3
    QCD1_3 --> QCD1_4
    QCD1_3 --> QCD1_8
    QCD1_4 --> QCD1_5
    QCD1_4 --> QCD1_6
    QCD1_4 --> QCD1_7
    QCD1_4 --> QCD1_9
    QCD1_5 --> QCD1_9
    QCD1_6 --> QCD1_7
    QCD1_6 --> QCD1_9
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **QCD1.1** | $e^+e^-$ 湮灭与经典微扰 QCD 观测量 | `[核心必通]` | `F1.1`, `F1.4`, `F1.5`, `QCD8.5`, `EW6.1`, `EW6.2`, `EW6.4` | `QCD1.5`, `QCD1.6`, `QCD2.3`, `QCD3.6`, `QCD6.1` | 待测 | L3 |
| **QCD1.2** | 深度非弹性散射（DIS）、部分子模型与 OPE | `[核心必通]` | `F1.2`, `F1.6`, `QCD8.6`, `EW6.4` | `QCD1.3`, `QCD4.1`, `QCD4.2`, `QCD7.1` | 待测 | L3 |
| **QCD1.3** | DGLAP 演化方程与部分子分布函数（PDF） | `[核心必通]` | `F1.4`, `QCD1.2` | `QCD1.4`, `QCD1.8`, `QCD4.2`, `QCD4.6`, `QCD5.5`, `QCD6.4`, `QCD7.1`, `EW1.5`, `EW4.6` | 待测 | L3 |
| **QCD1.4** | 强子对撞机共线因子化定理 | `[核心必通]` | `F1.3`, `F1.5`, `QCD1.3` | `QCD1.5`, `QCD1.6`, `QCD1.7`, `QCD1.9`, `QCD2.3`, `QCD2.7`, `QCD5.3`, `QCD5.4`, `QCD6.4`, `QCD6.7`, `EW1.3`, `EW1.7` | 待测 | L3 |
| **QCD1.5** | 喷注物理与喷注子结构 | `[核心必通]` | `F1.5`, `QCD1.1`, `QCD1.4`, `EW6.6` | `QCD1.9`, `QCD3.6`, `QCD5.5`, `QCD6.1`, `QCD6.3`, `QCD6.5`, `QCD6.6`, `EW5.2`, `EW5.6` | 待测 | L3 |
| **QCD1.6** | 软共线大对数与重求和 | `[核心必通]` | `F1.5`, `F1.6`, `F4.1`, `QCD1.1`, `QCD1.4` | `QCD1.7`, `QCD1.9`, `QCD3.5`, `QCD3.6`, `QCD6.1`, `QCD6.2`, `QCD6.3`, `QCD6.5`, `QCD7.3`, `EW1.5` | 待测 | L3 |
| **QCD1.7** | 横动量依赖因子化（TMD / CSS） | `[分支拓展]` | `QCD1.4`, `QCD1.6` | `QCD3.6`, `QCD4.2`, `QCD6.4` | 待测 | L2 |
| **QCD1.8** | 小 $x$ 物理与胶子饱和 | `[分支拓展]` | `F1.1`, `QCD1.3` | `QCD4.2`, `QCD4.7`, `QCD6.7`, `QCD7.1`, `QCD7.6`, `QCD7.7`, `EW4.6` | 待测 | L2 |
| **QCD1.9** | 部分子簇射与强子化模型 | `[分支拓展]` | `QCD1.4`, `QCD1.5`, `QCD1.6` | `QCD5.3`, `QCD5.4`, `QCD6.3`, `QCD6.6`, `EW5.2` | 待测 | L2 |

---

## 节点详细档案

### QCD1.1 $e^+e^-$ 湮灭与经典微扰 QCD 观测量
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F1.4`, `F1.5`, `QCD8.5`, `EW6.1`, `EW6.2`, `EW6.4` | **解锁下游**：`QCD1.5`, `QCD1.6`, `QCD2.3`, `QCD3.6`, `QCD6.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- $R$-ratio：$R(s) = \frac{\sigma(e^+e^-\to \text{hadrons})}{\sigma(e^+e^-\to \mu^+\mu^-)}=N_c \sum_q e_q^2 \left[1 + \frac{\alpha_s}{\pi} + \mathcal{O}(\alpha_s^2)\right]$
- NLO 实发射（$q\bar{q}g$）与虚修正（单圈顶点）在 DimReg 下 $1/\epsilon^2, 1/\epsilon$ 的显式相消
- 经典 Event Shapes：Thrust ($T$)、C-parameter、Heavy Jet Mass、Broadening（及二维/三维分布）
- 形状观测量的固定阶发散行为（$\sim \frac{\alpha_s}{1-T}\ln(1-T)$）与重求和动机

#### 硬核自检判据
- **L2 判据**：能读懂 $e^+e^-$ 3-jet 矩阵元、Sterman-Weinberg 喷注截面公式，并能解释为何 $\alpha_s/\pi$ 系数来自虚实组合而无任何共线对数 $\ln(Q/m_q)$。
- **L3 判据**：不看书完整算出 $e^+e^- \to \text{hadrons}$ 的 $\mathcal{O}(\alpha_s)$ 修正系数 $\frac{\alpha_s}{\pi}$（包括 3-体相空间在 $d=4-2\epsilon$ 维下的积分）；手推 $e^+e^- \to q\bar{q}g$ 领头阶 Thrust 分布 $\frac{1}{\sigma_0}\frac{d\sigma}{d\tau}$（$\tau = 1-T$）并在 $\tau \to 0$ 极限下提取 $\frac{2C_F\alpha_s}{\pi} \frac{\ln(1/\tau)}{\tau}$。
- **L4 判据**：能在 $e^+e^-$ 体系下处理新提出的 Event Shape（如 Energy-Energy Correlator, EEC）的 NLO 计算、端点奇点分析与非微扰强子化幂次修正分离。

#### 常见“伪懂陷阱”
1. **认为“只有 $R$ 无红外发散，所以虚修正本身也是有限的”**：虚修正在 $d=4$ 下单独是发散的，只是和实发射积分加起来才有限；而且即便无胶子发射，夸克自能波函数重整化也在物理规范与协变规范下分别起到关键抵消作用。
2. **忽略 Thrust 分布中 $q\bar{q}g$ 的三区域对称性**：计算 $\tau = 1 - \max_i x_i$ 时漏掉分段边界（$\tau \in [0, 1/3]$），导致相空间上下限写错。

#### 经典教材与综述锚点
- Ellis, Stirling, Webber, *QCD and Collider Physics*, Ch. 3
- Peskin & Schroeder, Ch. 17.1–17.3
- Campbell, Huston, Krauss, *The Black Book of Quantum Chromodynamics*, Ch. 2–3

---

### QCD1.2 深度非弹性散射（DIS）、部分子模型与 OPE
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F1.6`, `QCD8.6`, `EW6.4` | **解锁下游**：`QCD1.3`, `QCD4.1`, `QCD4.2`, `QCD7.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- DIS 运动学变量：$Q^2 = -q^2$, Bjorken $x = \frac{Q^2}{2P\cdot q}$, 非弹性度 $y = \frac{P\cdot q}{P\cdot k}$
- 强子张量 $W^{\mu\nu}$ 分解为结构函数 $F_1(x, Q^2), F_2(x, Q^2), F_3(x, Q^2)$（宇称破坏项）及纵结构函数 $F_L = F_2 - 2x F_1$
- 朴素部分子模型、Bjorken Scaling 与 Callan-Gross 关系（$F_2 = 2x F_1$ 检验夸克自旋 $1/2$）
- Wilson 算符乘积展开（OPE）：前向康普顿振幅 $T^{\mu\nu}$、局域算符矩阵元、Twist $= \Delta - s$ 分类、Nachtmann 矩与高扭度（Higher-twist）压低 $\sim (\Lambda_{\text{QCD}}^2/Q^2)$

#### 硬核自检判据
- **L2 判据**：能读懂强子张量的规范不变 Lorentz 分解，解释为何 QCD 修正会破坏 Callan-Gross 关系（使 $F_L \sim \mathcal{O}(\alpha_s) \neq 0$），并能区分 Bjorken 标度破坏的微扰对数源（DGLAP）与非微扰高扭度幂次源。
- **L3 判据**：从 $\text{Im}\, T^{\mu\nu}$ 出发用光学定理建立前向康普顿散射矩与部分子分布函数 Mellin 矩的对应（OPE 推导 $F_2$ 的 Mellin 矩）；算出 DIS $eq \to eqg$ 实发射带来的 $\mathcal{O}(\alpha_s)$ $F_L(x, Q^2)$ 贡献。
- **L4 判据**：能将 OPE 推广到极化 DIS（$g_1, g_2$ 结构函数、Wandzura-Wilczek 关系）或考虑重夸克质量阈值方案（SACOT / FONLL / RT 方案）。

#### 常见“伪懂陷阱”
1. **混淆 Bjorken $x$ 与共线动量分数 $\xi$**：只有在无质量目标且树图下 $x = \xi$；当引入高阶辐射时 $x \le \xi \le 1$（实发射带走动量），且当存在靶质量 $M_P$ 修正时二者不再相等（需用 Nachtmann 变量）。
2. **只知高扭度是“非微扰的”，却不知高扭度系数本身同样有微扰反常维度与重整化混合**，而且低 $Q^2$ 下截断微扰级数的 Renormalon 歧义与 Twist-4 幂次修正相互纠缠。

#### 经典教材与综述锚点
- Ellis, Stirling, Webber, Ch. 4
- Peskin & Schroeder, Ch. 17.4 & Ch. 18
- Manohar, *An Introduction to Spin Dependent Deep Inelastic Scattering* (OPE 与高扭度经典讲义)

---

### QCD1.3 DGLAP 演化方程与部分子分布函数（PDF）
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `QCD1.2` | **解锁下游**：`QCD1.4`, `QCD1.8`, `QCD4.2`, `QCD4.6`, `QCD5.5`, `QCD6.4`, `QCD7.1`, `EW1.5`, `EW4.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 裸 PDF 与重整化 PDF 的算符定义（光锥 Wilson 线连接的双局域算符）：$\overline{\text{MS}}$ PDF 定义
- Altarelli-Parisi 分裂函数 $P_{ij}(z)$（LO $P_{qq}, P_{qg}, P_{gq}, P_{gg}$；NLO/NNLO 结构）与 Plus-distribution $(1/(1-z))_+$
- DGLAP 积分-微分演化方程（单态 Singlet $q_S, g$ 耦合演化 vs 非单态 Non-singlet $q_{\text{NS}}$ 独立演化）
- 求和规则（Sum Rules）：价夸克数守恒（Adler / Gross-Llewellyn Smith）、动量守恒 $\sum_i \int_0^1 dx\, x f_i(x, \mu^2) = 1$
- Global PDF Fits（NNPDF、CT18、MSHT20）：参数化、Hessian vs Monte Carlo replica 误差方法、核修正与光子 PDF（LUXqed）

#### 硬核自检判据
- **L2 判据**：能读懂 DGLAP 演化方程及 Global Fit 论文中的 Hessian eigenvectors、$\chi^2$ tolerance ($\Delta \chi^2 > 1$) 争议与不同 PDF 组（如胶子在大 $x$ 区域）差异来源。
- **L3 判据**：利用物理图像或光锥微扰论从头推导 LO 分裂函数 $P_{qq}(z) = C_F \left(\frac{1+z^2}{1-z}\right)_+ + \frac{3}{2} C_F \delta(1-z)$（包括从电荷/重子数守恒定出 $\delta(1-z)$ 系数），并用 Mellin 矩验证动量求和规则下 $\gamma_{qq}(N=2) + \gamma_{gq}(N=2) = 0$。
- **L4 判据**：能推导并实现 NLO/NNLO 下 PDF 在 $\overline{\text{MS}}$ 中的因子化标度变化展开，或评估强子对撞机新观测量对现有 PDF 拟合的灵敏度（如 PDF profiling / reweighting）。

#### 常见“伪懂陷阱”
1. **将 PDF 视为普通概率密度而忽视其方案依赖性**：在 NLO 及以上，PDF 不再是物理观测量且不必恒正（特别是某些方案或极端 $x$ 下的胶子 PDF 可为负，只要卷积截面非负）；$\overline{\text{MS}}$ PDF 与 DIS PDF 之间相差一个有限重整化变换。
2. **忘记 Plus-distribution 的定义与标度变换**：直接把 $\int_a^1 dz\, f(z) (1/(1-z))_+$ 当作普通积分而漏掉边界减除项 $\int_0^a dz \frac{f(1)}{1-z}$。

#### 经典教材与综述锚点
- Altarelli & Parisi (1977)
- Collins, *Foundations of Perturbative QCD*, Ch. 6–8
- Kovarik, Nadolsky, Soper, *Hadronic structure in high-energy collisions* (RMP PDF review)

---

### QCD1.4 强子对撞机共线因子化定理
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F1.5`, `QCD1.3` | **解锁下游**：`QCD1.5`, `QCD1.6`, `QCD1.7`, `QCD1.9`, `QCD2.3`, `QCD2.7`, `QCD5.3`, `QCD5.4`, `QCD6.4`, `QCD6.7`, `EW1.3`, `EW1.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Drell-Yan 与一般强子-强子碰撞的共线因子化公式：
  $$\sigma_{AB\to X} = \sum_{a,b} \int dx_a dx_b\, f_{a/A}(x_a, \mu_F) f_{b/B}(x_b, \mu_F) \hat{\sigma}_{ab\to X}(x_a, x_b, \mu_F, \mu_R) + \mathcal{O}(\Lambda^p/Q^p)$$
- Drell-Yan NLO（实发射与虚修正、$qg$ 通道开启、$K$-factor $\sim 1.3$ 的起源）
- Higgs 产生（$gg \to H$ 重顶夸克有效顶点与 $K$-factor $\sim 2$）、$t\bar{t}$ 产生与强子亮度（Parton Luminosity）
- Collins-Soper-Sterman (CSS) 因子化证明核心：Landau 方程、Pinch 表面、Glauber 胶子区域与轮廓形变（Contour deformation）使 Glauber 极点抵消（以及高扭度/特定观测量下因子化破缺的机理）

#### 硬核自检判据
- **L2 判据**：能讲清楚为什么 Drell-Yan 的共线因子化需要用轮廓形变绕开 Glauber 胶子极点，以及为什么高阶计算中“因子化标度 $\mu_F$ 变大时 PDF 变还是部分子截面变”满足 $\mu_F$ 抵消到截断阶数之外。
- **L3 判据**：手算 Drell-Yan 树图截面与 $qg \to \gamma^* q$ 实发射在共线极限下的质量因子化减除（$\overline{\text{MS}}$ 减除 $-\frac{\alpha_s}{2\pi}\frac{1}{\epsilon} P_{qg}(z)$ 后得到有限硬系数函数 $C_{qg}(z)$）；能写出 $\mu_F$ 标度演化对固定阶截面的补偿项结构。
- **L4 判据**：能判断非单态/有色末态特定关联观测量（如高阶背对背喷注方位角关联或某些衍射过程）是否存在因子化破缺（Factorization breaking via Glauber gluons）。

#### 常见“伪懂陷阱”
1. **认为因子化在所有强子对撞机观测量上都“天然成立”**：事实上仅对足够包容（Inclusive）且 IRC-safe 的硬标度观测量严格证明了共线因子化；对双部分子散射、某些背对背强子关联等，Glauber 胶子可破坏标准因子化。
2. **把 $\mu_F$ 和 $\mu_R$ 的物理角色混为一谈**：$\mu_R$ 是紫外减除标度，控制 $\alpha_s$ 跑动；$\mu_F$ 是硬/共线分离标度，吸收初态共线发散并进入 PDF 与硬系数函数，两者虽然常设为相等（如 $M_Z/2$），但来源与抵消机理完全不同。

#### 经典教材与综述锚点
- Collins, *Foundations of Perturbative QCD*, Ch. 10 & Ch. 14
- Ellis, Stirling, Webber, Ch. 7–9
- Campbell, Huston, Krauss, Ch. 4–5

---

### QCD1.5 喷注物理与喷注子结构
- **分层**：`[核心必通]` | **前置依赖**：`F1.5`, `QCD1.1`, `QCD1.4`, `EW6.6` | **解锁下游**：`QCD1.9`, `QCD3.6`, `QCD5.5`, `QCD6.1`, `QCD6.3`, `QCD6.5`, `QCD6.6`, `EW5.2`, `EW5.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 喷注聚类算法演化：Cone 算法（及 IRC unsafe 缺陷如 SISCone 前的迭代锥）vs 顺序重组算法（Sequential Recombination: $k_t$, Cambridge/Aachen, anti-$k_t$, 广义距离 $d_{ij} = \min(p_{Ti}^{2p}, p_{Tj}^{2p}) \frac{\Delta R_{ij}^2}{R^2}$）
- 喷注面积（Jet Area / Catchment area）、Pileup 减除（Area-median subtraction, PUPPI）
- 喷注子结构（Jet Substructure）：Boosted $W/Z/H/t$ 标记（Tagging）、Mass-drop、Soft Drop / mMDT Grooming（$\beta, z_{\text{cut}}$ 参数）
- 喷注内部形状观测量：$N$-subjettiness ($\tau_{21}, \tau_{32}$)、Energy Correlation Functions (ECFs / $D_2$)、Jet Angularities、Lund Jet Plane

#### 硬核自检判据
- **L2 判据**：能用一句话说明 $p=1, 0, -1$ 在聚类顺序上的物理含义，并解释为什么 anti-$k_t$ 能给出圆锥形刚性喷注边界、而 $k_t$ 和 C/A 算法更适合做子结构解聚类（Declustering）。
- **L3 判据**：手推 Soft Drop（mMDT, $\beta=0$）条件 $z > z_{\text{cut}}$ 下喷注质量分布的领头阶（LO）固定阶标度 $\sim \frac{\alpha_s C_i}{\pi} \frac{\ln(1/z_{\text{cut}})}{m_J^2}$ 及其为何能消除 Sudakov 峰中的非全局对数（NGLs）与大部分软辐射敏感性。
- **L4 判据**：能利用 Lund Jet Plane 结合微扰拆分概率设计或解析分析新的 boosted 粒子标记器，区分 QCD 喷注背景与新物理共振态信号。

#### 常见“伪懂陷阱”
1. **认为喷注质量在固定阶计算中永远呈微扰展开**：当喷注质量 $m_J \ll p_T R$ 时，每一阶都会出现双对数 $\alpha_s^n \ln^{2n}(p_T R / m_J)$，固定阶在 Sudakov 峰区甚至给出负概率密度，必须重求和。
2. **忽略非全局对数（Non-Global Logarithms, NGLs）**：以为只要有喷注半径 $R$ 截断，软辐射对喷注质量的重求和就只是单粒子的 Sudakov 指数化；事实上喷注外侧的硬胶子向喷注内发射次级软胶子会产生超越标准 DGLAP/Sudakov 指数的 NGLs（Banfi-Marchesini-Smye 方程）。

#### 经典教材与综述锚点
- Salam, *Towards Jetography* (Eur. Phys. J. C 67)
- Larkoski, Moult, Nachman, *Jet Substructure at the Large Hadron Collider: A Review*
- Marzani, Soyez, Spannowsky, *Looking inside jets: an introduction to jet substructure and boosted-object phenomenology*

---

### QCD1.6 软共线大对数与重求和
- **分层**：`[核心必通]` | **前置依赖**：`F1.5`, `F1.6`, `F4.1`, `QCD1.1`, `QCD1.4` | **解锁下游**：`QCD1.7`, `QCD1.9`, `QCD3.5`, `QCD3.6`, `QCD6.1`, `QCD6.2`, `QCD6.3`, `QCD6.5`, `QCD7.3`, `EW1.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Sudakov 双对数的物理来源：未辐射相空间的抑制 $\exp\left(-\int \frac{dk_T}{k_T}\frac{dz}{z} \frac{\alpha_s(k_T) C_i}{\pi}\right)$
- 对数精度计数规范：双对数幂次 vs 指数化（$\ln\sigma \sim L g_1(\alpha_s L) + g_2(\alpha_s L) + \alpha_s g_3(\alpha_s L) + \dots$ 即 LL, NLL, NNLL, N$^3$LL）
- 典型过程与观测量：Threshold 重求和（$z \to 1$ / Mellin 空间）、$q_T$（横动量）重求和（$b$-空间 vs 直接动量空间）、Event shapes（Thrust / C-parameter）
- Cusp 反常维度 $\Gamma_{\text{cusp}}(\alpha_s)$（普适性）与软非共线辐射（Non-cusp 反常维度、NGLs）
- 重求和与固定阶结果的匹配（Additive vs Multiplicative matching, $\log$-R 匹配），以及 Landau 极点截断处方（Minimal Prescription, $b_*$ 处方）

#### 硬核自检判据
- **L2 判据**：能区分“重求和中的 LL/NLL”在普通微扰展开意义与指数化（Exponentiated）意义下的对数计数差异，并说明为何横动量重求和通常在共轭碰撞参数空间（$b$-space）做而不是直接在 $q_T$ 空间做（动量守恒约束导致的 $J_0(b q_T)$ 振荡与矢量和抑制）。
- **L3 判据**：从双对数相空间积分或 DGLAP 大 $z$ 极限推导 $e^+e^-$ Thrust 的 LL 与 NLL 重求和形式，并手算出 Sudakov 峰的位置随质心能量 $Q$ 的标度规律；验证把重求和公式展开到 $\mathcal{O}(\alpha_s)$ 必须精确还原固定阶奇异对数项。
- **L4 判据**：能独立完成某过程（如色彩单态或单喷注产生）的 NNLL+NNLO 匹配，系统处理硬/软/喷注函数的演化与 Landau 极点非微扰模型耦合。

#### 常见“伪懂陷阱”
1. **将 LL（$\alpha_s^n L^{2n}$）与“指数上的 $L g_1(\alpha_s L)$”混用**：在重求和文献中，LL 往往指指数里的 $\alpha_s^n L^{n+1}$ 全部项，而展开后包含所有 $\alpha_s^n L^{2n}$ 乃至部分次领头项——若按固定阶对数阶数去数 NLL，完全对不上号。
2. **在动量空间盲目对强耦合 $\alpha_s(q_T)$ 积分而忽视矢量反冲机制**：在 $q_T \to 0$ 时，部分子可以通过两个大动量软胶子的矢量相消得到 $q_T \approx 0$（Parisi-Petronzio 机制），因此 $q_T \to 0$ 的抑制远弱于朴素一维 Sudakov 积分预言。

#### 经典教材与综述锚点
- Luisoni & Marzani, *QCD resummation for hadronic final states*
- Ellis, Stirling, Webber, Ch. 5 & Ch. 9
- Catani, Trentadue, Turnock, Webber (CTTW resummation formalism)

---

### QCD1.7 横动量依赖因子化（TMD / CSS）
- **分层**：`[分支拓展]` | **前置依赖**：`QCD1.4`, `QCD1.6` | **解锁下游**：`QCD3.6`, `QCD4.2`, `QCD6.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- TMD PDF 与 TMD 碎裂函数（FF）的算符定义（含跨过无穷远的 Staple-shaped Wilson 线）
- 快度发散（Rapidity Divergences / Light-cone singularities）的起源与正规化（Collins 倾斜类空 Wilson 线、$\delta$-regulator、$\eta$-regulator）
- Collins-Soper (CS) 演化方程：快度标度 $\zeta$ 与重整化标度 $\mu$ 的双标度演化，Collins-Soper 核 $K(b_\perp, \mu)$（或 $\gamma_\zeta$）
- 大 $b_\perp$ 区域的非微扰建模（$b_*$-prescription 与 $g_{\text{NP}}(b_\perp)$）以及与共线 PDF 的 OPE 匹配（小 $b_\perp$ 处 TMD $\sim C \otimes f_{\text{coll}}$）

#### 硬核自检判据
- **L2 判据**：能讲清楚为什么 TMD 中的 Wilson 线方向在 SIDIS（Future-pointing）和 Drell-Yan（Past-pointing）中相反，以及为什么在单圈图里去掉快度发散不能靠 DimReg 解决。
- **L3 判据**：手算 Drell-Yan 在小 $q_T$ 区域的单圈虚/实辐射在 $b_\perp$ 空间的表达式，显式分离出快度发散项并推导领头阶 Collins-Soper 核与小 $b_\perp$ 匹配系数 $C_{q/q}(x, b_\perp)$。
- **L4 判据**：能处理带极化（如 Sivers/Boer-Mulders）的 TMD 演化与非微扰全球拟合，并识别 TMD 因子化何时退化为共线高横动量区域（$q_T \sim Q$ 的 $W+Y$ 匹配）。

#### 常见“伪懂陷阱”
1. **认为 TMD 就是“给普通共线 PDF 乘一个高斯 $k_T$ 分布”**：物理上忽略了随硬标度 $Q^2$ 剧烈展宽的 Collins-Soper 演化（由微扰可算部分加非微扰 CS 核共同驱动），在 LHC 能标下高斯宽度根本不是常数。
2. **忽略普通强子-强子碰撞产生带色末态（如双喷注 $p_T$ 不平衡）的 TMD 因子化破缺**（Rogers-Mulders 破缺：Wilson 线纠缠导致无法写成各自独立的普适 TMD）。

#### 经典教材与综述锚点
- Collins, *Foundations of Perturbative QCD*, Ch. 13
- Boussarie et al., *TMD Handbook*

---

### QCD1.8 小 $x$ 物理与胶子饱和
- **分层**：`[分支拓展]` | **前置依赖**：`F1.1`, `QCD1.3` | **解锁下游**：`QCD4.2`, `QCD4.7`, `QCD6.7`, `QCD7.1`, `QCD7.6`, `QCD7.7`, `EW4.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- Regge 极限（$s \gg Q^2$，小 $x \to 0$）与 $\alpha_s \ln(1/x)$ 大对数
- BFKL（Balitsky-Fadin-Kuraev-Lipatov）方程：Regge 化胶子、硬 Pomeron 截距 $\lambda \approx \frac{4N_c \alpha_s}{\pi}\ln 2$ 与幺正性危机
- 色玻璃凝聚（CGC, Color Glass Condensate）、饱和标度 $Q_s(x)$ 与非线性演化方程（BK / JIMWLK 方程）
- 偶极子散射图像（Dipole Picture of DIS）、衍射 DIS 与未来 EIC 上的饱和检验信号

#### 硬核自检判据
- **L2 判据**：能区分 DGLAP（重求和 $\ln Q^2$）与 BFKL（重求和 $\ln(1/x)$）各自统治的 $(x, Q^2)$ 相空间区域，并解释为何非线性重组合项（$gg \to g$）会自然抑制指数增长并导出饱和标度 $Q_s(x)$。
- **L3 判据**：在光锥微扰论或动量空间推导 LO BFKL 核（实发射 + 虚 Regge 轨迹抵消红外发散），并用鞍点近似求出其截距与扩散行为；从偶极子截面的 McLerran-Venugopalan (MV) 模型算出饱和标度与高扭度抑制。
- **L4 判据**：能将 CGC 与小 $x$ TMD 因子化（Improved TMD / Weizsäcker-Williams 与 Dipole gluon TMD）衔接，用于计算质子-核碰撞（$pA$）前向强子或双喷注方位角退关联。

#### 常见“伪懂陷阱”
1. **将 $Q_s$ 视为严格锐利的相变边界**：饱和标度是横动量分布的典型拐点，不同核素（$p$ vs $Au/Pb$）放大因子约为 $A^{1/3}$，且在中等 $x$ 区域与高扭度/核 PDF（nPDF）效应难以截然分离。
2. **忽视 NLO BFKL 的负截距问题**：LO BFKL 给出过大的截距，而 NLO 修正非常大且负，必须做共线重求和（Collinear-improved BFKL）才能稳定。

#### 经典教材与综述锚点
- Kovchegov & Levin, *Quantum Chromodynamics at High Energy*
- Gelis, Iancu, Jalilian-Marian, Venugopalan, *The Color Glass Condensate* (Annual Review)

---

### QCD1.9 部分子簇射与强子化模型
- **分层**：`[分支拓展]` | **前置依赖**：`QCD1.4`, `QCD1.5`, `QCD1.6` | **解锁下游**：`QCD5.3`, `QCD5.4`, `QCD6.3`, `QCD6.6`, `EW5.2`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 领头对数部分子簇射（Parton Shower）的马尔可夫随机过程：Sudakov 形状因子 $\Delta(t_1, t_2)$ 与逆抽样算法（Veto algorithm）
- 演化变量与量子相干性：虚度（$q^2$）、横动量（$p_T^2$）、角序（Angular ordering，如 Herwig）与偶极/天线簇射（Dipole/Antenna shower，如 Pythia/Sherpa/Vincia）
- 色连接（Color flow）与大 $N_c$ 近似、次领头色修正问题与 Recoil 处方
- 非微扰强子化模型：Lund 弦模型（String fragmentation, Pythia）vs 集团模型（Cluster hadronization, Herwig/Sherpa）
- 底层事件（Underlying Event, UE）、多部分子相互作用（MPI）与色重连（Color Reconnection）

#### 硬核自检判据
- **L2 判据**：能讲清为什么普通胶子发射必须满足角序（或偶极辐射）才能自动包含软胶子的相消干涉（相干性），以及 Lund 弦模型和集团模型在重子产生与胶子分裂上的本质差别。
- **L3 判据**：手写基于 Veto 算法的一维 DGLAP 部分子簇射玩具代码（给定分裂函数与红外截断 $p_{T,\min}$），验证生成的强子前喷注质量分布与 LL Sudakov 解析公式一致。
- **L4 判据**：了解 NLL 精度部分子簇射（如 PanScales / Deductor / Vincia 等对 Recoil 方案与 NGL 正确性的检验判据），能诊断特定观测量上的簇射 Recoil 假象。

#### 常见“伪懂陷阱”
1. **误以为现有标准商用 Parton Shower 自动达到 NLL 精度**：传统领头对数簇射因局部动量反冲（Recoil scheme）和领头色近似，在诸多观测量上甚至在 NLL 阶出现偏差（尤其是次领头色与非全局对数）。
2. **忽略强子化模型的参数调优（Tune）对硬过程提取的影响**：例如用顶夸克质量或 $\alpha_s$ 测量直接对比未考虑 Color Reconnection 和强子化不确定度的 MC 样本，会导致系统误差低估。

#### 经典教材与综述锚点
- Buckley et al., *General-purpose event generators for LHC physics* (Physics Reports)
- Campbell, Huston, Krauss, Ch. 6–7
- Ellis, Stirling, Webber, Ch. 5
