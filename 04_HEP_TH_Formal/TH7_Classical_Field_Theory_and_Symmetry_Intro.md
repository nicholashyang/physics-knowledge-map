---
module: "TH7"
domain: "04_HEP_TH_Formal"
title: 经典场论与对称性入门
node_count: 6
core_count: 5
branch_count: 1
interface_count: 0
tags:
  - hep-th
  - classical-field-theory
  - noether-theorem
  - gauge-invariance
  - symmetry-breaking
  - canonical-quantization
---

# TH7 · 经典场论与对称性入门（Classical Field Theory & Symmetry Intro）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构建高年级本科生通向现代高能理论（HEP-TH）与量子场论的**经典场论与对称性桥梁**：从连续系统的变分原理与 Klein-Gordon / Proca / Dirac 经典场出发，经由 Noether 定理、Belinfante-Rosenfeld 能动张量对称化与经典标度/共形流，深入局域阿贝尔与非阿贝尔规范不变性、Aharonov-Bohm 拓扑效应、经典自发对称性破缺与 Goldstone/Higgs/涡旋原型，再通过经典场的哈密顿形式无缝对接正则量子化，并以 $1+1$ 维经典孤子与可解场论模型作为进入非微扰场论的第一扇窗口。此处若存在「伪懂」（如把正则能动张量直接当作引力源而忽略自旋角动量贡献、认为规范势只是无物理意义的辅助记号、或把局域规范对称性破缺当成常规整体对称性破缺），会在学习广义相对论耦合、BRST 量子化、Higgs 机制与拓扑孤子时陷入长期概念混乱。

---

## 模块内部依赖图

```mermaid
flowchart LR
    TH7_1["TH7.1 经典相对论场论与变分原理"]
    TH7_2["TH7.2 经典场 Noether 定理与能动张量"]
    TH7_3["TH7.3 经典规范不变性与 Aharonov-Bohm"]
    TH7_4["TH7.4 经典自发对称性破缺与 Higgs"]
    TH7_5["TH7.5 经典哈密顿形式与正则量子化"]
    TH7_6["TH7.6 低维可解经典与量子场论玩具模型"]

    TH7_1 --> TH7_2
    TH7_1 --> TH7_3
    TH7_1 --> TH7_5
    TH7_2 --> TH7_3
    TH7_2 --> TH7_4
    TH7_2 --> TH7_5
    TH7_3 --> TH7_4
    TH7_4 --> TH7_6
    TH7_5 --> TH7_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **TH7.1** | 经典相对论场论与变分原理 | `[核心必通]` | `F1.2`, `F2.1`, `F3.1`, `F3.2` | `F1.3`, `F3.4`, `TH7.2`, `TH7.3`, `TH7.5`, `COS1.1` | 待测 | L3 |
| **TH7.2** | 经典场的 Noether 定理与能动张量 | `[核心必通]` | `F2.1`, `F3.1`, `TH7.1` | `F1.3`, `TH1.1`, `TH2.1`, `TH7.3`, `TH7.4`, `TH7.5`, `COS1.1` | 待测 | L3 |
| **TH7.3** | 经典规范不变性与 Aharonov-Bohm 效应 | `[核心必通]` | `F1.1`, `F3.2`, `TH7.1`, `TH7.2` | `F1.3`, `F1.7`, `F2.3`, `TH1.1`, `TH1.4`, `TH7.4`, `QP3.1` | 待测 | L3 |
| **TH7.4** | 经典自发对称性破缺与 Goldstone/Higgs 原型 | `[核心必通]` | `TH7.2`, `TH7.3` | `EW1.1`, `TH1.1`, `TH1.4`, `TH7.6`, `COS3.2`, `CM2.1` | 待测 | L3 |
| **TH7.5** | 经典场论哈密顿形式与正则量子化桥梁 | `[核心必通]` | `TH7.1`, `TH7.2` | `F1.3`, `F3.4`, `TH2.1`, `TH3.1`, `TH7.6` | 待测 | L3 |
| **TH7.6** | 低维可解经典与量子场论玩具模型 | `[分支拓展]` | `TH7.4`, `TH7.5` | `TH1.1`, `TH1.3`, `TH2.1`, `TH2.3`, `CM2.5` | 待测 | L2 |

---

## 节点详细档案

### TH7.1 经典相对论场论与变分原理
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F2.1`, `F3.1`, `F3.2` | **解锁下游**：`F1.3`, `F3.4`, `TH7.2`, `TH7.3`, `TH7.5`, `COS1.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 从离散质点到连续场论极限：场变量 $\phi(x)$ 作为时空点上的广义坐标、局域拉格朗日密度 $\mathcal{L}(\phi, \partial_\mu\phi)$ 与泛函变分 $\delta S = 0$
- 场论 Euler-Lagrange 方程与边界条件（Dirichlet、Neumann 与渐近衰减边界条件、表面全微分项对作用量等价性的影响）
- 基本相对论自由经典场：实/复 Klein-Gordon 标量场、有质量自旋-1 Proca 场（横向约束 $\partial_\mu A^\mu = 0$ 的导出）与经典 Dirac 旋量场（Clifford 代数 $\lbrace \gamma^\mu, \gamma^\nu \rbrace = 2\eta^{\mu\nu}$ 与洛伦兹协变性）
- 经典场格林函数与因果结构：推迟（Retarded）、超前（Advanced）与费曼格林函数在复 $k^0$ 平面上的围道积分处方、光锥支集与微观因果性原型

#### 硬核自检判据
- **L2 判据**：能直接写出标量、Proca 矢量与 Dirac 旋量场的标准洛伦兹不变拉氏量，并能解释为什么 Proca 场在 $m\neq 0$ 时会自动消去类时非物理分量而只剩 3 个空间偏振自由度，以及 $m\to 0$ 极限为何与纯 Maxwell 规范理论不平滑连接（需纵向模解耦/Stückelberg 机制）。
- **L3 判据**：从泛函导数定义出发独立推导 Euler-Lagrange 方程；对 Dirac 拉氏量 $\bar{\psi}(i\gamma^\mu \partial_\mu - m)\psi$ 分别对 $\bar{\psi}$ 与 $\psi$ 变分证明互为厄米共轭方程，并验证经典 Dirac 场在洛伦兹变换 $\psi \to S(\Lambda)\psi$ 下的协变性；用复平面留数定理显式算出无质量/有质量 Klein-Gordon 方程的推迟格林函数 $G_R(x-y)$ 并证明其在类空间隔严格为零。
- **L4 判据**：能处理带高阶导数的拉氏量（Ostrogradsky 不稳定性判据）以及非平凡曲线背景时空下 $\sqrt{-g}$ 测度变分与边界 Gibbons-Hawking-York 类表面项问题。

#### 常见“伪懂陷阱”
1. **认为“往拉氏量加一个全四维散度 $\partial_\mu K^\mu$ 永远不改变任何物理”**：虽不改变局部 Euler-Lagrange 运动方程，但在拓扑非平庸时空或经典解边界处趋于非零时（如 $\theta$-项或 Chern-Simons 边界项），边界项会直接决定正则动量、波函数相位与拓扑扇区分类。
2. **把经典 Dirac 场 $\psi(x)$ 误当成普通复数场去做能量正定性判断**：经典普通复值 Dirac 场的哈密顿量是非正定的（存在负能态），正定性或自旋统计自洽性必须依赖反对易 Grassmann 经典极限或正则二次量子化。
3. **误以为 $m\to 0$ 的 Proca 场只有两个横极化**：若不与守恒流耦合或不引入 Stückelberg 场，直接取 $m\to 0$ 会让纵向极化传播子 $k^\mu k^\nu / m^2$ 奇异发散。

#### 经典教材与综述锚点
- Peskin & Schroeder, *An Introduction to Quantum Field Theory*, Ch. 2–3
- Schwartz, *Quantum Field Theory and the Standard Model*, Ch. 3, 8, 10
- Maggiore, *A Modern Introduction to Quantum Field Theory*, Ch. 2–3
- Landau & Lifshitz, *The Classical Theory of Fields*, Ch. 4

---

### TH7.2 经典场的 Noether 定理与能动张量
- **分层**：`[核心必通]` | **前置依赖**：`F2.1`, `F3.1`, `TH7.1` | **解锁下游**：`F1.3`, `TH1.1`, `TH2.1`, `TH7.3`, `TH7.4`, `TH7.5`, `COS1.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 连续整体对称性与 Noether 第一定理：内部变换 $\delta\phi_a = \epsilon \Delta\phi_a$ 与允许拉氏量变分 $\delta\mathcal{L} = \partial_\mu K^\mu$ 对应的守恒流 $j^\mu$ 与守恒荷 $Q = \int d^3x\, j^0$
- 时空平移与洛伦兹对称性：正则能动张量（Canonical energy-momentum tensor）$\Theta^{\mu\nu}$ 的不对称性与正则角动量张量 $M^{\mu\nu\rho}$ 的轨道+自旋分解
- Belinfante-Rosenfeld 改进手续：通过反对称超势 $\partial_\lambda B^{\lambda\mu\nu}$ 构造既对称又守恒的物理能动张量 $T_B^{\mu\nu}$，并证明其与通过度规变分定义的 Hilbert 能动张量 $T_H^{\mu\nu} = \frac{2}{\sqrt{-g}}\frac{\delta S}{\delta g_{\mu\nu}}$ 在平直极限下完全一致
- 经典标度（Dilatation）与共形不变性：标度维数 $\Delta$、维里流（Virial current）与 $T^\mu{}_\mu = \partial_\mu V^\mu$ 条件（何时标度不变蕴含共形不变）

#### 硬核自检判据
- **L2 判据**：面对 Maxwell 电磁场正则能动张量 $\Theta^{\mu\nu}$ 既不对称又不规范不变的问题，能说清楚 Belinfante 改进项（或度规变分）如何一步同时修复对称性与规范不变性，给出标准 Maxwell 能量动量张量 $T^{\mu\nu} = -F^{\mu\alpha}F^\nu{}_\alpha + \frac{1}{4}\eta^{\mu\nu}F^2$。
- **L3 判据**：独立证明 Noether 定理（包含时空坐标同时变换 $x^\mu \to x^\mu + \delta x^\mu$ 的一般形式）；对自由 Maxwell 场和 Dirac 场分别显式构造 Belinfante 反对称张量 $B^{\lambda\mu\nu}$ 并算出对称化的 $T_B^{\mu\nu}$；验证 $d=4$ 维经典无质量 $\phi^4$ 理论的 $\Theta^\mu{}_\mu \neq 0$ 但在加入改进项 $\partial^2(\phi^2)$（Callan-Coleman-Jackiw 改进能动张量）后满足 $T_{\text{imp}}{}^\mu{}_\mu = 0$。
- **L4 判据**：掌握 Noether 第二定理（无穷维局域规范对称性不产生独立非平庸守恒荷，而是导致运动方程之间的恒等式/Bianchi 恒等式与约束结构）。

#### 常见“伪懂陷阱”
1. **认为“能量密度 $T^{00}$ 在任何时候都唯一确定”**：能动张量允许任意 $\partial_\lambda B^{\lambda\mu\nu}$（$B^{\lambda\mu\nu} = -B^{\mu\lambda\nu}$）重定义而不改变总四动量 $P^\nu$ 和守恒律，但与引力耦合（或定义局域标度流）时必须使用对称且改进后的 $T^{\mu\nu}$。
2. **混淆“在壳守恒（On-shell conservation）”与“离壳恒等式（Off-shell identity）”**：Noether 第一定理得到的 $\partial_\mu j^\mu = 0$ 仅在场满足运动方程时成立；这是推导量子场论 Ward-Takahashi 恒等式出现接触项（Contact terms）的经典根源。
3. **误以为经典标度不变的场论正则能动张量迹 $\Theta^\mu{}_\mu$ 自动为零**：实际往往差一个全散度（维里流），例如 4D 自由标量场的 $\Theta^\mu{}_\mu = \partial_\mu \phi \partial^\mu \phi$ 非零，需 CCJ 改进项才能使迹为零并显现 $SO(4,2)$ 共形流 $j_c^{\mu\nu}$。

#### 经典教材与综述锚点
- Schwartz, *Quantum Field Theory and the Standard Model*, Ch. 3
- Maggiore, *A Modern Introduction to Quantum Field Theory*, Ch. 3
- Tong, *Lectures on Quantum Field Theory*, Ch. 1
- Di Francesco, Mathieu & Sénéchal, *Conformal Field Theory*, Ch. 2

---

### TH7.3 经典规范不变性与 Aharonov-Bohm 效应
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F3.2`, `TH7.1`, `TH7.2` | **解锁下游**：`F1.3`, `F1.7`, `F2.3`, `TH1.1`, `TH1.4`, `TH7.4`, `QP3.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 整体 $U(1)$ 对称性提升为局域 $U(1)$ 规范不变性：规范联络 $A_\mu$ 与协变导数 $D_\mu = \partial_\mu + iq A_\mu$ 的最小耦合几何必然性
- 经典非阿贝尔规范理论（Yang-Mills）：紧李群 $G$ 值规范势 $A_\mu = A_\mu^a T^a$、场强 $F_{\mu\nu} = \partial_\mu A_\nu - \partial_\nu A_\mu - ig[A_\mu, A_\nu]$、协变散度 $D_\mu F^{\mu\nu} = J^\nu$ 与 Bianchi 恒等式 $D_{[\lambda} F_{\mu\nu]} = 0$
- 规范冗余 vs 物理自由度：Gauss 定律约束、规范固定（Lorenz / Coulomb / 轴向规范）与非阿贝尔情形的 Gribov 模糊性预告
- 规范势的物理实在性与非定域观测量：Aharonov-Bohm（AB）效应、磁通量子化（Dirac 弦条件）、Wilson 环路因子 $W(C) = \text{Tr}\,\mathcal{P}\exp(iq\oint_C A_\mu dx^\mu)$ 作为完整规范不变序参量

#### 硬核自检判据
- **L2 判据**：能用拓扑与非单连通区域 $\mathbb{R}^2 \setminus \{0\}$ 清楚解释为何即使电子路径上磁场 $\mathbf{B} = \mathbf{0}$ 处处成立，螺线管外部纯规范形式 $\mathbf{A} = \nabla\chi$ 仍因单值性破缺而产生可观测干涉相移 $\Delta\varphi = \frac{q}{\hbar}\Phi_B$；能辨析“规范对称性不是真实物理对称性，而是描述冗余”。
- **L3 判据**：独立推导 $SU(N)$ 规范变换下 $D_\mu \psi \to U D_\mu \psi$ 确定 $A_\mu \to U A_\mu U^\dagger + \frac{i}{g} U \partial_\mu U^\dagger$ 及 $F_{\mu\nu} \to U F_{\mu\nu} U^\dagger$；验证 Yang-Mills 作用量变分给出 $D_\mu F^{\mu\nu} = g j^\nu$ 及守恒律 $D_\mu j^\mu = 0$；通过 AB 效应的矢量势线积分推导出磁单极存在时的 Dirac 量子化条件 $eg = 2\pi n$。
- **L4 判据**：能解释在非阿贝尔理论中“场强 $F_{\mu\nu}^a(x)$ 本身也不能唯一确定所有物理等价类（Wu-Yang 模糊性）”，唯有所有闭合环路上的 Wilson 环（Holonomy）才完整刻画经典规范几何组态空间。

#### 常见“伪懂陷阱”
1. **认为“只有 $\mathbf{E}, \mathbf{B}$ 是物理的，规范势 $A_\mu$ 只是数学工具”**：经典局域力确实只依赖 $F_{\mu\nu}$，但量子力学相位和全局拓扑扇区中规范等价类 $\oint A_\mu dx^\mu \pmod{2\pi/q}$ 是独立于局域场强的物理可观测量（AB 效应与 Wu-Yang 规范几何）。
2. **把非阿贝尔电荷流 $j^{\mu a}$ 当成普通守恒流 $\partial_\mu j^{\mu a} = 0$**：由于规范玻色子自身带色荷，物质流只满足协变守恒 $D_\mu j^{\mu a} = 0$，总色荷需要把胶子贡献（或渐近面分）计入且依赖于渐近规范选择。
3. **认为非阿贝尔规范变换下 $F_{\mu\nu}^a$ 是规范不变的**：$F_{\mu\nu}$ 按伴随表示协变变换而非不变，故其单独不能作为物理观测量，必须取迹如 $\text{Tr}(F_{\mu\nu}F^{\mu\nu})$。

#### 经典教材与综述锚点
- Rubakov, *Classical Theory of Gauge Fields*, Ch. 1–4
- Peskin & Schroeder, *An Introduction to Quantum Field Theory*, Ch. 4, 15
- Schwartz, *Quantum Field Theory and the Standard Model*, Ch. 8, 25
- Tong, *Lectures on Quantum Field Theory* / *Lectures on Gauge Theory*

---

### TH7.4 经典自发对称性破缺与 Goldstone/Higgs 原型
- **分层**：`[核心必通]` | **前置依赖**：`TH7.2`, `TH7.3` | **解锁下游**：`EW1.1`, `TH1.1`, `TH1.4`, `TH7.6`, `COS3.2`, `CM2.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 整体离散对称性破缺：$\mathbb{Z}_2$ 对称实标量 $\phi^4$ 双势阱模型、简并真空态、真空期望值（VEV）与小涨落质量重整
- 整体连续对称性破缺与 Goldstone 定理：$O(N)$ / $U(1)$ 墨西哥帽势（Mexican hat potential）、径向 Higgs 模与角向无质量 Goldstone 模、Goldstone 玻色子个数计数 $\dim(G/H)$ 及其与破缺生成元的一一对应
- 局域规范对称性下的 Anderson-Higgs 机制：阿贝尔 Higgs 模型（标量 QED 破缺相）、幺正规范（Unitary gauge）下 Goldstone 模被规范玻色子纵向自由度吸收，产生有质量矢量玻色子 $m_A = q v$
- 经典拓扑缺陷初探：$U(1)$ 整体涡旋的对数发散能量 vs 阿贝尔 Higgs 模型中的 Nielsen-Olesen 磁通管涡旋（有限单位长度能量、磁通量子化 $\Phi = 2\pi n / q$ 与超导 Meissner 效应类比）

#### 硬核自检判据
- **L2 判据**：能清晰反驳“Higgs 机制破坏了局域规范对称性”的说法（Elitzur 定理与物理态依然严格规范不变），并解释为什么非相对论系统（如铁磁体 $SO(3)\to SO(2)$）中两个破缺生成元只对应一个具有 $\omega \propto k^2$ 色散的 Type-B Goldstone 模，而相对论洛伦兹不变系统必有 $\dim(G/H)$ 个线性色散 Goldstone 模。
- **L3 判据**：对 $SO(N)$ 矢量标量场论做真空 $v = (0,\dots,0,v_0)$ 展开，显式写出质量矩阵并验证 $N-1$ 个零特征值模与 1 个质量 $\sqrt{2\lambda} v_0$ 的径向模；在阿贝尔 Higgs 拉氏量中利用极坐标参数化 $\phi = \frac{1}{\sqrt{2}}(v + h)e^{i\theta/v}$ 与规范变换 $A_\mu \to A_\mu - \frac{1}{qv}\partial_\mu\theta$ 推导质量谱及 $h A_\mu A^\mu$ 相互作用顶点；推导 Nielsen-Olesen 涡旋渐近条件 $D_\theta \phi \to 0$ 给出精确磁通量子化。
- **L4 判据**：能将破缺模式推广到一般非阿贝尔群 $G \to H$（如 $SU(2)_L\times U(1)_Y \to U(1)_{\text{EM}}$ 或伴随 Higgs $SU(5) \to SU(3)\times SU(2)\times U(1)$），从 $(D_\mu \Phi_0)^\dagger (D^\mu \Phi_0)$ 直接对角化计算规范玻色子质量矩阵，并给出 Bogomol'nyi 临界耦合 $\lambda = q^2/2$ 下的自对偶涡旋一阶方程。

#### 常见“伪懂陷阱”
1. **认为“规范对称性自发破缺后，规范对称性就不存在了”**：Elitzur 定理指出局域规范对称性永不真正自发破缺；“Higgs 机制”在规范不变意义下实际上是“屏蔽/禁闭相的连续过渡”或“规范不变复合算符的重新组态”，选幺正规范只是固定了规范冗余。
2. **用线性直角坐标分解 $\phi = (v + \sigma + i\pi)/\sqrt{2}$ 后在微扰计算中误以为 $\pi$ 场的导数耦合消失**：在低能散射振幅（如 $\pi\pi \to \pi\pi$）中，直角坐标展开会在树图给出看似非零的常数值，必须与 $\sigma$ 交换图精确抵消才能恢复 Goldstone 模的 Adler 零点（软定理 $\mathcal{M} \to 0$ as $p_\pi \to 0$）；极坐标/非线性实现则直接把导数耦合显式写出。
3. **认为所有对称性破缺都会给出与破缺生成元数目相同的 Goldstone 粒子**：破缺洛伦兹不变性（有限密度/铁磁）或时空对称性（如晶体平移+旋转）时，独立 Goldstone 模数目可少于 $\dim(G/H)$。

#### 经典教材与综述锚点
- Rubakov, *Classical Theory of Gauge Fields*, Ch. 5–6
- Schwartz, *Quantum Field Theory and the Standard Model*, Ch. 28
- Coleman, *Aspects of Symmetry*, Ch. 5 (*Secret Symmetry*)
- Tong, *Lectures on Quantum Field Theory* / *Gauge Theory*

---

### TH7.5 经典场论哈密顿形式与正则量子化桥梁
- **分层**：`[核心必通]` | **前置依赖**：`TH7.1`, `TH7.2` | **解锁下游**：`F1.3`, `F3.4`, `TH2.1`, `TH3.1`, `TH7.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 经典场的勒让德变换：正则共轭动量场 $\pi(x) = \frac{\partial \mathcal{L}}{\partial \dot{\phi}(x)}$、哈密顿密度 $\mathcal{H} = \pi\dot{\phi} - \mathcal{L}$ 与 Hamilton 泛函正则方程
- 等时泊松括号（Equal-time Poisson brackets）：$\{\phi(\mathbf{x},t), \pi(\mathbf{y},t)\}_{\text{PB}} = \delta^{(3)}(\mathbf{x}-\mathbf{y})$ 及任意场泛函随时间演化 $\dot{F} = \{F, H\}_{\text{PB}}$、Noether 荷作为对称性生成元 $\{Q, \phi\} = \delta\phi$
- 从经典简正模到量子振子：实标量场与复标量场的傅里叶平面波展开、正则量子化代换 $[\cdot, \cdot] \leftrightarrow i\hbar\{\cdot,\cdot\}_{\text{PB}}$ 与产生湮灭算符 $a_{\mathbf{p}}, a_{\mathbf{p}}^\dagger$
- 量子场新效应雏形：正则排序（Normal ordering）、真空零点能紫外发散 $\frac{1}{2}\sum_{\mathbf{p}} \omega_{\mathbf{p}}$ 与物理 Casimir 效应、Dirac 场若采用对易子替换导致的能量无下界/非因果危机及反对易（Pauli 不相容）必然性

#### 硬核自检判据
- **L2 判据**：能清楚解释为什么电磁场 $A_0$ 的正则共轭动量 $\pi^0 \equiv 0$ 导致无法直接做天真的勒让德变换（第一类约束系统的起点），以及为什么自旋 $1/2$ 场必须用等时反对易关系 $\{\psi_\alpha(\mathbf{x}), \psi_\beta^\dagger(\mathbf{y})\} = \delta_{\alpha\beta}\delta^{(3)}(\mathbf{x}-\mathbf{y})$ 才能保证微观因果性与哈密顿量正定性。
- **L3 判据**：从实标量场拉氏量出发完成勒让德变换与平面波模式展开，严格算出 $H = \int \frac{d^3p}{(2\pi)^3} \omega_{\mathbf{p}} (a_{\mathbf{p}}^\dagger a_{\mathbf{p}} + \frac{1}{2}[a_{\mathbf{p}}, a_{\mathbf{p}}^\dagger])$ 及总动量算符 $\mathbf{P}$；用等时对易关系直接验证海森堡运动方程 $i\dot{\phi} = [\phi, H]$ 还原 Klein-Gordon 方程，并计算任意类空间隔下的场对易子 $[\phi(x), \phi(y)] = 0$（$(x-y)^2 < 0$）；计算复标量场的守恒荷算符 $Q = \int \frac{d^3p}{(2\pi)^3} (a_{\mathbf{p}}^\dagger a_{\mathbf{p}} - b_{\mathbf{p}}^\dagger b_{\mathbf{p}})$ 解释粒子与反粒子电荷相反。
- **L4 判据**：能用 Dirac-Bergmann 约束算法分析实标量电磁/Proca 场的初级（Primary）与次级（Secondary）约束，区分第一类约束（规范生成元）与第二类约束并构造 Dirac 括号。

#### 常见“伪懂陷阱”
1. **认为正则量子化在所有规范与坐标系下都具有明显洛伦兹协变性**：选择固定时间切片 $t = \text{const}$ 破坏了显式协变性（非自由场还需面对相互作用绘景中边界项与 Schwinger 项），相对论协变性需通过验证庞加莱代数 $[P^\mu, M^{\rho\sigma}]$ 闭合或转入路径积分形式来恢复。
2. **以为量子场论里的粒子数算符和海森堡单粒子态等价于经典场振幅**：单粒子激发态的场期望值 $\langle 1_{\mathbf{p}} | \hat{\phi}(x) | 1_{\mathbf{p}} \rangle = 0$；经典场极限对应于多粒子相干态（Coherent states）而非 Fock 数态。
3. **直接丢弃真空零点能以为它永远不可观测**：平直 Minkowski 时空下常数零点能确实只重定能量零点（不计引力时），但在有边界条件（Casimir 板）或弯曲时空宇宙学（宇宙学常数问题）中零点能随边界/度规的差值具有直接物理效应。

#### 经典教材与综述锚点
- Peskin & Schroeder, *An Introduction to Quantum Field Theory*, Ch. 2–3
- Tong, *Lectures on Quantum Field Theory*, Ch. 2–4
- Maggiore, *A Modern Introduction to Quantum Field Theory*, Ch. 4
- Schwartz, *Quantum Field Theory and the Standard Model*, Ch. 2, 12

---

### TH7.6 低维可解经典与量子场论玩具模型
- **分层**：`[分支拓展]` | **前置依赖**：`TH7.4`, `TH7.5` | **解锁下游**：`TH1.1`, `TH1.3`, `TH2.1`, `TH2.3`, `CM2.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- $1+1$ 维拓扑孤子模型：$\phi^4$ 扭结（Kink）与反扭结（Anti-kink）精确静态解、拓扑荷 $Q_{\text{top}} = \frac{1}{2v}[\phi(+\infty) - \phi(-\infty)]$ 与 Derrick 定理在 $D=1+1$ 下的逃逸
- Sine-Gordon 模型：$\mathcal{L} = \frac{1}{2}(\partial_\mu\phi)^2 - \frac{m^4}{\lambda}(1 - \cos(\frac{\sqrt{\lambda}}{m}\phi))$、精确孤子解、Bäcklund 变换概念与多孤子散射的纯相移（可积性雏形）
- $1+1$ 维交互费米子模型初探：无质量/有质量 Thirring 模型（四费米子耦合）与 Coleman 玻色化（Bosonization）对应（Thirring $\leftrightarrow$ Sine-Gordon 强弱对偶）
- Schwinger 模型（$1+1$ 维 QED）与 Gross-Neveu 模型物理图像：无质量二维 QED 的线性库仑禁闭与动力学产生有质量标量玻色子（Schwinger 玻色子）、二维大 $N$ 离散手征对称性动力学破缺与渐近自由雏形

#### 硬核自检判据
- **L2 判据**：能用能量标度伸缩论证（Derrick 定理）迅速判别在 $1+1$、$2+1$ 与 $3+1$ 维中纯标量场论是否允许稳定静态有限能量孤子解；能定性讲清楚为什么 $1+1$ 维中库仑势随距离线性增长 $V(r) \propto e^2 |r|$，使 Schwinger 模型天然展现电荷屏蔽/禁闭与玻色化等价性。
- **L3 判据**：利用 Bogomol'nyi 平方配方 $\int dx [(\phi' \pm \sqrt{2V(\phi)})^2]$ 独立求解 $1+1$ 维 $\phi^4$ 扭结与 Sine-Gordon 单孤子静态解析构型，并算出它们的经典静止质量 $M_{\text{kink}}$；写出扭结背景下的小涨落线性化薛定谔型算子（Pöschl-Teller 势），找出对应平移对称性破缺的精确零模 $\psi_0(x) \propto \phi'_{\text{kink}}(x)$。
- **L4 判据**：能用 $1+1$ 维手征反常或玻色化字典 $\bar{\psi}\gamma^\mu \psi \sim \frac{1}{\sqrt{\pi}}\epsilon^{\mu\nu}\partial_\nu\phi$ 将无质量 Schwinger 模型精确等价为质量为 $m_\gamma = e/\sqrt{\pi}$ 的自由标量场论，并读出 Gross-Neveu 模型在 $N\to\infty$ 鞍点下产生的非微扰能隙 $m \propto \Lambda e^{-\pi/(N g^2)}$。

#### 常见“伪懂陷阱”
1. **认为“只有耦合常数很大的场论才有非微扰态，弱耦合理论只靠费曼图就够了”**：在 $\phi^4$ 或 Sine-Gordon 模型中即使在弱耦合 $\lambda \ll 1$ 极限下，孤子质量 $M \sim m^3/\lambda$ 在 $\lambda \to 0$ 处呈现本性奇点，在微扰费曼图展开的任意有限阶中完全不可见。
2. **把 $1+1$ 维的 Mermin-Wagner-Coleman 定理硬套到 $\mathbb{Z}_2$ 离散对称性**：在 $1+1$ 维不存在连续对称性的自发破缺（因为无质量标量两点关联的对数红外发散），但**离散**对称性（如 Ising / $\phi^4$ 的 $\mathbb{Z}_2$ 或 Gross-Neveu 的 $\psi \to \gamma_5 \psi$）完全可以自发破缺（表现为存在扭结激发分离两个简并真空）。
3. **误以为 $1+1$ 维里玻色子与费米子像高维一样截然二分**：由于 $1+1$ 维空间没有真正的空间旋转与自旋角动量障碍，强耦合 Thirring 费米子等价于弱耦合 Sine-Gordon 玻色子孤子（强弱对偶的早期原型）。

#### 经典教材与综述锚点
- Rajaraman, *Solitons and Instantons*, Ch. 2, 5
- Coleman, *Aspects of Symmetry*, Ch. 6 (*Classical Lumps and Their Quantum Descendants*)
- Rubakov, *Classical Theory of Gauge Fields*, Ch. 5
- Peskin & Schroeder, *An Introduction to Quantum Field Theory*, Ch. 19 (Schwinger model)
- Abdalla, Abdalla & Rothe, *Non-Perturbative Methods in 2 Dimensional Quantum Field Theory*
