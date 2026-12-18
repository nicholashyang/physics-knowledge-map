---
module: "F5"
domain: "01_Foundations"
title: 对称性、代数场论与格点基础
node_count: 6
core_count: 1
branch_count: 4
interface_count: 1
tags:
  - foundations
  - aqft
  - kac-moody
  - category-theory
  - lattice-gauge-theory
  - brst
  - numerical-methods
---

# F5 · 对称性、代数场论与格点基础（Symmetry, Algebraic QFT & Lattice Foundations）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块打通高能理论与凝聚态/量子信息共同的**非微扰代数、对称性范畴与格点计算底座**：从公理化与代数场论（AQFT）的局域算子代数出发，经由 Kac-Moody/量子群等无限维对称性与融合/模块化张量范畴（SymTFT 数学语言），并联通规范场论的非微扰格点定义、反常的 BRST/BV 上同调结构，以及自动微分、张量网络和符号问题缓解等现代数值前沿方法。此处若存在「伪懂」（如认为连续局域 QFT 存在因子化希尔伯特空间、误以为 Elitzur 定理禁止规范场理论出现自发对称破缺般的物理相变、或混淆局部规范反常与 BRST 精确项），会在研究广义对称性、黑洞纠缠代数、手征格点费米子与量子多体模拟时产生根本性误判。

---

## 模块内部依赖图

```mermaid
flowchart LR
    F5_1["F5.1 公理化与代数场论基础"]
    F5_2["F5.2 无限维代数与表示论"]
    F5_3["F5.3 范畴论与高阶代数入门"]
    F5_4["F5.4 格点规范场论通用原理"]
    F5_5["F5.5 反常与上同调方法"]
    F5_6["F5.6 现代物理数值前沿方法"]

    F5_1 --> F5_2
    F5_1 --> F5_3
    F5_2 --> F5_3
    F5_5 --> F5_3
    F5_4 --> F5_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **F5.1** | 公理化与代数场论基础 | `[分支拓展]` | `F1.2`, `F4.2` | `F5.2`, `F5.3`, `TH1.1`, `TH3.7`, `TH5.4`, `QP1.5`, `QP3.5` | 待测 | L2 |
| **F5.2** | 无限维代数与表示论 | `[分支拓展]` | `F1.1`, `F2.7`, `F5.1` | `F5.3`, `TH2.1`, `TH2.2`, `TH2.3`, `TH5.2`, `CM2.5` | 待测 | L2 |
| **F5.3** | 范畴论与高阶代数物理入门 | `[分支拓展]` | `F2.4`, `F2.7`, `F5.1`, `F5.2`, `F5.5` | `TH1.3`, `TH5.1`, `TH5.3`, `CM2.5`, `CM3.3`, `QP3.4`, `QP4.6` | 待测 | L2 |
| **F5.4** | 格点规范场论通用原理 | `[核心必通]` | `F1.3`, `F1.7`, `F2.3`, `F3.4`, `F3.5`, `F10.2`, `F10.4` | `F5.6`, `QCD4.1`, `QCD4.2`, `QCD4.3`, `QCD4.4`, `QCD4.5`, `TH5.5`, `CM2.3`, `CM3.2`, `QP4.4` | 待测 | L3 |
| **F5.5** | 无穷小变形、反常与上同调方法 | `[分支拓展]` | `F1.3`, `F1.7`, `F2.4`, `F2.5` | `F5.3`, `QCD4.7`, `EW1.1`, `TH1.2`, `TH1.3`, `TH2.5`, `COS1.1` | 待测 | L2 |
| **F5.6** | 现代物理数值前沿方法 | `[跨界接口]` | `F4.4`, `F4.6`, `F5.4`, `F9.6`, `F10.4`, `F10.6` | `QCD4.2`, `QCD4.7`, `QCD7.6`, `CM3.1`, `CM5.4`, `QP4.3`, `QP5.4` | 待测 | L2 |

---

## 节点详细档案

### F5.1 公理化与代数场论基础
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `F4.2` | **解锁下游**：`F5.2`, `F5.3`, `TH1.1`, `TH3.7`, `TH5.4`, `QP1.5`, `QP3.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- Wightman 公理体系（算符值分布、谱条件、微因果性、真空唯一性）与 Osterwalder-Schrader（OS）欧氏公理及解析延拓重构定理（Reflection positivity）
- CPT 定理与自旋-统计定理（Spin-Statistics Theorem）的复 Lorentz 群解析延拓证明逻辑
- Haag 定理与自由/相互作用场论 Fock 空间的非酉等价性
- Haag-Kastler 代数网（Net of local observables $\mathcal{A}(\mathcal{O})$）、GNS 构造与 Reeh-Schlieder 定理（真空的循环分离性）
- von Neumann 代数分类（Type I, II, III 因子）、Tomita-Takesaki 模理论（Modular operator $\Delta$ 与模共轭 $J$）、Bisognano-Wichmann 定理及 Type $\text{III}_1$ 到 Type $\text{II}_\infty$ 的交叉积（Crossed product）重整化熵

#### 硬核自检判据
- **L2 判据**：能讲清楚为什么连续量子场论的局域因果菱形区域对应 Type $\text{III}_1$ 因子（不存在纯态密度矩阵 $\rho_A$ 与良定义的冯诺依曼熵），而引入引力微扰或观测者时钟交叉积后代数可降阶为存在迹（Trace）的 Type $\text{II}$ 因子；能解释 OS 反射正定性如何保证 Wick 转动后存在正定度规的希尔伯特空间。
- **L3 判据**：使用 Rindler 楔区中的 Wightman 函数解析延拓与 Bargmann-Hall-Wightman 逻辑推导 CPT/自旋统计的核心步骤或 KMS 条件与 Unruh 效应；对有限维双体系统显式构造 Tomita-Takesaki 算符 $S, \Delta, J$ 并验证 $\Delta = \rho_A \otimes \rho_B^{-1}$；在自由标量格点/连续模型中验证 OS 反射正定性条件。
- **L4 判据**：能用相对模算符与 Araki 相对熵严格定义 QFT 中的量子零能条件（QNEC）与边界纠缠熵单调性，或分析规范理论中非局域 Wilson 线导致的分裂性质（Split property）破缺与中心（Center）选择问题。

#### 常见“伪懂陷阱”
1. **将格点可因子化直觉直接搬进连续 QFT**：写 $\mathcal{H} = \mathcal{H}_A \otimes \mathcal{H}_{\bar{A}}$ 并对连续场论做部分迹 $\text{Tr}_{\bar{A}}$ 在严格意义上是不存在的（Type $\text{III}_1$ 代数没有不可约迹与纯局部态），紫外发散不仅来自格点截断，而是算子代数类型本身的特征。
2. **误解 Reeh-Schlieder 定理允许超光速通信**：在局域区域 $\mathcal{O}$ 的算子作用在真空 $|\Omega\rangle$ 上虽然能稠密逼近全空间任意态（包括类空分离区域的激发），但这些算子并非局域酉算子而是非酉产生算符的组合，不违反因果律与非信号传递定理。

#### 经典教材与综述锚点
- Streater & Wightman, *PCT, Spin and Statistics, and All That*
- Haag, *Local Quantum Physics: Fields, Particles, Algebras*
- Bratteli & Robinson, *Operator Algebras and Quantum Statistical Mechanics*, Vol. 1
- Witten, *APS Medal for Exceptional Achievement in Research: Invited article on entanglement properties of quantum field theory* (Rev. Mod. Phys.)

---

### F5.2 无限维代数与表示论
- **分层**：`[分支拓展]` | **前置依赖**：`F1.1`, `F2.7`, `F5.1` | **解锁下游**：`F5.3`, `TH2.1`, `TH2.2`, `TH2.3`, `TH5.2`, `CM2.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 李代数的中心扩张（Central extension）：二维共形对称性 Witt 代数到 Virasoro 代数、回路代数（Loop algebra）到仿射 Kac-Moody 代数 $\hat{\mathfrak{g}}_k$
- 仿射 Kac-Moody 代数的根系、虚根（Imaginary roots）、能级（Level $k$）、可积最高权表示（Integrable highest-weight representations）与 Weyl-Kac 特征标公式
- Sugawara 构造（从流代数生成能动张量与 Virasoro 中心荷 $c = \frac{k \dim \mathfrak{g}}{k + h^\vee}$）与 Coset（GKO）构造
- $W$-代数（高自旋手征代数、Drinfeld-Sokolov 约化与量子 Miura 变换）
- 量子群 $U_q(\mathfrak{g})$ 与 Hopf 代数结构（余乘 $\Delta$、余单位 $\epsilon$、对极 $S$）、R-矩阵与 Yang-Baxter 方程

#### 硬核自检判据
- **L2 判据**：能通过算子乘积展开（OPE）解释流代数中心荷 $k$ 的反常起源，说出 Sugawara 构造中对偶 Coxeter 数 $h^\vee$ 出现的物理含义（单圈量子修正），并说明量子群参数 $q = e^{i\pi/(k+h^\vee)}$ 与 Chern-Simons / WZW 模融合规则的联系。
- **L3 判据**：从 $J^a(z)J^b(w)$ 的 OPE 出发，利用正常序（Normal ordering）独立完成 Sugawara 能动张量 $T(z)$ 的构造并验证其与 $J^a(w)$ 满足主场（Primary field）OPE 及 Virasoro 中心荷公式；在 $U_q(\mathfrak{sl}_2)$ 中验证 Hopf 代数余乘律并计算 $q$ 为单位根时的截断直积分解。
- **L4 判据**：能用 Wakimoto 自由场表示或量子 Drinfeld-Sokolov 约化构造 $\mathcal{W}_N$ 代数与对应极小模型的 Kac 行列式零态方程，或用仿射 Yangian / 量子仿射代数分析可积自旋链的 Bethe Ansatz 解。

#### 常见“伪懂陷阱”
1. **将有限维李代数的 Weyl 群与完全可约性直接套用到 Kac-Moody 与量子群**：$k$ 为非正整数（或超越能级）时仿射代数存在不可约化但非完全可约的表示；当 $q$ 为单位根（Roots of unity）时 $U_q(\mathfrak{g})$ 的有限维表示也不再半单（Non-semisimple），出现非平凡倾斜模（Tilting modules）。
2. **忘记 Sugawara 构造中的量子漂移 $k \to k + h^\vee$**：仅凭经典泊松括号会得到 $1/(2k)$ 系数，从而得出错误的中心荷与共形维度，忽略了复合算子正规序乘积产生的伴随表示 Casimir 移位。

#### 经典教材与综述锚点
- Kac, *Infinite-Dimensional Lie Algebras*
- Di Francesco, Mathieu & Sénéchal, *Conformal Field Theory*, Ch. 13–17
- Fuchs, *Affine Lie Algebras and Quantum Groups*
- Chari & Pressley, *A Guide to Quantum Groups*
- Bouwknegt & Schoutens, *W-symmetry in conformal field theory* (Physics Reports)

---

### F5.3 范畴论与高阶代数物理入门
- **分层**：`[分支拓展]` | **前置依赖**：`F2.4`, `F2.7`, `F5.1`, `F5.2`, `F5.5` | **解锁下游**：`TH1.3`, `TH5.1`, `TH5.3`, `CM2.5`, `CM3.3`, `QP3.4`, `QP4.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 范畴论基础语言：对象与态射（Morphisms）、函子（Functors）、自然变换（Natural transformations）、Yoneda 引理与单群/余单群（Monoidal categories）
- 融合范畴（Fusion categories）核心数据：单对象（Simple objects）、融合规则 $a \otimes b = \bigoplus_c N_{ab}^c c$、F-符号（6j-符号）与五边形恒等式（Pentagon identity）
- 编织与模块化张量范畴（Braided & Modular Tensor Categories, MTC）：R-符号、六边形恒等式、拓扑扭转 $\theta_a$、非退化模 $S$-矩阵与 Verlinde 公式
- 广义/不可逆对称性（Non-invertible symmetries）的拓扑缺陷算子（Topological defect operators）表述与 1-形式/高阶群对称性
- 高阶范畴（$n$-categories / Fusion 2-categories）与对称拓扑场论（SymTFT / Topological Holography）框架：体态 TQFT 与物理边界/拓扑边界的夹层（Sandwich）构造

#### 硬核自检判据
- **L2 判据**：能把二维 Ising 模型的 Kramers-Wannier 对偶缺陷翻译为融合范畴对象（满足 $\mathcal{N} \times \mathcal{N} = 1 + \psi$，不可逆！），并能用图示法（String diagrams）解释为什么五边形和六边形方程保证了拓扑线算子的移动不变性与三维 TQFT 路径积分的三角剖分无关性。
- **L3 判据**：求解 Fibonacci 融合范畴（$1, \tau$ 且 $\tau \otimes \tau = 1 \oplus \tau$）的五边形方程导出其 $F$-矩阵与量子维度 $d_\tau = (1+\sqrt{5})/2$，进而解六边形方程求出编织 $R$-符号与模 $S, T$ 矩阵；利用 Verlinde 公式由模 $S$-矩阵反推融合系数 $N_{ab}^c$；画出 $\mathbb{Z}_2$ 规范理论作为 3D Toric Code SymTFT 的双边界实现并列出不同拓扑边界条件对应的对偶物理理论。
- **L4 判据**：能利用 Drinfeld 中心 $\mathcal{Z}(\mathcal{C})$ 将任意 $(1+1)$D 对称性融合范畴 $\mathcal{C}$ 提升至 $(2+1)$D 体态 TQFT 以分类所有有能隙（Gapped）与无能隙（Gapless）对称相及其 ’t Hooft 反常（即无拓扑纤维函子障碍）。

#### 常见“伪懂陷阱”
1. **认为“所有对称性都对应群（可逆算子）”**：把拓扑缺陷算子当成必须在希尔伯特空间上有逆元的酉算子，导致无法理解对偶缺陷、Kramers-Wannier 变换或凝聚缺陷（Condensation defects）的投影融合代数。
2. **混淆抽象融合环（Fusion ring）与完整融合范畴（Fusion category）**：相同的融合规则 $N_{ab}^c$ 可以对应不等价的 $F$-符号解（即不同的结合子与 ’t Hooft 反常类，例如无反常 vs 有反常的 $\mathbb{Z}_2$ 对称性都具有相同的群乘法表，但 $H^3(\mathbb{Z}_2, U(1))$ 分类不同的 $F$-符号）。

#### 经典教材与综述锚点
- Mac Lane, *Categories for the Working Mathematician*
- Bakalov & Kirillov, *Lectures on Tensor Categories and Modular Functors*
- Etingof, Gelaki, Nikshych & Ostrik, *Tensor Categories*
- Kitaev, *Anyons in an exactly solved model and beyond* (Annals of Physics)
- Freed, Moore & Teleman, *Topological symmetry in quantum field theory*

---

### F5.4 格点规范场论通用原理
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F1.7`, `F2.3`, `F3.4`, `F3.5`, `F10.2`, `F10.4` | **解锁下游**：`F5.6`, `QCD4.1`, `QCD4.2`, `QCD4.3`, `QCD4.4`, `QCD4.5`, `TH5.5`, `CM2.3`, `CM3.2`, `QP4.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 欧氏格点离散化：链环变量（Link variables）$U_\mu(x) \in G$、方格（Plaquette）$U_{\mu\nu}(x)$ 与 Wilson 规范作用量（无需规范固定的紧致路径积分）
- 哈密顿格点公式（Kogut-Susskind Hamiltonian）：时间连续、空间离散化，电通量算符 $E^a$ 与高斯律物理态投影
- 强耦合展开（Strong-coupling expansion）、面积律（Area law）与周长律（Perimeter law）、Wilson 圈与 Polyakov 圈（中心对称性破缺与禁闭-解禁闭相变）
- Elitzur 定理（局部规范对称性永远不会自发破缺）与规范固定下的关联函数陷阱
- 格点费米子加倍问题（Fermion doubling）、Nielsen-Ninomiya 不可行定理（手征性、局域性、平移不变性与厄米性的冲突）及规避方案：Wilson 费米子、交错（Staggered / Kogut-Susskind）费米子、Ginsparg-Wilson 关系与 Domain-wall / Overlap 费米子

#### 硬核自检判据
- **L2 判据**：能立刻说明为什么连续规范理论需要 Faddeev-Popov 规范固定而紧致格点规范理论不用，并能用 Elitzur 定理反驳“Higgs 相变是规范对称性自发破缺”的粗糙说法（物理上等价于无局域序参量的 Fradkin-Shenker 连续渡越或拓扑序改变）。
- **L3 判据**：从紧致 Wilson 作用量在强耦合 $\beta = 2N_c/g^2 \ll 1$ 下的字符展开（Character expansion）手算出纯 Yang-Mills 理论领头阶弦张力 $\sigma a^2 = -\ln(\beta/(2N_c^2))$（对于 $SU(N_c)$ 或 $U(1)$ 对应贝塞尔函数比值）与面积律；推导自由朴素（Naive）格点费米子传播子并找出布里渊区 $2^d$ 个加倍零点；从 Ginsparg-Wilson 关系 $\gamma_5 D + D \gamma_5 = a D \gamma_5 D$ 构造满足格点精确手征对称性（Lüscher 对称性）的变换并说明其测度雅可比如何精确再现 ABJ 手征反常。
- **L4 判据**：能分析格点离散化引入的显式破缺效应（如连续空间旋转对称性破缺到超立方群 $H(4)$、交错费米子的 Taste breaking 与 Rooted staggered 局部性争议），或应用 Symanzik 有效场论对格点作用量与算符进行 $\mathcal{O}(a), \mathcal{O}(a^2)$ 改进（Clover 项等）。

#### 常见“伪懂陷阱”
1. **将 Nielsen-Ninomiya 定理理解为“格点上完全无法定义手征费米子”**：该定理假设线性局域手征对称性 $\{\gamma_5, D\} = 0$，一旦放宽为 Ginsparg-Wilson 修正手征关系，Overlap 费米子与 Domain-wall 费米子即可在保留局域性与无加倍的同时精确实现手征对称性与指数定理（Atiyah-Singer）。
2. **未做规范固定就直接测量非规范不变算符（如传播子）**：根据 Elitzur 定理，任何非规范不变局域算符的期望值在紧致格点路径积分下严格为零，直接求平均只会得到纯统计噪音零信号。

#### 经典教材与综述锚点
- Kogut, *An introduction to lattice gauge theory and spin systems* (Rev. Mod. Phys.)
- Creutz, *Quarks, Gluons and Lattices*
- Montvay & Münster, *Quantum Fields on a Lattice*
- Gattringer & Lang, *Quantum Chromodynamics on the Lattice: An Introductory Presentation*
- Smit, *Introduction to Quantum Fields on a Lattice*

---

### F5.5 无穷小变形、反常与上同调方法
- **分层**：`[分支拓展]` | **前置依赖**：`F1.3`, `F1.7`, `F2.4`, `F2.5` | **解锁下游**：`F5.3`, `QCD4.7`, `EW1.1`, `TH1.2`, `TH1.3`, `TH2.5`, `COS1.1`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 局部量子场论的无穷小变形与形变理论：Barnich-Brandt-Henneaux 局部上同调（Local BRST cohomology）分类守恒流、反项与反常
- BRST 上同调 $H^*(s)$：形式幂零性 $s^2 = 0$、鬼数（Ghost number）分次与物理算符在 $H^0(s)$ 中的等价类
- Wess-Zumino 一致性条件（Consistency condition）$s \mathcal{A} + d \mathcal{B} = 0$（区分真反常与可通过局域反项消除的假反常/Trivial cocycle）
- Stora-Zumino 下降方程（Descent equations）：从 $(d+2)$ 维示性类（Chern 特征 $\text{ch}_{n+1}(F)$）逐层降维生成 Chern-Simons $(d+1)$-形式与 $d$-维一致非阿贝尔规范反常（Consistent vs Covariant anomaly）
- Batalin-Vilkovisky（BV）反场（Antifield）形式主义：量子主方程（Quantum master equation）$\frac{1}{2}(S, S) = i\hbar \Delta S$ 处理开代数（Open algebras，如超引力）与可约规范对称性（高阶 $p$-形式场）

#### 硬核自检判据
- **L2 判据**：能清晰区分“一致反常（Consistent anomaly，满足 Wess-Zumino 一致性条件，来自有效作用量变分）”与“协变反常（Covariant anomaly，规范协变但不满足一致性条件，两者相差一个 Bardeen-Zumino 多项式）”，并说明为什么规范对称性的真反常必须落在鬼数为 1 的局部 BRST 上同调群 $H^1(s|d)$ 中。
- **L3 判据**：在 4 维非阿贝尔手征规范理论中，从 6 维拓扑不变量 $\text{Tr}(F^3)$ 出发，利用俄式公式（Russian formula $\hat{F} = F$）与同伦算子显式执行 Descent 链，导出 5 维 Chern-Simons 形式 $\omega_5^0(A, F)$ 与 4 维一致规范反常 $\omega_4^1(v, A, F)$；在简化的规范系统（含非闭合代数或高阶鬼场）中写下 BV 经典主方程 $(S, S) = 0$ 并验证其等价于经典规范不变性与幂零 BRST。
- **L4 判据**：能把 Descent 方程与 $(d+1)$ 维体态 Chern-Simons/SPT 有效作用量结合起来表述反常流入（Anomaly inflow），或用 BV 形式系统量化 2-形式 Kalb-Ramond 场（Ghost-for-ghost）及拓扑场论（如 Chern-Simons / BF 理论）。

#### 常见“伪懂陷阱”
1. **认为“所有非零规范变分 $\delta_\alpha \Gamma \neq 0$ 都是不可修复的理论灾难”**：如果变分结果可以写成某个局域泛函 $\Delta S_{\text{ct}}$ 的 BRST 变分（即属于 $s$-上边缘 $s$-coboundary），那么它只是正规化方案的产物，加上局域反项即可完全恢复规范不变性。
2. **用朴素 Faddeev-Popov 量子化处理超引力或可约高阶形式规范场**：当规范变换生成元只在运动方程在壳上闭合（Open algebra）或存在规范变换之间的零关系（Reducible gauge symmetries）时，普通鬼场作用量会破坏 $Q_B^2=0$ 与幺正性，必须诉诸 BV 反场形式（四鬼顶点与鬼中鬼）。

#### 经典教材与综述锚点
- Weinberg, *The Quantum Theory of Fields*, Vol. 2, Ch. 15, 22
- Henneaux & Teitelboim, *Quantization of Gauge Systems*
- Bertlmann, *Anomalies in Quantum Field Theory*
- Gomis, Paris & Samuel, *Antibracket, antifields and gauge-theory quantization* (Physics Reports)
- Bilal, *Lectures on Anomalies*

---

### F5.6 现代物理数值前沿方法
- **分层**：`[跨界接口]` | **前置依赖**：`F4.4`, `F4.6`, `F5.4`, `F9.6`, `F10.4`, `F10.6` | **解锁下游**：`QCD4.2`, `QCD4.7`, `QCD7.6`, `CM3.1`, `CM5.4`, `QP4.3`, `QP5.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 物理中的自动微分（Automatic Differentiation, AD）：前向模式 vs 反向模式（Adjoint method），以及针对线性代数（SVD/QR/Eigensolver）和隐函数平衡态的隐式微分
- 晶格与多体张量收缩：高维张量网络（MPS, PEPS, MERA）收缩复杂度与最优收缩路径规划、张量重整化群（TRG / HOTRG）及带自动微分的可微张量网络优化
- 路径积分与多体蒙特卡洛中的符号问题（Sign problem）：重加权（Reweighting）的指数瓶颈与复化作用量方法
- 符号问题缓解前沿：Picard-Lefschetz 理论与 Lefschetz Thimbles（最速下降流形上的常数虚部相位积分）、复朗之万动力学（Complex Langevin）及其边界项/遍历性陷阱
- 变分神经量子态（Neural-Network Quantum States, NQS / Fermionic Neural Networks）：局部能量变分原理、随机重构（Stochastic Reconfiguration / 自然梯度）与严格反对称波函数构造

#### 硬核自检判据
- **L2 判据**：能讲清楚为什么在有限重子化学势 QCD 或实时路径积分中重加权失效（Overlap problem 导致方差随体积指数增长），并能比较 Lefschetz Thimble（拓扑严格但存在多 Thimble 权重跳跃与流形切空间 Jacobian 开销）与 Complex Langevin（实现简单但可能收敛至错误不动点）的适用边界。
- **L3 判据**：对带复数作用量的零维或一维玩具模型分别实现 Lefschetz Thimble 积分流形求解与 Complex Langevin 采样，验证前者在临界点 Stokes 现象下的多 Thimble 贡献，以及后者在违反衰减条件时出现的“假收敛”；针对简单二维 Ising 或海森堡自旋链编写结合 AD 的 TRG 或变分 MPS/NQS 基态优化器并检验自由能/能量的变分上界。
- **L4 判据**：能在格点规范场论中设计满足精确规范等变性的归一化流（Gauge-equivariant normalizing flows）以克服临界慢化（Critical slowing down）与拓扑冻结（Topological freezing），或对费米子神经波函数结合 Backflow 变换与 Slater 行列式保持精确节点结构。

#### 常见“伪懂陷阱”
1. **将数值差分近似当成自动微分，或忽视反向传播中的奇异特征值不可微性**：有限差分存在截断与舍入误差，而在张量重整化群或量子态本征分解中若存在简并能级，朴素 SVD/Eigh 反向微分会在奇异值差为零处产生 $1/(\sigma_i - \sigma_j)$ 数值爆炸，必须使用 Lorentzian 展宽或规范不变投影。
2. **盲信 Complex Langevin 收敛后的数值稳定性**：即使朗之万轨迹看似平稳且没有发散，若漂移项在复平面边界未满足快速衰减判据（Boundary terms condition），抽样分布会收敛到一个数学上看似光滑实则完全错误的期望值！

#### 经典教材与综述锚点
- Baydin et al., *Automatic Differentiation in Machine Learning: a Survey*
- Orús, *A practical introduction to tensor networks: Matrix product states and projected entangled pair states* (Annals of Physics)
- Carleo & Troyer, *Solving the quantum many-body problem with artificial neural networks* (Science)
- Alexandru, Başar, Bedaque & Warrington, *Complex paths around the sign problem* (Rev. Mod. Phys.)
- Berger et al., *Complex Langevin and other approaches to the sign problem in quantum many-body physics* (Physics Reports)
