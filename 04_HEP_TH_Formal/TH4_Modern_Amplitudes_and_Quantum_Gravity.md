---
module: "TH4"
domain: "04_HEP_TH_Formal"
title: 现代散射振幅与量子引力前沿
node_count: 6
core_count: 2
branch_count: 2
interface_count: 2
tags:
  - hep-th
  - amplitudes
  - double-copy
  - celestial-holography
  - quantum-gravity
  - gravitational-waves
---

# TH4 · 现代散射振幅与量子引力前沿（Modern Amplitudes & Quantum Gravity）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块聚焦当代理论物理最具活力的交叉前沿：以**在壳散射振幅（Double Copy、正几何与天球全息）**重构规范场论与引力的深层结构，以**引力有效场论（EFT）**严格划定低能量子引力的可计算领地，并设两个关键 `[跨界接口]`——将量子散射振幅直接推进至**双黑洞经典引力波高精度波形（KMOC / PM 展开）**，以及全景对比**非微扰量子引力路径（欧氏虫洞、JT/SYK 模型、圈量子引力与渐近安全）**。

---

## 模块内部依赖图

```mermaid
flowchart LR
    TH4_1["TH4.1 在壳振幅进阶与双拷贝"]
    TH4_2["TH4.2 正格拉斯曼与 Amplituhedron"]
    TH4_3["TH4.3 渐近对称性与天球全息"]
    TH4_4["TH4.4 引力作为低能有效场论"]
    TH4_5["TH4.5 振幅到双黑洞引力波"]
    TH4_6["TH4.6 非微扰量子引力路径综述"]

    TH4_1 --> TH4_2
    TH4_1 --> TH4_3
    TH4_1 --> TH4_4
    TH4_1 --> TH4_5
    TH4_3 --> TH4_5
    TH4_4 --> TH4_5
    TH4_4 --> TH4_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **TH4.1** | 在壳振幅进阶与双拷贝（BCJ / KLT / Double Copy） | `[核心必通]` | `F1.8`, `QCD2.1`, `QCD2.2`, `TH3.1` | `TH4.2`, `TH4.3`, `TH4.4`, `TH4.5`, `TH5.6`, `TH6.2` | 待测 | L3 |
| **TH4.2** | 振幅几何化：正格拉斯曼与 Amplituhedron | `[分支拓展]` | `QCD2.1`, `TH2.6`, `TH4.1` | `TH5.6` | 待测 | L2 |
| **TH4.3** | 渐近对称性、记忆效应与天球全息 | `[分支拓展]` | `F1.5`, `TH1.4`, `TH2.1`, `TH4.1` | `TH4.5`, `TH6.2` | 待测 | L2 |
| **TH4.4** | 引力作为低能有效场论（Quantum Gravity EFT） | `[核心必通]` | `F1.4`, `QCD3.1`, `TH2.7`, `TH3.6`, `TH4.1` | `TH4.5`, `TH4.6`, `TH6.6` | 待测 | L3 |
| **TH4.5** | 从散射振幅到经典双黑洞引力波（KMOC / PM） | `[跨界接口]` | `F3.2`, `QCD2.2`, `TH4.1`, `TH4.3`, `TH4.4` | `COS4.2` | 待测 | L2 |
| **TH4.6** | 非微扰量子引力路径综述（虫洞、JT/SYK、LQG/AS） | `[跨界接口]` | `F3.3`, `TH1.2`, `TH1.6`, `TH1.7`, `TH3.4`, `TH3.7`, `TH4.4` | `TH6.3` | 待测 | L2 |

---

## 节点详细档案

### TH4.1 在壳振幅进阶与双拷贝（BCJ / KLT / Double Copy）
- **分层**：`[核心必通]` | **前置依赖**：`F1.8`, `QCD2.1`, `QCD2.2`, `TH3.1` | **解锁下游**：`TH4.2`, `TH4.3`, `TH4.4`, `TH4.5`, `TH5.6`, `TH6.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 从四维三点在壳运动学与 Little Group 标度唯一锁定无质量高自旋相互作用（Benincasa-Cachazo 检验），重新导出杨-米尔斯（雅可比恒等式）与爱因斯坦引力（等效原理）的必然性，以及四点 BCFW 递推对高自旋（$s > 2$）无质量粒子的禁戒
- Kawai-Lewellen-Tye（KLT）关系：源于闭弦与开弦树图振幅单值分解（`TH3.1`），在场论 $\alpha' \to 0$ 极限下将引力树图振幅写为两份色序杨-米尔斯振幅的运动学核乘积（如 $M_4^{\text{tree}} = -i s_{12} A_4[1234] A_4[1243]$）
- Bern-Carrasco-Johansson（BCJ）运动学-色对偶（Color-Kinematics Duality）：在三次图展开 $\mathcal{A}_n = \sum_i \frac{c_i n_i}{D_i}$ 中，令运动学分子满足与色因子雅可比恒等式同构的代数关系 $c_i + c_j + c_k = 0 \implies n_i + n_j + n_k = 0$，并导出色序振幅之间的 KK 与 BCJ 线性关系（将 $n$ 点独立基底缩减至 $(n-3)!$ 个）
- 双拷贝构造（Double Copy）：将 $c_i \to \tilde{n}_i$ 直接从规范理论构造引力振幅 $\mathcal{M}_n = \sum_i \frac{n_i \tilde{n}_i}{D_i}$；广泛扩展至超引力（$\mathcal{N}=8$ SUGRA $= (\mathcal{N}=4\text{ SYM})^2$）、带质量物质场、双向标量（Bi-adjoint Scalar）第零拷贝及经典解双拷贝（Kerr-Schild / Weyl Double Copy）
- 高圈双拷贝与广义幺正性：利用 BCJ 分子在四圈/五圈检验 $\mathcal{N}=8$ 超引力的意外紫外抵消（Enhanced UV Cancellations）

#### 硬核自检判据
- **L2 判据**：能立刻解释为何“$\text{Gravity} = (\text{Yang-Mills})^2$”并非在拉格朗日量层面显而易见，而是在壳振幅与三次图分子层面大放异彩；能指出两个纯杨-米尔斯理论的双拷贝得到的并非纯爱因斯坦引力，而是**引力子 + 伸缩子 + 反对称 $B_{\mu\nu}$ 场（$\mathcal{N}=0$ 超引力）**，并说明在圈图中如何通过鬼场或投影剔除多余的伸缩子与轴子自由度。
- **L3 判据**：合上书用旋量螺旋度记号与 Little Group 标度写出 $M_3(1^{--}, 2^{--}, 3^{++}) = [A_3(1^-, 2^-, 3^+)]^2$；利用四点 $s,t,u$ 通道三次图显式验证 4-胶子振幅的 BCJ 关系 $s A_4[1234] = u A_4[1342]$，并通过 KLT 关系导出四引力子树图 MHV 振幅 $M_4(1^{--}, 2^{--}, 3^{++}, 4^{++})$。
- **L4 判据**：能构造单圈或两圈四点 $\mathcal{N}=4$ SYM 与 $\mathcal{N}=8$ SUGRA 的 BCJ 满足被积函数，或在含大质量标量/自旋粒子的双拷贝中识别用于双黑洞散射的物质耦合引力子振幅。

#### 常见“伪懂陷阱”
1. **认为任意规范固定的费曼图分子自动满足 BCJ 运动学雅可比恒等式**：标准费曼规范给出的分子 $n_i$ 通常**不满足** $n_s + n_t + n_u = 0$，必须通过非平凡的广义规范变换（Generalized Gauge Transformations，$n_i \to n_i + \Delta_i$ 且 $\sum_i c_i \Delta_i / D_i = 0$）才能找到满足 BCJ 对偶的表示；在高圈多腿下甚至是否总存在局域 BCJ 表示仍是活跃研究课题。
2. **忘记双拷贝的“多余无质量态”问题**：纯胶子 $\otimes$ 纯胶子的无质量螺旋度直积是 $(+1,-1) \otimes (+1,-1) = (+2,-2) \oplus (0,0)$，包含伸缩子（Dilaton）和轴子（Axion/$B_{\mu\nu}$）；在树图纯引力子散射中它们恰好不传播（因伸缩子/轴子耦合到偶数个引力子），但在**带大质量物质线或圈图**中它们会在内线传播，必须显式投影扣除才能得到纯爱因斯坦引力！

#### 经典教材与综述锚点
- Elvang & Huang, *Scattering Amplitudes in Gauge Theory and Gravity*, Ch. 2, Ch. 6 & Ch. 12
- Bern, Carrasco, Chiodaroli, Johansson, Roiban, *The Duality Between Color and Kinematics and its Applications*, J. Phys. A 57 (2024)
- Adamo, Carrasco, Carrillo-González, Chiodaroli, Elvang, Johansson, O'Connell, Roiban, Schlotterer, *Snowmass White Paper: The Double Copy and its Applications*

---

### TH4.2 振幅几何化：正格拉斯曼与 Amplituhedron
- **分层**：`[分支拓展]` | **前置依赖**：`QCD2.1`, `TH2.6`, `TH4.1` | **解锁下游**：`TH5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 平面 $\mathcal{N}=4$ SYM 的隐含对称性：对偶共形对称性（Dual Conformal Symmetry）、区域坐标（Region Momenta $x_i - x_{i+1} = p_i$）与无穷维杨代数（Yangian Symmetry），以及振幅 / 类光多边形 Wilson 圈对偶
- 动量扭量（Momentum Twistors $Z_i^A \in \mathbb{CP}^3$）：自动线性化动量守恒与无质量在壳条件，将 BCFW 递推与对偶共形不变量（$R$-不变量）化为简洁的投影几何括号 $\langle ijkl \rangle$
- 在壳图（On-Shell Diagrams / Plabic Graphs）与正格拉斯曼流形（Positive Grassmannian $G_+(k,n)$）：每张在壳图对应正格拉斯曼的一个胞腔（Positroid Cell），其典范对数微分形式 $\frac{d\alpha_1}{\alpha_1}\wedge\dots$ 给出全部平面 $\mathcal{N}=4$ SYM 树图与圈图被积函数的切割（Leadings Singularities）
- **Amplituhedron**（Arkani-Hamed & Trnka）：将平面 $\mathcal{N}=4$ SYM 全阶被积函数定义为几何空间 $\mathcal{A}_{n,k,L}$ 的**典范微分形式（Canonical Form）**，在此框架下“时空局域性”与“量子幺正性”不再是输入公理，而是从正几何边界因子化性质中**涌现**出的推论
- 更广泛的正几何与散射方程：$\text{Tr}(\phi^3)$ 理论的 **Associahedron（ABHY 正几何）** 与曲面论（Surfaceology）；Cachazo-He-Yuan（CHY）散射方程将任意维树图杨-米尔斯、引力与双向标量振幅统一写为黎曼球面穿孔模空间上的局域化积分

#### 硬核自检判据
- **L2 判据**：能清晰阐明动量扭量为何能同时消除动量守恒与 $p_i^2 = 0$ 的二次约束；能解释正几何（Positive Geometry）中“典范形式在每个余维 1 边界上的留数等于该边界正几何的典范形式”如何自动对应物理振幅的极点因子化与幺正切割。
- **L3 判据**：给定 4 点和 5 点无质量动量，用区域坐标和动量扭量 $Z_i$ 显式验证对偶共形不变性；对 4 点与 5 点 $\text{Tr}(\phi^3)$ 振幅，画出 ABHY Associahedron（线段与五边形），写出其典范 $d\log$ 形式并核对每个顶点对应一张平面三次费曼图、每条边对应单传播子极点因子化；验证 4 点 CHY 散射方程唯一解 $\sigma_4 = -t/s$（固定 $\sigma_1=0, \sigma_2=1, \sigma_3=\infty$）。
- **L4 判据**：能用 $G_+(k,n)$ 的置换标记（Decorated Permutations）与 BCFW 桥接构造 $N^k\text{MHV}$ 树图与单圈被积函数，或在表面论/宇宙学多面体（Cosmological Polytopes）中分析超越平面 $\mathcal{N}=4$ SYM 的正几何结构。

#### 常见“伪懂陷阱”
1. **认为 Amplituhedron 已经计算出了完整的积分后振幅并适用于非超对称 QCD**：Amplituhedron 给出的本质上是**平面 $\mathcal{N}=4$ SYM 的圈图被积函数（Loop Integrand）**，在积分到最终多对数函数前仍需面对红外发散与费曼积分计算；对于非平面、含质量或非超对称 QCD 的普适正几何仍在探索前沿（如 ABHY/Surfaceology）。
2. **把 CHY 散射方程误解成只在 4 维成立**：与依赖四维旋量扭量的 Amplituhedron 不同，CHY 散射方程 $\sum_{b\neq a}\frac{k_a\cdot k_b}{\sigma_a - \sigma_b} = 0$ 在**任意时空维数 $D$** 下均成立，且直接与双拷贝（KLT 核）及手征弦（Ambitwistor String）相连。

#### 经典教材与综述锚点
- Arkani-Hamed, Bourjaily, Cachazo, Goncharov, Postnikov, Trnka, *Grassmannian Geometry of Scattering Amplitudes* (Cambridge University Press)
- Elvang & Huang, *Scattering Amplitudes in Gauge Theory and Gravity*, Ch. 10–11
- Arkani-Hamed & Trnka, *The Amplituhedron*, JHEP 10 (2014)
- Cachazo, He, Yuan, *Scattering of Massless Particles: Scalars, Gluons and Gravitons*, JHEP 07 (2014)

---

### TH4.3 渐近对称性、记忆效应与天球全息
- **分层**：`[分支拓展]` | **前置依赖**：`F1.5`, `TH1.4`, `TH2.1`, `TH4.1` | **解锁下游**：`TH4.5`, `TH6.2`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 渐近平直时空（Asymptotically Flat Spacetime）的彭罗斯图与类光无穷远 $\mathcal{I}^\pm$ 结构；Bondi 坐标与辐射数据（Bondi News 张量 $N_{zz}$、剪切张量 $C_{zz}$）
- **BMS 群（Bondi-Metzner-Sachs）**：类光无穷远处的无穷维大微分同胚对称性——超平移（Supertranslations $T(z,\bar{z})$）与超旋转（Superrotations，扩张为局部 Virasoro / $\text{Diff}(S^2)$）
- **Strominger 红外三角等价（Infrared Triangle）**：
  1. **渐近对称性**（大规范变换 / BMS 超平移与超旋转的 Ward 恒等式）
  2. **软定理**（Weinberg 领头软光子/软引力子定理、Cachazo-Strominger 次领头软引力子定理）
  3. **记忆效应**（引力波永久位移记忆效应、自旋记忆效应与电磁/色记忆效应）
- 红外真空简并、软毛（Soft Hair on Black Holes）与穿衣态（Faddeev-Kulish 态对 4D 红外发散的物理图像）
- **天球全息（Celestial Holography）**：通过 Mellin 变换将 4D 渐近平直散射振幅映射到 2D 天球（Celestial Sphere）上的关联函数（Celestial Amplitudes），4D 洛伦兹群 $SL(2,\mathbb{C})$ 成为 2D 全局共形群；天球 OPE、软流代数（如 $w_{1+\infty}$ 对称性）与 Carrollian 全息对照

#### 硬核自检判据
- **L2 判据**：能完整画出并口述红外三角的三个顶点及其精确对应（例如大 $U(1)$ 规范变换 $\leftrightarrow$ Weinberg 软光子定理 $\leftrightarrow$ 电磁记忆效应；BMS 超平移 $\leftrightarrow$ 领头软引力子定理 $\leftrightarrow$ 引力位移记忆效应）；能说出天球振幅为何在单粒子态上采用 Boost 本征态（共形维数 $\Delta = 1 + i\lambda$）而非动量本征态。
- **L3 判据**：合上书推导 Weinberg 领头软引力子因子 $S^{(0)} = \sum_k \frac{\kappa}{2}\frac{\varepsilon_{\mu\nu} p_k^\mu p_k^\nu}{p_k \cdot q}$ 并证明规范不变性（$\varepsilon_{\mu\nu} \to \varepsilon_{\mu\nu} + q_\mu \zeta_\nu + q_\nu \zeta_\mu$）等价于动量守恒 $\sum_k p_k^\mu = 0$（对软光子则是电荷守恒）；对无质量动量做 Mellin 变换 $\tilde{\mathcal{A}}(\Delta_i, z_i, \bar{z}_i) = \prod_i \int_0^\infty d\omega_i\, \omega_i^{\Delta_i - 1} \mathcal{A}(\omega_i, z_i, \bar{z}_i)$，验证其在 4D 洛伦兹群下按 2D 共形主算符变换。
- **L4 判据**：能从 Bondi 规范度规与爱因斯坦约束方程导出超平移守恒荷 $Q^+[f]$ 的硬（Hard）部分与软（Soft）部分，并演示其对易子如何重现 Weinberg 软引力子定理；或推导天球树图 3 点共线极限给出的全纯 OPE 与 $w_{1+\infty}$ 楔子代数。

#### 常见“伪懂陷阱”
1. **认为大规范变换/超平移是“没有物理意义的规范冗余”**：只在无穷远处衰减为零的“小”规范变换才是冗余；在类光无穷远 $\mathcal{I}^\pm$ 趋于非零角函数的“大”规范变换会真正改变物理态（产生不同软引力子凝聚的简并真空），其间的跃迁对应可观测的引力记忆效应！
2. **把天球 CFT（CCFT）当成标准幺正欧氏 2D CFT**：天球 CFT 与 AdS$_3$/CFT$_2$ 中的普通 2D CFT 有本质区别——其散射主系列谱具有连续复维数 $\Delta \in 1 + i\mathbb{R}$，低点关联函数受 4D 平移对称性约束带有奇异 $\delta$-函数分布（如四点交比实数约束 $\delta(z - \bar{z})$），且其幺正性与态-算符对应结构远未像常规 CFT 那样明朗。

#### 经典教材与综述锚点
- Strominger, *Lectures on the Infrared Structure of Gravity and Gauge Theory* (Princeton University Press)
- Pasterski, *Lectures on Celestial Amplitudes*, Eur. Phys. J. C 81 (2021)
- Raclariu, *Lectures on Celestial Holography*
- Weinberg, *Infrared Photons and Gravitons*, Phys. Rev. 140 (1965)

---

### TH4.4 引力作为低能有效场论（Quantum Gravity EFT）
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `QCD3.1`, `TH2.7`, `TH3.6`, `TH4.1` | **解锁下游**：`TH4.5`, `TH4.6`, `TH6.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 广义相对论的微扰量子化：展开 $g_{\mu\nu} = \eta_{\mu\nu} + \kappa h_{\mu\nu}$（$\kappa^2 = 32\pi G_N$）、de Donder 谐和规范、Faddeev-Popov 矢量鬼场与背景场方法
- 不可重整化的精确含义：牛顿常数负质量量纲 $[G_N] = M^{-2}$ 导致圈图紫外发散逐阶涌现更高维曲率算符（'t Hooft-Veltman 单圈纯引力在壳有限，因 $R_{\mu\nu}=0$ 且 4D Gauss-Bonnet 项为全微分；加物质场单圈即发散，Goroff-Sagnotti 证明纯引力两圈发散 $\propto R_{\mu\nu}^{\ \ \rho\sigma} R_{\rho\sigma}^{\ \ \alpha\beta} R_{\alpha\beta}^{\ \ \mu\nu}$）
- **Donoghue 引力 EFT 范式**：不可重整化**绝不等于**在低能 $E \ll M_{\text{Pl}}$ 下无法做出精确、无参数依赖的量子预言！将紫外发散吸收进局域高维算符 $c_1 R^2 + c_2 R_{\mu\nu}^2 + \dots$ 的重整化系数，而**非解析项（$\ln(-q^2/\mu^2)$、$\sqrt{-q^2}$）完全来自长程无质量引力子在壳传播**，与未知紫外量子引力理论完全无关
- 长程非解析单圈量子引力修正：对两重标量散射单圈三角图（给出经典后牛顿 $G^2 M/r^2$ 修正，$\hbar^0$！）与箱图/气泡图（给出真正量子引力修正 $\frac{G^2 \hbar}{r^3}$）：$V(r) = -\frac{G m_1 m_2}{r}\left[1 + 3\frac{G(m_1+m_2)}{r c^2} + \frac{41}{10\pi}\frac{G\hbar}{r^2 c^3}\right]$
- 引力 EFT 高维算符（如 $R^3, R^4$）的物理约束：Shapiro 时间延迟与微观因果性（Camanho-Edelstein-Maldacena-Zhiboedov, CEMZ 论证：高维 $R^3$ 耦合必须伴随高自旋新物理塔以修复超光速因果违背）及引力正性边界（`TH2.7`）

#### 硬核自检判据
- **L2 判据**：能一针见血反驳“广义相对论与量子力学在低能下不相容/不可计算”的常见误解，精准区分由紫外未知物理决定的短程局域项（$\delta^3(\mathbf{r})$ 及其导数）和由低能红外单圈长程传播唯一确定的非解析幂律修正（$1/r^2$ 经典项与 $\hbar/r^3$ 量子项）；能解释为何纯引力单圈发散可在壳消去而两圈不行。
- **L3 判据**：合上书用幂次计数写出低能引力 EFT 展开 $S = \int d^4x\sqrt{-g}\left[\frac{2}{\kappa^2} R + c_1 R^2 + c_2 R_{\mu\nu}^2 + \frac{c_3}{M^2} R^3 + \dots\right]$，证明在 $d=4$ 维中 $\sqrt{-g}(R_{\mu\nu\rho\sigma}^2 - 4 R_{\mu\nu}^2 + R^2)$ 为拓扑全微分且无物质场时 $R_{\mu\nu}=0$ 令单圈发散项可通过场重定义消去；利用傅里叶变换规则 $\int \frac{d^3q}{(2\pi)^3} e^{i\mathbf{q}\cdot\mathbf{r}} \frac{1}{\sqrt{\mathbf{q}^2}} = \frac{1}{2\pi^2 r^2}$ 与 $\int \frac{d^3q}{(2\pi)^3} e^{i\mathbf{q}\cdot\mathbf{r}} \ln(\mathbf{q}^2) = -\frac{1}{2\pi r^3}$ 复现 $\hbar$ 幂次还原，区分经典 $1/r^2$ 项（来自 $1/\sqrt{-q^2}$）与纯量子 $1/r^3$ 项（来自 $\ln(-q^2)$）。
- **L4 判据**：能用广义幺正性双切割（2-particle $t$-channel cut，借助 `TH4.1` 引力双拷贝）直接提取单圈两重质量散射的 $1/\sqrt{-q^2}$ 与 $\ln(-q^2)$ 系数，完全避开繁琐的几十项离壳引力费曼规则，并理解 CEMZ 冲击波背景下的 Shapiro 延迟因果性推导。

#### 常见“伪懂陷阱”
1. **认为“量子引力单圈计算出来的全部都是 $\mathcal{O}(\hbar)$ 量子效应”**：这是经典大坑！恢复 $\hbar$ 后，带大质量粒子 $m$ 传播子的单圈三角图会产生 $\frac{G^2 m^2}{\sqrt{-q^2}}$ 项，其中 $\hbar$ 精确抵消（$\hbar^0$），它给出的是**纯粹的经典广义相对论 1PN 修正**，并非量子修正（这也是 `TH4.5` 用高圈散射振幅算经典黑洞引力波的物理根基）。
2. **混淆“不可重整化（Non-renormalizable）”与“无预言能力（Non-predictive）”**：正如手征微扰理论（ChPT, `QCD3.2`）同样不可重整化却在 $E \ll 4\pi f_\pi$ 下极高精度地预言 $\pi\pi$ 散射一样，引力 EFT 在 $E \ll M_{\text{Pl}}$ 下完全自洽、幺正且具有明确可证伪的量子预言。

#### 经典教材与综述锚点
- Donoghue, *General Relativity as an Effective Field Theory: The Leading Quantum Corrections*, Phys. Rev. D 50 (1994)
- Donoghue, *Introduction to the Effective Field Theory Description of Gravity* (Lectures)
- Burgess, *Quantum Gravity in Everyday Life: General Relativity as an Effective Field Theory*, Living Rev. Rel. 7 (2004)
- Camanho, Edelstein, Maldacena, Zhiboedov, *Causality Constraints on Corrections to the Graviton Three-Point Coupling*, JHEP 02 (2016)

---

### TH4.5 从散射振幅到经典双黑洞引力波（KMOC / PM）
- **分层**：`[跨界接口]` | **前置依赖**：`F3.2`, `QCD2.2`, `TH4.1`, `TH4.3`, `TH4.4` | **解锁下游**：`COS4.2`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 为什么用量子散射振幅算天体双黑洞（LIGO/Virgo/KAGRA/LISA 波形模板）：后牛顿展开（PN，按 $v^2/c^2 \sim G M/r$ 展开）vs **后闵可夫斯基展开（Post-Minkowskian, PM，按 $G_N$ 展开而对相对速度 $v$ 全阶精确）**；散射振幅在弱场（大碰撞参数 $b \gg G M$）下天然生成精确的 PM 展开
- 经典极限（$\hbar \to 0$）幂次计数：保持碰撞参数 $b$、质量 $m_i$ 与引力子波数 $\bar{q} = q/\hbar$ 固定，从多圈费曼积分中通过区域展开（Method of Regions：Potential / Soft / Radiation 区域）系统剥离经典 $\hbar^0$ 贡献与超经典（Superclassical，迭代低阶）项
- **KMOC 形式（Kosower-Maybee-O'Connell）**：用局域波包直接在壳构造经典观测量（冲量 $\Delta p^\mu$、自旋踢 $\Delta S^\mu$、辐射动量 $R^\mu$ 与引力波波形 $h_{\mu\nu}(u,\hat{n})$），严格避免离壳规范依赖并无缝纳入辐射反作用（Radiation Reaction）与自旋（Kerr 黑洞作为大自旋最小耦合振幅）
- Eikonal 指数化（$1 + i\mathcal{M} \sim (1 + 2i\Delta) e^{i\chi(b)/\hbar}$）、径向作用量（Radial Action）与边界到束缚态映射（Boundary-to-Bound, B2B 字典，Kälin-Porto）：通过解析延拓散射角 $\chi(E, J)$ 直接得出束缚双黑洞椭圆轨道的近星点进动、结合能与轨道频率
- 跨领域工具协同：广义幺正性切割 + 双拷贝（`TH4.1`）+ 多圈 IBP 与微分方程（`QCD2.4`, `QCD2.5`）已将保守与耗散双体动力学推至 4PM（三圈）与 5PM（四圈）前沿；与世界线量子场论（WQFT / NRGR）的对账接口

#### 硬核自检判据
- **L2 判据**：能讲清楚散射振幅方法（PM 展开）与数值相对论（NR）、传统后牛顿（PN）及有效单体模型（EOB）之间的互补接口——散射振幅擅长大分离/任意速度的高精度解析展开，输入 EOB 哈密顿量后生成旋进-并合波形；能解释为何多圈振幅中出现比经典项更发散的 $1/\hbar^k$ 超经典项以及 Eikonal / KMOC 如何精确消除它们。
- **L3 判据**：合上书用树图与单圈 2-to-2 重标量引力散射振幅，通过二维横向傅里叶变换（碰撞参数空间）计算 1PM（树图）和 2PM（单圈三角图）的经典 Eikonal 相位 $\chi_1(b), \chi_2(b)$ 与散射角 $\theta = -\frac{1}{p_\infty}\frac{\partial \chi}{\partial b}$，验证在无质量探针极限下精确恢复爱因斯坦光线偏折角 $\theta = \frac{4GM}{b} + \frac{15\pi}{4}\left(\frac{GM}{b}\right)^2$。
- **L4 判据**：能对比 KMOC 形式、Eikonal 指数化与世界线 EFT（NRGR/WQFT）在 3PM（两圈）处理辐射反作用（尾效应 Tail Effects 与记忆效应 `TH4.3`）时的等价性与差异，并理解经典 Kerr 黑洞自旋多极矩如何编码在有质量高自旋三点在壳振幅的指数结构中。

#### 常见“伪懂陷阱”
1. **认为“双黑洞是束缚系统，散射态算出来的振幅没法用来做 LIGO 引力波模板”**：对于保守动力学（以及局域耗散项），散射态的哈密顿量或径向作用量与束缚态共享同一套势能/规范不变系数，通过 B2B 字典（$E < m_1+m_2$ 解析延拓）可以直接把双曲散射角转化为束缚轨道观测量；但对于非局域尾效应（Tail Effects），解析延拓时需格外小心频率依赖的虚部与轨道周期结构。
2. **忽略自旋与有限尺寸潮汐形变（Love Numbers）在振幅中的界限**：无自旋点粒子最小耦合对应 Schwarzschild 黑洞，而真实黑洞自旋极点对应的有效三点振幅在自旋 $S^5$ 阶及以上（以及潮汐 $R^2$ 算符系数）不再由简单最小耦合唯一确定，必须与 Teukolsky 黑洞微扰方程匹配（例如 4D 静态黑洞潮汐 Love 数为零）。

#### 经典教材与综述锚点
- Kosower, Maybee, O'Connell, *Amplitudes, Observables, and Classical Scattering*, JHEP 02 (2019) (KMOC 奠基论文)
- Buonanno, Khalil, O'Connell, Roiban, Solon, Zeng, *Snowmass White Paper: Gravitational Waves and Scattering Amplitudes*
- Bjerrum-Bohr, Damgaard, Plante, Vanhove, *The SAGEX Review on Scattering Amplitudes, Chapter 13: Post-Minkowskian Expansion from Scattering Amplitudes*, J. Phys. A 55 (2022)
- Goldberger & Rothstein, *An Effective Field Theory of Gravity for Extended Objects*, Phys. Rev. D 73 (2006) (世界线 EFT 对照)

---

### TH4.6 非微扰量子引力路径综述（虫洞、JT/SYK、LQG/AS）
- **分层**：`[跨界接口]` | **前置依赖**：`F3.3`, `TH1.2`, `TH1.6`, `TH1.7`, `TH3.4`, `TH3.7`, `TH4.4` | **解锁下游**：`TH6.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 欧氏引力路径积分（Gibbons-Hawking 处方）及其非微扰鞍点：黑洞热力学配分函数与 Bekenstein-Hawking 熵、保形模发散问题、欧氏时空虫洞（Spacetime Wormholes，如双边界 Maldacena-Maoz 虫洞与 Coleman $\alpha$-参数婴儿宇宙）、以及多边界配分函数**分解难题（Factorization Puzzle：$Z(B_1 \cup B_2) \neq Z(B_1) Z(B_2)$）**与系综平均（Ensemble Averaging）之谜
- **2D Jackiw-Teitelboim（JT）引力与 Sachdev-Ye-Kitaev（SYK）模型全息**：近极值黑洞近视界 $\text{AdS}_2$ 约化、边界重参数化软模的 **Schwarzian 有效作用量**（最大量子混沌，Lyapunov 指数饱和 MSS 上界 $\lambda_L = 2\pi T$）；Saad-Shenker-Stanford（SSS）证明含任意亏格拓扑求和的纯 JT 量子引力精确对偶于一个**双标度随机矩阵模型（Random Matrix Integral）**
- 弦论/全息以外的主要非微扰量子引力路径概念对比与客观评估：
  - **渐近安全引力（Asymptotic Safety / FRG）**：Weinberg 猜想引力在紫外存在非平凡 Reuter 相互作用不动点（有限维临界曲面），用泛函重整化群（Wetterich 方程）截断检验，核心挑战在于洛伦兹幺正性、黑洞熵态计数（与场论标度 $S \sim E^{(d-1)/d}$ 的张力）与截断收敛性
  - **圈量子引力（Loop Quantum Gravity, LQG）与自旋泡沫（Spin Foams）**：Ashtekar-Barbero 联络变量、背景无关性、面积/体积算符的离散谱（自旋网络 Spin Networks），核心挑战在于恢复光滑半经典低能广义相对论极限与洛伦兹不变性约束
  - **因果动力三角剖分（CDT）与因果集（Causal Sets）**：格点化非微扰引力路径积分与相图（探索 4D 涌现 de Sitter 相）

#### 硬核自检判据
- **L2 判据**：能用清晰、无门户偏见的物理标准对比弦论/全息、JT/随机矩阵、渐近安全与圈量子引力各自的核心假设、已取得的硬成果以及面临的最致命开放难题；能解释为何欧氏虫洞在解释 Page 曲线（`TH3.7`）的同时却引出了多边界配分函数不分解的深刻张力。
- **L3 判据**：合上书从 2D JT 引力作用量 $I_{\text{JT}} = -\frac{1}{16\pi G}\left[\int_{\mathcal{M}} \sqrt{g}\,\phi(R+2) + 2\int_{\partial\mathcal{M}}\sqrt{h}\,\phi(K-1)\right]$ 出发，对伸缩子 $\phi$ 变分锁定局域 $\text{AdS}_2$ 几何（$R=-2$），并从边界外曲率项 $K$ 显式导出低能边界 **Schwarzian 作用量** $I_{\text{Sch}} = -C\int d\tau\, \{\tan(\frac{\pi}{\beta} f(\tau)), \tau\}$；由 Schwarzian 单圈配分函数（或 Duistermaat-Heckman 局域化）读出能态密度 $\rho_0(E) \propto \sinh(2\pi\sqrt{2 C E})$。
- **L4 判据**：能理解 Saad-Shenker-Stanford 如何在 JT 引力中用 Weil-Petersson 体积（Mirzakhani 递推）对双曲黎曼面任意亏格求和，并复现随机矩阵模型双标度极限中的能谱形式因子（Spectral Form Factor）的斜坡（Ramp，来自双喇叭虫洞）与平台（Plateau，非微扰 $e^{-S_0}$ 效应）。

#### 常见“伪懂陷阱”
1. **认为“欧氏引力路径积分 = 精确的微观紫外完备量子引力定义”**：欧氏引力路径积分在低能半经典和低维（如 2D JT 引力）惊人地强大，但将其直接作为高维（$d \ge 4$）微观定义会遭遇保形模无下界发散、非微扰不可重整化以及虫洞破坏单理论分解性等问题——更现代的观点视其为某种捕捉粗粒/平均微观信息的有效低能工具。
2. **混淆“背景无关（Background Independence）”与“紫外完备”**：圈量子引力强调运动学上的背景无关性，但这并不自动保证动力学能流向 4D 宏观平滑爱因斯坦时空；反之，微扰弦论虽在固定背景上展开，但通过非微扰 AdS/CFT 却实现了背景涌现与精确黑洞微观态计数。
3. **误以为渐近安全（Asymptotic Safety）如果存在紫外不动点就必然导出类似 CFT 的高能熵**：Shomer/Banks 论证指出，一个 4D 局域 UV CFT 的高温熵标度为 $S \sim E^{3/4}$，而 4D 爱因斯坦黑洞熵标度为 $S \sim E^2$；这意味着任何包含黑洞的 4D 量子引力理论在高能下的渐近自由度行为本质上不同于普通局域量子场论（UV/IR 混合）。

#### 经典教材与综述锚点
- Mertens & Turiaci, *Solvable Models of Quantum Black Holes: A Review on Jackiw-Teitelboim Gravity*, Living Rev. Rel. 26 (2023)
- Saad, Shenker, Stanford, *JT Gravity as a Matrix Integral* (经典文献)
- Rovelli, *Quantum Gravity* (Cambridge University Press)
- Eichhorn, *An Asymptotically Safe Guide to Quantum Gravity and Matter*, Front. Astron. Space Sci. 5 (2019)
- Banks, *Lectures on Black Holes and Information Loss* / Harlow, *Jerusalem Lectures on Black Holes and Quantum Information*, Rev. Mod. Phys. 88 (2016)
