---
module: "QCD4"
domain: "02_HEP_PH_QCD"
title: 非微扰、强子结构与跨界接口
node_count: 7
core_count: 0
branch_count: 4
interface_count: 3
tags:
  - hep-ph
  - qcd
  - hadron
  - lattice
  - 3d-structure
---

# QCD4 · 非微扰、强子结构与跨界接口（Non-Perturbative, Hadron & Interfaces）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块覆盖从硬排他反应、核子三维成像（TMD/GPD/EIC）、强子谱学与奇特态，到非微扰解析/半解析方法（QCD 求和规则、DSE/FRG）以及格点 QCD 与有限温密 QGP 接口。本模块节点均为 `[分支拓展]` 或 `[跨界接口]`：非本子方向博士生可重点掌握其**物理图像、输入输出规范与近似失效边界**（L1–L2），本子方向研究者需在目标节点达到 L3–L4。

---

## 模块内部依赖图

```mermaid
flowchart LR
    QCD4_1["QCD4.1 强子形状因子与 LCDA"]
    QCD4_2["QCD4.2 核子三维结构与自旋物理"]
    QCD4_3["QCD4.3 强子谱学与奇特态"]
    QCD4_4["QCD4.4 QCD 求和规则与色散关系"]
    QCD4_5["QCD4.5 DSE/BSE 与 FRG 接口"]
    QCD4_6["QCD4.6 格点 QCD 与 LaMET 接口"]
    QCD4_7["QCD4.7 有限温密 QCD 与 QGP 接口"]

    QCD4_1 --> QCD4_2
    QCD4_1 --> QCD4_4
    QCD4_4 --> QCD4_3
    QCD4_5 --> QCD4_3
    QCD4_5 --> QCD4_7
    QCD4_6 --> QCD4_1
    QCD4_6 --> QCD4_2
    QCD4_6 --> QCD4_3
    QCD4_6 --> QCD4_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **QCD4.1** | 强子形状因子与光锥分布振幅（LCDA） | `[分支拓展]` | `F5.4`, `F10.4`, `QCD1.2`, `QCD3.3`, `QCD3.6`, `QCD4.6`, `QCD8.5`, `QCD8.6`, `EW6.4` | `QCD4.2`, `QCD4.4`, `EW4.7` | 待测 | L2 |
| **QCD4.2** | 核子三维结构与自旋物理（TMD / GPD） | `[分支拓展]` | `F5.4`, `F5.6`, `F10.4`, `F10.6`, `QCD1.2`, `QCD1.3`, `QCD1.7`, `QCD1.8`, `QCD3.6`, `QCD4.1`, `QCD4.6`, `QCD8.6` | `QCD6.7`, `QCD7.1`, `QCD7.7` | 待测 | L2 |
| **QCD4.3** | 强子谱学与奇特态物理 | `[分支拓展]` | `F1.7`, `F3.3`, `F4.5`, `F5.4`, `QCD3.2`, `QCD3.3`, `QCD3.4`, `QCD4.4`, `QCD4.5`, `QCD4.6`, `QCD8.5` | — | 待测 | L2 |
| **QCD4.4** | QCD 求和规则与色散关系方法 | `[分支拓展]` | `F1.2`, `F1.6`, `F5.4`, `QCD3.2`, `QCD3.3`, `QCD4.1` | `QCD4.3`, `EW4.4`, `EW4.7` | 待测 | L2 |
| **QCD4.5** | 连续谱非微扰方法（DSE / BSE / FRG） | `[跨界接口]` | `F1.3`, `F1.4`, `F5.4` | `QCD4.3`, `QCD4.7` | 待测 | L1–L2 |
| **QCD4.6** | 格点 QCD 唯象与 LaMET 接口 | `[跨界接口]` | `F1.6`, `F2.3`, `F3.4`, `F3.5`, `QCD1.3`, `QCD3.2`, `QCD3.3`, `QCD3.5`, `TH1.5` | `QCD4.1`, `QCD4.2`, `QCD4.3`, `QCD4.7`, `QCD5.5`, `QCD7.2`, `EW4.4` | 待测 | L2 |
| **QCD4.7** | 有限温密 QCD 与重离子碰撞接口 | `[跨界接口]` | `F1.7`, `F2.5`, `F3.6`, `F4.4`, `F4.7`, `F5.5`, `F5.6`, `QCD1.8`, `QCD4.5`, `QCD4.6` | `QCD7.3`, `QCD7.4`, `QCD7.5`, `QCD7.6`, `TH3.5`, `COS2.2`, `COS3.6`, `COS4.5` | 待测 | L1–L2 |

*(注：为了确保总图谱覆盖完整依赖，表中 `QCD4.5` 引用了上游核心节点 `F1.3`, `F1.4`，我们也会在对应模块的解锁下游或脚本验证中检查其一致性。)*

---

## 节点详细档案

### QCD4.1 强子形状因子与光锥分布振幅（LCDA）
- **分层**：`[分支拓展]` | **前置依赖**：`F5.4`, `F10.4`, `QCD1.2`, `QCD3.3`, `QCD3.6`, `QCD4.6`, `QCD8.5`, `QCD8.6`, `EW6.4` | **解锁下游**：`QCD4.2`, `QCD4.4`, `EW4.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 电磁与弱跃迁形状因子（Form Factors，如 $F_\pi(Q^2)$, $B \to \pi$ 形状因子）、Brodsky-Lepage 硬排他因子化定理
- 光锥分布振幅（Light-Cone Distribution Amplitudes, LCDAs）：领头扭度 $\phi_\pi(u, \mu)$、高扭度（Twist-3, 4）LCDA、重介子 $B$ 介子 LCDA $\phi_+^B(\omega)$
- Efremov-Radyushkin-Brodsky-Lepage (ERBL) 演化方程与 Gegenbauer 多项式展开（渐近形式 $\phi_{\text{asy}}(u) = 6 u (1-u)$）
- 端点发散问题（Endpoint singularities）与 Feynman（软重叠）机制 vs 硬散射（Hard scattering）机制之争；$B \to \pi\pi$ 中的 QCD Factorization (BBNS) 与 pQCD 方法区别

#### 硬核自检判据
- **L2 判据**：能读懂强子排他反应或 $B$ 介子两体非轻衰变论文中的 LCDA 与 Gegenbauer 矩 $a_2, a_4$，能解释为什么渐近极限下 $Q^2 F_\pi(Q^2) \sim 16\pi \alpha_s f_\pi^2$ 在中等 $Q^2$ 下经常低估实验值（Feynman 软机理/高扭度贡献）。
- **L3 判据**：手推 $\pi$ 介子电磁形状因子的领头阶 Brodsky-Lepage 公式 $F_\pi(Q^2) = \frac{16\pi \alpha_s f_\pi^2}{9 Q^2} \left|\int_0^1 du \frac{\phi_\pi(u)}{u}\right|^2$（包括单胶子交换树图）；验证 ERBL 核的本征函数为 Gegenbauer 多项式 $C_n^{3/2}(2u-1)$。
- **L4 判据**：能辨析在 $B$ 物理（如 $B \to \gamma \ell\nu$ 或 $B \to \pi\pi$）中如何用 SCET 因子化结合 $B$ 介子 LCDA 的 Lange-Neubert 演化解决端点发散或次领头幂次修正。

#### 常见“伪懂陷阱”
1. **将 $\pi$ 介子 LCDA 永远当作单峰渐近形式 $6u(1-u)$**：在低能标（$\mu \sim 1\text{ GeV}$）下非微扰瞬子或格点结果显示 $\phi_\pi(u)$ 可能更平坦，需要保留非零二阶矩 $a_2$，且不同过程敏感度不同。
2. **忽略端点处（$u \to 0, 1$）硬胶子虚度变小导致微扰破缺**：此时硬单胶子交换不再硬，必须评估 Sudakov 抑制（如 pQCD 框架）或用 LCSR/SCET 把软端吸收进非微扰形状因子。

#### 经典教材与综述锚点
- Lepage & Brodsky, *Exclusive processes in perturbative quantum chromodynamics* (PRD)
- Beneke, Buchalla, Neubert, Sachrajda (BBNS), *QCD factorization for $B \to \pi\pi$ decays*
- Grozin, *Lectures on QED and QCD* / Braun, *Light-cone distribution amplitudes*

---

### QCD4.2 核子三维结构与自旋物理（TMD / GPD）
- **分层**：`[分支拓展]` | **前置依赖**：`F5.4`, `F5.6`, `F10.4`, `F10.6`, `QCD1.2`, `QCD1.3`, `QCD1.7`, `QCD1.8`, `QCD3.6`, `QCD4.1`, `QCD4.6`, `QCD8.6` | **解锁下游**：`QCD6.7`, `QCD7.1`, `QCD7.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 核子结构层级：Wigner 分布 $W(x, \mathbf{b}_\perp, \mathbf{k}_\perp)$（母分布）$\to$ 积分 $\mathbf{b}_\perp$ 得 **TMDs**（动量空间成像），积分 $\mathbf{k}_\perp$ 得 **GPDs**（位置-纵动量层析）
- 领头扭度八个 TMD PDFs（Sivers 函数 $f_{1T}^\perp$、Boer-Mulders $h_1^\perp$、Transversity $h_1$ 等）与“时间反演奇性”（T-odd）及 Wilson 线符号反转预言（$f_{1T}^{\perp,\text{SIDIS}} = - f_{1T}^{\perp,\text{DY}}$）
- GPDs（$H, E, \tilde{H}, \tilde{E}$）与硬排他过程：DVCS（深度虚康普顿散射）与 DVMP、ERBL 区（$|x|<\xi$）vs DGLAP 区（$|x|>\xi$）
- 质子自旋危机与自旋分解：Jaffe-Manohar 分解 vs Ji 求和规则 $J_{q,g} = \frac{1}{2} \lim_{t\to 0} \int_{-1}^1 dx\, x [H_{q,g}(x,\xi,t) + E_{q,g}(x,\xi,t)]$
- 电子-离子对撞机（EIC / EicC）核心物理目标

#### 硬核自检判据
- **L2 判据**：能看懂 SIDIS 单自旋不对称性（SSA, 如 $\sin(\phi_h - \phi_S)$ Sivers 调制与 $\sin(\phi_h + \phi_S)$ Collins 调制）及 DVCS 论文；解释为什么在共线朴素模型下 Sivers 效应为零，需要初/末态规范链相互作用产生相位差。
- **L3 判据**：手推 Ji 求和规则将能量-动量张量矩阵元（引力形状因子 $A(t), B(t)$）与 GPD 二阶矩联系起来；由关联函数 $\Phi(x, k_\perp)$ 的宇称与时间反演变换推导 Sivers 函数必须在 SIDIS 与 Drell-Yan 之间变号。
- **L4 判据**：能联合提取特定强子（如 $\pi^\pm, K^\pm$）的 TMD 演化、Sivers 与 Collins 效应，或处理 DVCS 中 NLO QCD 修正与高扭度污染的分离。

#### 常见“伪懂陷阱”
1. **认为“时间反演（T-odd）算符破坏时间反演对称性”**：Sivers 函数并不是破坏基本 T 对称性的 CP/T 破坏观测量！它的“T-odd”仅指在**自由态**下若忽略初末态 Wilson 线重散射相移则看似为零（称为 Naive T-odd）；计入 Wilson 线在时间反演下的翻转（Future $\leftrightarrow$ Past）后完全遵守 QCD 的 T 对称性。
2. **混用 Jaffe-Manohar 与 Ji 质子自旋分解的胶子轨道角动量**：由于规范场下动量与规范势的耦合，两者对应的胶子自旋/轨道角动量算符定义不同（Belinfante 能量动量张量 vs 规范固定/光锥规范），只有总角动量或加上势角动量项后才匹配。

#### 经典教材与综述锚点
- Diehl, *Generalized parton distributions* (Physics Reports)
- Boussarie et al., *TMD Handbook*
- Leader & Lorcé, *The angular momentum controversy: What's it all about and does it matter?*

---

### QCD4.3 强子谱学与奇特态物理
- **分层**：`[分支拓展]` | **前置依赖**：`F1.7`, `F3.3`, `F4.5`, `F5.4`, `QCD3.2`, `QCD3.3`, `QCD3.4`, `QCD4.4`, `QCD4.5`, `QCD4.6`, `QCD8.5` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 传统夸克模型（Godfrey-Isgur 相对论势模型）与重夸克对称性下的强子多重态分类
- 奇特强子态（Exotic Hadrons）：$XYZ$ 态（如 $X(3872), Z_c(3900), T_{cc}^+$）、五夸克态（$P_c$）、全重四夸克态（$T_{cc\bar{c}\bar{c}}$）、胶球与混杂态（Hybrid）
- 结构图像之争：紧致多夸克态（Compact tetraquark/pentaquark）vs 强子分子态（Hadronic molecule）vs 动力学效应（Triangle singularity 三角奇点、Threshold cusp 阈值尖点）
- 散射振幅分析工具：有效力程展开（ERE）、Weinberg 复合度判据（Compositeness $Z$）、K-matrix、Coupled-channel Lippmann-Schwinger 方程与黎曼面极点搜寻

#### 硬核自检判据
- **L2 判据**：能读懂讨论 $X(3872)$ 或 $T_{cc}^+$ 的文献，区分 Breit-Wigner 参数化与 Flatté / 耦合道极点（Pole position）的本质区别，理解为什么近阈值峰在实验上看像窄共振态但可能是虚态（Virtual state）或三角奇点效应。
- **L3 判据**：用非相对论散射振幅 $f(k) = \frac{1}{-1/a + \frac{1}{2} r_0 k^2 - i k}$ 计算弱束缚态（Bound state, 物理面极点）与虚态（Virtual state, 非物理面极点）的极点轨迹，推导 Weinberg 复合度关系 $\frac{1-Z}{Z}$ 与散射长度 $a$、有效力程 $r_0$ 的联系；检查一个给定过程是否满足三角奇点的 Coleman-Norton 条件。
- **L4 判据**：能构建结合手征有效场论/单玻色子交换势与格点有限体积能谱（Lüscher 公式）的耦合道散射振幅，区分真实 QCD 极点与运动学假峰。

#### 常见“伪懂陷阱”
1. **将近阈值处的 Breit-Wigner 拟合质量与宽度直接当成物理极点质量与宽度**：在打开的 $S$-波强耦合阈值附近，Breit-Wigner 常数宽度假设完全崩溃，BW 峰位可以明显偏离真实极点位置甚至在无极点（纯尖点）时也能强行拟合出“伪共振”。
2. **仅凭单一不变质量谱的峰位就断定“发现了紧致四夸克态/分子态”**：不同结构图像在单道有限统计数据下往往能给出相似的线形，必须检验衰变道比值、同位旋破缺、以及由多体终态构成的三角奇点运动学位置。

#### 经典教材与综述锚点
- Guo, Hanhart, Meißner, Wang, Zhao, Zou, *Hadronic molecules* (Rev. Mod. Phys.)
- Brambilla et al., *The XYZ states: experimental and theoretical status and perspectives* (Physics Reports)
- Esposito, Pilloni, Polosa, *Multiquark Resonances* (Physics Reports)

---

### QCD4.4 QCD 求和规则与色散关系方法
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `F1.6`, `F5.4`, `QCD3.2`, `QCD3.3`, `QCD4.1` | **解锁下游**：`QCD4.3`, `EW4.4`, `EW4.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- Shifman-Vainshtein-Zakharov (SVZ) 求和规则核心思想：强子关联函数的夸克-强子对偶（Quark-Hadron Duality）
- OPE 与非微扰真空凝聚：夸克凝聚 $\langle \bar{q}q \rangle$、胶子凝聚 $\langle \frac{\alpha_s}{\pi} G^2 \rangle$、混合凝聚 $\langle \bar{q}g\sigma G q \rangle$
- Borel 变换（压低连续谱污染并改善 OPE 级数收敛性）、连续谱阈值 $s_0$ 与 Borel 窗口（Borel window）选取判据（极点占比 $>50\%$ vs OPE 收敛性）
- 光锥求和规则（Light-Cone Sum Rules, LCSR）：用于提取大反冲区的强子跃迁形状因子（如 $B \to \pi, D \to K$）及强耦合常数
- 强子物理中的严格色散约束：Omnès 表示与 Roy / Roy-Steiner 方程（高精度 $\pi\pi, \pi N$ 低能振幅）

#### 硬核自检判据
- **L2 判据**：能看懂 SVZ / LCSR 论文中的 Borel 曲线图（平台区判据），理解为什么仅凭高维凝聚无法无限增加精度（存在瞬子/局部对偶破缺等不确定度），以及 LCSR 相比普通三点求和规则在高动量转移下的优势。
- **L3 判据**：对 $\rho$ 介子矢量流两点关联函数手推 SVZ 求和规则：完成单圈微扰谱密度计算、加上 $\langle G^2 \rangle$ 与 $\langle \bar{q}q \rangle^2$ 凝聚项、执行 Borel 变换 $\hat{\mathcal{B}}_{M^2}$ 并从极点质量导数比估算 $m_\rho$。
- **L4 判据**：能推导并计算带 NLO 微扰辐射修正与 Twist-3/4 LCDA 贡献的 LCSR 形状因子公式，严格评估 Borel 参数与阈值参数间的相关性系统误差。

#### 常见“伪懂陷阱”
1. **将 Borel 窗口当成可任意微调参数以“凑出实验质量”的旋钮**：若出现仅靠高维凝聚勉强抵消领头阶才出平台、或微扰极点贡献不足 30%（即连续谱主导）却依然报道高精度结果，属于典型伪收敛。
2. **在奇特多夸克态五/六点关联函数中盲目套用“因子化真空饱和假设”估算高维凝聚**：算符维数高达 $d=8, 10, 12$ 时凝聚项数量爆炸且因子化误差巨大，往往导致对质量劈裂的预言失效。

#### 经典教材与综述锚点
- Shifman, Vainshtein, Zakharov (1979) (Nucl. Phys. B 原典)
- Colangelo & Khodjamirian, *QCD Sum Rules, a Modern Perspective* (At the Frontier of Particle Physics)
- Caprini, Colangelo, Leutwyler (Roy equations for $\pi\pi$ scattering)

---

### QCD4.5 连续谱非微扰方法（DSE / BSE / FRG）
- **分层**：`[跨界接口]` | **前置依赖**：`F1.3`, `F1.4`, `F5.4` | **解锁下游**：`QCD4.3`, `QCD4.7`
- **当前等级**：`待测` | **目标等级**：`L1–L2`

#### 核心内容清单
- Dyson-Schwinger 方程（DSE）：无穷耦合积分方程组与截断方案（Rainbow-Ladder 截断及超越方案）、夸克质量函数 $M(p^2)$ 动力学手征破缺与禁闭（违背反射正定性）
- Bethe-Salpeter 方程（BSE，二体束缚态）与 Faddeev 方程（重子三体问题）：从夸克-胶子连续谱动力学自洽重构介子/重子谱、形状因子与分布振幅
- 泛函重整化群（Functional Renormalization Group, FRG）：Wetterich 精确流方程 $\partial_k \Gamma_k = \frac{1}{2}\text{STr}\left[(\Gamma_k^{(2)} + R_k)^{-1} \partial_k R_k\right]$、调节子 $R_k$ 与在有限密 QCD 相图中的优势（无符号问题）

#### 硬核自检判据
- **L2 判据**：能读懂 DSE/FRG 论文中夸克跑动质量 $M(p^2)$ 与胶子传播子红外抑制（Scaling vs Decoupling 解）的物理意义；理解这类方法的主要系统误差来源（截断方案依赖性，如顶点 ansatz 与 Slavnov–Taylor 恒等式满足程度）。
- **L3 判据**：在简化模型（如 Maris-Tandy 有效相互作用或 NJL 极限）下推导间隙方程（Gap equation）并数值求解动力学手征破缺解。
- **L4 判据**：在夸克间隙方程中改进顶点后，构造与新自能相容的介子 Bethe–Salpeter 核。用轴矢 Ward–Takahashi 恒等式检验截断，在动力学手征对称性破缺的手征极限验证 $m_\pi=0$，并与只改顶点而不改束缚态核的结果比较，区分截断误差与数值误差。

#### 常见“伪懂陷阱”
1. **认为“DSE 和 FRG 是不需要输入的完全第一性原理数值模拟”**：虽然方程本身源于精确生成泛函，但实际求解必须进行截断（Truncation）或引入有效红外顶点模型，必须警惕截断近似破坏规范不变性或手征 Ward 恒等式。

#### 经典教材与综述锚点
- Roberts & Williams, *Dyson-Schwinger equations and their application to hadronic physics* (PPNP)
- Eichmann, Sanchis-Alepuz, Williams, Alkofer, Fischer, *Baryons as relativistic three-quark bound states* (PPNP)
- Dupuis et al., *The nonperturbative functional renormalization group and its applications* (Physics Reports)

---

### QCD4.6 格点 QCD 唯象与 LaMET 接口
- **分层**：`[跨界接口]` | **前置依赖**：`F1.6`, `F2.3`, `F3.4`, `F3.5`, `QCD1.3`, `QCD3.2`, `QCD3.3`, `QCD3.5`, `TH1.5` | **解锁下游**：`QCD4.1`, `QCD4.2`, `QCD4.3`, `QCD4.7`, `QCD5.5`, `QCD7.2`, `EW4.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 欧几里得空间路径积分离散化：Wilson 规范作用量、费米子倍增问题（Doubling problem）与各种格点费米子方案（Wilson/Clover, Staggered, Domain Wall, Overlap）
- 格点输入参数与外推：格距 $a \to 0$ 连续外推、物理 $m_\pi$ 手征外推、有限体积效应（Lüscher 方法）、激发态污染（Excited-state contamination）与重整化（RI-MOM / Gradient Flow）
- 唯象标准输入（FLAG 报告规范）：$f_\pi, f_K$、夸克质量、强耦合常数 $\alpha_s(M_Z)$、半轻衰变形状因子、反常磁矩 $(g-2)_\mu$ 的 HVP 贡献
- 从格点直接计算光锥部分子分布：大动量有效理论（LaMET / Quasi-PDF）与 Pseudo-PDF 方法——等时空间关联函数通过单/两圈微扰匹配核（Matching kernel）与混合重整化映射到真实光锥 PDF/LCDA/TMD

#### 硬核自检判据
- **L2 判据**：能看懂 FLAG（Flavour Lattice Averaging Group）质量评星标准（绿/黄/红星对应手征、连续、有限体积外推质量），并理解格点为什么传统上只能算 PDF 的前几阶 Mellin 矩、以及 LaMET 如何利用 Boosted 强子态和因子化打破这一限制。
- **L3 判据**：在唯象研究中能正确引用 FLAG 格点输入并传播相关系统误差；理解 LaMET 在小 $x$ 和 $x \to 1$ 区域因 $x P_z$ 或 $(1-x)P_z$ 变小导致幂次修正与重整化发散失效的边界条件。
- **L4 判据**：给定同一强子在多组格距 $a$ 和动量 $P_z$ 下的等时矩阵元，设计一套准 PDF 的重整化、匹配和联合外推方案。用留出的一组动量检验预测，分别估计离散化、有限动量和匹配截断误差，并据 $xP_z$、$(1-x)P_z$ 及 $aP_z$ 的大小划出可信的 $x$ 区间。

#### 常见“伪懂陷阱”
1. **将格点在非物理大 $m_\pi$（如 $300\text{ MeV}$）或单一格距下的“初步结果”直接当作物理真实值引入唯象全局拟合**，忽视了手征外推或重夸克离散化误差 $\mathcal{O}(a^2 m_Q^2)$。
2. **在 LaMET 中忽略“线性紫外发散与 Renormalon 污染”**：格点 Wilson 线自带 $\sim 1/a$ 线性发散，若不在 RI-MOM 或混合重整化（Hybrid renormalization）中干净减除并处理短距微扰匹配，全 $x$ 区间重构会产生严重振荡失真。

#### 经典教材与综述锚点
- Gattringer & Lang, *Quantum Chromodynamics on the Lattice*
- Aoki et al. (FLAG Review), *Review of lattice results concerning low-energy particle physics*
- Ji, Liu, Liu, Zhang, Zhao, *Large-momentum effective theory* (Rev. Mod. Phys.)

---

### QCD4.7 有限温密 QCD 与重离子碰撞接口
- **分层**：`[跨界接口]` | **前置依赖**：`F1.7`, `F2.5`, `F3.6`, `F4.4`, `F4.7`, `F5.5`, `F5.6`, `QCD1.8`, `QCD4.5`, `QCD4.6` | **解锁下游**：`QCD7.3`, `QCD7.4`, `QCD7.5`, `QCD7.6`, `TH3.5`, `COS2.2`, `COS3.6`, `COS4.5`
- **当前等级**：`待测` | **目标等级**：`L1–L2`

#### 核心内容清单
- 虚时（Matsubara）有限温场论基础：玻色子/费米子 Matsubara 频率求和、软热标度 $gT$ 与硬热圈（Hard Thermal Loop, HTL）有效理论、Debye 屏蔽质量
- QCD 相图（$T-\mu_B$ 平面）：零密渡越（Crossover, $T_c \approx 156\text{ MeV}$）、假想临界终点（CEP）、手征恢复与退禁闭（Polyakov loop）、色超导（高密 CFL 相）与格点符号问题（Sign problem）
- 相对论重离子碰撞（RHIC / LHC）物理演化：初态（CGC/Glauber）$\to$ 预平衡 $\to$ 夸克胶子等离子体（QGP）相对论粘滞流体力学（$\eta/s$ 接近 $1/4\pi$）$\to$ 冻出强子化
- 硬探针唯象（Hard Probes）：喷注淬火（Jet Quenching, $\hat{q}$ 参数、BDMPS-Z 辐射能量损失）与重夸克偶素在热介质中的抑制与再生（Debye 屏蔽 + 开放量子系统）

#### 硬核自检判据
- **L2 判据**：能听懂重离子方向关于 $R_{AA}$（核修正因子）、椭圆流 $v_2$ 和 Jet Quenching 参数 $\hat{q}$ 的报告；能解释为什么有限化学势 $\mu_B \neq 0$ 时欧几里得费米子行列式变成复数从而阻断直接蒙特卡洛格点抽样（Sign problem）。
- **L3 判据**：用 Matsubara 求和计算单圈热胶子自能中的 Debye 屏蔽质量 $m_D^2 \sim g^2 T^2 (N_c/3 + n_f/6)$，并写出 BDMPS 介质诱导胶子辐射的特征能量尺度 $\omega_c \sim \hat{q} L^2$。
- **L4 判据**：在同一组流体演化背景上比较两种不同路径长度依赖的能损模型。先用一组中心度的高 $p_T$ 强子 $R_{AA}$ 拟合各自的耦合强度，再预测未参与拟合的中心度和 $v_2(p_T)$。改变初始几何与介质演化参数并传播相关误差，判断数据能否区分两种能损机制。

#### 常见“伪懂陷阱”
1. **认为在 $T \sim 2 T_c$ 的 QGP 里因为“退禁闭且渐近自由”，所以微扰 QCD 就能精确描述所有热力学量**：实际上因为静态磁胶子部门（$g^2 T$ 标度）在非微扰的 Linde 问题处存在红外发散，且在 $T \sim 200\text{–}400\text{ MeV}$ 时 $g \sim 2$，QGP 处于强耦合流体态（sQGP）。

#### 经典教材与综述锚点
- Laine & Vuorinen, *Basics of Thermal Field Theory*
- Busza, Rajagopal, van der Schee, *Heavy Ion Collisions: The Big Picture, and the Big Questions* (Annual Review)
- Blaizot & Mehtar-Tani, *Jet structure in heavy ion collisions*
