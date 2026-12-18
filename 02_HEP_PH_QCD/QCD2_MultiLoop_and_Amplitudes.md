---
module: "QCD2"
domain: "02_HEP_PH_QCD"
title: 多圈计算与散射振幅
node_count: 7
core_count: 4
branch_count: 3
interface_count: 0
tags:
  - hep-ph
  - qcd
  - multiloop
  - amplitudes
---

# QCD2 · 多圈计算与散射振幅（Multi-Loop & Amplitudes）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块聚焦精度前沿（Precision QCD）：从树图与单圈的现代散射振幅技巧、NLO/NNLO/N$^3$LO 红外减除与切片方法，到现代多圈费曼积分约化（IBP）与微分方程求解析解，最后落脚到高阶唯象的理论误差评估。

---

## 模块内部依赖图

```mermaid
flowchart LR
    QCD2_1["QCD2.1 树图振幅与色分解"]
    QCD2_2["QCD2.2 单圈积分与广义幺正性"]
    QCD2_3["QCD2.3 NLO 红外减除方案"]
    QCD2_4["QCD2.4 多圈 IBP 与扇区分解"]
    QCD2_5["QCD2.5 微分方程与正则基底"]
    QCD2_6["QCD2.6 NNLO 与 N3LO 减除切片"]
    QCD2_7["QCD2.7 理论误差与电弱混合修正"]

    QCD2_1 --> QCD2_2
    QCD2_1 --> QCD2_3
    QCD2_2 --> QCD2_3
    QCD2_2 --> QCD2_4
    QCD2_3 --> QCD2_6
    QCD2_3 --> QCD2_7
    QCD2_4 --> QCD2_5
    QCD2_4 --> QCD2_6
    QCD2_5 --> QCD2_6
    QCD2_6 --> QCD2_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **QCD2.1** | 树图级振幅与色分解 | `[核心必通]` | `F1.1`, `F1.8`, `EW6.1` | `QCD2.2`, `QCD2.3`, `QCD5.3`, `QCD6.3`, `TH4.1`, `TH4.2` | 待测 | L3 |
| **QCD2.2** | 单圈积分与广义幺正性 | `[核心必通]` | `F1.2`, `F1.4`, `F1.8`, `QCD2.1` | `QCD2.3`, `QCD2.4`, `QCD5.1`, `EW1.3`, `TH4.1`, `TH4.5` | 待测 | L3 |
| **QCD2.3** | NLO 红外减除方案（Dipole / FKS） | `[核心必通]` | `F1.5`, `QCD1.1`, `QCD1.4`, `QCD2.1`, `QCD2.2` | `QCD2.6`, `QCD2.7`, `QCD5.3`, `QCD5.4` | 待测 | L3 |
| **QCD2.4** | 多圈积分约化：IBP 与 Sector Decomposition | `[分支拓展]` | `QCD2.2` | `QCD2.5`, `QCD2.6`, `QCD5.2`, `TH5.6` | 待测 | L2 |
| **QCD2.5** | 微分方程法与正则基底 | `[分支拓展]` | `F1.2`, `QCD2.4` | `QCD2.6`, `QCD5.2` | 待测 | L2 |
| **QCD2.6** | NNLO / N$^3$LO 红外减除与切片方法 | `[分支拓展]` | `QCD2.3`, `QCD2.4`, `QCD2.5` | `QCD2.7` | 待测 | L2 |
| **QCD2.7** | 高精度唯象理论误差与电弱混合修正 | `[核心必通]` | `QCD1.4`, `QCD2.3`, `QCD2.6` | `QCD5.3`, `QCD5.5`, `QCD6.7` | 待测 | L3 |

---

## 节点详细档案

### QCD2.1 树图级振幅与色分解
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F1.8`, `EW6.1` | **解锁下游**：`QCD2.2`, `QCD2.3`, `QCD5.3`, `QCD6.3`, `TH4.1`, `TH4.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 色彩排序（Color-ordered / Partial Amplitudes）与 Trace 分解、Del Duca-Dixon-Maltoni (DDM) 半梯子基
- 部分振幅的对称性：循环对称、反射对称、U(1) 解耦恒等式（Photon decoupling）、Kleiss-Kuijf 与 Bern-Carrasco-Johansson (BCJ) 关系
- Berends-Giele 离壳流递推（数值自动化核心，如 MadGraph / Comix 底层原理）
- Britto-Cachazo-Feng-Witten (BCFW) 在壳复动量递推关系及大 $z$ 边界条件

#### 硬核自检判据
- **L2 判据**：能看懂纯胶子或 $q\bar{q}+n g$ 过程按色排序振幅（Color-ordered amplitude）写成平方求色和的矩阵表达式，并解释为何传统费曼图在 $2\to 6$ 胶子时组合爆炸而 Berends-Giele 递推仅呈多项式增长。
- **L3 判据**：用 Trace 基推导 4-胶子振幅的色分解公式并算出色矩阵 $M_{ij}$；用 BCFW 从 3-点振幅出发推导出 4-胶子 Parke-Taylor MHV 振幅；写出 5-点胶子 $U(1)$ 解耦恒等式。
- **L4 判据**：能将色分解和 Berends-Giele 递推推广到带质量重夸克或电弱玻色子耦合的多部分子末态（用于编写高速矩阵元生成器或做单圈有理项计算）。

#### 常见“伪懂陷阱”
1. **将色分解视为简单的“提公因式”**：色分解把费曼图的运动学部分和色因子拆分重组为具有固定外部顺序的规范不变“部分振幅”，每一项各自满足 Ward 恒等式，这比费曼图本身更强。
2. **忽略 BCFW 边界项 $\lim_{z\to\infty} A(z) \neq 0$ 的情形**：只有选对一对合适螺旋度（如 $[-,+\rangle$）移位才满足边界趋零；在带标量、Yukawa 或有效场论高维算符时极易出现不可忽略的边界贡献。

#### 经典教材与综述锚点
- Dixon, *Calculating Scattering Amplitudes Efficiently*
- Elvang & Huang, *Scattering Amplitudes in Gauge Theory and Gravity*, Ch. 2–3
- Mangano & Parke, *Multi-parton amplitudes in gauge theories*

---

### QCD2.2 单圈积分与广义幺正性
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F1.4`, `F1.8`, `QCD2.1` | **解锁下游**：`QCD2.3`, `QCD2.4`, `QCD5.1`, `EW1.3`, `TH4.1`, `TH4.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 费曼参数化与 Schwinger 参数化、张量积分的 Passarino-Veltman (PV) 约化（及 Gram 行列式为零的数值稳定性问题）
- $d=4-2\epsilon$ 维下的单圈标准标量主积分基：Tadpole ($A_0$)、Bubble ($B_0$)、Triangle ($C_0$)、Box ($D_0$)（4 维无五点及更高独立标量积分）
- 广义幺正性（Generalized Unitarity）：Quadruple Cut 定 Box 系数、Triple/Double Cut
- 被积函数级约化（Ossola-Papadopoulos-Pittau, OPP 算法）与有理项（Rational terms $R_1, R_2$）来源（$d$-维与 4-维分子代数差异）

#### 硬核自检判据
- **L2 判据**：能讲清单圈振幅分解为 $\sum d_i D_0^{(i)} + \sum c_j C_0^{(j)} + \sum b_k B_0^{(k)} + \sum a_l A_0^{(l)} + R$ 的数学依据，以及为什么 4 维广义幺正性无法直接定出 $R_2$ 有理项。
- **L3 判据**：合上书用费曼参数化计算无质量 2-点 Bubble 和单质量壳 Triangle 标量积分的 $\epsilon$ 展开到 $\mathcal{O}(\epsilon^0)$；对一个简单单圈张量积分手做 Passarino-Veltman 约化并指出 Gram 行列式奇异区。
- **L4 判据**：能利用 $D$-维幺正性或 $R_2$ 有效费曼规则手动或编程提取任意 1-loop QCD 过程的全部系数与有理项。

#### 常见“伪懂陷阱”
1. **认为 $d$-维的 $R$ 有理项完全是紫外极点 $\epsilon \cdot \frac{1}{\epsilon}$ 的产物**：其实紫外和红外极点乘以分子的 $\mathcal{O}(\epsilon)$ 部分（来自 $d$-维度规 $g^{\mu}_\mu = 4-2\epsilon$ 或 $(-2\epsilon)$ 维圈动量 $\mu^2$）都会产生有限有理项，必须区分 $R_1$ 与 $R_2$。
2. **盲目用数值 PV 约化应对小横动量或共线区**：当外动量接近线性相关时，Gram 行列式 $\det G \to 0$ 会造成严重的数值精度灾难（Catastrophic cancellation），需用级数展开或 OPP/更高精度浮点处理。

#### 经典教材与综述锚点
- Weinzierl, *Feynman Integrals*, Ch. 2–4
- Ellis, Kunszt, Melnikov, Zanderighi, *One-loop calculations in quantum field theory: from Feynman diagrams to unitarity cuts* (Physics Reports)
- Denner & Dittmaier, *Reduction schemes for one-loop tensor integrals*

---

### QCD2.3 NLO 红外减除方案（Dipole / FKS）
- **分层**：`[核心必通]` | **前置依赖**：`F1.5`, `QCD1.1`, `QCD1.4`, `QCD2.1`, `QCD2.2` | **解锁下游**：`QCD2.6`, `QCD2.7`, `QCD5.3`, `QCD5.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- NLO 积分通用结构：$\sigma^{\text{NLO}} = \int_{m+1} (d\sigma^R - d\sigma^A) + \int_m \left(d\sigma^V + \int_1 d\sigma^A\right)$
- Catani-Seymour (CS) Dipole Subtraction：Emitter-Spectator 动量映射、色关联矩阵元 $\langle \mathbf{T}_i \cdot \mathbf{T}_k \rangle$、自旋关联分裂函数、积分后的 $\mathbf{I}(\epsilon)$ 算符（及强子初态的 $\mathbf{P}, \mathbf{K}$ 算符）
- Frixione-Kunszt-Signer (FKS) Subtraction：相空间分区（$S_{ij}$ 扇区函数）使每个扇区至多一个奇异极限、Plus-distribution 与 $\xi_{\text{cut}}$ 参数
- 局域减除（Local subtraction）vs 相空间切片（Phase-space slicing）的收敛效率与系统误差对比

#### 硬核自检判据
- **L2 判据**：能读懂论文中出现的 CS $\mathbf{I}, \mathbf{P}, \mathbf{K}$ 算符以及 FKS 的 $\xi, y$ 变量划分，理解为何不能用 $d=4$ 数值积分直接硬算 $d\sigma^R$。
- **L3 判据**：在无质量末态（如 $e^+e^- \to q\bar{q}g$）中显式构造 CS 偶极子减除项 $D_{ij,k}$，写出 Emitter-Spectator 动量变换 $\tilde{p}_{ij}, \tilde{p}_k$ 并验证其在共线极限与软极限下逐点抵消 $|M_{m+1}|^2$ 的奇异性。
- **L4 判据**：能为带有额外复杂性（如重质量夸克、光子碎片化或定制化 EFT 耦合）的新过程独立编写或改写 NLO 减除项并完成 $\alpha_{\text{dip}}$（偶极相空间截断参数）无关性验证。

#### 常见“伪懂陷阱”
1. **认为 CS 偶极子只是对标量平方振幅乘个分裂核**：当辐射子是胶子或初态胶子分裂时，**自旋关联（Spin-correlation）** 是方位角逐点抵消所必需的（尽管方位角积分后为零，但局部不减除会导致 MC 方差极大甚至发散）。
2. **忽视强子初态中色关联与 $\mu_F$ 减除的耦合**：CS 框架中的 $\mathbf{P}$ 算符与共线质量因子化减除紧密捆绑，一旦 $\mathbf{I}(\epsilon)$ 与虚修正 $\epsilon$ 极点未能精确对消，往往是色流投影或 $\overline{\text{MS}}$ 因子写错。

#### 经典教材与综述锚点
- Catani & Seymour, *A General algorithm for calculating jet cross-sections in NLO QCD* (Nucl. Phys. B 485)
- Catani, Dittmaier, Seymour, Trócsányi (带质量粒子的 CS Dipole 推广)
- Frixione, Kunszt, Signer, *Three-jet cross sections to next-to-leading order* (FKS 经典论文)

---

### QCD2.4 多圈积分约化：IBP 与 Sector Decomposition
- **分层**：`[分支拓展]` | **前置依赖**：`QCD2.2` | **解锁下游**：`QCD2.5`, `QCD2.6`, `QCD5.2`, `TH5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 积分家族（Integral Families）定义、完备传播子基（含 Irreducible Scalar Products, ISPs）与对称性（Sector mapping）
- 分部积分恒等式（Integration-By-Parts, IBP）：$\int \prod_i \frac{d^d k_i}{(2\pi)^d} \frac{\partial}{\partial k_j^\mu} \left( \frac{v^\mu}{\prod D_a^{\nu_a}} \right) = 0$
- Lorentz 不变恒等式（LI）与 Laporta 算法（字典序选元高斯消去）
- 主积分（Master Integrals, MIs）识别与拓扑裁剪
- Sector Decomposition（Hepp / Binoth-Heinrich 扇区分解）：在费曼参数空间分离重叠紫外/红外奇点并转为数值可积形式（解析延拓 Contour deformation 处理物理阈值）

#### 硬核自检判据
- **L2 判据**：能看懂论文中给出的 Integral Family 定义表（传播子列表 + ISP）、主积分个数统计，以及区分“解析 IBP 约化”和“数值 Sector Decomposition”在多圈工作流中的互补角色。
- **L3 判据**：对两圈无质量 Sunset 积分或单圈 Bubble 积分手推 IBP 关系，将带高次幂传播子（如 $\nu_1=2$）的积分约化到主积分；用对称性判断两个不同指标的积分是否属于同一 Sector。
- **L4 判据**：能用有限域（Finite-field reconstruction，如 FireFly / Ratracer）结合 syzygy / Baikov 表示加速多变量两圈/三圈 IBP 约化，并诊断主积分基选取不良导致的虚假分母（Spurious poles）。

#### 常见“伪懂陷阱”
1. **认为“主积分个数是完全绝对的数学不变量”**：虽然线性无关的 MIs 维数在给定拓扑家族内是固定的，但**选择哪一组具体积分作为基底**并不唯一，选得不好会让约化系数膨胀到几十 GB 甚至在物理点产生假极点。
2. **用 Sector Decomposition 做完数值检验就以为万事大吉**：在物理（类时/Minkowski）运动学区，Landau 奇点位于积分区间内部，必须开启正确的围道形变或辅助质量流（Auxiliary mass flow / AMFlow），否则数值积分极易假收敛或崩溃。

#### 经典教材与综述锚点
- Smirnov, *Analytic Tools for Feynman Integrals*
- Weinzierl, *Feynman Integrals*, Ch. 5–7
- Heinrich, *Sector Decomposition* (Int. J. Mod. Phys. A review)

---

### QCD2.5 微分方程法与正则基底
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `QCD2.4` | **解锁下游**：`QCD2.6`, `QCD5.2`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 费曼主积分关于运动学不变量（$s, t, m^2$）的微分方程组（结合 IBP 封闭化）：$\partial_x \vec{f}(x, \epsilon) = A(x, \epsilon) \vec{f}(x, \epsilon)$
- Henn 正则基底（Canonical Basis / $\epsilon$-form）：$\partial_x \vec{g}(x, \epsilon) = \epsilon \sum_k \frac{M_k}{x - x_k} \vec{g}(x, \epsilon)$（dlog-form，常系数矩阵 $M_k$）
- 纯函数（Pure functions）与一致超越权重（Uniform Transcendental Weight, UT）
- Chen 迭代积分（Iterated Integrals）、Symbol 记号与 Coproduct 化简、GPLs 表达
- 边界条件定出（常规点正则性条件 / Region expansion 极限匹配）
- 超越多重对数的前沿：椭圆多重对数（Elliptic Polylogarithms, eMPLs）与 Calabi-Yau 几何（含大质量顶夸克/电弱玻色子圈图常见）

#### 硬核自检判据
- **L2 判据**：能读懂带 Alphabet（字母表 $\{W_i\}$）、Symbol 以及 $\epsilon$-form 微分方程的现代多圈论文；能从字母表读出积分可能出现奇点的物理阈值位置。
- **L3 判据**：对双尺度单圈（或简单两圈如双尺度 Triangle/Box）构造正则基底 $\vec{g}$，将其化为 $\epsilon$-form，用正则性条件定出边界常数并逐阶写出 $\epsilon^0, \epsilon^1, \epsilon^2$ 的 HPL/GPL 解。
- **L4 判据**：能运用 Magnus 指数法、Lee 算法或 leading singularity 分析寻找复杂多尺度两圈积分的 UT 基底，并能识别何时会不可避免地出现椭圆曲线障碍（不可化为 $\epsilon$-form 的块）。

#### 常见“伪懂陷阱”
1. **认为“只要有 IBP，所有费曼积分都能化为 $\epsilon$-form 并用 GPL 写出”**：当最大切割（Maximal cut）对应非零亏格代数曲线（如双圈带质量 Sunrise 拓扑）时，函数空间超越了 GPLs，强制找有理/根式变换是徒劳的。
2. **忽视边界条件的解析延拓分支**：正则方程本身在实轴穿过多奇点时，不同区间需要小心追踪 $i0^+$ 规定下的物理分支，否则常数项虚部会漏掉 $i\pi$ 项。

#### 经典教材与综述锚点
- Henn, *Multiloop integrals in dimensional regularization made simple* (PRL) & *Lectures on differential equations for Feynman integrals*
- Weinzierl, *Feynman Integrals*, Ch. 8–12
- Bourjaily et al., *Functions Beyond Multiple Polylogarithms for Precision Collider Physics*

---

### QCD2.6 NNLO / N$^3$LO 红外减除与切片方法
- **分层**：`[分支拓展]` | **前置依赖**：`QCD2.3`, `QCD2.4`, `QCD2.5` | **解锁下游**：`QCD2.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- NNLO 三大块误差抵消结构：Double Virtual (VV), Real-Virtual (RV), Double Real (RR)
- 局域减除派：Antenna Subtraction（GGG）、Sector-improved Residue Subtraction（STRIPPER）、Nested Soft-Collinear Subtraction、ColorFulNNLO
- 切片派（Slicing）：$q_T$-slicing（Catani-Grazzini，适用于色单态与 $t\bar{t}$）、$N$-jettiness ($\tau_N$) slicing（与 SCET 因子化自然衔接）
- 切片方法的核心瓶颈：切片参数 $\tau_{\text{cut}}$ 很小时的次领头幂次修正（Next-to-Leading Power, NLP / Power corrections $\sim \tau_{\text{cut}} \ln^k \tau_{\text{cut}}$）与大抵消引起的数值噪声
- Projection-to-Born（适用于 DIS / VBF 等特定拓扑）与 N$^3$LO 前沿进展（如包容 Higgs/DY 到 N$^3$LO 与全微分 N$^3$LO）

#### 硬核自检判据
- **L2 判据**：能清晰对比局域减除（无参数偏置但构造极复杂）与非局域切片（利用 SCET/TMD 因子化结构易扩展但受限于小 $\tau_{\text{cut}}$ 数值稳定性与幂次修正）的优缺点与适用范围。
- **L3 判据**：写出 $q_T$-slicing 或 $0$-jettiness slicing 在 NNLO 下的总公式结构（$\sigma^{\text{NNLO}} = \sigma_{<\tau_{\text{cut}}}^{\text{SCET}} + \sigma_{>\tau_{\text{cut}}}^{\text{NLO}(+1j)}$），并能从已知的 NNLL 因子化函数推导出低于截断区的 $\epsilon$-有限展开式。
- **L4 判据**：能在 slicing 计算中解析算出并补回 Leading Power Corrections（$\mathcal{O}(\tau_{\text{cut}} \ln^3 \tau_{\text{cut}})$），将截面数值收敛精度提升一个量级以上。

#### 常见“伪懂陷阱”
1. **认为“把 $\tau_{\text{cut}}$ 调得越小越精确”**：由于高于截断的实发射积分是 NLO 级别且与下方项作正负大抵消，$\tau_{\text{cut}}$ 过小会导致 MC 抽样统计误差爆炸；实操必须找平台区并检验线性/对数幂次修正外推。
2. **把仅适用于色单态末态的 $q_T$-slicing 直接套到带喷注硬末态上**：当末态有带色喷注时，软函数与喷注发生色关联，不再是简单横动量卷积（必须换用 $N$-jettiness 或其它红外安全切片变量）。

#### 经典教材与综述锚点
- Heinrich, *Collider Physics at the Precision Frontier* (Physics Reports)
- Torres Bobadilla et al., *May the four be with you: Novel IR-subtraction methods to tackle NNLO calculations*
- Campbell, Huston, Krauss, Ch. 9–10

---

### QCD2.7 高精度唯象理论误差与电弱混合修正
- **分层**：`[核心必通]` | **前置依赖**：`QCD1.4`, `QCD2.3`, `QCD2.6` | **解锁下游**：`QCD5.3`, `QCD5.5`, `QCD6.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 未知高阶微扰误差（Missing Higher-Order Uncertainty, MHOU）估计规范：7-point（或 9-point / 15-point）重整化与因子化标度变化（排除 $(2, 1/2)$ 极值比）；Theory Nuisance Parameters / Cacciari-Houdeau 贝叶斯估计
- 关联不确定度：$\alpha_s(M_Z)$ 误差与 PDF 不确定度的联合传播（同一套 PDF 下不同 $\alpha_s$ 变体）、PDF 组间包络（PDF4LHC21 协议）
- NLO 电弱（EW）修正与混合 QCD-EW 修正（$\mathcal{O}(\alpha_s \alpha)$）：高能区 Sudakov 电弱大对数（$\sim -\frac{\alpha}{\pi s_W^2}\ln^2(s/M_W^2)$）与不可忽略的大 $p_T$ 尾部压低
- 光子初态通道（$\gamma q, \gamma\gamma$）、QED/EW 共线分裂与“dressed lepton” vs “bare lepton” 定义、微扰阶数叠加方案（Additive vs Multiplicative QCD$\times$EW）

#### 硬核自检判据
- **L2 判据**：能读懂 LHC 实验/理论联合预言图中的误差带构成（Scale + PDF+$\alpha_s$ + EW），解释为何在 $p_T \sim 1\text{ TeV}$ 的单喷注或 $Z+$jet 分布中 NLO EW 修正可达 $-10\% \sim -20\%$。
- **L3 判据**：能根据 LHAPDF6 接口和 7-point 标度设置写出完整的总理论不确定度计算脚本；能判别什么时候使用 Multiplicative 组合 $(1+\delta_{\text{QCD}})(1+\delta_{\text{EW}})$ 优于 Additive 组合 $1+\delta_{\text{QCD}}+\delta_{\text{EW}}$。
- **L4 判据**：能诊断由于某过程中新通道开启（如在 NLO 才出现的 $qg$ 通道或巨型 $K$-factor）导致 7-point 标度变化严重低估真实高阶误差的现象，并设计更稳健的误差估计（如 Stewart-Tackmann 喷注 veto 误差处方）。

#### 常见“伪懂陷阱”
1. **迷信“7-point 标度变化就是严格的数学误差棒”**：标度变化本质上是任意的、有时会碰巧出现“交叉点/稳态点”（如 LO 与 NLO 某处标度依赖刚好为零但 NNLO 跳变 30%），必须结合收敛性与新通道开启判断。
2. **喷注 Veto（Jet Veto）中直接用常规标度变化估误差**：在如 $H+0j$ 等含硬截断 $p_T < p_T^{\text{veto}}$ 的观测量中，大对数抵消会让固定阶标度变化显得虚假地小，必须使用 Stewart-Tackmann 等非关联化方案或直接重求和。

#### 经典教材与综述锚点
- PDF4LHC Working Group recommendations (如 PDF4LHC21)
- Denner & Dittmaier, *Electroweak Radiative Corrections for Collider Physics* (Physics Reports)
- Stewart & Tackmann, *Theory Uncertainties for Higgs and Other Searches Using Jet Bins*
