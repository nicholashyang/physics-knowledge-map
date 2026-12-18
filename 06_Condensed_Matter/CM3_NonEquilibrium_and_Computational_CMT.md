---
module: "CM3"
domain: "06_Condensed_Matter"
title: 非平衡多体、临界现象与计算凝聚态
node_count: 7
core_count: 3
branch_count: 2
interface_count: 2
tags:
  - condensed-matter
  - cmt
  - non-equilibrium
  - computational-physics
---

# CM3 · 非平衡多体、临界现象与计算凝聚态（Non-Equilibrium, Criticality & Computational CMT）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块打通凝聚态理论的三大关键支柱：**临界现象与软物质流体有效场论**、**孤立与驱动非平衡量子多体动力学**，以及**张量网络/第一性原理/实验探针的数值与实验接口**。此处常见的「伪懂」包括混淆静态与动态临界普适类、误以为所有周期驱动多体系统都能靠高频展开永久躲避热寂、把 DFT 的 Kohn-Sham 本征值直接当成真实准粒子激发谱、把 DMRG 在二维体系中遭遇的指数壁垒归咎于算法技巧而非纠缠面积律、以及在读解 ARPES/STM/量子振荡数据时忽略矩阵元效应与仪器展宽。

---

## 模块内部依赖图

```mermaid
flowchart LR
    CM3_1["CM3.1 临界现象的场论重整化"]
    CM3_2["CM3.2 量子多体热化与局域化"]
    CM3_3["CM3.3 Floquet 驱动与非平衡动力学"]
    CM3_4["CM3.4 软物质、活性物质与拓扑缺陷"]
    CM3_5["CM3.5 张量网络与变分多体方法"]
    CM3_6["CM3.6 第一性原理与强关联计算"]
    CM3_7["CM3.7 实验谱学与输运探针接口"]

    CM3_1 --> CM3_4
    CM3_1 --> CM3_3
    CM3_2 --> CM3_3
    CM3_2 --> CM3_5
    CM3_5 --> CM3_6
    CM3_6 --> CM3_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **CM3.1** | 经典与量子临界现象的场论重整化 | `[核心必通]` | `F1.4`, `F5.6`, `F9.6`, `F10.4`, `CM1.2`, `CM1.4`, `CM1.6`, `CM2.7` | `CM3.3`, `CM3.4`, `CM4.6`, `CM4.7`, `CM5.4`, `CM5.5` | 待测 | L3 |
| **CM3.2** | 孤立量子多体热化与局域化 | `[核心必通]` | `F5.4`, `CM1.7` | `CM3.3`, `CM3.5`, `CM4.6` | 待测 | L3 |
| **CM3.3** | 周期驱动（Floquet）与非平衡多体动力学 | `[分支拓展]` | `F5.3`, `CM1.2`, `CM1.4`, `CM2.1`, `CM2.2`, `CM3.1`, `CM3.2` | `CM3.7`, `CM4.2`, `QP5.2` | 待测 | L2 |
| **CM3.4** | 软物质、活性物质与拓扑缺陷流体力学 | `[分支拓展]` | `F1.1`, `CM3.1`, `CM6.7` | `CM5.3`, `CM5.5` | 待测 | L2 |
| **CM3.5** | 张量网络与变分多体数值方法 | `[核心必通]` | `CM1.5`, `CM1.6`, `CM2.3`, `CM2.4`, `CM2.5`, `CM2.7`, `CM3.2` | `CM3.6`, `CM4.6`, `CM5.6`, `QP4.7` | 待测 | L3 |
| **CM3.6** | 第一性原理电子结构与强关联计算 | `[跨界接口]` | `CM1.1`, `CM1.3`, `CM1.5`, `CM2.6`, `CM3.5` | `CM3.7`, `CM5.6` | 待测 | L2 |
| **CM3.7** | 凝聚态实验谱学与输运探针接口 | `[跨界接口]` | `CM1.1`, `CM1.2`, `CM1.3`, `CM2.1`, `CM2.2`, `CM2.4`, `CM2.6`, `CM2.7`, `CM3.3`, `CM3.6` | — | 待测 | L2 |

---

## 节点详细档案

### CM3.1 经典与量子临界现象的场论重整化
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `F5.6`, `F9.6`, `F10.4`, `CM1.2`, `CM1.4`, `CM1.6`, `CM2.7` | **解锁下游**：`CM3.3`, `CM3.4`, `CM4.6`, `CM4.7`, `CM5.4`, `CM5.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 标度假设（Scaling hypothesis）、临界指数 $(\alpha,\beta,\gamma,\delta,\nu,\eta)$ 与标度律/超标度律（Hyperscaling, $2-\alpha = d\nu$）、Ginzburg 判据与上临界维度 $d_c = 4$（对 $\phi^4$）及下临界维度（Mermin-Wagner 定理）
- Wilson 动量壳重整化群与 $\epsilon = 4-d$ 展开：$O(N)$ $\phi^4$ 矢量模型的一圈与两圈 Wilson-Fisher 不动点、相关/边缘/无关算符分类、场论 Callan-Symanzik 方程与反常维度 $\eta$；大 $N$ 展开（$O(N)$ 非线性 $\sigma$ 模型 $2+\epsilon$ 展开）
- 二维 Berezinskii-Kosterlitz-Thouless（BKT）拓扑相变：2D XY 模型中的自旋波准长程序与涡旋-反涡旋解绑（Vortex unbinding）、Kosterlitz-Thouless 耦合流方程（$dK^{-1}/dl \propto y^2$, $dy/dl = (2 - \pi K)y$）、超流刚度普适跳变 $\rho_s(T_{\text{BKT}}^-) / T_{\text{BKT}} = 2/\pi$ 与指数发散关联长度 $\xi \sim \exp(b/\sqrt{T-T_c})$
- 临界动力学与 Hohenberg-Halperin 动态普适类分类：Model A（非守恒序参量弛豫动力学，$z \approx 2$）、Model B（守恒序参量 Cahn-Hilliard 动力学，$z = 4 - \eta$）、Model E/F（超流）、Model H（液气临界流）与 Martin-Siggia-Rose-Janssen-De Dominicis（MSRJD）响应场路径积分
- 无序对临界现象的影响：Harris 判据（$d\nu > 2$ 时弱无序无关，如 3D XY；反之改变普适类或导致无限随机不动点 Infinite-Randomness Fixed Point）

#### 硬核自检判据
- **L2 判据**：给定系统的序参量维度 $N$、空间维度 $d$、对称性破缺方式及守恒律约束，能立即判断其静态普适类与 Hohenberg-Halperin 动态模型类别，并用 Harris 判据评估弱淬火无序是否相关。
- **L3 判据**：合上教材完成：（1）对 $O(N)$ $\phi^4$ 理论做 Wilson 动量壳（或 DimReg $\overline{\text{MS}}$）一圈 $\epsilon = 4-d$ 展开，求出 Wilson-Fisher 不动点 $u^*$ 与临界指数 $\nu = \frac{1}{2} + \frac{N+2}{4(N+8)}\epsilon + \mathcal{O}(\epsilon^2)$、$\eta = \mathcal{O}(\epsilon^2)$；（2）从 2D XY 模型通过 Villain 近似映射至二维库仑气体，推导 Kosterlitz-Thouless 流方程并证明临界点处普适刚度跳变 $K_R(T_c^-) = 2/\pi$；（3）写出 Model A 的 Langevin 方程并通过 MSRJD 泛函表述验证涨落-耗散对称性。
- **L4 判据**：能用 $2+\epsilon$ 维非线性 $\sigma$ 模型分析弱无序与多临界点（如双临界 vs 四临界竞争）的稳定性，以及结合现代共形自举（Conformal Bootstrap）对 3D Ising / $O(N)$ 临界指数的超高精度约束理解高阶 $\epsilon$ 展开的 Borel 求和。

#### 常见“伪懂陷阱”
1. **认为“所有连续相变都可以用 Landau 局域序参量与幂律关联长度发散描述”**：2D BKT 相变没有任何对称性自发破缺（所有温度下 $\langle e^{i\theta}\rangle = 0$），比热在 $T_{\text{BKT}}$ 处仅有光滑非临界峰，关联长度呈本性奇点发散而非幂律发散。
2. **以为相同的静态普适类必然有相同的动力学临界指数 $z$**：静态自由能完全相同的两个系统，若一个序参量守恒（如二元合金相分离，Model B）而另一个不守恒（如单轴磁体，Model A），其动态临界指数 $z$ 完全不同。
3. **在 $d > d_c = 4$ 时滥用超标度律（Hyperscaling）**：在 $d > 4$ 的高斯平均场区，四次耦合 $u$ 是危险无关变量（Dangerously irrelevant variable），控制有序相的磁化强度与自由能奇异部分，因此超标度关系 $2-\alpha = d\nu$ 失效。

#### 经典教材与综述锚点
- Kardar, *Statistical Physics of Fields*
- Goldenfeld, *Lectures on Phase Transitions and the Renormalization Group*
- Chaikin & Lubensky, *Principles of Condensed Matter Physics*, Ch. 5, 8–9
- Hohenberg & Halperin, *Theory of dynamic critical phenomena*, Reviews of Modern Physics (1977)
- Täuber, *Critical Dynamics: A Field Theory Approach to Equilibrium and Non-Equilibrium Scaling Behavior*

---

### CM3.2 孤立量子多体热化与局域化
- **分层**：`[核心必通]` | **前置依赖**：`F5.4`, `CM1.7` | **解锁下游**：`CM3.3`, `CM3.5`, `CM4.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 孤立量子系统的热化机制与本征态热化假说（Eigenstate Thermalization Hypothesis, ETH）：局域算符在本征态基底下的矩阵元结构 $O_{mn} = \mathcal{O}(\bar{E})\delta_{mn} + e^{-S(\bar{E})/2} f_O(\bar{E},\omega) R_{mn}$、对角系综与微正则系综的等价性、随机矩阵能级排斥（Level spacing ratio $\langle r \rangle$ 区分 GOE/GUE 与 Poisson 统计）
- 可积系统的热化失效与广义吉布斯系综（Generalized Gibbs Ensemble, GGE）：无穷多局域守恒律 $\rho_{\text{GGE}} \propto \exp(-\sum_k \lambda_k I_k)$、准粒子对传播与广义流体力学（Generalized Hydrodynamics, GHD）
- 多体局域化（Many-Body Localization, MBL）：强无序相互作用量子系统中的退热化、演生局域运动积分（l-bits / LIOMs, $\tilde{H} = \sum_i h_i \tau_i^z + \sum_{ij} J_{ij}\tau_i^z\tau_j^z + \dots$）、纠缠熵在量子淬火后的对数缓慢增长 $S(t) \propto \ln t$（区别于安德森局域化的 $S(t)\sim \text{const}$ 与热化相的弹道/扩散增长）、本征态纠缠面积律与激发态拓扑/对称破缺序（Localization-Protected Quantum Order）
- MBL 的稳定性争论：热雪崩不稳定性（De Roeck-Huveneers Thermal Avalanche mechanism）、稀有低无序热浴区在 $d \ge 2$ 及 $d=1$ 极长时间尺度的有限尺寸漂移（Prethermal MBL vs 严格热力学极限 MBL）
- 弱遍历性破缺（Weak Ergodicity Breaking）：量子多体疤痕（Quantum Many-Body Scars，如 PXP 里德堡原子链中的非热化周期复苏态与受限代数结构）与 Hilbert 空间碎裂（Hilbert Space Fragmentation，如偶极矩守恒系统中的 Krylov 子空间分解）

#### 硬核自检判据
- **L2 判据**：给定孤立多体系统的能级间距分布 $P(s)$、中能谱本征态纠缠熵 $S_E(L)$ 随子系统尺寸的标度以及局域不平衡度（Imbalance）的长时间演化，能立即辨别系统处于 ETH 热化相、MBL（或预热化 MBL）态、可积态还是存在量子多体疤痕。
- **L3 判据**：合上教材完成：（1）利用 ETH 矩阵元公式证明任意局域可观测量在长时间演化后弛豫至热力学微正则期望值，并推导出涨落-耗散定理在单个高激发能量本征态中的成立；（2）在 l-bit 有效哈密顿量下，严格计算初态直积态在指数衰减退相干耦合 $J_{ij} \sim J_0 e^{-|i-j|/\xi}$ 下的双体纠缠熵增长，导出 $S(t) \sim \xi \ln(J_0 t)$；（3）利用能级间距比 $r_n = \min(\delta_n,\delta_{n+1})/\max(\delta_n,\delta_{n+1})$ 推导泊松分布解析均值 $\langle r\rangle_{\text{Poisson}} = 2\ln 2 - 1 \approx 0.386$（对比 GOE $\approx 0.53$）。
- **L4 判据**：能推导 De Roeck-Huveneers 雪崩判据（热浴与远处自旋耦合的矩阵元衰减率 vs 热浴能级间距 $2^{-L_b}$），判断一维 MBL 的最小局域化长度阈值 $\xi_c = 1/\ln 2$ 并在数值对角化研究中识别有限尺寸效应。

#### 常见“伪懂陷阱”
1. **以为孤立纯态量子系统因为幺正演化保持总冯·诺依曼熵为零，所以不可能“热化”**：热化指的是任意有限空间子系统 $A$ 的约化密度矩阵 $\rho_A(t) = \text{Tr}_{\bar{A}}|\psi(t)\rangle\langle\psi(t)|$ 趋近于热态 $\rho_A^{\text{th}}$，全局信息被隐藏在高度非局域的多体纠缠中，与纯态幺正性完全兼容。
2. **混淆单粒子安德森局域化与多体局域化（MBL）的纠缠动力学**：安德森局域化无相互作用，淬火后纠缠熵在局域化长度内迅速饱和至常数；MBL 尽管禁止粒子与能量输运，但 l-bits 之间指数衰减的静态退相干耦合 $\tau_i^z \tau_j^z$ 仍会导致纠缠熵无界地对数增长 $S(t)\propto \ln t$。
3. **把量子多体疤痕（QMBS）误认为新的平衡态物相或整体遍历性破缺**：疤痕态在总希尔伯特空间中仅占测度为零的极少数非热本征态（大多为多项式数量），绝大多数初态仍然完全服从 ETH 热化，只有从特定特殊初态（如 $\mathbb{Z}_2$ Néel 态）出发才会观测到持续复苏。

#### 经典教材与综述锚点
- Nandkishore & Huse, *Many-Body Localization and Thermalization in Quantum Statistical Mechanics*, Annual Review of Condensed Matter Physics (2015)
- D'Alessio, Kafri, Polkovnikov & Rigol, *From quantum chaos and eigenstate thermalization to statistical mechanics and thermodynamics*, Advances in Physics (2016)
- Abanin, Altman, Bloch & Serbyn, *Colloquium: Many-body localization, thermalization, and entanglement*, Reviews of Modern Physics (2019)
- Serbyn, Abanin & Papić, *Quantum many-body scars and weak breaking of ergodicity*, Nature Physics (2021)

---

### CM3.3 周期驱动（Floquet）与非平衡多体动力学
- **分层**：`[分支拓展]` | **前置依赖**：`F5.3`, `CM1.2`, `CM1.4`, `CM2.1`, `CM2.2`, `CM3.1`, `CM3.2` | **解锁下游**：`CM3.7`, `CM4.2`, `QP5.2`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- Floquet 定理与周期驱动哈密顿量 $H(t+T)=H(t)$：单周期演化算符 $U(T) = \mathcal{T}\exp\left(-i\int_0^T H(t)dt\right) = e^{-i H_F T}$、准能量（Quasienergy）布里渊区 $[-\pi/T, \pi/T)$ 与高频 Magnus / Floquet-Magnus 展开
- Floquet 加热与预热化（Floquet Prethermalization）：通用孤立相互作用系统在周期驱动下因能量仅守恒模 $\hbar\Omega$ 最终趋向无穷温热寂（$\rho \propto \mathbb{I}$），但高频驱动（$\Omega \gg J_{\text{loc}}$）下加热速率受指数压低 $\Gamma \sim e^{-c\Omega/J_{\text{loc}}}$，呈现指数长的准稳态预热化平台
- 无静态类比的非平衡拓扑物相：Floquet 拓扑绝缘体（反常 Floquet 拓扑相：所有体能带陈数为零却在 $\pi$-准能隙存在鲁棒手征边缘态，由 2+1D 三维绕数 $W_3$ 表征；$0$ 与 $\pi$ Majorana 边缘模）
- 离散时间晶体（Discrete Time Crystals, DTC）：时间平移对称性自发破缺（次谐波刚性响应 $O(nT) \propto (-1)^n$ 对微扰鲁棒），通过 MBL（稳定本征态有序）、预热化或耗散开放环境阻止加热崩溃
- 非平衡场论与超快光控物态：Schwinger-Keldysh 闭合时间回路路径积分（推迟/超前/Keldysh 格林函数 $G^R, G^A, G^K$ 与量子动力学方程）、非平衡介观量子点输运（Meir-Wingreen 公式）、Floquet 工程（圆偏振光诱导石墨烯 Haldane 质量项）与泵浦-探测超快光致超导/电荷密度波熔化

#### 硬核自检判据
- **L2 判据**：面对一篇 Floquet 工程或超快光控论文，能迅速核查驱动频率 $\Omega$ 与局域相互作用能标 $J$、带宽 $W$ 的相对大小，评估是否存在多光子共振加热、预热化时间窗口是否足够长，以及所宣称的拓扑态是常规静态映射还是本征反常 Floquet 态。
- **L3 判据**：合上教材完成：（1）对受到圆偏振光矢量势 $\mathbf{A}(t)$ 照射的二维石墨烯 Dirac 哈密顿量做二阶高频 Magnus 展开，显式推导出光致时间反演破缺质量项 $\Delta_{\text{eff}} \propto \frac{(e v_F A_0)^2}{\hbar\Omega}\sigma_z$；（2）构造二维 Rudner-Lindner-Berg-Levin 四步格点交换驱动模型，证明其体态单周期演化为恒等算符（陈数为零）却在开边界出现单向手征边缘态；（3）在 Keldysh 回路上通过 Larkin-Ovchinnikov 旋转写出 $(G^R, G^A, G^K)$ 矩阵结构，并验证热平衡态下 $G^K(\omega) = \tanh(\frac{\beta\omega}{2})(G^R - G^A)$（费米子 FDT）。
- **L4 判据**：能用 Keldysh 路径积分推导非线性驱动-耗散系统（如驱动-耗散玻色气体或激子极化激元凝聚体）的有效非平衡临界动作，或使用 Floquet 散射矩阵处理连接冷热电极的周期驱动拓扑泵浦输运。

#### 常见“伪懂陷阱”
1. **把截断到有限阶的高频 Magnus 有效哈密顿量当成严格守恒的平衡哈密顿量**：对相互作用多体系统，Magnus 级数是渐近发散级数而非收敛级数（截断最优阶 $n_* \sim \Omega/J_{\text{loc}}$）；忽略高阶发散尾巴会错误地以为系统永不加热。
2. **认为在周期驱动拓扑系统中只需计算各 Floquet 准能带的陈数就能确定边缘态数目**：由于准能量具有周期性，能量流可以绕过 $\pi/T$ 能隙边界，陈数只决定两个能隙边缘态数目之差（$C = n_{\text{edge}}^{(0)} - n_{\text{edge}}^{(\pi)}$），完全可能出现所有能带陈数为零但 $0$ 和 $\pi$ 能隙各有一条手征边缘态的反常相。
3. **把所有周期驱动下的次谐波振荡（如经典非线性参量共振）都称为离散时间晶体**：真正的 DTC 是多体刚性物相，必须在热力学极限下保持长程时空关联、对驱动协议微扰保持严格周期锁频，且不能在短时间内加热至无特征无穷温态。

#### 经典教材与综述锚点
- Kamenev, *Field Theory of Non-Equilibrium Systems*
- Altland & Simons, *Condensed Matter Field Theory*, Ch. 10 (Keldysh field theory)
- Oka & Kitamura, *Floquet Engineering of Quantum Materials*, Annual Review of Condensed Matter Physics (2019)
- Else, Monroe, Nayak & Yao, *Discrete Time Crystals*, Annual Review of Condensed Matter Physics (2020)
- Harper, Roy, Rudner & Sondhi, *Topology and Broken Symmetry in Floquet Systems*, Annual Review of Condensed Matter Physics (2020)

---

### CM3.4 软物质、活性物质与拓扑缺陷流体力学
- **分层**：`[分支拓展]` | **前置依赖**：`F1.1`, `CM3.1`, `CM6.7` | **解锁下游**：`CM5.3`, `CM5.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 连续介质弹性与液晶序参量：向列相（Nematic）无头指向矢 $\mathbf{n} \equiv -\mathbf{n}$ 与对称无迹张量序参量 $Q_{ij} = S(n_i n_j - \frac{1}{d}\delta_{ij})$、Frank 自由能（展曲 Splay、扭曲 Twist、弯曲 Bend 弹性模量）、近晶相（Smectic）的 Landau-Peierls 不稳定性与超导-近晶 A 相 de Gennes 类比
- 拓扑缺陷的同伦群分类（Mermin 分类框架）：序参量流形 $\mathcal{M} = G/H$ 的同伦群 $\pi_k(\mathcal{M})$ 分类（$d=2$ 涡旋/向错 $\pi_1(\mathbb{RP}^1)=\mathbb{Z}$ 半整数拓扑荷 $\pm 1/2$、$d=3$ 向错线 $\pi_1(\mathbb{RP}^2)=\mathbb{Z}_2$ 与刺猬点缺陷 $\pi_2(\mathbb{RP}^2)=\mathbb{Z}$、非阿贝尔基本群 $\pi_1$ 下的缺陷线不可交换缠结）
- 经典与量子流体的有效场论与广义流体力学：Navier-Stokes 方程与低雷诺数 Stokes 流（Purcell 扇贝定理）、不可压缩湍流与 Kolmogorov $k^{-5/3}$ 能量级串、奇粘度（Odd/Hall viscosity，破缺时间反演与宇称时的无耗散黏度张量）
- 活性物质（Active Matter）的非平衡相变：局域能量注入破坏精细平衡（Detailed balance）、Toner-Tu 植群（Flocking）流体力学（二维中突破 Mermin-Wagner 定理实现真正的长程取向有序）、运动诱导相分离（MIPS，无吸引相互作用的纯排斥自驱动粒子相分离）与活性向列相（Active Nematics）中的 $+1/2$ 拓扑缺陷自驱动湍流
- 非互易相变（Non-Reciprocal Phase Transitions）：多组分非互易耦合打破作用力与反作用力对称性，在有效动力学矩阵中产生奇异点（Exceptional Points, EP），导致超越平衡态 Landau 分类的时空追逐手征相（Chiral/Time-crystalline phases）

#### 硬核自检判据
- **L2 判据**：给定任意对称性破缺模式 $G \to H$，能算出其序参量流形 $\mathcal{M}=G/H$ 的低阶同伦群 $\pi_0, \pi_1, \pi_2$ 并判断系统允许的畴壁、涡旋/向错线、磁单极子或斯格明子类型；能说明为何 2D 活性向列相中 $+1/2$ 彗星状向错能自推进而 $-1/2$ 三叶状向错仅被动扩散。
- **L3 判据**：合上教材完成：（1）推导 2D 液晶中两个拓扑荷 $q_1, q_2$ 的向错在对数弹性势下的库仑型相互作用力 $F \propto \frac{2\pi K q_1 q_2}{r}$；（2）用同伦群正合序列计算三维双轴向列相（Biaxial nematic, $\mathcal{M} = SO(3)/D_2 \cong SU(2)/Q_8$）的 $\pi_1(\mathcal{M}) = Q_8$（四元数群），解释两条非交换向错线交叉时为何必然拖出一条第三类向错线；（3）从线性化 Stokes 方程推导二维活性向列相长波弯曲/展曲不稳定性（Simha-Ramaswamy 不稳定性：无论活性多弱，伸展型或收缩型活性向列态在大尺度上均失稳）。
- **L4 判据**：能用动态 RG 分析 Toner-Tu 方程组中的非线性对流项如何抑制二维长波 Goldstone 涨落从而稳定长程极性有序，或构建破缺精细平衡的活性 Model B+ 场论计算非平衡有效界面张力（负界面张力与微相分离）。

#### 常见“伪懂陷阱”
1. **把液晶的指向矢 $\mathbf{n}$ 当成普通极性矢量 $\mathbf{v}$ 处理**：由于头尾等价性 $\mathbf{n} \equiv -\mathbf{n}$，向列相流形是 $\mathbb{RP}^{d-1}$ 而非 $S^{d-1}$，因此允许半整数荷 $\pm 1/2$ 向错，且在三维中整数荷 $+1$ 线缺陷可以通过向第三维逃逸（Escape into the third dimension）连续退化为无奇点构型。
2. **用平衡态 Mermin-Wagner 定理否定二维活性植群（Flocking）的长程有序**：Mermin-Wagner 定理依赖热平衡吉布斯分布与静态自由能极小化；活性植群中粒子沿极化方向自推进导致的非平衡信息传播（对流耦合），使二维横向涨落标度被彻底重整化，允许真实长程有序。
3. **认为流体中的奇粘度（Odd viscosity）像剪切粘度一样产生熵增与能量耗散**：奇粘度张量在指标交换下反对称（$\eta^o_{ijkl} = -\eta^o_{klij}$），其对应应力与应变率正交，做功严格为零（纯色散、无耗散），类似于霍尔电导之于欧姆电导。

#### 经典教材与综述锚点
- Chaikin & Lubensky, *Principles of Condensed Matter Physics*, Ch. 6, 8–10
- Mermin, *The topological theory of defects in ordered media*, Reviews of Modern Physics (1979)
- de Gennes & Prost, *The Physics of Liquid Crystals*
- Marchetti, Joanny, Ramaswamy, Liverpool, Prost, Rao & Simha, *Hydrodynamics of soft active matter*, Reviews of Modern Physics (2013)
- Fruchart, Hanai, Littlewood & Vitelli, *Non-reciprocal phase transitions*, Nature (2021)

---

### CM3.5 张量网络与变分多体数值方法
- **分层**：`[核心必通]` | **前置依赖**：`CM1.5`, `CM1.6`, `CM2.3`, `CM2.4`, `CM2.5`, `CM2.7`, `CM3.2` | **解锁下游**：`CM3.6`, `CM4.6`, `CM5.6`, `QP4.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 量子多体纠缠与物理角角落（Physical corner of Hilbert space）：有能隙局域哈密顿量基态的纠缠面积律（Area law, $S(A) \sim |\partial A|$，Hastings 1D 严格证明）、1D 临界态的对数修正（Calabrese-Cardy 公式 $S = \frac{c}{3}\ln L + \text{const}$）与纠缠谱（Li-Haldane 纠缠谱与边界物理谱对应）
- 矩阵乘积态（MPS）与密度矩阵重整化群（DMRG）：正则形式（Left/Right/Mixed Canonical Form）、奇异值分解（SVD）与施密特截断误差、矩阵乘积算符（MPO）构造、有限与无限系统 DMRG（iDMRG）及量子数对称性块对角化
- 一维实时演化与有限温算法：TEBD（Trotter-Suzuki 演化）、TDVP（含时变分原理，切空间投影保持能量守恒）与有限温纯化（Purification / METTS）
- 高维与标度不变张量网络：投影纠缠对态（PEPS / iPEPS，二维面积律、边界 MPS / 角转移矩阵重整化群 CTMRG 收缩近似、无符号问题处理阻挫磁性与掺杂 $t$-$J$ 模型）、多尺度纠缠重整化拟设（MERA，编码 1D 临界 CFT 标度维数与全息 AdS 几何类比）与张量重整化群（TRG / TNR）
- 神经量子态（Neural Quantum States, NQS）与变分蒙特卡洛（VMC）：限制玻尔兹曼机（RBM）、前馈/Transformer/图神经网络波函数、随机重构（Stochastic Reconfiguration, SR / 自然梯度优化）与费米子反对称性构造（Backflow / Pfaffian / Slater-Jastrow 神经网络）

#### 硬核自检判据
- **L2 判据**：看到一篇利用 DMRG、iPEPS 或 NQS 研究强关联相图的数值论文时，能立刻核查关键收敛判据：键维度 $D$（或 $\chi$）的截断误差（Discarded weight）、准一维圆柱宽度 $L_y$ 对面积律键维度需求的指数瓶颈（$D \sim e^{\alpha L_y}$）、以及是否做到了关联长度 $\xi(\chi)$ 标度外推。
- **L3 判据**：合上教材完成：（1）将 AKLT 态或 GHZ 态写成精确 MPS 形式，将其化为混合正则形式并计算转移矩阵本征值与关联长度 $\xi = -1/\ln|\lambda_2/\lambda_1|$；（2）构造 1D 横场 Ising 或海森堡模型的紧凑 MPO（给出 $3\times 3$ 或 $5\times 5$ 算符矩阵），并推导双格点 DMRG 局部有效哈密顿量本征值问题及 SVD 截断步骤；（3）推导 VMC 中能量梯度（局部能量协方差 $\partial_\theta E = 2\text{Re}\langle (E_{\text{loc}} - \langle E\rangle) O_\theta^*\rangle$）以及随机重构（SR）量子几何张量（Fubini-Study metric）更新公式。
- **L4 判据**：能独立编写（或深度改造）带 $U(1)$ 守恒对称性的 DMRG/TEBD/TDVP 求解器计算 1D/准 1D 强关联模型的基态相图、中心荷 $c$ 与纠缠谱拓扑简并；能辨析 iPEPS 中非单射张量（$G$-injectivity / MPO-injectivity）如何直接编码二维拓扑序与任意子扇区。

#### 常见“伪懂陷阱”
1. **认为 DMRG 可以无缝扩展到二维大尺寸体系**：DMRG 本质上是 1D MPS 变分法；把 2D 圆柱蛇形拉直成 1D 链后，切口纠缠熵随圆柱周长线性增长（$S \propto L_y$），所需键维度随周长指数爆炸（$D \sim e^{\alpha L_y}$），这是面积律的物理必然，而非算法实现不够快。
2. **用 TEBD 跑长时间全局淬火动力学却误以为误差仅来自 Trotter 步长**：在热化体系中，全局淬火后纠缠熵随时间线性增长（$S(t) \propto v_E t$），MPS 所需键维度随时间指数增长，很快撞上“纠缠壁垒（Entanglement barrier）”导致截断误差彻底失控。
3. **只看 DMRG 基态能量的绝对值收敛就宣称相图完全收敛**：在强阻挫或竞争相（如条纹相 vs 超导相、自旋液体 vs VBS）中，多个局域极小态的能量差可能低至 $10^{-4} J$ 量级，必须结合截断权重外推（$\epsilon \to 0$）、不同初态/边界条件检验以及多体序参量/纠缠谱交叉验证。

#### 经典教材与综述锚点
- Schollwöck, *The density-matrix renormalization group in the age of matrix product states*, Annals of Physics (2011)
- Orús, *A practical introduction to tensor networks: Matrix product states and projected entangled pair states*, Annals of Physics (2014)
- Cirac, Pérez-García, Schuch & Verstraete, *Matrix product states and projected entangled pair states: Concepts, symmetries, theorems*, Reviews of Modern Physics (2021)
- Becca & Sorella, *Quantum Monte Carlo Approaches for Correlated Systems*
- Carleo & Troyer, *Solving the quantum many-body problem with artificial neural networks*, Science (2017)

---

### CM3.6 第一性原理电子结构与强关联计算
- **分层**：`[跨界接口]` | **前置依赖**：`CM1.1`, `CM1.3`, `CM1.5`, `CM2.6`, `CM3.5` | **解锁下游**：`CM3.7`, `CM5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 密度泛函理论（Density Functional Theory, DFT）：Hohenberg-Kohn 存在性与变分定理、Kohn-Sham 辅助无相互作用映射、交换关联泛函阶梯（Jacob's ladder: LDA、GGA/PBE、meta-GGA/SCAN、杂化泛函 HSE）、赝势/PAW 与平面波基组、DFT+U 静态关联修正与 Wannier90 下折叠（Downfolding）构造紧束缚低能模型
- 超越基态 DFT 的多体微扰理论：Hedin 方程组与 $GW$ 近似（$G_0 W_0$ vs 自洽 $GW$）修正半导体/绝缘体准粒子带隙低估问题，以及求解激子束缚态与光学吸收谱的 Bethe-Salpeter 方程（BSE）
- 动力学平均场理论（Dynamical Mean-Field Theory, DMFT）：无穷空间维度（$d\to\infty$）标度 $t \to t^*/\sqrt{2d}$ 下自能纯局域化 $\Sigma(\mathbf{k},i\omega_n) \to \Sigma(i\omega_n)$、晶格 Hubbard 模型严格映射为自洽量子杂质模型（Quantum Impurity Model）、Mott 相变的三峰谱结构（上下 Hubbard 带 + 费米面 Kondo 准粒子峰）与 DFT+DMFT 真实材料强关联框架；团簇推广（CDMFT / DCA）捕获短程空间关联
- 量子蒙特卡洛（Quantum Monte Carlo, QMC）家族与费米子符号问题（Sign Problem）：世界线/随机级数展开（SSE，高效求解无阻挫自旋与玻色模型）、行列式量子蒙特卡洛（DQMC）与连续时间杂质求解器（CT-QMC, CT-HYB）、费米子符号问题（平均符号 $\langle \text{sign}\rangle \sim e^{-\beta V \Delta f}$ 导致指数复杂度，以及无符号问题对称性判据）
- 从虚时数据提取实频谱函数：解析延拓的病态反问题（最大熵方法 MaxEnt、Nevanlinna 解析延拓与 Padé 近似）及其系统不确定度识别

#### 硬核自检判据
- **L2 判据**：面对一篇材料计算或强关联数值文章，能清晰说出 DFT、$GW$、DFT+U 与 DFT+DMFT 各自能算什么、绝对不能算什么（例如为何纯 PBE 会把 Mott 绝缘体算成金属、为何 DFT+U 只能靠人为长程磁有序打开能隙而无法描述顺磁 Mott 绝缘体与动态质量重整化）。
- **L3 判据**：合上教材完成：（1）证明 Hohenberg-Kohn 第一定理（反证法证明基态电子密度唯一决定外势至多差一常数）并导出 Kohn-Sham 方程中交换关联势 $v_{\text{xc}}(\mathbf{r}) = \delta E_{\text{xc}}[n]/\delta n(\mathbf{r})$；（2）写出单带 Hubbard 模型的 DMFT 自洽闭环（晶格格林函数 $G_{\text{loc}}(i\omega_n) = \int d\varepsilon\,\frac{D(\varepsilon)}{i\omega_n + \mu - \varepsilon - \Sigma(i\omega_n)}$ 与 Weiss 场 $\mathcal{G}_0^{-1} = G_{\text{loc}}^{-1} + \Sigma$），并在 Bethe 晶格上简化自洽条件为 $\mathcal{G}_0^{-1}(i\omega_n) = i\omega_n + \mu - t^2 G_{\text{loc}}(i\omega_n)$；（3）解释为何在半满单带排斥 Hubbard 模型的二分晶格（Bipartite lattice）上 DQMC 通过粒子-空穴对称性实现无符号问题，而一旦掺杂或加入次近邻跃迁 $t'$ 符号问题即刻出现。
- **L4 判据**：能设计从 DFT 能带经 Wannier90 与约束 RPA（cRPA）提取有效局域库仑参数 $(U, J)$、再输入 DFT+DMFT（处理双重计数修正 Double Counting correction）的端到端强关联材料预测工作流，并识别解析延拓人工展宽带来的假峰。

#### 常见“伪懂陷阱”
1. **把 Kohn-Sham 本征值直接当成真实电子的准粒子激发能量**：Hohenberg-Kohn 定理只保证基态总能量与基态密度精确；即使拥有“上帝赐予的精确交换关联泛函”，Kohn-Sham 能隙与真实准粒子带隙之间依然相差一个非零的导数不连续项（Derivative discontinuity $\Delta_{\text{xc}}$）。
2. **以为 DFT+DMFT 已经完全解决了所有强关联问题**：单格点 DMFT 忽略自能的动量依赖 $\Sigma(\mathbf{k},\omega) \approx \Sigma(\omega)$，因此无法描述由非局域短程反铁磁涨落主导的二维铜基赝能隙（Pseudogap）、$d$-波超导配对以及低温强二维临界涨落，必须诉诸团簇 DMFT 或图论扩展（D$\Gamma$A / Dual Fermions）。
3. **把 QMC 虚时格林函数经 MaxEnt 解析延拓出来的实频谱函数细节当成硬事实**：反拉普拉斯变换是严重指数病态的反问题，高频双峰结构、精细赝能隙深度和低频尖峰宽度对先验模型和噪声高度敏感，严肃结论应优先在虚时/松原频域直接比对。

#### 经典教材与综述锚点
- Martin, *Electronic Structure: Basic Theory and Practical Methods*
- Georges, Kotliar, Krauth & Rozenberg, *Dynamical mean-field theory of strongly correlated fermion systems and the limit of infinite dimensions*, Reviews of Modern Physics (1996)
- Kotliar et al., *Electronic structure calculations with dynamical mean-field theory*, Reviews of Modern Physics (2006)
- Onida, Reining & Rubio, *Electronic excitations: density-functional versus many-body Green's-function approaches*, Reviews of Modern Physics (2002)
- Troyer & Wiese, *Computational Complexity and Fundamental Limitations to Fermionic Quantum Monte Carlo Simulations*, Physical Review Letters (2005)

---

### CM3.7 凝聚态实验谱学与输运探针接口
- **分层**：`[跨界接口]` | **前置依赖**：`CM1.1`, `CM1.2`, `CM1.3`, `CM2.1`, `CM2.2`, `CM2.4`, `CM2.6`, `CM2.7`, `CM3.3`, `CM3.6` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 角分辨光电子能谱（ARPES）：突现近似（Sudden approximation）下光电流强度 $I(\mathbf{k},\omega) \propto |M_{fi}^{\mathbf{k}}|^2 f(\omega) A(\mathbf{k},\omega)$、费米面测绘、自能实部（色散扭折 Kink）与虚部（动量分布曲线 MDC 线宽）的直接提取、表面拓扑 Dirac 锥与费米弧观测、自旋分辨 ARPES 与时间分辨 tr-ARPES
- 扫描隧道显微镜与隧道谱（STM/STS）：Tersoff-Hamann 近似下微分电导 $dI/dV(\mathbf{r}, V) \propto \text{LDOS}(\mathbf{r}, eV)$、准粒子干涉（QPI）傅里叶变换反演费米面散射波矢与超导能隙符号（相敏散射对比磁性/非磁性杂质）、超导涡旋核态与零偏压电导峰（ZBCP）甄别（Majorana 零模 vs 平庸 Andreev 束缚态）
- 散射谱学探针：非弹性中子散射（INS）直测磁动力学结构因子 $S^{\alpha\beta}(\mathbf{q},\omega)$（区分尖锐磁振子色散、自旋子连续谱与磁性共振模）；共振非弹性 X 射线散射（RIXS，探测高能电荷、轨道、声子与双磁振子/顺磁振子激发）与非弹性电子散射（EELS）
- 强磁场量子振荡（de Haas-van Alphen, dHvA 与 Shubnikov-de Haas, SdH）：Onsager 关系 $F = \frac{\hbar}{2\pi e} A_{\text{ext}}$ 精确测定极值费米面截面积、Lifshitz-Kosevich（LK）公式提取回旋有效质量 $m^*$ 与 Dingle 散射温度、Landau 扇形图截距提取 Berry 相位（$\pi$ vs $0$）及非传统振荡（绝缘体中的量子振荡与磁击穿）
- 输运、热输运与局部磁学测量读解：四端子与霍尔棒（Hall bar）几何消除接触电阻、反常霍尔与平面霍尔效应、能斯特效应（Nernst effect）与热霍尔电导 $\kappa_{xy}$（探测中性准粒子如声子/自旋子/Majorana 边缘态）、Wiedemann-Franz 定律（$L = \kappa/(\sigma T) = L_0 = \frac{\pi^2}{3}(k_B/e)^2$）作为费米液体准粒子完整性的试金石

#### 硬核自检判据
- **L2 判据**：拿到一篇顶刊凝聚态实验论文（包含 ARPES 谱图、STM QPI 图、INS 切片或量子振荡 FFT 谱与输运曲线），能迅速写出各物理量与理论多体格林函数/关联函数的精确对应关系，并主动排查核心实验伪影（矩阵元选择定则、表面极性重构、量子振荡相位误读、接触电阻混叠）。
- **L3 判据**：合上教材完成：（1）从单粒子谱函数 $A(\mathbf{k},\omega)$ 出发，在自能仅弱依赖动量假设下推导 ARPES 固定能量切片（MDC）呈洛伦兹峰、其半高宽（FWHM）满足 $\Delta k = -2\text{Im}\Sigma(\omega) / v_F^0$，并说明如何从能量分布曲线（EDC）和 MDC 联合反演 $\text{Re}\Sigma$ 与 $\text{Im}\Sigma$；（2）利用 Onsager 量子化公式和 Lifshitz-Kosevich 温度衰减因子 $R_T = \frac{\chi}{\sinh\chi}$（$\chi = \frac{2\pi^2 k_B T m^*}{\hbar e B}$），手推如何从不同温度下振荡幅值拟合回旋有效质量 $m^*$；（3）解释为何在超导涡旋核或半导体纳米线末端观测到零偏压电导峰（ZBCP）本身**不足以**证明存在 Majorana 零模，并列出必要的辅助检验（量子化高度 $2e^2/h$、体能隙闭合重开信号、非局域关联输运）。
- **L4 判据**：能把理论计算出的格林函数或动力学磁化率直接转化为可与实验定量对比的模拟探针信号（计入光电子矩阵元偶极选择定则、分辨率卷积、中子磁形状因子与极化因子 $(\delta_{\alpha\beta} - \hat{q}_\alpha\hat{q}_\beta)$），并与实验组协作设计能证伪竞争理论模型的关键判别实验。

#### 常见“伪懂陷阱”
1. **把 ARPES 观测到的“能带缺失”或“费米弧断裂”直接当成本征谱权重为零**：由于光电发射矩阵元 $|M_{fi}^{\mathbf{k}}|^2$ 强烈依赖光子偏振、轨道对称性与入射几何，某些对称面内的能带会被偶极选择定则完全熄灭；必须变换光偏振与光子能量确认。
2. **在低温量子振荡中仅凭单次线性外推朗道能级指数图（Landau fan diagram）截距就断言测到了 $\pi$ Berry 相位**：在低磁场多频混合、Zeeman 劈裂、非抛物线能带或化学势随磁场振荡时，盲目拟合高位朗道指数的截距极易产生 $\pm 0.5$ 的假象偏移。
3. **看到 STM 的 $dI/dV$ 曲线在零偏压有尖峰就直接宣称发现了拓扑 Majorana 零模**：无序诱发的平庸 Andreev 束缚态（ABS）、Kondo 共振以及弱连接中的非拓扑局域态都可以在零偏压附近产生尖锐电导峰甚至伪平台。
4. **误以为 ARPES 测的是纯体相电子结构且 $k_z$ 严格守恒**：常规紫外 ARPES 的电子逃逸深度仅约 $5\text{–}10\,\text{\AA}$，对表面重构与表面态极度敏感；垂直表面动量 $k_z$ 因平移对称性破缺并不守恒，只能依赖内势（Inner potential $V_0$）近似与变光子能量扫描估算。

#### 经典教材与综述锚点
- Damascelli, Hussain & Shen, *Angle-resolved photoemission studies of the cuprate superconductors*, Reviews of Modern Physics (2003)
- Sobota, He & Shen, *Angle-resolved photoemission studies of quantum materials*, Reviews of Modern Physics (2021)
- Fischer, Kugler, Maggio-Aprile, Berthod & Renner, *Scanning tunneling spectroscopy of high-temperature superconductors*, Reviews of Modern Physics (2007)
- Shoenberg, *Magnetic Oscillations in Metals*
- Squires, *Introduction to the Theory of Thermal Neutron Scattering*
- Ament, van Veenendaal, Devereaux, Hill & van den Brink, *Resonant inelastic x-ray scattering studies of elementary excitations*, Reviews of Modern Physics (2011)
