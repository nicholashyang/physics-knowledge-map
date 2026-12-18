---
module: "F1"
domain: "01_Foundations"
title: 数学与规范场论基础
node_count: 8
core_count: 8
branch_count: 0
interface_count: 0
tags:
  - physics
  - qft
  - gauge-theory
  - foundations
---

# F1 · 数学与规范场论基础（Math & QFT Foundations）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构成整个现代理论物理规范场论与量子多体场论体系的上游数学与场论底座。此处若存在「伪懂」（如 $\overline{\text{MS}}$ 标度与物理标度的关系、DimReg 中 UV 与 IR 极点的混用、KLN 定理的适用前提），会直接在后续所有微扰计算、有效场论与非微扰场论推导中表现为系统性卡壳。

---

## 模块内部依赖图

```mermaid
flowchart LR
    F1_1["F1.1 群论与色代数"]
    F1_2["F1.2 复分析、色散与特殊函数"]
    F1_3["F1.3 规范场论量子化与 BRST"]
    F1_4["F1.4 维数正规化与紫外重整化"]
    F1_5["F1.5 红外发散结构与安全观测量"]
    F1_6["F1.6 渐近自由与级数渐近性"]
    F1_7["F1.7 手征反常与规范场拓扑"]
    F1_8["F1.8 旋量螺旋度进阶"]

    F1_1 --> F1_3
    F1_1 --> F1_5
    F1_2 --> F1_4
    F1_2 --> F1_6
    F1_3 --> F1_4
    F1_3 --> F1_7
    F1_3 --> F1_8
    F1_4 --> F1_5
    F1_4 --> F1_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **F1.1** | 群论与色代数 | `[核心必通]` | `F6.1` | `F1.3`, `F1.5`, `F2.3`, `F2.7`, `F4.5`, `F4.6`, `F5.2`, `QCD1.1`, `QCD1.8`, `QCD2.1`, `QCD5.1`, `QCD8.2`, `QCD8.5`, `EW1.1`, `EW3.6`, `EW6.3`, `TH1.1`, `TH1.2`, `TH7.3`, `CM1.1`, `CM3.4` | 待测 | L3 |
| **F1.2** | 复分析、色散与特殊函数 | `[核心必通]` | `F6.5`, `F6.6` | `F1.4`, `F1.6`, `F3.2`, `F3.3`, `F3.4`, `F4.1`, `F4.2`, `F5.1`, `QCD1.2`, `QCD2.2`, `QCD2.5`, `QCD4.4`, `EW1.6`, `EW6.2`, `EW6.4`, `TH1.6`, `TH2.2`, `TH2.6`, `TH2.7`, `TH5.6`, `TH7.1`, `COS1.4`, `COS1.6`, `COS2.4`, `COS2.7`, `COS5.5`, `CM1.2`, `CM1.3`, `QP1.3`, `QP5.4` | 待测 | L3 |
| **F1.3** | 规范场论量子化与 BRST | `[核心必通]` | `F1.1`, `F3.1`, `F3.4`, `F8.2`, `F8.6`, `TH7.1`, `TH7.2`, `TH7.3`, `TH7.5` | `F1.4`, `F1.7`, `F1.8`, `F2.3`, `F5.4`, `F5.5`, `QCD1.4`, `QCD3.5`, `QCD4.5`, `EW1.1`, `EW1.2`, `TH1.1`, `TH1.2`, `TH1.4`, `TH1.7`, `TH2.4`, `TH3.1`, `COS1.1`, `COS1.3`, `COS3.4`, `COS3.5`, `CM1.4`, `CM2.3`, `CM2.4`, `QP1.7`, `QP2.5`, `QP3.1` | 待测 | L3 |
| **F1.4** | 维数正规化与紫外重整化 | `[核心必通]` | `F1.2`, `F1.3` | `F1.5`, `F1.6`, `F3.5`, `F3.6`, `QCD1.1`, `QCD1.3`, `QCD2.2`, `QCD3.1`, `QCD4.5`, `EW1.2`, `EW1.4`, `EW1.6`, `EW2.2`, `EW3.1`, `EW3.6`, `EW5.4`, `TH1.2`, `TH2.1`, `TH2.4`, `TH4.4`, `TH5.3`, `COS1.4`, `COS1.7`, `COS2.3`, `COS3.5`, `COS5.1`, `CM1.3`, `CM1.7`, `CM2.7`, `CM3.1` | 待测 | L3 |
| **F1.5** | 红外发散结构与安全观测量 | `[核心必通]` | `F1.1`, `F1.4`, `F3.2`, `F3.3` | `QCD1.1`, `QCD1.4`, `QCD1.5`, `QCD1.6`, `QCD2.3`, `TH4.3` | 待测 | L3 |
| **F1.6** | 渐近自由、$\Lambda_{\text{QCD}}$ 与级数渐近性 | `[核心必通]` | `F1.2`, `F1.4` | `QCD1.2`, `QCD1.6`, `QCD3.1`, `QCD4.4`, `QCD4.6`, `EW1.7`, `TH1.5`, `TH1.6` | 待测 | L3 |
| **F1.7** | 对称性、手征反常与规范场拓扑 | `[核心必通]` | `F1.3`, `F2.4`, `F3.4`, `TH7.3` | `F2.5`, `F5.4`, `F5.5`, `QCD3.2`, `QCD4.3`, `QCD4.7`, `QCD7.5`, `EW1.1`, `EW2.3`, `EW3.4`, `TH1.1`, `TH1.3`, `COS3.2`, `COS3.4`, `COS3.6`, `CM2.2`, `CM2.3`, `CM2.5`, `QP3.6` | 待测 | L2 |
| **F1.8** | 旋量螺旋度与洛伦兹表示进阶 | `[核心必通]` | `F1.3`, `F8.6` | `F2.7`, `QCD2.1`, `QCD2.2`, `TH2.1`, `TH2.4`, `TH4.1`, `COS1.3` | 待测 | L2 |

---

## 节点详细档案

### F1.1 群论与色代数
- **分层**：`[核心必通]` | **前置依赖**：`F6.1` | **解锁下游**：`F1.3`, `F1.5`, `F2.3`, `F2.7`, `F4.5`, `F4.6`, `F5.2`, `QCD1.1`, `QCD1.8`, `QCD2.1`, `QCD5.1`, `QCD8.2`, `QCD8.5`, `EW1.1`, `EW3.6`, `EW6.3`, `TH1.1`, `TH1.2`, `TH7.3`, `CM1.1`, `CM3.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- $SU(N_c)$ 李代数、基本表示与伴随表示、归一化约定 $T_R = 1/2$
- Casimir 不变量 $C_F = \frac{N_c^2 - 1}{2N_c}$、$C_A = N_c$，结构常数 $f^{abc}, d^{abc}$
- 色 Fierz 恒等式：$T^a_{ij} T^a_{kl} = \frac{1}{2}\left(\delta_{il}\delta_{kj} - \frac{1}{N_c}\delta_{ij}\delta_{kl}\right)$
- 鸟迹法（Birdtracks / Cvitanović 图示法）、Color Flow 表示与大 $N_c$ 展开（Planar vs Non-planar 图压低因子 $1/N_c^2$）

#### 硬核自检判据
- **L2 判据**：能直接读懂文献中的色因子分解（如 $q\bar{q} \to gg$ 各色通道分解），并解释为何单胶子交换在夸克-反夸克色单态道吸引、在色八重态道排斥。
- **L3 判据**：合上书用 Fierz 恒等式手算出 $q\bar{q} \to q\bar{q}$（同味与异味）、$gg \to gg$ 树图截面中的全套色因子，以及单圈胶子自能中 $C_A, T_F n_f$ 项的色系数；证明 $SU(N_c)$ 两个八重态直积分解为 $1 \oplus 8_S \oplus 8_A \oplus 10 \oplus \overline{10} \oplus 27$（当 $N_c=3$）。
- **L4 判据**：能构建任意 $n$-胶子（或带多夸克线）过程的 Color Basis（Trace basis vs DDM half-ladder basis）及 Soft Anomalous Dimension Matrix 的色空间矩阵元。

#### 常见“伪懂陷阱”
1. **归一化混乱**：把 $T_F=1/2$ 与 $T_F=1$ 的公式混拼（导致 $f^{acd}f^{bcd} = C_A \delta^{ab}$ 与 $\text{Tr}(T^a T^b) = T_F \delta^{ab}$ 之间差 2 倍）。
2. **大 $N_c$ 近似误用**：认为“大 $N_c$ 下 $C_F \approx C_A/2$ 所以所有次领头色修正都是 $1/N_c$ 量级”，忽略了仅含胶子或色单态投影时次领头色压低往往是 $1/N_c^2$，但在带味干涉或软反常矩阵中会出现 $1/N_c$ 项。

#### 经典教材与综述锚点
- Peskin & Schroeder, *An Introduction to Quantum Field Theory*, Ch. 15–16
- Cvitanović, *Group Theory: Birdtracks, Lie's, and Exceptional Groups*
- Ellis, Stirling, Webber, *QCD and Collider Physics*, Ch. 1 & Appendix

---

### F1.2 复分析、色散与特殊函数
- **分层**：`[核心必通]` | **前置依赖**：`F6.5`, `F6.6` | **解锁下游**：`F1.4`, `F1.6`, `F3.2`, `F3.3`, `F3.4`, `F4.1`, `F4.2`, `F5.1`, `QCD1.2`, `QCD2.2`, `QCD2.5`, `QCD4.4`, `EW1.6`, `EW6.2`, `EW6.4`, `TH1.6`, `TH2.2`, `TH2.6`, `TH2.7`, `TH5.6`, `TH7.1`, `COS1.4`, `COS1.6`, `COS2.4`, `COS2.7`, `COS5.5`, `CM1.2`, `CM1.3`, `QP1.3`, `QP5.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 费曼传播子的 $i\varepsilon$ 处方与 Wick 转动条件（何时出现 Pinch singularity / Landau 奇点）
- 光学定理（Optical Theorem）、Cutkosky 切割规则与广义幺正性基础
- 色散关系（Dispersion Relations）与减除次数（Subtraction constants）
- Mellin 变换（卷积化乘积、反演围道）与 Borel 变换
- 多重对数函数：$\text{Li}_2(x)$（Dilogarithm）恒等式（Euler 反射、Landen 恒等式）、HPLs 与 Goncharov Polylogarithms (GPLs)

#### 硬核自检判据
- **L2 判据**：看到复平面上的割线（Branch cut）和 $s + i0^+$ 处方时，能立刻判断物理片（First Riemann sheet）与非物理片（Unphysical sheet）及虚部符号。
- **L3 判据**：用光学定理与色散关系从单圈真空极化虚部重构实部；对标准 Splitting Function $P_{qq}(z)$ 做 Mellin 变换求得反常维度 $\gamma_{qq}(N)$；熟练运用 $\text{Li}_2(x)$ 恒等式将区间 $[0,1]$ 外的变量解析延拓回收敛域。
- **L4 判据**：能在多变量费曼积分或强子散射振幅中追踪 Landau 奇点与反常阈值（Anomalous thresholds），并用色散关系构造带交叉对称性（Crossing symmetry）的约束方程。

#### 常见“伪懂陷阱”
1. **忽略复对数的多值性**：直接把 $\ln(-s - i0^+) = \ln|s| - i\pi$ 套用到非类空/类时混合运动学区，搞错跨阈值的 $\pm i\pi$ 符号。
2. **Mellin 反演的极点漏算**：只记住 $N=1$ 或 $N=2$ 极点，忘记高阶扭度（Higher-twist）或大 $x$ 区域对应复 $N$ 平面右侧/左侧奇点的渐近行为。

#### 经典教材与综述锚点
- Eden, Landshoff, Olive, Polkinghorne, *The Analytic S-Matrix*
- Peskin & Schroeder, Ch. 7 (Optical Theorem & Dispersion)
- Duhr, *Mathematical Aspects of Scattering Amplitudes* (TASI lectures on Polylogarithms & Symbols)

---

### F1.3 规范场论量子化与 BRST
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F3.1`, `F3.4`, `F8.2`, `F8.6`, `TH7.1`, `TH7.2`, `TH7.3`, `TH7.5` | **解锁下游**：`F1.4`, `F1.7`, `F1.8`, `F2.3`, `F5.4`, `F5.5`, `QCD1.4`, `QCD3.5`, `QCD4.5`, `EW1.1`, `EW1.2`, `TH1.1`, `TH1.2`, `TH1.4`, `TH1.7`, `TH2.4`, `TH3.1`, `COS1.1`, `COS1.3`, `COS3.4`, `COS3.5`, `CM1.4`, `CM2.3`, `CM2.4`, `QP1.7`, `QP2.5`, `QP3.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 非阿贝尔 Yang-Mills 作用量、协变导数 $D_\mu$ 与场强 $G_{\mu\nu}^a$
- Faddeev-Popov 鬼场量子化：协变规范（$R_\xi$ / Feynman 规范 / Landau 规范）vs 物理规范（轴向规范 $n\cdot A=0$、光锥规范 $A^+=0$）
- BRST 对称性与幂零性 $Q_B^2 = 0$、物理态条件 $Q_B |\text{phys}\rangle = 0$
- Ward-Takahashi 恒等式（QED）与 Slavnov-Taylor 恒等式（QCD）
- 背景场方法（Background Field Method）的规范不变有效作用量特性

#### 硬核自检判据
- **L2 判据**：能解释为什么非阿贝尔规范理论在协变规范下必须引入鬼场才能保证幺正性，而 QED 协变规范（忽略外部规范流非守恒情形外）鬼场解耦；能说出轴向规范传播子中的奇异极点 $1/(k\cdot n)$ 带来什么问题。
- **L3 判据**：独立推导 Faddeev-Popov 路径积分与鬼场顶点；验证 $e^+e^- \to q\bar{q}g$ 振幅乘以胶子动量 $k_\mu$ 的 Ward 恒等式（并对比 $gg \to gg$ 中未对外部极化矢量收缩时非物理极化的抵消必须依赖鬼场）；推导 BRST 变换并验证 $Q_B^2 = 0$。
- **L4 判据**：能在复杂计算（如多圈重整化或 Wilson 线算符重整化）中利用背景场方法简化 $Z_g$ 与 $Z_A$ 关系（$Z_g Z_A^{1/2} = 1$），或处理光锥规范中的 Mandelstam-Leibbrandt (ML) 处方。

#### 常见“伪懂陷阱”
1. **认为物理态只需要满足 $\partial^\mu A_\mu |\text{phys}\rangle = 0$**：在 QCD 中非线性的规范变换使得自由粒子的极化矢量条件无法直接推广到相互作用态，非物理纵极化与鬼场在环图内是成对抵消的。
2. **光锥规范盲信“无鬼场无烦恼”**：以为 $A^+=0$ 完全没有技术障碍，却在单圈积分中因忽略 ML 处方而在 $k^+ = 0$ 处得到发散且破坏因果性的错误结果。

#### 经典教材与综述锚点
- Schwartz, *Quantum Field Theory and the Standard Model*, Ch. 25–26
- Weinberg, *The Quantum Theory of Fields*, Vol. 2, Ch. 15
- Muta, *Foundations of Quantum Chromodynamics*, Ch. 2

---

### F1.4 维数正规化与紫外重整化
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F1.3` | **解锁下游**：`F1.5`, `F1.6`, `F3.5`, `F3.6`, `QCD1.1`, `QCD1.3`, `QCD2.2`, `QCD3.1`, `QCD4.5`, `EW1.2`, `EW1.4`, `EW1.6`, `EW2.2`, `EW3.1`, `EW3.6`, `EW5.4`, `TH1.2`, `TH2.1`, `TH2.4`, `TH4.4`, `TH5.3`, `COS1.4`, `COS1.7`, `COS2.3`, `COS3.5`, `COS5.1`, `CM1.3`, `CM1.7`, `CM2.7`, `CM3.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 维数正规化（DimReg, $d = 4 - 2\epsilon$）代数、质量标度 $\mu^{2\epsilon}$ 引入与 $\gamma$ 矩阵迹运算
- $\gamma_5$ 在 $d$ 维下的困境与方案：HVBM（'t Hooft-Veltman-Breitenlohner-Maison）、NDR（Naive DimReg）、Larin 方案及有限重整化恢复 Ward 恒等式
- 减除方案对比：$\text{MS}$、$\overline{\text{MS}}$、On-Shell (OS) 夸克质量与波函数重整化、MOM 方案
- 重整化群方程（RGE / Callan-Symanzik 方程）：$\beta(\alpha_s)$、夸克质量反常维度 $\gamma_m$、复合算符混合矩阵 $\gamma_{ij}$
- 裸量与重整化量之间的反常维度提取技巧（如何从 $1/\epsilon$ 极点系数读出 $\beta$ 与 $\gamma$）

#### 硬核自检判据
- **L2 判据**：看到 $\mu_R$ 变化对截面的影响时，能分清是截断高阶微扰带来的残余标度依赖，而非理论本身依赖 $\mu_R$；能解释为何 $\overline{\text{MS}}$ 与 OS 夸克质量之间存在 $\mathcal{O}(\alpha_s)$ 的有限移动。
- **L3 判据**：合上书用 DimReg 手算 QCD 单圈夸克自能、胶子自能（含鬼场圈）与 $q\bar{q}g$ 顶点重整化常数 $Z_2, Z_3, Z_1$，并独立算出单圈 $\beta_0 = \frac{11}{3}C_A - \frac{4}{3}T_F n_f$ 和 $\gamma_m^{(0)}$；验证非物理截距 $\ln(4\pi) - \gamma_E$ 在 $\overline{\text{MS}}$ 中的吸收。
- **L4 判据**：能处理两圈及以上的算符混合重整化（包含 Evanescent operators 消逝算符效应），以及在带轴矢流或手征耦合的 BSM/EFT 计算中正确实现 Larin → $\overline{\text{MS}}$ 的有限变换。

#### 常见“伪懂陷阱”
1. **混用 UV 的 $\epsilon_{\text{UV}}$ 与 IR 的 $\epsilon_{\text{IR}}$**：看到无标度积分 $\int \frac{d^d k}{(2\pi)^d} \frac{1}{k^4} = 0$ 就以为“没有发散”，实则是 $\frac{1}{\epsilon_{\text{UV}}} - \frac{1}{\epsilon_{\text{IR}}} = 0$ 的精确抵消！在计算 PDF 或 EFT 匹配系数时若不区分两者，会直接丢掉紫外反常维度。
2. **$\gamma_5$ 滥用**：在含 $\text{Tr}(\gamma_\mu\gamma_\nu\gamma_\rho\gamma_\sigma\gamma_5)$ 的手征圈图里直接套用 NDR 反交换律 $\lbrace \gamma^\mu, \gamma_5 \rbrace = 0$ 导致代数矛盾。

#### 经典教材与综述锚点
- Collins, *Renormalization*
- Peskin & Schroeder, Ch. 10, 12, 16, 18
- Muta, *Foundations of Quantum Chromodynamics*, Ch. 3–4
- Jegerlehner, *Facts of life with $\gamma_5$* (review on $\gamma_5$ schemes in DimReg)

---

### F1.5 红外发散结构与安全观测量
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F1.4`, `F3.2`, `F3.3` | **解锁下游**：`QCD1.1`, `QCD1.4`, `QCD1.5`, `QCD1.6`, `QCD2.3`, `TH4.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 红外奇点的物理起源与运动学区域：Soft 极点（Eikonal 近似 $\frac{p^\mu}{p\cdot k}$）与 Collinear 极点（分裂劈裂）
- DimReg 下双极点 $1/\epsilon^2$（Soft $\times$ Collinear 重叠）与单极点 $1/\epsilon$ 的几何结构
- Bloch-Nordsieck 定理（QED 软发散抵消）与 Kinoshita-Lee-Nauenberg (KLN) 定理（初末态简并态求和）
- Bloch-Nordsieck 在 QCD 中失效的例子（如未平均初态色荷时的非抵消结构）
- 红外与共线安全性（IRC Safety）的严格数学表述及对观测量的约束

#### 硬核自检判据
- **L2 判据**：面对任意新定义的对撞机观测量（如“最硬喷注里的带电粒子数” vs “Jet Mass” vs “Thrust”），能迅速判断它是否 IRC-safe，并指出破坏安全性的具体构型。
- **L3 判据**：独立计算 $e^+e^- \to q\bar{q}$ 的单圈虚修正与 $e^+e^- \to q\bar{q}g$ 的实发射积分（在 DimReg 下），亲手见证 $1/\epsilon_{\text{IR}}^2$ 和 $1/\epsilon_{\text{IR}}$ 极点在加和后精确相消；导出软胶子发射的 Eikonal 因子 $\sum_{i,j} \mathbf{T}_i \cdot \mathbf{T}_j \frac{p_i\cdot p_j}{(p_i\cdot k)(p_j\cdot k)}$。
- **L4 判据**：熟悉多腿振幅任意阶红外奇点的普遍指数化结构（Catani 公式 / Becher-Neubert / Gardi-Magnea 软反常维度矩阵 $\mathbf{\Gamma}_n$），能从奇点结构反推 NLO/NNLO 抵消项。

#### 常见“伪懂陷阱”
1. **误以为 KLN 定理保证所有散射截面都红外有限**：实际强子对撞机的初态是固定强子（非所有简并部分子态求平均），因此初态共线奇点**不会**被虚修正抵消，必须被吸收进 PDF（因子化）。
2. **混淆“实验可测”与“IRC 安全”**：粒子多重数、单个领头强子动量等在实验上非常可测，但它们并非 IRC-safe，微扰 QCD 无法直接计算其绝对截断值，必须引入非微扰碎裂函数（FF）或强子化模型。

#### 经典教材与综述锚点
- Schwartz, *QFT and the Standard Model*, Ch. 20
- Ellis, Stirling, Webber, Ch. 3
- Sterman, *An Introduction to Quantum Field Theory*, Ch. 12–13

---

### F1.6 渐近自由、$\Lambda_{\text{QCD}}$ 与级数渐近性
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F1.4` | **解锁下游**：`QCD1.2`, `QCD1.6`, `QCD3.1`, `QCD4.4`, `QCD4.6`, `EW1.7`, `TH1.5`, `TH1.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 非阿贝尔反屏蔽（顺磁响应 vs 抗磁屏蔽）物理图像与渐近自由（Asymptotic Freedom）
- $\beta$ 函数求解、Dimensional Transmutation 与 $\Lambda_{\text{QCD}}$ 的定义（及对重整化方案/活跃味数 $n_f$ 的依赖）
- 重夸克阈值跨越（Flavor Threshold Matching，如 $n_f=3\leftrightarrow 4\leftrightarrow 5$ 的 $\alpha_s$ 匹配条件）
- 微扰级数的渐近发散性（Dyson 论证 + $n!$ 增长）：UV 与 IR Renormalons
- Borel 平面极点（$t = 2/\beta_0$ 等）与非微扰幂次修正 $(\Lambda_{\text{QCD}}/Q)^p$（如胶子凝聚、高扭度、夸克质量歧义 $\Delta m_{\text{pole}} \sim \Lambda_{\text{QCD}}$）的对应

#### 硬核自检判据
- **L2 判据**：能清晰解释为什么 $\alpha_s(M_Z) \approx 0.118$ 比 $\Lambda_{\text{QCD}}$ 更适合作为基本参考输入参数；能解释为何 On-shell 极点夸克质量存在 $\mathcal{O}(\Lambda_{\text{QCD}})$ 的不可消除模糊度（Pole mass renormalon），而 $\overline{\text{MS}}$ 短距离质量没有。
- **L3 判据**：手推两圈 RGE 下 $\alpha_s(Q)$ 隐式解与近似展开式；用 Bubble-chain（大 $n_f$ / Naive Non-Abelianization）近似写出单圈气泡链在 Borel 平面上的奇点位置，证明 $R_{e^+e^-}$ 领头 IR renormalon 位于 $u=2$（对应 $\Lambda^4/Q^4$ 胶子凝聚），而极点质量位于 $u=1/2$（对应 $\Lambda/m$）。
- **L4 判据**：能在高精度唯象提取（如从 $\tau$ 衰变或 Thrust 提取 $\alpha_s$）中系统处理微扰截断、Renormalon 减除方案（如 MSR / Kinetic / RS 质量）与幂次修正的耦合。

#### 常见“伪懂陷阱”
1. **认为“只要算到足够高阶，微扰 QCD 精度就能无限提高”**：微扰级数是渐近级数而非收敛级数，存在最佳截断阶数 $n_{\text{opt}} \sim 1/\alpha_s$，过阶反而发散。
2. **跨味数阈值时直接让 $\alpha_s^{(n_f)}(m_Q) = \alpha_s^{(n_f-1)}(m_Q)$ 无限连续**：实际上在两圈及以上，由于匹配常数在 $\overline{\text{MS}}$ 方案下出现有限跳变（$\alpha_s^{(5)}(m_b) \neq \alpha_s^{(4)}(m_b)$ 于 $\mathcal{O}(\alpha_s^3)$ 等，视匹配阶数），必须使用正确的 Decoupling relation。

#### 经典教材与综述锚点
- Gross, Wilczek (1973); Politzer (1973) (历史经典)
- Beneke, *Renormalons*, Physics Reports 317 (1999)
- PDG Review: *Quantum Chromodynamics* (最新 $\alpha_s$ 阈值匹配与全球测定标准)

---

### F1.7 对称性、手征反常与规范场拓扑
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F2.4`, `F3.4`, `TH7.3` | **解锁下游**：`F2.5`, `F5.4`, `F5.5`, `QCD3.2`, `QCD4.3`, `QCD4.7`, `QCD7.5`, `EW1.1`, `EW2.3`, `EW3.4`, `TH1.1`, `TH1.3`, `COS3.2`, `COS3.4`, `COS3.6`, `CM2.2`, `CM2.3`, `CM2.5`, `QP3.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 经典 QCD 的整体味对称性：$U(N_f)_L \times U(N_f)_R = SU(N_f)_L \times SU(N_f)_R \times U(1)_V \times U(1)_A$
- Adler-Bell-Jackiw (ABJ) 手征反常：三角图计算与 Fujikawa 路径积分测度推导
- $\pi^0 \to \gamma\gamma$ 衰变宽度与 $N_c=3$ 检验
- $U(1)_A$ 问题与 $\eta'$ 质量起源（Witten-Veneziano 关系图像）
- 大规范变换、Chern-Simons 数、瞬子（Instantons）、$\theta$-真空与强 CP 问题

#### 硬核自检判据
- **L2 判据**：能讲清楚为什么 $\eta'$ 不是像 $\pi, K, \eta$ 一样的轻赝 Goldstone 玻色子，以及为什么 $\theta$ 项 $\theta \tilde{G}G$ 是全微分却依然有物理效应。
- **L3 判据**：用三角圈图或 Fujikawa 方法推导手征反常方程 $\partial_\mu j^{\mu 5} = \frac{g^2 T_F}{16\pi^2} \epsilon^{\mu\nu\rho\sigma} G_{\mu\nu}^a G_{\rho\sigma}^a$，并独立算出 $\pi^0 \to \gamma\gamma$ 衰变率；验证规范手征反常在标准模型单代费米子中的精确抵消。
- **L4 判据**：能把 $\theta$-项通过手征旋转移入夸克质量矩阵相位（$\bar{\theta} = \theta + \arg\det M_q$），并在 ChPT 框架下分析中子电偶极矩（nEDM）约束或 Peccei-Quinn 轴子机制。

#### 常见“伪懂陷阱”
1. **混淆“整体手征对称性的反常（$\pi^0 \to \gamma\gamma$）”与“规范反常（Gauge anomaly）”**：前者不破坏理论自洽性且给出正确物理预言，后者才会毁掉规范不变性与幺正性。
2. **以为全微分在作用量里永远没用**：拓扑荷密度 $G\tilde{G}$ 虽然可写成边界全微分，但因瞬子在无穷远边界趋于纯规范而非零（绕数非零），积分 $\int d^4x\, G\tilde{G} \propto \nu \in \mathbb{Z}$ 非零。

#### 经典教材与综述锚点
- Schwartz, *QFT and the Standard Model*, Ch. 30
- Weinberg, Vol. 2, Ch. 22–23
- 't Hooft, *Computation of the quantum effects due to a four-dimensional pseudoparticle*

---

### F1.8 旋量螺旋度与洛伦兹表示进阶
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F8.6` | **解锁下游**：`F2.7`, `QCD2.1`, `QCD2.2`, `TH2.1`, `TH2.4`, `TH4.1`, `COS1.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 洛伦兹群 $SL(2,\mathbb{C})$ 的左手/右手 Weyl 旋量表示（$\lambda_\alpha, \tilde{\lambda}_{\dot{\alpha}}$）
- Spinor-Helicity 记号：$\langle ij \rangle, [ij], \langle i | \gamma^\mu | j ]$、动量双旋量分解 $p_{\alpha\dot{\alpha}} = \lambda_\alpha \tilde{\lambda}_{\dot{\alpha}}$
- 胶子外线极化矢量的旋量构造 $\varepsilon_\mu^{\pm}(p; q)$ 与参考动量 $q$ 的规范无关性
- Schouten 恒等式、动量守恒恒等式、Little Group 标度（Scaling）约束

#### 硬核自检判据
- **L2 判据**：能看懂采用 $\langle ij \rangle, [ij]$ 记号写出的 4-胶子/5-胶子 MHV 振幅，并能从 Little Group 标度权重快速校验一个旋量表达式的螺旋度赋值是否自洽。
- **L3 判据**：用 Spinor-Helicity 记号推导 $e^+e^- \to \mu^+\mu^-$ 与 $q\bar{q} \to gg$ 的全部非零螺旋度振幅，并验证 Parke-Taylor 4-胶子振幅 $A_4(1^-, 2^-, 3^+, 4^+) = i \frac{\langle 12 \rangle^4}{\langle 12 \rangle \langle 23 \rangle \langle 34 \rangle \langle 41 \rangle}$。
- **L4 判据**：掌握带质量粒子的 Spinor-Helicity（Arkani-Hamed-Huang-Huang 记号）或用于单圈/多圈振幅的 $D$-维广义螺旋度投影法。

#### 常见“伪懂陷阱”
1. **忽略 All-outgoing 与 Incoming/Outgoing 符号约定**：$\langle ij \rangle^* = [ji]$ 仅在所有动量取正能量（或统一约定解析延拓）时成立，Crossing 时带入负动量会产生额外虚数因子 $i$，极易弄错相位符号。
2. **忘记复动量下 $\lambda$ 与 $\tilde{\lambda}$ 独立**：在 BCFW 递推或单圈广义幺正性切割中动量是复的，此时 $[ij]$ 不再是 $\langle ij \rangle$ 的复共轭！

#### 经典教材与综述锚点
- Elvang & Huang, *Scattering Amplitudes in Gauge Theory and Gravity*, Ch. 1–2
- Dixon, *Calculating Scattering Amplitudes Efficiently* (TASI lectures)
- Peskin & Schroeder (或 Srednicki Ch. 34–60)
