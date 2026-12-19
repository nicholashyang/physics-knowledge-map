---
module: "QCD8"
domain: "02_HEP_PH_QCD"
title: 原子核物理与强子物理导论
node_count: 6
core_count: 3
branch_count: 2
interface_count: 1
tags:
  - hep-ph
  - qcd
  - nuclear-physics
  - hadron-physics
  - quark-model
  - decay
---

# QCD8 · 原子核物理与强子物理导论（Nuclear & Introductory Hadron Physics）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构建高能强相互作用与原子核物理的入门与资格考（Qualifying-Exam）严谨底座：上承量子力学散射理论、统计物理与相对论运动学，向下衔接强子谱学、核部分子结构及核力手征有效场论。核心覆盖原子核宏观液滴与微观壳层图像、同位旋与单 $\pi$ 交换张量力（氘核标定）、$\alpha/\beta/\gamma$ 衰变选择定则与 Fermi 弱理论、复合核与天体核反应动力学、静态 $SU(6)$ 夸克模型与色自由度确立，以及电子弹性/准弹性散射和放射性核束探针实验接口。

---

## 模块内部依赖图

```mermaid
flowchart LR
    QCD8_1["QCD8.1 原子核性质、液滴与壳层模型"]
    QCD8_2["QCD8.2 核子-核子力、同位旋与氘核"]
    QCD8_3["QCD8.3 放射性衰变与弱电磁核跃迁"]
    QCD8_4["QCD8.4 核反应动力学与共振散射"]
    QCD8_5["QCD8.5 静态夸克模型与强子分类"]
    QCD8_6["QCD8.6 核物理实验与加速器探针接口"]

    QCD8_1 --> QCD8_3
    QCD8_1 --> QCD8_4
    QCD8_1 --> QCD8_6
    QCD8_2 --> QCD8_3
    QCD8_2 --> QCD8_4
    QCD8_2 --> QCD8_5
    QCD8_4 --> QCD8_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **QCD8.1** | 原子核基本性质、液滴模型与核壳层模型 | `[核心必通]` | `F3.3`, `F3.5` | `QCD7.1`, `QCD7.4`, `QCD8.3`, `QCD8.4`, `QCD8.6`, `COS4.5` | 待测 | L3 |
| **QCD8.2** | 核子-核子相互作用、同位旋与氘核 | `[核心必通]` | `F1.1`, `F3.3`, `EW6.1` | `QCD3.2`, `QCD7.2`, `QCD8.3`, `QCD8.4`, `QCD8.5` | 待测 | L3 |
| **QCD8.3** | 放射性衰变与弱/电磁核跃迁 | `[核心必通]` | `F3.2`, `F3.3`, `QCD8.1`, `QCD8.2`, `EW6.2` | `EW1.6`, `EW2.5`, `EW4.1`, `EW4.3`, `COS2.2` | 待测 | L3 |
| **QCD8.4** | 核反应动力学与共振散射 | `[分支拓展]` | `F3.3`, `QCD8.1`, `QCD8.2`, `EW6.2` | `QCD7.1`, `QCD8.6`, `COS2.2`, `COS4.5` | 待测 | L2 |
| **QCD8.5** | 静态夸克模型与强子味-自旋分类 | `[分支拓展]` | `F1.1`, `QCD8.2` | `QCD1.1`, `QCD3.2`, `QCD4.1`, `QCD4.3` | 待测 | L2 |
| **QCD8.6** | 核物理实验与加速器探针接口 | `[跨界接口]` | `QCD8.1`, `QCD8.4`, `EW6.4`, `EW6.6` | `QCD1.2`, `QCD4.1`, `QCD4.2`, `QCD7.1`, `QCD7.7` | 待测 | L2 |

---

## 节点详细档案

### QCD8.1 原子核基本性质、液滴模型与核壳层模型
- **分层**：`[核心必通]` | **前置依赖**：`F3.3`, `F3.5` | **解锁下游**：`QCD7.1`, `QCD7.4`, `QCD8.3`, `QCD8.4`, `QCD8.6`, `COS4.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 核尺度与核物质饱和性：核半径经验律 $R = r_0 A^{1/3}$（$r_0 \approx 1.2\text{ fm}$）、恒定中心核密度 $\rho_0 \approx 0.16\text{ fm}^{-3}$、Woods-Saxon 两参数分布 $\rho(r) = \rho_0 [1 + \exp((r - R)/a)]^{-1}$
- 半经验质量公式（SEMF / Bethe-Weizsäcker 公式）：$B(A,Z) = a_V A - a_S A^{2/3} - a_C \frac{Z(Z-1)}{A^{1/3}} - a_A \frac{(N-Z)^2}{A} + \delta(A,Z)$；$\beta$ 稳定线（谷底 $Z_0(A)$）与奇-$A$/偶-$A$ 质量抛物线
- Fermi 气体模型：从核密度估算 Fermi 动量 $p_F \approx 250\text{ MeV}/c$、Fermi 动能 $E_F \approx 33\text{ MeV}$ 及对称能的动能起源
- 独立粒子壳层模型（Shell Model）：中心平均场（谐振子/Woods-Saxon）叠加强自旋-轨道耦合 $V_{ls}(r)\,\mathbf{L}\cdot\mathbf{S}$（$j = l + 1/2$ 能量更低），精确导出全部幻数（Magic Numbers）$2, 8, 20, 28, 50, 82, 126$；单粒子自旋宇称 $J^\pi$、Schmidt 磁矩线与单极/四极矩预测
- 形变核集体模型（Collective Model）：四极振动声子谱（$\lambda = 2$）与轴对称转子转动带 $E(I) = \frac{\hbar^2}{2\mathcal{I}} I(I+1)$（$K=0$ 带仅容许偶 $I^+$ 态）、Nilsson 形变轨道与回弯（Backbending）现象

#### 硬核自检判据
- **L2 判据**：能从核力的短程性与饱和性解释为何每核子平均结合能 $B/A \approx 8\text{ MeV}$ 近似为常数而非随 $A$ 线性增长，以及重核中子数 $N > Z$ 的力学平衡起源；能读出任意近幻数奇-$A$ 核基态的 $J^\pi$，并定性说明为何实际核磁矩落在两条 Schmidt 线之间。
- **L3 判据**：合上书完成以下推导：(1) 由 SEMF 对 $Z$ 求极值推导 $\beta$ 稳定线 $Z_0(A)$，并利用偶-$A$ 核对偶项 $\pm a_P A^{-1/2}$ 解释为何奇-奇核 $^{64}_{29}\text{Cu}$ 两侧存在两个 $\beta$ 稳定偶-偶核而自身发生 $\beta^\pm$/EC 分支衰变；(2) 用三维简并谐振子势配合自旋-轨道项符号与强度，逐壳写出核子填充序列并推导出 $28, 50, 82, 126$ 幻数；(3) 独立计算 $^{17}_{8}\text{O}$ 与 $^{209}_{83}\text{Bi}$ 的壳层模型基态 $J^\pi$、Schmidt 磁矩及电四极矩符号。
- **L4 判据**：能分析重形变核转动惯量 $\mathcal{I}$ 介于刚体值与无旋流体值之间的微观机制（BCS 对关联能隙 $\Delta$ 与 Coriolis 反配对效应），并衔接核密度泛函理论（EDF）与中子星壳层状态方程边界条件。

#### 常见“伪懂陷阱”
1. **将核壳层 $\mathbf{L}\cdot\mathbf{S}$ 符号混同于原子电子的 Thomas 进动**：原子物理中电磁自旋-轨道耦合使 $j = l - 1/2$ 能量更低；而在原子核中，有效 $\mathbf{L}\cdot\mathbf{S}$ 项主要来源于强标量吸引场与矢量排斥场在 Dirac 平均场中的相对论约化及三体力贡献，符号相反（$j = l + 1/2$ 束缚更深）且强度大一个数量级以上，否则无法得到 $28, 50, 82, 126$ 幻数。
2. **忽视偶-$A$ 同量异位素链的双抛物线结构**：误以为固定 $A$ 只有一个 $\beta$ 稳定核素；实际上对偶-$A$ 核，偶-偶核与奇-奇核质量抛物线纵向错开 $2\delta$，不仅导致除最轻几个核外不存在稳定奇-奇核，还经常使同一质量数出现两个 $\beta$ 稳定的偶-偶核并开启双贝塔衰变通道。

#### 经典教材与综述锚点
- Krane, *Introductory Nuclear Physics*, Ch. 3–5
- Wong, *Introductory Nuclear Physics*, Ch. 4–5
- Bohr & Mottelson, *Nuclear Structure*, Vol. 1 & Vol. 2

---

### QCD8.2 核子-核子相互作用、同位旋与氘核
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F3.3`, `EW6.1` | **解锁下游**：`QCD3.2`, `QCD7.2`, `QCD8.3`, `QCD8.4`, `QCD8.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 同位旋（Isospin）$SU(2)_I$ 对称性：质子-中子作为 $I=1/2$ 二重态（$I_3 = \pm 1/2$），核力的电荷对称性（Charge Symmetry）与电荷无关性（Charge Independence）；广义 Pauli 原理 $(-1)^{L+S+I} = -1$ 对两核子态的限制
- 氘核（Deuteron, $I=0, J^\pi = 1^+, B_d \approx 2.225\text{ MeV}$）：三维方势阱模型与浅束缚无激发态特征；非零电四极矩 $Q_d \approx +0.286\text{ fm}^2$ 与磁矩微弱偏离 $\mu_p + \mu_n$ 揭示 $^3S_1 - {}^3D_1$ 态混合
- 张量力算符 $S_{12} = 3(\boldsymbol{\sigma}_1\cdot\hat{r})(\boldsymbol{\sigma}_2\cdot\hat{r}) - \boldsymbol{\sigma}_1\cdot\boldsymbol{\sigma}_2$ 与 Yukawa 单 $\pi$ 交换势（OPE）：由赝标量/赝矢量 $\pi NN$ 耦合导出中心势与张量势，以及短程排斥芯（$\omega$/$\rho$ 矢量介子交换图像）
- 低能 $NN$ 散射与有效力程展开（Effective Range Expansion）：$k\cot\delta_0(k) = -\frac{1}{a} + \frac{1}{2}r_0 k^2 + \mathcal{O}(k^4)$；对比 $^3S_1$ 散射长度 $a_t \approx +5.42\text{ fm} > 0$（存在浅束缚态）与 $^1S_0$ 散射长度 $a_s \approx -23.7\text{ fm} < 0$（近零能虚态，解释为何双中子 $nn$ 不束缚）

#### 硬核自检判据
- **L2 判据**：能用广义 Pauli 原理立刻列出任意给定 $L$ 下允许的 $(S, I)$ 两核子态组合（并解释为何双质子或双中子系统不存在 $I=0, ^3S_1$ 束缚态）；能从 $k\cot\delta_0$ 的散射长度符号和绝对值判断该分波存在束缚态还是近阈虚态。
- **L3 判据**：合上书完成三项经典推导：(1) 求解三维有限深方势阱氘核基态，证明存在束缚态的临界条件 $V_0 R^2 > \frac{\pi^2\hbar^2}{4m_N}$ 且结合能敏感性决定不存在束缚 $P$ 态或径向激发态；(2) 从 $\pi$-核子赝矢量耦合非相对论约化导出 Yukawa 单 $\pi$ 交换势的动量空间与坐标空间形式（包含自旋-自旋项 $\boldsymbol{\sigma}_1\cdot\boldsymbol{\sigma}_2$ 与张量力 $S_{12}$ 项及 $\delta(\mathbf{r})$ 接触项），并验证在 $(I=0, S=1)$ 氘核道为吸引势；(3) 利用有效力程展开反推氘核结合能与渐近波函数归一化系数。
- **L4 判据**：能阐明为何单靠传统唯象介子交换势（如 Bonn / Argonne $v_{18}$）在三核子与致密核物质中缺乏系统幂次可控性，并衔接基于手征对称性的 Weinberg 幂次计数与核力手征有效场论（Chiral EFT）。

#### 常见“伪懂陷阱”
1. **将 $^1S_0$ 散射长度 $a_s \approx -23.7\text{ fm}$ 误读为“排斥作用”或“作用极弱”**：在物理通用符号约定 $k\cot\delta_0 = -1/a + \frac{1}{2}r_0 k^2$ 下，负散射长度反而意味着存在强烈的近临界吸引势（仅差约几十 keV 即形成束缚态），这直接表现为极低能 $np$ 单态截面 $\sigma_0 \approx 4\pi a_s^2 \approx 70\text{ b}$ 远大于三重态截面。
2. **以为纯中心势即可描述氘核性质**：若没有非中心张量力 $S_{12}$ 诱导约 $4\%$ 的 $^3D_1$ 轨道混合，氘核的电四极矩必严格为零；此外 $^3S_1$ 通道主要依赖张量力的二阶迭代提供关键吸引力，仅靠单 $\pi$ 交换中心部分远远不足以束缚氘核。

#### 经典教材与综述锚点
- Krane, *Introductory Nuclear Physics*, Ch. 4
- Blatt & Weisskopf, *Theoretical Nuclear Physics*, Ch. 2–3
- Wong, *Introductory Nuclear Physics*, Ch. 3
- Bertulani, *Nuclear Physics in a Nutshell*, Ch. 4

---

### QCD8.3 放射性衰变与弱/电磁核跃迁
- **分层**：`[核心必通]` | **前置依赖**：`F3.2`, `F3.3`, `QCD8.1`, `QCD8.2`, `EW6.2` | **解锁下游**：`EW1.6`, `EW2.5`, `EW4.1`, `EW4.3`, `COS2.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 级联放射性衰变动力学：Bateman 方程组求解、长期平衡（Secular Equilibrium, $\lambda_1 \ll \lambda_2$）与瞬时平衡
- $\alpha$ 衰变与 Gamow 量子隧穿：WKB 穿透因子 $\exp(-2G)$、Geiger-Nuttall 定律 $\ln\lambda_\alpha \propto -Z_d / \sqrt{Q_\alpha}$、离心势垒 $\frac{l(l+1)\hbar^2}{2\mu r^2}$ 与预形成概率因子
- $\beta$ 衰变 Fermi 理论：四费米子流-流接触相互作用、电子-反中微子三体相空间与 Kurie 图（中微子静止质量 $m_\nu$ 对端点能谱的畸变敏感性）、Fermi 函数 $F(Z', E_e)$ 库仑修正与 $ft$ 值（$\log ft$）分类
- $\beta$ 跃迁选择定则与弱耦合常数：Fermi 跃迁（$\Delta J=0, \Delta\pi=+$, 算符 $\tau_\pm$）与 Gamow-Teller 跃迁（$\Delta J=0,\pm 1$, $0\to 0$ 禁戒, $\Delta\pi=+$, 算符 $\boldsymbol{\sigma}\tau_\pm$）；超允许（Superallowed）$0^+\to 0^+$ 跃迁精确测定 $|V_{ud}|$；$n$-阶禁戒跃迁的 $(pR)^{2n}$ 压低
- $\gamma$ 电磁多极辐射（$EL, ML$）与内转换：角动量三角定则 $|J_i-J_f| \le L \le J_i+J_f$（$L\ge 1$，$0\to 0$ 单光子绝对禁戒）、宇称条件 $\pi_i\pi_f = (-1)^L$ ($EL$) 与 $(-1)^{L+1}$ ($ML$)、Weisskopf 单粒子跃迁速率估算、内转换系数 $\alpha = \lambda_e/\lambda_\gamma$（主导 $0^+\to 0^+$ 退激）及核同质异能态（Isomers）成因

#### 硬核自检判据
- **L2 判据**：给出任意母核与子核能级的 $J^\pi$，能迅速判断 $\beta$ 衰变所属级别（超允许 / 容许 F 与 GT / 一级禁戒等）并估计 $\log ft$ 量级，以及给出 $\gamma$ 退激中允许的最低两阶电磁多极分量（如 $M1+E2$）；能说明为何高自旋差低能隙的核激发态成为长寿命同质异能态。
- **L3 判据**：合上书完成三项推导：(1) 利用 WKB 方法积分库仑势垒写出 $\alpha$ 衰变 Gamow 指数 $G = \frac{\sqrt{2\mu}}{\hbar}\int_{R}^{b}\sqrt{\frac{2Z_d e^2}{4\pi\varepsilon_0 r} - Q_\alpha}\,dr$ 并定量估计 $\Delta Q_\alpha = 1\text{ MeV}$ 对半衰期造成的数量级改变；(2) 从费米黄金定则导出无库仑修正下 $\beta$ 衰变电子动量谱、Kurie 图线性关系以及高能极限下的 Sargent 定律 $\lambda_\beta \propto E_0^5$；(3) 从长波近似（$kR \ll 1$）多极展开估计 $E1$、$M1$ 与 $E2$ 跃迁概率比值标度 $(kR)^2$ 与 $(v/c)^2$。
- **L4 判据**：能分析超允许 $0^+\to 0^+$ 跃迁中提取 $V_{ud}$ 所需的同位旋对称性破缺修正 $\delta_C$ 与核结构辐射修正 $\delta_{NS}$，或衔接无中微子双 $\beta$ 衰变（$0\nu\beta\beta$）核矩阵元计算与 Majorana 中微子质量限制。

#### 常见“伪懂陷阱”
1. **将电磁多极最低阶判据误当成“唯一跃迁通道”**：受核结构效应影响，长波近似标度 $(kR)^2$ 并不总能压倒核矩阵元差异——形变核的集体增强使 $E2$ 速率常比单粒子 Weisskopf 估算高出 10–100 倍，而 $l$-禁戒可使 $M1$ 速率大幅压低，导致 $M1/E2$ 混合比 $\delta$ 普遍显著。
2. **认为 $\beta$ 衰变中微子质量只微调总衰变率**：总衰变率受核矩阵元和未知高阶修正影响大，无法定出亚 eV 级 $m_\nu$；真正对 $m_\nu^2$ 灵敏的是 Kurie 图在终点 $E_e \to E_0 - m_\nu$ 处的局部曲率弯折与垂直截断（如氚 $\beta$ 衰变实验）。

#### 经典教材与综述锚点
- Krane, *Introductory Nuclear Physics*, Ch. 6, 8, 9, 10
- Wong, *Introductory Nuclear Physics*, Ch. 6
- Perkins, *Introduction to High Energy Physics*, Ch. 7

---

### QCD8.4 核反应动力学与共振散射
- **分层**：`[分支拓展]` | **前置依赖**：`F3.3`, `QCD8.1`, `QCD8.2`, `EW6.2` | **解锁下游**：`QCD7.1`, `QCD8.6`, `COS2.2`, `COS4.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 核反应运动学：$Q$ 值定义、吸热反应实验室系阈值能量 $T_{\text{th}} = -Q \frac{m_1 + m_2 + m_3 + m_4}{2 m_2}$（或精确相对论表达）与动量-能量关系
- 分波散射与复 $S$-矩阵（$S_l = \eta_l e^{2i\delta_l}, |\eta_l| \le 1$）：弹性截面 $\sigma_{\text{el}}$、反应（吸收）截面 $\sigma_{\text{reac}}$ 与总截面约束；阴影（衍射）散射原理与高能黑盘极限 $\sigma_{\text{el}} = \sigma_{\text{reac}} = \pi R^2, \sigma_{\text{tot}} = 2\pi R^2$
- Bohr 复合核（Compound Nucleus）假说与单能级 Breit-Wigner 共振公式：$\sigma_{ab}(E) = \pi\bar{\lambda}^2 g_J \frac{\Gamma_a \Gamma_b}{(E-E_R)^2 + \Gamma^2/4}$ 及其低能慢中子 $1/v$ 俘获律
- 光学模型势 $U(r) = V(r) + iW(r)$（虚部描述通量向非弹性/反应道损失）与直接反应（如 $(d,p)$ 剥离反应角分布峰定位转移角动量 $l$）
- 核裂变与恒星热核聚变：Bohr-Wheeler 液滴分裂参数 $Z^2/A$、对称/非对称裂变与双峰裂变垒；热核反应率 $\langle\sigma v\rangle$、天体物理 $S(E)$ 因子与 Maxwell-Boltzmann 乘积 Gamow 穿透峰

#### 硬核自检判据
- **L2 判据**：能通过激发函数宽度、末态能谱分布及质心系角分布（前向尖峰 vs $\theta_{\text{cm}} = 90^\circ$ 对称）快速区分直接反应与复合核反应；能解释为何热中子可高效诱发 $^{235}\text{U}$ 裂变而 $^{238}\text{U}$ 存在 MeV 级阈值（奇-$A$ 核配对能释放跨越裂变垒）。
- **L3 判据**：合上书完成两项推导：(1) 由复分波振幅导出 $\sigma_{\text{el}}$ 与 $\sigma_{\text{reac}} = \frac{\pi}{k^2}\sum_l (2l+1)(1-|\eta_l|^2)$，并证明极小反应截面条件下依然必然存在弹性散射（不可能存在纯吸收而无弹性散射的过程）；(2) 在非共振带电粒子聚变中，用鞍点近似从 $\int_0^\infty E\, e^{-E/k_BT} e^{-\sqrt{E_G/E}}\,dE$ 导出 Gamow 峰位 $E_0$ 与有效能量窗口宽度 $\Delta$。
- **L4 判据**：能将单能级 Breit-Wigner 推广至多道幺正 $R$-矩阵或 $K$-矩阵理论，处理耦合道（Coupled-channels）重离子亚垒融合增强及近阈值 Wigner 尖点现象。

#### 常见“伪懂陷阱”
1. **认为光学模型中的虚势 $W(r) < 0$ 破坏了全空间的概率守恒**：虚部并非基本非厄米相互作用，而是 Feshbach 投影形式将众多开放的非弹与反应通道积分掉后在单一弹性通道内呈现的有效耗散项（吸收的通量精确等于进入反应道的概率之和）。
2. **在极低能恒星聚变外推时直接拟合截面 $\sigma(E)$**：由于库仑势垒穿透因子 $\exp(-2\pi\eta)$ 随能量呈超快指数下降，直接拟合极不稳定；必须先提出纯粹运动学与库仑因子定义缓变的天体物理因子 $S(E) = E\sigma(E)e^{2\pi\eta}$，再外推至太阳或恒星内部温度区间。

#### 经典教材与综述锚点
- Krane, *Introductory Nuclear Physics*, Ch. 11–14
- Bertulani, *Nuclear Physics in a Nutshell*, Ch. 9–11
- Landau & Lifshitz, *Quantum Mechanics (Non-Relativistic Theory)*, Ch. 18

---

### QCD8.5 静态夸克模型与强子味-自旋分类
- **分层**：`[分支拓展]` | **前置依赖**：`F1.1`, `QCD8.2` | **解锁下游**：`QCD1.1`, `QCD3.2`, `QCD4.1`, `QCD4.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 轻夸克（$u, d, s$）$SU(3)_f$ 味对称性与基本表示分解：介子 $3 \otimes \bar{3} = 8 \oplus 1$（赝标介子 $0^-$ 与矢量介子 $1^-$ 九重态、$\omega-\phi$ 理想混合与 $\eta-\eta'$ 混合）；重子 $3 \otimes 3 \otimes 3 = 10_S \oplus 8_M \oplus 8_M \oplus 1_A$（$J^P=\frac{1}{2}^+$ 八重态与 $J^P=\frac{3}{2}^+$ 十重态）
- 自旋-味组合群 $SU(6) \supset SU(3)_f \times SU(2)_S$：完全对称的 56 维重子基态多重态及自旋向上质子波函数 $|p\uparrow\rangle = \frac{1}{\sqrt{2}}(\phi_{MS}\chi_{MS} + \phi_{MA}\chi_{MA})$ 构造
- 色荷自由度（$N_c=3$）的确立：$\Delta^{++}(uuu, J_z = +3/2, L=0)$ 在空间、自旋、味上全对称与费米子统计矛盾 $\implies$ 引入色单态全反对称波函数 $\varepsilon_{abc}/\sqrt{6}$；并与 $R_{e^+e^-}$、$\pi^0\to\gamma\gamma$ 交叉印证
- 组分夸克磁矩与超精细劈裂：由 $SU(6)$ 波函数推导 $\mu_n/\mu_p = -2/3$ 与组分夸克质量（$m_u \approx m_d \approx 330\text{ MeV}, m_s \approx 500\text{ MeV}$）；Gell-Mann–Okubo (GMO) 质量公式（八重态 $2(M_N+M_\Xi) = 3M_\Lambda + M_\Sigma$ 与十重态等间距预言 $\Omega^-$）及色磁超精细作用 $\Delta M_{\text{HF}} \propto \sum_{i<j} \frac{\boldsymbol{\sigma}_i\cdot\boldsymbol{\sigma}_j}{m_i m_j}$ 解释 $M_\Delta - M_N$ 和 $M_\rho - M_\pi$

#### 硬核自检判据
- **L2 判据**：能独立绘制赝标介子八重态、重子八重态与重子十重态的 $(I_3, Y)$ 权图并写出各强子味组分及允许的强衰变/弱衰变通道（如解释为何 $\Sigma^0 \to \Lambda\gamma$ 为电磁衰变而 $\Omega^- \to \Lambda K^-$ 为弱衰变）。
- **L3 判据**：合上书完成：(1) 显式写出 $SU(6)$ 框架下 $|p\uparrow\rangle$ 与 $|n\uparrow\rangle$ 的味-自旋全对称波函数，进而算出 $\mu_p = \frac{4}{3}\mu_u - \frac{1}{3}\mu_d$、$\mu_n = \frac{4}{3}\mu_d - \frac{1}{3}\mu_u$ 及 $\mu_n/\mu_p = -2/3$；(2) 用超精细作用算符的期望值（$\sum_{i<j}\boldsymbol{\sigma}_i\cdot\boldsymbol{\sigma}_j$ 对总自旋 $S=3/2$ vs $S=1/2$ 及 $\Sigma^0$ vs $\Lambda^0$ 的不同数值）定量推导 $\Delta-N$、$\Sigma-\Lambda$ 与 $\rho-\pi$ 的质量差关系。
- **L4 判据**：能辨析非相对论组分夸克模型的适用边界（如无法解释深非弹散射中的质子自旋危机、无法生成 $\pi$ 介子的手征赝 Goldstone 性质以及四夸克/五夸克/混杂态奇特强子），并衔接手征微扰论与格点 QCD 强子谱计算。

#### 常见“伪懂陷阱”
1. **混淆组分夸克质量（$\sim 330\text{ MeV}$）与 QCD 拉氏量中的流夸克质量（$m_u, m_d \sim 2\text{–}5\text{ MeV}$）**：前者是手征对称性自发破缺及胶子云包裹生成的非微扰有效质量，支撑重子静态磁矩计算；若用前者去套用流代数或算 $\pi$ 介子质量则完全错误。
2. **把 $M_\rho \gg M_\pi$ 误归因于味对称性破缺或轨道激发**：$\rho$ 与 $\pi$ 具有相同的 $u, d$ 价夸克组分和 $L=0$ 轨道角动量，其高达 $630\text{ MeV}$ 的质量劈裂在夸克模型中源于自旋单态与三重态之间的色磁超精细力，在 QCD 基本场论中则进一步体现 $\pi$ 介子作为近似 Goldstone 玻色子的特殊地位。

#### 经典教材与综述锚点
- Griffiths, *Introduction to Elementary Particles*, Ch. 5
- Halzen & Martin, *Quarks and Leptons*, Ch. 2
- Close, *An Introduction to Quarks and Partons*, Ch. 4–5
- PDG Review: *Quark Model*

---

### QCD8.6 核物理实验与加速器探针接口
- **分层**：`[跨界接口]` | **前置依赖**：`QCD8.1`, `QCD8.4`, `EW6.4`, `EW6.6` | **解锁下游**：`QCD1.2`, `QCD4.1`, `QCD4.2`, `QCD7.1`, `QCD7.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 弹性电子-原子核散射：在平面波 Born 近似下由形状因子 $F(\mathbf{q}^2) = \int d^3r\,\rho_{\text{ch}}(\mathbf{r}) e^{i\mathbf{q}\cdot\mathbf{r}}$（球对称下 $F(q) = \frac{4\pi}{q}\int_0^\infty r\rho(r)\sin(qr)\,dr$）反演核电荷密度分布、均方根半径 $\langle r^2\rangle = -6\left.\frac{dF(q^2)}{dq^2}\right|_{q^2=0}$ 与表面厚度 $t$
- 准弹性散射（Quasielastic Scattering, $eA \to e'p(A-1)$）：核内单核子动量分布测量、Fermi 运动展宽与短程关联（SRC）高动量拖尾，构筑从核壳层结构向深度非弹性散射（DIS）及核修正（EMC 效应）过渡的实验桥梁
- 放射性核束流（RIB）设施与奇异核前沿：在线同位素分离法（ISOL）与飞行中炮弹碎裂法（In-Flight Fragmentation）；滴线核（Drip-line nuclei）、中子晕（Neutron halo，如 $^{11}\text{Li}$）与弱束缚共振态探测
- 核数据评估与辐射物理基础接口：原子质量评估（AME）与核反应截面评价库（ENDF）在核天体网络、中微子探测器靶核本底及高能实验辐射屏蔽中的标定

#### 硬核自检判据
- **L2 判据**：给定实验测得的 $|F(q^2)|^2$ 衍射图样，能通过第一极小值动量转移 $q_{\min}$ 定性反推核半径 $R$，并从高 $q^2$ 包络线衰减斜率判断核表面弥散厚度；能解释为何 $^{11}\text{Li}$ 的总反应截面物质半径可媲美重核 $^{208}\text{Pb}$。
- **L3 判据**：合上书完成：(1) 对均匀硬球电荷分布 $\rho(r) = \frac{3}{4\pi R^3}\Theta(R-r)$ 积分推导形状因子解析式 $F(q) = \frac{3[\sin(qR) - qR\cos(qR)]}{(qR)^3}$，并利用低 $q^2$ 泰勒展开严格证明一般球对称电荷分布均满足 $\langle r^2\rangle = -6 F'(0)$；(2) 推导准弹性峰能量转移中心 $\omega \approx Q^2/(2m_N)$ 处的 Fermi 展宽宽度 $\Delta\omega \sim q p_F / m_N$。
- **L4 判据**：能评估宇称破坏弹性电子散射（如 PREX/CREX 实验利用弱流中性玻色子主要耦合中子的特性）如何无模型依赖地提取重核中子皮厚度，以及未来电子-离子对撞机（EIC）对核三维成像（nPDF / GPD）的精度要求。

#### 常见“伪懂陷阱”
1. **将平面波 Born 近似的零点直接等同于重核散射实测曲线**：对于高 $Z$ 原子核（如铅、金），电子波函数受强静电场显著扭曲（库仑畸变），必须采用扭曲波 Born 近似（DWBA / 相移分析）拟合，真实截面在衍射极小处仅表现为深谷而非绝对零点。
2. **混淆物质半径（Matter radius）与电荷半径（Charge radius）**：在极端丰中子晕核中，最后几个弱束缚中子的长程指数尾巴使强作用探针测得的物质半径剧增，而质子电荷核心几乎不变，电子弹性散射无法直接看到中子晕的外部延伸（需靠核反应或宇称破坏散射区分）。

#### 经典教材与综述锚点
- Povh, Rith, Scholz, Zetsche, *Particles and Nuclei*, Ch. 5–6
- Krane, *Introductory Nuclear Physics*, Ch. 3, 11
- Hofstadter, *Electron Scattering and Nuclear Structure* (Rev. Mod. Phys. 28, 1956)
