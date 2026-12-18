---
module: "EW6"
domain: "03_HEP_PH_EW_BSM"
title: 粒子运动学、基本过程与探测器物理导论
node_count: 6
core_count: 4
branch_count: 1
interface_count: 1
tags:
  - hep-ph
  - electroweak
  - kinematics
  - qed
  - discrete-symmetries
  - detectors
---

# EW6 · 粒子运动学、基本过程与探测器物理导论（Intro Particle Kinematics & Detectors）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构成现代高能物理与电弱唯象学的本科高年级至资格考（Qualifying-Exam）入门总枢：打通相对论动力学与真实对撞机实验观测量之间的全部基本环节。涵盖自然单位制与洛伦兹不变相空间（Dalitz 图与 Mandelstam 变量）、截面/衰变宽度与窄宽度近似、奠定电弱手征结构与味物理的 $C, P, T$ 分立对称性经典实验基石、QED 树图计算与形状因子、粒子与物质相互作用能量损失机制，以及现代高能加速器亮度与分层探测器重建接口。

---

## 模块内部依赖图

```mermaid
flowchart LR
    EW6_1["EW6.1 自然单位制、相对论运动学与相空间"]
    EW6_2["EW6.2 截面、衰变宽度与费米黄金定则"]
    EW6_3["EW6.3 分立对称性 C, P, T 与实验基石"]
    EW6_4["EW6.4 经典 QED 树图过程与形状因子基础"]
    EW6_5["EW6.5 粒子与物质相互作用基础"]
    EW6_6["EW6.6 粒子加速器与现代探测器分层原理"]

    EW6_1 --> EW6_2
    EW6_1 --> EW6_3
    EW6_1 --> EW6_4
    EW6_1 --> EW6_5
    EW6_1 --> EW6_6
    EW6_2 --> EW6_3
    EW6_2 --> EW6_4
    EW6_2 --> EW6_5
    EW6_4 --> EW6_5
    EW6_5 --> EW6_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **EW6.1** | 自然单位制、相对论运动学与相空间 | `[核心必通]` | `F3.1`, `F3.2` | `QCD1.1`, `QCD2.1`, `QCD8.2`, `EW1.3`, `EW6.2`, `EW6.3`, `EW6.4`, `EW6.5`, `EW6.6` | 待测 | L3 |
| **EW6.2** | 截面、衰变宽度与费米黄金定则 | `[核心必通]` | `F1.2`, `F3.3`, `EW6.1` | `QCD1.1`, `QCD5.3`, `QCD8.3`, `QCD8.4`, `EW1.3`, `EW1.4`, `EW6.3`, `EW6.4`, `EW6.5` | 待测 | L3 |
| **EW6.3** | 分立对称性 $C, P, T$ 与标准模型实验基石 | `[核心必通]` | `F1.1`, `F3.3`, `EW6.1`, `EW6.2` | `EW1.1`, `EW2.1`, `EW2.3`, `EW4.3`, `COS3.4` | 待测 | L3 |
| **EW6.4** | 经典 QED 树图过程与形状因子基础 | `[核心必通]` | `F1.2`, `F3.2`, `EW6.1`, `EW6.2` | `QCD1.1`, `QCD1.2`, `QCD4.1`, `QCD8.6`, `EW1.1`, `EW1.6`, `EW6.5` | 待测 | L3 |
| **EW6.5** | 粒子与物质相互作用基础 | `[分支拓展]` | `F3.2`, `F3.3`, `EW6.1`, `EW6.2`, `EW6.4` | `EW4.6`, `EW6.6`, `COS3.3` | 待测 | L2 |
| **EW6.6** | 粒子加速器与现代高能探测器分层原理 | `[跨界接口]` | `F3.2`, `F4.6`, `EW6.1`, `EW6.5` | `QCD1.5`, `QCD5.5`, `QCD6.7`, `QCD8.6`, `EW1.3`, `EW3.8`, `EW4.6` | 待测 | L2 |

---

## 节点详细档案

### EW6.1 自然单位制、相对论运动学与相空间
- **分层**：`[核心必通]` | **前置依赖**：`F3.1`, `F3.2` | **解锁下游**：`QCD1.1`, `QCD2.1`, `QCD8.2`, `EW1.3`, `EW6.2`, `EW6.3`, `EW6.4`, `EW6.5`, `EW6.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 自然单位制（$\hbar = c = 1$）与物理量量纲恢复：长度、时间、质量与能量等价关系，$\hbar c \approx 197.327\text{ MeV}\cdot\text{fm}$，截面换算 $(\hbar c)^2 \approx 0.3894\text{ mb}\cdot\text{GeV}^2$
- 洛伦兹四维矢量与 Mandelstam 变量：$s = (p_1 + p_2)^2$, $t = (p_1 - p_3)^2$, $u = (p_1 - p_4)^2$ 及在质量壳上的恒等式 $s + t + u = \sum_{i=1}^4 m_i^2$
- 固定靶与对撞机运动学：利用不变量 $s \ge (\sum m_f)^2$ 求固定靶阈值能量 $E_{\text{th}}$；快度（Rapidity）$y = \frac{1}{2}\ln\frac{E + p_z}{E - p_z}$ 的纵向 Lorentz 平移不变性与赝快度（Pseudorapidity）$\eta = -\ln\tan(\theta/2)$ 的无质量近似
- 两体与三体洛伦兹不变相空间（LIPS）：Källén 函数 $\lambda(x,y,z) = x^2+y^2+z^2 - 2xy - 2xz - 2yz$、两体衰变质心系动量 $|\mathbf{p}^*| = \frac{\lambda^{1/2}(M^2, m_1^2, m_2^2)}{2M}$、三体衰变 Dalitz 变量 $(m_{12}^2, m_{23}^2)$ 均匀测度与运动学边界

#### 硬核自检判据
- **L2 判据**：能不查表将共振峰宽度（如 $\Gamma_Z \approx 2.5\text{ GeV}$）与截面（如 $1\text{ nb}$）在自然单位制与 SI/CGS 单位间心算估算量级；能判断在强子对撞机中何时可用赝快度 $\eta$ 代替快度 $y$，何时必须使用真快度或不变质量。
- **L3 判据**：合上书完成三项经典推导：(1) 推导一般 $1 + 2 \to 3 + \dots + n$ 反应的固定靶阈值能量公式 $E_1^{\text{th}} = \frac{(\sum_{f} m_f)^2 - m_1^2 - m_2^2}{2 m_2}$，并给出 $pp \to ppp\bar{p}$、$\gamma p \to p\pi^0$（GZK 截断相关）与 $\gamma e^- \to e^- e^+ e^-$ 的数值结果；(2) 证明 Mandelstam 恒等式 $s+t+u = \sum m_i^2$ 及 $2\to 2$ 质心系散射角 $\cos\theta^*$ 与 $t$ 的关系；(3) 从三体洛伦兹不变相空间 $d\Phi_3$ 显式积分角变量，证明 $\frac{d^2\Gamma}{dm_{12}^2 dm_{23}^2} = \frac{1}{(2\pi)^3 32 M^3}\overline{|\mathcal{M}|^2}$ 并写出 Dalitz 图边界方程。
- **L4 判据**：能构造 $n$-体相空间的 Byckling-Kajantie 递归分解以用于蒙特卡洛抽样，并推导 $W \to \ell\nu$ 衰变中横向动量 $p_T^\ell$ 与横向质量 $M_T$ 分布的 Jacobian 边缘尖峰（Jacobian peak）。

#### 常见“伪懂陷阱”
1. **用能量代数差代替相对论不变阈值计算固定靶阈能**：误以为在质子静止靶上打出一个 $p\bar{p}$ 对只需入射质子动能达到 $2 m_p \approx 1.88\text{ GeV}$；实际上为了同时满足动量守恒，末态四个重子整体必须高速向前运动，要求入射质子**动能**高达 $6 m_p \approx 5.63\text{ GeV}$。
2. **混淆赝快度差 $\Delta\eta$ 与快度差 $\Delta y$ 的 Lorentz 不变性**：只有无质量粒子才有 $\eta = y$；对大质量粒子或低 $p_T$ 重强子，$\Delta\eta$ 在纵向助推下并不严格不变，只有 $\Delta y$ 与 $\Delta R_y = \sqrt{(\Delta y)^2 + (\Delta\phi)^2}$ 才是纵向 Lorentz 不变量。

#### 经典教材与综述锚点
- Griffiths, *Introduction to Elementary Particles*, Ch. 3
- Thomson, *Modern Particle Physics*, Ch. 2
- Halzen & Martin, *Quarks and Leptons*, Ch. 4
- PDG Review: *Kinematics*

---

### EW6.2 截面、衰变宽度与费米黄金定则
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F3.3`, `EW6.1` | **解锁下游**：`QCD1.1`, `QCD5.3`, `QCD8.3`, `QCD8.4`, `EW1.3`, `EW1.4`, `EW6.3`, `EW6.4`, `EW6.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 费米黄金定则向相对论量子场论的严格过渡：相对论协变态归一化 $\langle \mathbf{p}' | \mathbf{p} \rangle = 2E_{\mathbf{p}}(2\pi)^3\delta^{(3)}(\mathbf{p}' - \mathbf{p})$、不变振幅 $\mathcal{M}$ 定义与 $S = 1 + iT$ 分解
- 一般 $2\to n$ 截面与 $1\to n$ 衰变宽度标准公式：Møller 相对论不变通量因子 $F = 4\sqrt{(p_1\cdot p_2)^2 - m_1^2 m_2^2} = 4|\mathbf{p}_i^*|\sqrt{s}$、初态自旋/色平均、末态求和 $\overline{|\mathcal{M}|^2}$ 及全同末态粒子统计因子 $1/S = \prod_k (n_k!)^{-1}$
- 两体通用简化式：非极化两体微分散射截面 $\frac{d\sigma}{d\Omega^*} = \frac{1}{64\pi^2 s}\frac{|\mathbf{p}_f^*|}{|\mathbf{p}_i^*|}\overline{|\mathcal{M}|^2}$、$\frac{d\sigma}{dt} = \frac{1}{64\pi s |\mathbf{p}_i^*|^2}\overline{|\mathcal{M}|^2}$ 及两体衰变部分宽度 $\Gamma(A\to BC) = \frac{|\mathbf{p}^*|}{8\pi M_A^2 S}\overline{|\mathcal{M}|^2}$
- 共振态与不稳定粒子传播子：相对论 Breit-Wigner 公式 $\frac{1}{(s - M^2)^2 + M^2\Gamma^2}$、窄宽度近似（NWA）$\frac{1}{(s - M^2)^2 + M^2\Gamma^2} \to \frac{\pi}{M\Gamma}\delta(s - M^2)$ 下的产生-衰变因子化 $\sigma(ab\to X\to cd) \approx \sigma(ab\to X)\,\text{BR}(X\to cd)$ 及其失效边界

#### 硬核自检判据
- **L2 判据**：能用自然单位制快速核查任意 $n$ 体不变矩阵元 $\mathcal{M}$ 的质量量纲 $[M]^{4-N_{\text{ext}}}$，以及截面、衰变宽度表达式的系数与全同粒子对称因子是否正确；能说明为何总宽度 $\Gamma_{\text{tot}}$ 决定共振峰宽而与产生通道无关。
- **L3 判据**：合上书从有限盒体积 $V$ 与作用时间 $T$ 归一化出发，独立推导带通量因子的通用截面公式、两体衰变公式 $\Gamma = \frac{|\mathbf{p}^*|}{8\pi M^2}\overline{|\mathcal{M}|^2}$ 以及 Lorentz 不变变量微分式 $\frac{d\sigma}{dt}$；显式积分 Breit-Wigner 传播子验证 NWA 的 $\frac{\pi}{M\Gamma}$ 系数，并给出 $\Gamma/M$ 修正及离壳阈值截断误差的阶次估计。
- **L4 判据**：能在规范理论单圈或共振散射中处理不稳定规范玻色子（$W, Z$）引起的规范不变性破缺，掌握复质量方案（Complex-Mass Scheme）及有限宽度与连续谱背景干涉效应（如 $gg\to H\to ZZ^*$ 离壳测量约束总宽度 $\Gamma_H$）。

#### 常见“伪懂陷阱”
1. **在非共线坐标系中硬套 $|\mathbf{v}_1 - \mathbf{v}_2|$ 作为通量因子**：相对速度差 $E_1 E_2 |\mathbf{v}_1 - \mathbf{v}_2|$ 仅在两束流共线（Collinear，如质心系或固定靶系）时才等于不变通量因子 $\sqrt{(p_1\cdot p_2)^2 - m_1^2 m_2^2}$；在任意夹角交叉对撞下直接相减速率矢量会破坏散射截面的洛伦兹不变性。
2. **无条件使用窄宽度近似（NWA）分解任意共振过程**：NWA 不仅要求 $\Gamma \ll M$，还要求共振态质量远高于产生和衰变运动学阈值，且信号与非共振连续谱背景间的量子干涉可忽略；在阈值附近（如 $H^* \to t\bar{t}$）或存在强干涉时 NWA 会给出量级错误的预言。

#### 经典教材与综述锚点
- Peskin & Schroeder, *An Introduction to Quantum Field Theory*, Ch. 4.5
- Thomson, *Modern Particle Physics*, Ch. 3
- Griffiths, *Introduction to Elementary Particles*, Ch. 6
- PDG Review: *Cross-Section Formulae for Specific Processes*

---

### EW6.3 分立对称性 $C, P, T$ 与标准模型实验基石
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F3.3`, `EW6.1`, `EW6.2` | **解锁下游**：`EW1.1`, `EW2.1`, `EW2.3`, `EW4.3`, `COS3.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 离散对称算符代数：空间反演 $P$、电荷共轭 $C$ 与反幺正时间反演 $T$ 对位置、动量、角动量、电磁场及 Dirac 双线性型（$S, P, V, A, T$）的变换性质；强子内禀宇称（如 $\pi^- d \to nn$ 定 $P(\pi^-) = -1$）与束缚态 $C$-宇称（如正电子素 $C = (-1)^{L+S}$、$\pi^0$ 与偶极子选择定则）
- 宇称破坏（Parity Violation）：$\theta-\tau$ 疑难、Lee-Yang 假说与吴健雄（Wu et al.）极化 $^{60}\text{Co}$ $\beta$ 衰变电子角分布不对称性 $W(\theta) = 1 + A\frac{v}{c}\cos\theta$
- 弱流 $V-A$ 手征结构与中微子螺旋度：Goldhaber 实验（$^{152}\text{Eu}^*$ 电子俘获共振散射测得 $h_{\nu_e} = -1$）；$\pi^+ \to \ell^+ \nu_\ell$ 衰变的螺旋度压低机制 $\frac{\Gamma(\pi^+\to e^+\nu_e)}{\Gamma(\pi^+\to \mu^+\nu_\mu)} \propto \left(\frac{m_e}{m_\mu}\right)^2 \approx 1.28 \times 10^{-4}$
- 中性 $K^0 - \bar{K}^0$ 混合与 $CP$ 破坏：强相互作用本征态 $|K^0\rangle, |\bar{K}^0\rangle$ 与弱衰变本征态 $K_S, K_L$（质量差 $\Delta m_K$ 与寿命差 $\Gamma_S \gg \Gamma_L$）、奇异数振荡与再生效应（Regeneration）；Cronin-Fitch 实验发现 $K_L \to \pi^+\pi^-$（$|\epsilon| \approx 2.23\times 10^{-3}$）及半轻子电荷不对称性 $\delta_L$
- CPT 定理（由 Lorentz 不变性、局域性与自旋统计定理保证）及其实验检验（粒子与反粒子质量、总寿命、磁矩大小严格相等）

#### 硬核自检判据
- **L2 判据**：能用 $C, P$ 守恒迅速判断 $\pi^0 \to 2\gamma$ 允许而 $\pi^0 \to 3\gamma$ 禁戒、正负电子偶素 $^1S_0 \to 2\gamma$ 与 $^3S_1 \to 3\gamma$ 的归属；能从角动量与赝标量 $\langle \mathbf{J}\cdot\mathbf{p}_e \rangle$ 解释 $^{60}\text{Co}$ 实验中的宇称破坏如何严格排除其他平庸核结构解释。
- **L3 判据**：合上书完成三项计算：(1) 从 $\pi^+$ 强子流矩阵元 $\langle 0 | A_\mu | \pi^+ \rangle = i f_\pi p_\mu$ 与轻子 $V-A$ 流严格推导出 $\pi^+ \to \ell^+\nu_\ell$ 的衰变宽度比值 $\left(\frac{m_e}{m_\mu}\right)^2 \left(\frac{m_\pi^2 - m_e^2}{m_\pi^2 - m_\mu^2}\right)^2$，并说明为何标量或赝标量新物理流会消除 $(m_e/m_\mu)^2$ 压低从而受到 $\pi_{e2}$ 实验强约束；(2) 用 $2\times 2$ 有效哈密顿量 $M - i\Gamma/2$ 求解中性 $K$ 介子混合，写出 $K_S/K_L$ 本征态、时间演化概率以及通过物质的相干再生幅度；(3) 用角动量、宇称与全同中子反对称性证明 $\pi^- d \to nn$ 在 $S$ 波俘获下唯一确定 $P(\pi^-) = -1$。
- **L4 判据**：能系统区分混合型 $CP$ 破坏（$\epsilon$）、直接衰变 $CP$ 破坏（$\epsilon'/\epsilon$）与干涉型 $CP$ 破坏，并衔接三代夸克 CKM 相位与电弱重子不对称性对超越标准模型 $CP$ 破坏源的需求。

#### 常见“伪懂陷阱”
1. **将“$P$ 破坏”与“$CP$ 破坏”混淆**：手征 $V-A$ 相互作用同时最大限度地破坏 $P$ 和 $C$，但若中微子严格左旋、反中微子严格右旋，单独从 $V-A$ 顶点本身看似乎仍保留 $CP$ 对称性；$CP$ 破坏直到 $K_L \to \pi^+\pi^-$ 被观测才由三代夸克混合复相位确立。
2. **混同螺旋度（Helicity）与手征性（Chirality）导致看不懂 $\pi^+$ 螺旋度压低**：$V-A$ 弱流永远只耦合左手征（Left-chiral）轻子或右手征（Right-chiral）反轻子；由于 $\pi^+$ 自旋为 0，在反中微子（严格左手螺旋度 $\nu_e$）带走左旋角动量后，带正电轻子必须具有**左手螺旋度**以守恒角动量，但右手征正电子态向左手螺旋度投影的振幅正比于 $m_\ell / E_\ell$，从而导致电子道被 $(m_e/m_\mu)^2$ 极度压低。

#### 经典教材与综述锚点
- Griffiths, *Introduction to Elementary Particles*, Ch. 4 & Ch. 10
- Perkins, *Introduction to High Energy Physics*, Ch. 3 & Ch. 7
- Thomson, *Modern Particle Physics*, Ch. 11 & Ch. 14
- Weinberg, *The Quantum Theory of Fields*, Vol. 1, Ch. 5

---

### EW6.4 经典 QED 树图过程与形状因子基础
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F3.2`, `EW6.1`, `EW6.2` | **解锁下游**：`QCD1.1`, `QCD1.2`, `QCD4.1`, `QCD8.6`, `EW1.1`, `EW1.6`, `EW6.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 旋量代数与迹技巧（Trace Technology）：Dirac 费米子投影完备性 $\sum_s u(p,s)\bar{u}(p,s) = \not{p} + m$、$\sum_s v(p,s)\bar{v}(p,s) = \not{p} - m$、Casimir 技巧将 $\overline{|\mathcal{M}|^2}$ 化为 $\gamma$ 矩阵迹与缩并恒等式
- 电子弹性散射与强子形状因子：点电荷静势 Rutherford $\to$ 自旋-$1/2$ 点粒子 Mott 截面（相对论下磁矩抑制因子 $\cos^2(\theta/2)$）；由流守恒与 Lorentz 协变性参数化核子 Dirac/Pauli 形状因子 $F_1(Q^2), F_2(Q^2)$ 及 Sachs 电/磁形状因子 $G_E(Q^2), G_M(Q^2)$，导出 Rosenbluth 公式
- 经典 $2\to 2$ QED 树图全套计算：
  - $e^+e^- \to \mu^+\mu^-$：$s$-道虚光子湮灭、超相对论下 $\frac{d\sigma}{d\Omega^*} = \frac{\alpha^2}{4s}(1 + \cos^2\theta)$ 与总截面 $\sigma = \frac{4\pi\alpha^2}{3s}$
  - Bhabha 散射 $e^+e^- \to e^+e^-$（$s$-道与 $t$-道相对符号与前向库仑极点）与 Møller 散射 $e^-e^- \to e^-e^-$（$t$-道与 $u$-道全同费米子干涉）
  - Compton 散射 $e^-\gamma \to e^-\gamma$（$s$-道与 $u$-道拓扑、Ward 恒等式检验 $\sum_{\text{pol}}\varepsilon_\mu^*\varepsilon_\nu \to -g_{\mu\nu}$）、Klein-Nishina 公式与低能 Thomson 极限 $\sigma_T = \frac{8\pi\alpha^2}{3m_e^2}$
- 交叉对称性（Crossing Symmetry）：从 $e^-\mu^- \to e^-\mu^-$ 到 $e^+e^- \to \mu^+\mu^-$ 的 Mandelstam 解析延拓与费米子交换负号规则

#### 硬核自检判据
- **L2 判据**：能不经迹运算仅凭超相对论矢量耦合的螺旋度守恒直接推导 $e^+e^- \to \mu^+\mu^-$ 的 $1 + \cos^2\theta$（vs 标量粒子的 $\sin^2\theta$）角分布，并定性说明为何 $\theta \to 0$ 时 Bhabha 散射发散；能通过代入 $k_\mu$ 检查任意单光子振幅是否满足 Ward 恒等式。
- **L3 判据**：合上书完成三项完整运算：(1) 用迹技巧独立计算 $e^-\mu^- \to e^-\mu^-$（保留双方或单方质量）的 $\overline{|\mathcal{M}|^2}$，并用 Crossing 规则立即换出 $e^+e^- \to \mu^+\mu^-$ 与 $e^+e^- \to e^+e^-$ 结果；(2) 手算 Compton 散射非极化振幅平方并导出完整的 Klein-Nishina 微分散射截面，验证在 $\omega \ll m_e$ 下精确退化为经典 Thomson 公式；(3) 利用 Gordon 恒等式从 $F_1, F_2$ 顶点分解出 $G_E = F_1 - \tau F_2$ 与 $G_M = F_1 + F_2$（$\tau = Q^2/(4m_N^2)$），独立推导弹性 $ep$ 散射的 Rosenbluth 截面。
- **L4 判据**：能分析极化转移实验测得的质子 $G_E/G_M$ 比值在高 $Q^2$ 处线性下降与 Rosenbluth 分离法之间的张力，并阐明双光子交换（TPE）盒图修正及在实验亮度标定中的小角 Bhabha 散射辐射修正计算框架。

#### 常见“伪懂陷阱”
1. **在 QCD 多胶子过程中直接照搬 QED 的 $\sum_{\text{pol}}\varepsilon_\mu^*\varepsilon_\nu \to -g_{\mu\nu}$**：在 Compton 散射中因为光子呈电中性且外线严格满足 $k_\mu\mathcal{M}^\mu = 0$，将极化矢量求和替换为 $-g_{\mu\nu}$ 时纵极化与标量极化会自动精确抵消；但在含两条以上外线胶子的 QCD 进程（如 $gg \to gg$）中这么做会引入未抵消的非物理极化，必须使用物理极化投影或补入鬼场。
2. **Crossing 变换时漏掉费米子反号或统计平均因子**：将 $t$-道电子-缪子散射跨通道映射为 $s$-道 $e^+e^-$ 湮灭时，不仅有 Mandelstam 变量置换 $s \leftrightarrow t$，还有费米子反粒子交叉带来的总体负号（虽然 $|\mathcal{M}|^2$ 对总负号不敏感，但多通道干涉时相对符号致命），且对于 Møller 散射 $e^-e^-$ 必须补上末态全同粒子 $1/2!$ 因子。

#### 经典教材与综述锚点
- Peskin & Schroeder, *An Introduction to Quantum Field Theory*, Ch. 5
- Halzen & Martin, *Quarks and Leptons*, Ch. 6–8
- Thomson, *Modern Particle Physics*, Ch. 5–6
- Landau & Lifshitz, *Quantum Electrodynamics*, Ch. 9

---

### EW6.5 粒子与物质相互作用基础
- **分层**：`[分支拓展]` | **前置依赖**：`F3.2`, `F3.3`, `EW6.1`, `EW6.2`, `EW6.4` | **解锁下游**：`EW4.6`, `EW6.6`, `COS3.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 重带电粒子电离能量损失：Bethe-Bloch 公式 $-\left\langle \frac{dE}{dx} \right\rangle \propto \frac{z^2}{\beta^2}\left[\ln\frac{2m_e c^2 \beta^2 \gamma^2 T_{\max}}{I^2} - 2\beta^2 - \delta(\beta\gamma)\right]$；最小电离粒子（MIP, $\beta\gamma \approx 3\text{–}4$）、相对论上升与 Fermi 密度极化屏蔽平台、非相对论低能 Bragg 峰及薄吸收体中的非对称 Landau-Vavilov 能损分布
- 多重库仑散射（MCS）：Molière 理论中心高斯核与 Highland 公式估算均方根偏转角 $\theta_0 \approx \frac{13.6\text{ MeV}}{\beta c p} z \sqrt{\frac{x}{X_0}}\left[1 + 0.038\ln(x/X_0)\right]$
- 电子与光子的高能电磁过程：辐射长度 $X_0$（韧致辐射能量衰减 $E(x) = E_0 e^{-x/X_0}$）、临界能量 $E_c$（电离损等于辐射损）；光子主导相互作用随能量的演替——光电效应（$\propto Z^5 / E_\gamma^{7/2}$）、Compton 散射（$\propto Z / E_\gamma$）与高能电子对产生（$\sigma_{\text{pair}} \to \frac{7}{9}\frac{A}{N_A X_0}$）
- 电磁簇射（EM Shower）与强子簇射（Hadronic Shower）：Heitler 级联模型（簇射极大深度 $t_{\max} \propto \ln(E_0/E_c)$ 与 Molière 横向半径 $R_M$）；核相互作用长度 $\lambda_I$（重核中 $\lambda_I \gg X_0$）及强子级联中的核碎裂结合能损失导致非补偿响应 $e/h \neq 1$
- 粒子鉴别辐射效应：Cherenkov 辐射条件 $\beta > 1/n$ 与发射角 $\cos\theta_c = \frac{1}{n\beta}$、Frank-Tamm 光子产额公式、穿越辐射（Transition Radiation, 正比于 $\gamma = E/m$ 用于超高能 $e/\pi$ 鉴别）与飞行时间法（TOF）

#### 硬核自检判据
- **L2 判据**：能定性画出不同动能下电子、$\mu$ 子、$\pi$ 介子与光子在铅或铁中的穿透深度对比；能解释为何几百 MeV 至几十 GeV 的 $\mu$ 子主要表现为 MIP（临界能量在铁中达数百 GeV），因此能穿透量能器与铁轭而成为探测器最外层专属信号。
- **L3 判据**：合上书完成三项推导：(1) 用经典冲击参数积分（Bohr 碰撞模型）导出 $-\frac{dE}{dx} \propto \frac{z^2 n_e}{m_e v^2}\ln\frac{b_{\max}}{b_{\min}}$，并说明量子力学最小动量转移截断与相对论横向电场膨胀如何给出 Bethe-Bloch 的 $\ln(\beta^2\gamma^2)$ 项；(2) 用 Heitler 二叉级联模型导出电磁簇射极深 $X_{\max} \approx X_0 \frac{\ln(E_0/E_c)}{\ln 2}$、总带电径迹长度正比于 $E_0/E_c$ 以及理想抽样量能器随机误差 $\sigma_E/E \propto 1/\sqrt{E}$；(3) 由惠更斯波阵面构造导出 Cherenkov 锥角 $\cos\theta_c = \frac{1}{n\beta}$ 及临界动能公式。
- **L4 判据**：能分析强子簇射中 $\pi^0 \to \gamma\gamma$ 电磁份额涨落（$f_{\text{em}}$）如何恶化强子量能器的能量线性度与常数项分辨率，并评估强子辐射损伤（NIEL 位移损伤）对高亮度对撞机硅传感器的影响。

#### 常见“伪懂陷阱”
1. **用 Bethe-Bloch 平均值 $\langle dE/dx \rangle$ 直接代表薄气体室或硅探测器的典型信号**：极少数近距碰撞产生的高能 $\delta$ 电子（knock-on electrons）会造就极长的 Landau 高能拖尾，因此平均值远高于真实峰值，实验刻度与粒子鉴别必须采用截断平均（Truncated mean）或最可几能损（MPV）。
2. **误以为电磁量能器的横向簇射宽度也按辐射长度 $X_0$ 标度**：纵向发展确实由 $X_0$ 决定，但横向展宽主要源于簇射尾端低能（$\sim E_c$）电子的多重库仑散射，特征尺度是 Molière 半径 $R_M \approx X_0 \frac{21.2\text{ MeV}}{E_c}$ 而非 $X_0$ 本身。

#### 经典教材与综述锚点
- Leo, *Techniques for Nuclear and Particle Physics Experiments*, Ch. 2
- Grupen & Shwartz, *Particle Detectors*, Ch. 1–2
- Perkins, *Introduction to High Energy Physics*, Ch. 11
- PDG Review: *Passage of particles through matter*

---

### EW6.6 粒子加速器与现代高能探测器分层原理
- **分层**：`[跨界接口]` | **前置依赖**：`F3.2`, `F4.6`, `EW6.1`, `EW6.5` | **解锁下游**：`QCD1.5`, `QCD5.5`, `QCD6.7`, `QCD8.6`, `EW1.3`, `EW3.8`, `EW4.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 加速器基本物理：RF 射频腔加速与纵向相稳定性（Phase stability）、FODO 强聚焦磁铁晶格与包络函数 $\beta(s)$（对撞点 $\beta^*$）；相对论粒子在半径 $R$ 圆轨道上的同步辐射损失 $\Delta E_{\text{turn}} = \frac{4\pi\alpha}{3 R} \beta^3 \gamma^4$（$1/m^4$ 律制约高能电子环形对撞机转向直线对撞机或强子/缪子对撞机）
- 对撞机亮度 $\mathcal{L}$ 与事例率 $R = \mathcal{L}\sigma$：束团高斯交叉公式 $\mathcal{L} = \frac{N_1 N_2 f_{\text{rev}} n_b}{4\pi \sigma_x^* \sigma_y^*} F$、积分亮度（$\text{fb}^{-1}, \text{ab}^{-1}$）与单次交叉平均堆积事象（Pile-up $\langle\mu\rangle$）
- 现代通用对撞机探测器（如 ATLAS / CMS）典型分层逻辑与重建：
  1. 内部径迹系统（硅像素/微条 + 气体漂移室/TPC）：测带电粒子曲率半径 $p_T[\text{GeV}/c] \approx 0.3\, B[\text{T}]\, R[\text{m}]$、动量相对分辨 $\frac{\sigma(p_T)}{p_T} \propto p_T$ 与冲击参数分辨（支撑 $b/\tau$-tagging 与长寿命粒子次级顶点重建）
  2. 电磁与强子量能器（ECAL & HCAL）：抽样型 vs 全吸收闪烁晶体量能器，能量分辨率参数化 $\frac{\sigma_E}{E} = \frac{a}{\sqrt{E}} \oplus \frac{b}{E} \oplus c$；结合 $E/p$ 比值与簇射形态分离 $e^\pm, \gamma, \pi^0, \text{hadron}$
  3. 缪子谱仪（Muon Chambers）与丢失横动量（MET, $\vec{p}_T^{\text{miss}} = -\sum \vec{p}_T^{\text{vis}}$）：捕获逃逸的中微子或弱作用暗物质信号
- 粒子流（Particle Flow）全局重建、多级触发系统（L1 硬件 $\sim\mu\text{s}$ 延迟 + HLT 软件高阶触发）与数据获取（DAQ）接口

#### 硬核自检判据
- **L2 判据**：给定一张对撞机横截面事例显示图（Event Display），能依据在径迹室、ECAL、HCAL 与缪子谱仪留下的信号组合准确判别 $e^\pm, \gamma, \mu^\pm, \pi^\pm, \text{jet}$ 与 $\vec{p}_T^{\text{miss}}$；能解释为何径迹室相对误差 $\sigma(p_T)/p_T$ 随动量升高变差而量能器相对误差 $\sigma_E/E$ 随能量升高变优。
- **L3 判据**：合上书完成三项计算：(1) 由圆弧弦高（Sagitta $s \approx \frac{0.3 B L^2}{8 p_T}$）推导动量分辨率公式 $\frac{\sigma(p_T)}{p_T} = \frac{8 p_T \sigma_s}{0.3 B L^2}$ 并结合多重库仑散射下限解释 Gluckstern 公式各项物理意义；(2) 计算 LHC 质心能量 $13.6\text{ TeV}$、瞬时亮度 $\mathcal{L} = 2\times 10^{34}\text{ cm}^{-2}\text{s}^{-1}$、束团交叉频率 $40\text{ MHz}$ 且非弹截面 $\sigma_{\text{inel}} \approx 80\text{ mb}$ 下的平均每次交叉堆积数 $\langle\mu\rangle$；(3) 用相对论 Larmor 公式对比 $100\text{ GeV}$ 电子、缪子与质子在相同弯曲半径环中的单圈同步辐射损耗比例。
- **L4 判据**：能评估 HL-LHC 极端堆积环境（$\langle\mu\rangle \sim 200$）对 4D 皮秒级定时径迹探测器（LGAD）与高粒度量能器（HGCAL）的驱动逻辑，以及未来缪子对撞机束流诱导本底（BIB）与 CEPC/FCC-ee 高精度亮度监测的探测器挑战。

#### 常见“伪懂陷阱”
1. **误把丢失横能量 MET 当成“三维总丢失能量”**：在强子对撞机中，碰撞部分子携带的纵向动量份额 $x_1, x_2$ 未知，且大量质子碎片沿束流管以极高能量逃逸，纵向总动量与总能量永远无法闭合；实验上只能利用初始总横动量为零的严格守恒律在垂直束流平面内定义 $\vec{p}_T^{\text{miss}}$。
2. **忽略触发效率与隔离度条件造成的相空间畸变**：理论上计算出再精确的微分散射截面，进入真实实验测量前都会经过 L1/HLT 触发阈值与轻子/光子隔离度切割；不理解在线触发机制，就无法评估低 $p_T$ 软新物理信号（如压缩谱超对称或长寿命粒子）在数据流中被直接丢弃的盲区。

#### 经典教材与综述锚点
- Thomson, *Modern Particle Physics*, Ch. 1 (Sec. 1.3–1.4) & Appendix
- Grupen & Shwartz, *Particle Detectors*, Ch. 6–10
- Wiedemann, *Particle Accelerator Physics*, Ch. 1–3
- PDG Review: *Particle Detectors at Accelerators* & *High-Energy Collider Parameters*
