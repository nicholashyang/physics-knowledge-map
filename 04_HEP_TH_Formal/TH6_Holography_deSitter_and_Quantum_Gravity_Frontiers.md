---
module: "TH6"
domain: "04_HEP_TH_Formal"
title: 全息前沿、德西特空间与量子引力信息几何
node_count: 7
core_count: 1
branch_count: 6
interface_count: 0
tags:
  - hep-th
  - de-sitter
  - celestial-holography
  - wormholes
  - complexity
  - string-field-theory
  - qnec
  - fuzzball
---

# TH6 · 全息前沿、德西特空间与量子引力信息几何（Holography, de Sitter & Quantum Gravity Frontiers）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块代表量子引力与全息对偶的最前沿探索：从已被高度确立的 AdS/CFT 走向**现实宇宙的德西特空间（dS）与渐近平坦时空全息（Celestial / Carrollian）**，以**量子聚焦猜想（QFC）与量子零能量条件（QNEC）**奠定弯曲时空因果与纠缠的公理核心，同时深入剖析**欧氏虫洞与因子化危机、全息复杂度与非等距黑洞内部编码、非微扰弦场论/矩阵理论**，以及**弦论黑洞微观态与 Fuzzball / 弦星图像**。

---

## 模块内部依赖图

```mermaid
flowchart LR
    TH6_1["TH6.1 德西特空间量子引力与全息"]
    TH6_2["TH6.2 渐近平坦时空全息"]
    TH6_3["TH6.3 虫洞、系综平均与因子化"]
    TH6_4["TH6.4 全息复杂度与内部重构"]
    TH6_5["TH6.5 弦场论与矩阵理论"]
    TH6_6["TH6.6 纠缠、因果与量子能量条件"]
    TH6_7["TH6.7 广义黑洞微态与 Fuzzball"]

    TH6_3 --> TH6_4
    TH6_3 --> TH6_7
    TH6_5 --> TH6_7
    TH6_6 --> TH6_1
    TH6_6 --> TH6_3
    TH6_6 --> TH6_4
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **TH6.1** | 德西特空间量子引力与全息挑战 | `[分支拓展]` | `TH3.4`, `TH3.6`, `TH5.4`, `TH5.6`, `TH6.6`, `COS1.4`, `COS2.3`, `COS2.7` | — | 待测 | L2 |
| **TH6.2** | 渐近平坦时空全息（Celestial vs Carrollian） | `[分支拓展]` | `F4.5`, `TH2.1`, `TH2.2`, `TH4.1`, `TH4.3`, `COS1.2` | — | 待测 | L2 |
| **TH6.3** | 虫洞、系综平均与因子化难题 | `[分支拓展]` | `TH1.2`, `TH3.7`, `TH4.6`, `TH5.4`, `TH6.6`, `QP1.5` | `TH6.4`, `TH6.7` | 待测 | L2 |
| **TH6.4** | 全息复杂度与黑洞内部重构 | `[分支拓展]` | `TH3.7`, `TH6.3`, `TH6.6`, `QP1.5`, `QP2.1`, `QP2.4` | — | 待测 | L2 |
| **TH6.5** | 弦场论、非微扰弦与矩阵理论 | `[分支拓展]` | `TH1.2`, `TH3.1`, `TH3.2`, `TH3.3`, `TH3.4` | `TH6.7` | 待测 | L2 |
| **TH6.6** | 量子引力中的纠缠、因果与能量条件（ANEC / QNEC / QFC） | `[核心必通]` | `TH3.4`, `TH3.7`, `TH4.4`, `TH5.3`, `TH5.4`, `COS1.2`, `COS1.4` | `TH6.1`, `TH6.3`, `TH6.4` | 待测 | L3 |
| **TH6.7** | 广义黑洞微态与 Fuzzball / 弦星前沿 | `[分支拓展]` | `TH3.3`, `TH3.4`, `TH5.5`, `TH6.3`, `TH6.5`, `COS1.4` | — | 待测 | L2 |

---

## 节点详细档案

### TH6.1 德西特空间量子引力与全息挑战
- **分层**：`[分支拓展]` | **前置依赖**：`TH3.4`, `TH3.6`, `TH5.4`, `TH5.6`, `TH6.6`, `COS1.4`, `COS2.3`, `COS2.7` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **de Sitter 几何与热力学悖论**：dS$_d$ 等距群 $SO(d,1)$、全局坐标（时间方向无边界，存在未来/过去类空无穷远 $\mathscr{I}^\pm$）vs **静态片（Static Patch）**与宇宙学视界；Gibbons-Hawking 温度 $T_{\text{dS}} = \frac{1}{2\pi L_{\text{dS}}}$ 与宇宙学视界广义熵 $S_{\text{dS}} = \frac{A_c}{4G_N}$（作为静态片希尔伯特空间有限维上限的 **Bousso 协变熵界与 Banks-Fischler 假说**）
- **dS/CFT 对应与暴胀波函数（Wavefunction of the Universe）**：将未来类空边界 $\mathscr{I}^+$ 上的宇宙学关联函数与一个非幺正（或复中心荷，如 Vasiliev 高自旋对偶中的 $Sp(N)$ 理论）的欧氏边界 CFT 配分函数相联系：$\Psi_{\text{dS}}[\phi_0] = Z_{\text{CFT}}[\phi_0]$，以及由 Hartle-Hawking 无边界波函数读取暴胀非高斯性与 `COS2.7` 宇宙学对撞机接口的解析结构
- **Static Patch 全息与观察者代数（CLPW）**：由于全局 dS 无可固定边界且能量条件禁止渐近刚性时间边界，必须显式引入物理世界线**观察者（时钟自由度 $q \ge 0$）**；将静态片 Type $\text{III}_1$ 量子场代数与观察者哈密顿量作交叉积（`TH5.4`），由于能量正定约束（$H_{\text{obs}} \ge 0$）截断了谱，代数跃迁为 **Type $\text{II}_1$ 因子**，从而存在严格定义的最大熵空 de Sitter 态（对应广义熵极大化，一切局域激发反而降低静态片总广义熵）
- **Nariai 黑洞、dS 岛屿与亚稳态争议**：dS 空间中施瓦西黑洞存在最大质量限制（Nariai 极限，黑洞视界与宇宙学视界重合），以及欧氏弦论紧化构造长寿命 dS 真空（KKLT/LVS vs TCC/Swampland dS 猜想，`TH3.6`）的开放争论

#### 硬核自检判据
- **L2 判据**：能清晰阐明为什么 AdS/CFT 的标准字典无法直接照搬到 dS 空间（类时边界被未来/过去类空无穷远 $\mathscr{I}^\pm$ 取代、缺少单调径向重整化与正定能量、任何有质量物体最终产生宇宙学视界反作用导致静态片无外部渐近观察者）；能解释在静态片引入物理观察者时钟后“空 dS 反而熵最大”这一反直觉结论的物理含义。
- **L3 判据**：合上书写出 4D 静态片 de Sitter 度规 $ds^2 = -(1 - r^2/L^2)dt^2 + (1 - r^2/L^2)^{-1}dr^2 + r^2 d\Omega_2^2$，通过欧氏延拓（避免 $r=L$ 锥奇点）推导 Gibbons-Hawking 温度 $T_{\text{dS}} = \frac{1}{2\pi L}$ 与视界熵 $S_{\text{dS}} = \frac{\pi L^2}{G_N}$；利用 $\Psi_{\text{dS}}[\phi_0]$ 在自由无质量/共形耦合标量场下通过鞍点近似求得 3D 边界两点波函数内核并对比 $SO(4,1)$ 共形对称性。
- **L4 判据**：能跟踪 Chandrasekaran-Longo-Penington-Witten（CLPW）构造中观察者代数 $(\mathcal{A}_{\text{static}} \otimes \mathcal{B}(L^2(\mathbb{R}_+)))^G$ 如何因观察者能量下界投影 $P_{H_{\text{obs}}\ge 0}$ 而从 Type $\text{II}_\infty$ 进一步投影为有限迹的 Type $\text{II}_1$ 因子，并验证黑洞落入静态片会减小总广义熵 $\Delta S_{\text{gen}} = -2\pi L M < 0$（Schwarschild-de Sitter 熵减现象）。

#### 常见“伪懂陷阱”
1. **将 dS/CFT 的欧氏边界 CFT 误认为是一个“标准的幺正演化边界量子系统”**：由于 $\mathscr{I}^+$ 是类空面而非类时面，dS/CFT 对应的边界理论描述的是量子态波函数 $\Psi[\phi_0]$（而非直接的边界时间演化生成元），其中心荷在 4D 爱因斯坦引力中是虚数/负号（$c \sim -i L^2/G_N$ 或 Sp(N) 非幺正统计），需要靠模平方 $|\Psi|^2$ 才能提取物理宇宙学概率分布。
2. **忽视静态片中 Boost/时间平移电荷的零约束**：在全局闭合的 $S^3$ 空间切片的 de Sitter 中，任何整体规范对称性（包含静态片时间平移微分同胚）的物理荷在闭合空间切片上必须恒为零（Gauss 定律），这就是为什么如果不引入非平凡观察者自由度来吸收反作用，静态片内唯一允许的规范不变算符只有平凡常数。

#### 经典教材与综述锚点
- Chandrasekaran, Longo, Penington, Witten, *An Algebra of Observables for de Sitter Space*, JHEP 02 (2023)
- Strominger, *The dS/CFT Correspondence*, JHEP 10 (2001)
- Spradlin, Strominger, Volovich, *Les Houches Lectures on De Sitter Space*
- Anninos, *De Sitter Musings*, Int. J. Mod. Phys. A 27 (2012)

---

### TH6.2 渐近平坦时空全息（Celestial vs Carrollian）
- **分层**：`[分支拓展]` | **前置依赖**：`F4.5`, `TH2.1`, `TH2.2`, `TH4.1`, `TH4.3`, `COS1.2` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **天球全息（Celestial Holography）字典**：将 4D 渐近平坦时空的体在壳散射振幅 $\mathcal{M}_n(p_i)$ 通过对无质量粒子能量 $\omega_i$ 作 **Mellin 变换**（$\int_0^\infty d\omega\, \omega^{\Delta - 1}$），映射为天球 $S^2$ 上的 2D **天球共形关联函数（Celestial Amplitudes）** $\langle \mathcal{O}_{\Delta_1, J_1}(z_1,\bar{z}_1) \cdots \mathcal{O}_{\Delta_n, J_n}(z_n,\bar{z}_n) \rangle$，4D 洛伦兹群 $SL(2,\mathbb{C})$ 自动实现为 2D 全局共形群，自旋螺旋度映射为 2D 权重差 $J = h - \bar{h}$
- **红外三角形与无穷维软代数（$w_{1+\infty}$）**：在天球 CFT 中，零能量软定理对应共形权重 $\Delta \in \{1, 0, -1, \dots\}$ 的共形软流（Conformally Soft Currents）；领头/次领头软光子与软引力子定理诱导天球上的二维超平移流 $P(z,\bar{z})$ 与超旋转/BMS 应力张量 $T(z)$；正螺旋度软引力子塔构成惊人的无穷维 **$w_{1+\infty}$ 楔形代数（Wedge Algebra）**，由 4D 树图共线劈裂与自对偶（Self-Dual）Yang-Mills/引力结构直接支配
- **Carrollian 全息与零无穷远边界 $\mathscr{I}^\pm$**：与将时间/能量全部积分掉的 2D 天球框架不同，**Carrollian CFT** 直接驻留在光速 $c \to 0$ 退化的三维零边界 $\mathscr{I}^+ \simeq \mathbb{R}_u \times S^2$ 上（保留推迟时间 $u$），与 3D 边界 BMS$_4$ 渐近对称性天然同构；体时间平移 $\partial_u$ 保留在边界代数中，并通过对 $u$ 做傅里叶/Mellin 积分联系天球 CFT，且在计算经典辐射通量（News 张量）与大质量粒子边界行为时具有更直观的局域性与黑洞视界类比
- **天球 CFT 的非标准特性与挑战**：连续谱主系列（Principal Continuous Series $\Delta = 1 + i\lambda$）、体动量守恒在天球上诱导奇异 Dirac $\delta$-函数（使低点天球关联函数呈分布型，需通过 Shadow 变换或 Klein 签名 $(2,2)$ 调节）以及紫外发散对 Mellin 积分高能收束的影响

#### 硬核自检判据
- **L2 判据**：能精确对比 Celestial Holography（2D 欧氏/洛伦兹天球 $S^2$，能量积分掉换取共形维数 $\Delta$）与 Carrollian Holography（3D 零边界 $\mathscr{I}^+$，保留推迟时间 $u$ 与 BMS 流）的自由度维度、对称性实现与优缺点；能说明为什么体物理的“软极限（$\omega \to 0$）”变成了边界 CFT 的“极点留数（$\Delta = 1, 0, -1, \dots$）”。
- **L3 判据**：合上书对 4D 无质量标量/胶子 4 点树图振幅（如 Parke-Taylor MHV 振幅），显式参数化零动量 $p^\mu = \omega (1+z\bar{z}, z+\bar{z}, -i(z-\bar{z}), 1-z\bar{z})$，执行能量 Mellin 变换算出 4 点天球振幅，观察动量守恒如何在交比 $z = \frac{z_{12}z_{34}}{z_{13}z_{24}}$ 上导出 $\delta(z - \bar{z})$；从树图共线劈裂公式 $\text{Split}$ 的 Mellin 变换推导两个共形软算符的 OPE 结构，并验证 $\Delta=1, 0, -1$ 软引力子算符生成 BMS 电流与 $w_{1+\infty}$ 前几阶生成元。
- **L4 判据**：能分析紫外完备引力振幅（如弦论 Veneziano/Virasoro-Shapiro 振幅在高能指数压低与 Regge 行为）如何确保 Mellin 积分在整个复 $\Delta$ 平面上存在良定义的解析延拓，而在普通低能场论（紫外幂次发散）中 Mellin 变换在 $\text{Re}(\Delta)$ 轴上受阻的深层 UV/IR 关联。

#### 常见“伪懂陷阱”
1. **将天球 CFT 当成和 AdS/CFT 边界一样具有标准正交离散谱与有限关联函数的 2D 幺正 CFT**：天球 CFT 的原初态谱是连续主系列 $\Delta = 1 + i\lambda$，且由于体平坦空间缺少自然体积红外截断并保留全局平移不变性，4D 振幅经 Mellin 变换后包含动量守恒 $\delta$ 函数，需要借助 Shadow 变换或将时空延拓到 $(2,2)$ Klein 签名才能使用标准 2D CFT 工具。
2. **忽略有质量粒子对天球与 Carrollian 全息的复杂化**：无质量粒子端点直接落在 $\mathscr{I}^\pm$ 上，但有质量稳定粒子（如电子、质子）的渐近轨迹永远到不了 $\mathscr{I}^+$，而是趋于类时无穷远 $i^\pm$（对应双曲片 $H_3$），必须通过体-边双曲传播子涂抹（Smearing）才能嵌入天球或 Carrollian 描述中。

#### 经典教材与综述锚点
- Strominger, *Lectures on the Infrared Structure of Gravity and Gauge Theory*
- Pasterski, *Lectures on Celestial Amplitudes*, Eur. Phys. J. C 81 (2021)
- Raclariu, *Lectures on Celestial Holography*
- Donnay, Fiorucci, Herfray, Ruzziconi, *Carrollian Perspective on Celestial Holography*, Phys. Rev. Lett. 129 (2022)

---

### TH6.3 虫洞、系综平均与因子化难题
- **分层**：`[分支拓展]` | **前置依赖**：`TH1.2`, `TH3.7`, `TH4.6`, `TH5.4`, `TH6.6`, `QP1.5` | **解锁下游**：`TH6.4`, `TH6.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **因子化难题（Factorization Puzzle）**：在两个不连通的全息边界 $B_1 \sqcup B_2$ 上，一个固定微观测度 CFT 的配分函数必须严格分解：$Z(B_1 \sqcup B_2) = Z(B_1)Z(B_2)$；但在低能半经典引力路径积分中，连接两个边界的**欧氏时空虫洞（Spacetime Wormholes）**鞍点给出非零连通贡献 $\langle Z(B_1)Z(B_2)\rangle_{\text{conn}} \neq 0$，引发单理论幺正全息与低能几何求和之间的根本冲突
- **JT 引力与随机矩阵系综（Saad-Shenker-Stanford）**：2D JT 引力（及耦合物质的 SYK/双标度极限）通过所有亏格的双曲黎曼面求和精确等价于**矩阵系综平均值 $\int dH\, e^{-N \text{Tr} V(H)} \text{Tr}(e^{-\beta_1 H})\text{Tr}(e^{-\beta_2 H})$**；“双喇叭（Double Trumpet）”虫洞贡献恰好复现了量子混沌特征——能谱形式因子（Spectral Form Factor, $|Z(\beta+it)|^2$）中的线性**斜坡（Ramp）**，非微扰 $e^{-S_0}$ 效应则给出**平台（Plateau）**与离散能级统计（Wigner-Dyson 随机矩阵排斥）
- **复制虫洞（Replica Wormholes）与 Penington-PSSY / West Coast 模型**：在计算 $n$-重副本 $\text{Tr}(\rho_{\text{Rad}}^n)$ 时，连通不同副本的黑洞内部几何（复制虫洞）在 Page 时间后主导路径积分；虽然只知道低能引力有效作用量就能算出精确的平均 Page 曲线与 Rényi 熵，却无法直接从半经典路径积分读出单个微观实现中随机涨落（Erratic Oscillations / Half-wormholes）的具体相位
- **高维因子化危机与恢复机制（Baby Universes vs Half-wormholes / Eigenstate Typicality）**：对 $\mathcal{N}=4$ SYM（存在唯一固定微观哈密顿量，而非系综）的高维 AdS/CFT，连接双边界的虫洞如何不破坏分解性？主要物理机制包括：
  - **Coleman $\alpha$-态与婴儿宇宙希尔伯特空间（Marolf-Maxfield）**：把多边界不分解解释为投影到未知 $\alpha$-参数超选择扇区前的系综，固定微观测度对应特定的 $\alpha$-态
  - **Half-Wormholes 与非自平均（Non-self-averaging）鞍点（SSS）**：在固定耦合理论中，虫洞连通项与高能非普适“半虫洞”相位乘积恰好抵消或重构出分解乘积 $Z(B_1)Z(B_2)$，虫洞本身只是抓住了随机噪声平方平均后的粗粒统计特征

#### 硬核自检判据
- **L2 判据**：能清晰讲出为什么“复制虫洞解释了 Page 曲线”并不意味着彻底终结了黑洞信息悖论（因为岛屿公式只复现了粗粒/系综意义下的平滑熵曲线，而没有解释单一微观理论 $\mathcal{N}=4$ SYM 中 $Z(B_1 \sqcup B_2) = Z(B_1)Z(B_2)$ 以及单个矩阵元 $S_{ij}$ 如何产生而不借助虫洞系综平均）；能对比 Ramp（普适双喇叭虫洞）与 Plateau（非微扰双本征值关联）的物理来源。
- **L3 判据**：合上书写出 JT 引力双喇叭（Double Trumpet）配分函数 $Z_{\text{trumpet}}(\beta_1, b) Z_{\text{trumpet}}(\beta_2, b)$ 对测地颈长度 $b$ 的积分 $\int_0^\infty b\, db$（其中因子 $b$ 来自绕颈旋转扭转模 Twist），显式算出连通两点配分函数 $\langle Z(\beta_1)Z(\beta_2) \rangle_{\text{conn}} = \frac{\sqrt{\beta_1 \beta_2}}{2\pi(\beta_1+\beta_2)}$；再将其解析延拓 $\beta_{1,2} = \beta \pm it$，验证在晚期 $t \gg \beta$ 精确得出线性斜坡 $\propto t$（与 GUE 随机矩阵 Sine-kernel 的领头展开一致）。
- **L4 判据**：能阅读并推导 PSSY（West Coast）End-of-the-World 膜模型中 $\text{Tr}(\rho_R^n)$ 的平面图（Schwinger-Dyson 方程 / Resolvent 法）求和，显式见证 $k \ll e^{S_{\text{BH}}}$（蒸发前）平凡非连通主导与 $k \gg e^{S_{\text{BH}}}$（Page 时间后）全连通复制虫洞主导之间的相变及本征值分布如何从单峰切换为 Marchenko-Pastur 分布；能评估高维（如 $\text{AdS}_5 \times S^5$）中不存在简单稳定 Maldacena-Maoz 虫洞（或存在 Brane-Antibrane / 负模不稳定性）对因子化问题的含义。

#### 常见“伪懂陷阱”
1. **认为“既然 2D JT 引力等价于随机矩阵系综，那么 4D/5D 弦论全息也必然是系综平均而不是单个量子系统”**：在 $d=2$ 维中不存在高能局域引力子（理论只有少数拓扑边界自由度），因此纯低能 JT 引力允许是系综平均；但在高维（如 $\text{AdS}_5 \times S^5$ 对偶 4D $\mathcal{N}=4$ SYM），$\mathcal{N}=4$ SYM 是**唯一的**孤立微观理论（没有任何无序系综平均），低维虫洞在此应被视为对微扰/高能混沌谱进行“伪平均（Self-averaging / Coarse-graining）”的半经典有效描述。
2. **忽略双喇叭积分中 $b$ 模测度与紫外/红外发散在复杂物质场耦合下的问题**：纯 JT 引力的双喇叭积分虽然有限，但一旦加入轻物质场（如自由标量场），$b \to 0$ 小颈极限会触发 Casimir 能量发散（$e^{+c/b}$ 负质量卡西米尔发散），导致虫洞配分函数剧烈发散（除非有额外排斥或超对称抵消）。

#### 经典教材与综述锚点
- Saad, Shenker, Stanford, *JT Gravity as a Matrix Integral*
- Penington, Shenker, Stanford, Yang, *Replica wormholes and the black hole interior*, JHEP 03 (2022)
- Almheiri, Hartman, Maldacena, Shaghoulian, Tajdini, *Replica Wormholes and the Entropy of Hawking Radiation*, JHEP 05 (2020)
- Marolf & Maxfield, *Transcending the ensemble: baby universes, spacetime wormholes, and the order and disorder of black hole information*, JHEP 08 (2020)

---

### TH6.4 全息复杂度与黑洞内部重构
- **分层**：`[分支拓展]` | **前置依赖**：`TH3.7`, `TH6.3`, `TH6.6`, `QP1.5`, `QP2.1`, `QP2.4` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **“纠缠不足以刻画黑洞内部”与全息复杂度猜想**：对于永恒双侧黑洞，当时间 $t \gg \beta$ 远超热化时间后，两侧边界纠缠熵早已饱和于热力学最大值，但爱因斯坦-罗森桥（Einstein-Rosen Bridge, ERB）内部空间体积依然随时间线性增长长达指数级时间 $t \sim e^{S_{\text{BH}}}$；Susskind 提出 ERB 体积/作用量对偶于边界量子态的**计算复杂度（Quantum Circuit Complexity）**
- **CV / CA / “Complexity = Anything” 家族**：
  - **Complexity = Volume (CV)**：$\mathcal{C}_V \sim \frac{\max \text{Vol}(\Sigma)}{G_N \ell_{\text{AdS}}}$，最大体积类空超曲面（线性增长率 $\sim 2M$）
  - **Complexity = Action (CA)**：$\mathcal{C}_A = \frac{I_{\text{WDW}}}{\pi \hbar}$，Wheeler-DeWitt（WDW）补丁的引力作用量（含空-类光边界项与角点项，满足 Lloyd 上界讨论）
  - **Complexity = Anything (CAny)**：Belin-Myers 等证明无穷多类微分同胚不变的“广义体体积/时间切片积分”在晚期均满足线性增长与冲击波开关效应（Switchback Effect），反映离散线路门定义下复杂度本身非唯一的正则化方案自由度
- **Krylov 复杂度与体对应**：利用 Lanczos 算法在算符或量子态（Spread Complexity）构造正交 Krylov 基 $\{|K_n\rangle\}$ 与三对角 Lanczos 系数 $b_n$；在 JT 引力/SYK 模型中，Spread Complexity 的晚期行为与双侧黑洞虫洞长度 $\langle \ell(t) \rangle$（经正则化后）及量子混沌 Lyapunov 指数存在直接解析映射
- **Python's Lunch 猜想与非等距全息编码（Non-Isometric Codes）**：
  - **Python's Lunch**：当纠缠楔内除了主导最小量子极值面（QES）外还存在非最小极值面（中间出现极大面积“鼓包”与局部极小“颈部”——即“蟒蛇吞象”几何），即便信息在信息论上属于边界的纠缠楔（可重构），从边界解码内部算符的计算复杂度也受极大极小面积差指数压制 $\mathcal{C} \sim \exp\left(\frac{A_{\text{max}} - A_{\text{neck}}}{8 G_N}\right)$
  - **非等距映射（Non-Isometric Maps, Akers-Engelhardt-Harlow-Penington-Vardhan）**：黑洞内部的半经典有效希尔伯特空间维数 $\dim \mathcal{H}_{\text{eff}} \sim e^{S_{\text{rad}}}$（随时间不断增长），但到了 Page 时间后远超精确微观边界希尔伯特空间维数 $e^{S_{\text{BH}}}$；因此从有效体态到基本边界态的全息映射 $V: \mathcal{H}_{\text{eff}} \to \mathcal{H}_{\text{fund}}$ **不可能是等距同构（Isometry）**，必然存在庞大的**零化空间（Null States）**！利用 Haar 随机投影与后选择（Post-selection）模型证明：对**低复杂度（Sub-exponential）**半经典实验，非等距映射依然近似保持内积与局域算符代数不变，只有极高复杂度操作才会撕裂半经典内部时空几何

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚为什么单纯的 RT 纠缠熵无法探测黑洞内部在热化后的漫长演化，以及为什么 Page 时间之后“有效体内部希尔伯特空间比基本黑洞微态空间还大”必然迫使全息字典是一个非等距编码（存在大量体态叠加后在微观希尔伯特空间严格为零的 Null States）。
- **L3 判据**：合上书在 BTZ 或平面 AdS-Schwarzschild 双侧黑洞中，使用 Eddington-Finkelstein（或 Kruskal）坐标计算固定边界时间 $t_L = t_R = t/2$ 处穿越爱因斯坦-罗森桥的极值体积切片 $\text{Vol}(t)$，显式导出在晚期 $t \gg \beta$ 时线性增长率 $\frac{d\mathcal{C}_V}{dt} \propto T S_{\text{BH}} \propto M$；结合冲击波几何（Vaidya/Dray-'t Hooft 移位）验证单冲击波对极值体积引起的延后（Switchback Effect：$t_* \sim \frac{\beta}{2\pi}\ln S_{\text{BH}}$ Scrambling time 削减）。
- **L4 判据**：能构造简单的随机酉算符非等距黑洞内部模型 $V = \sqrt{|P|} \langle 0 |_P U_{\text{bulk}\to B\cup P}$，验证只要算符复杂度（或待测向量数）远小于 $e^{S_{\text{BH}}}$，以极大概率（借助解耦定理 / Haar 测度集中）保持半经典内积 $\langle \psi_i | V^\dagger V | \psi_j \rangle \approx \delta_{ij}$ 误差 $\mathcal{O}(e^{-S_{\text{BH}}/2})$，并阐明它与 Python's Lunch 复杂度障碍之间的定量联系。

#### 常见“伪懂陷阱”
1. **以为“全息地图如果是等距映射（Isometry），就足以在所有时刻描述黑洞内部”**：这是早期全息纠错码的简化图像；在年老黑洞中有效辐射与内部伙伴模式的数量超过黑洞微态数 $e^{S_{\text{BH}}}$，精确等距是不可能的（鸽巢原理禁止将大空间等距嵌入小空间），因此黑洞内部重构本质上依赖于**状态与复杂度依赖的非等距编码**。
2. **认为“既然非等距编码破坏了极端高复杂度下的半经典有效理论，就意味着掉入黑洞的普通宇航员在 Page 时间后会撞到火墙”**：普通低能/低复杂度观测者无法在多项式时间内执行指数级复杂度的边界/辐射解码操作；只要操作复杂度低于指数级，非等距编码给出与平滑视界半经典物理几乎完全不可区分的关联函数。

#### 经典教材与综述锚点
- Susskind, *Computational Complexity and Black Hole Horizons*, Fortsch. Phys. 64 (2016)
- Brown, Roberts, Susskind, Swingle, Zhao, *Holographic Complexity Equals Action?*, Phys. Rev. Lett. 116 (2016)
- Belin, Myers, Ruan, Sárosi, Speranza, *Does Complexity Equal Anything?*, Phys. Rev. Lett. 128 (2022)
- Brown, Gharibyan, Penington, Susskind, *The Python's Lunch: geometric obstructions to decoding Hawking radiation*, JHEP 08 (2020)
- Akers, Engelhardt, Harlow, Penington, Vardhan, *The black hole interior from non-isometric codes and complexity*

---

### TH6.5 弦场论、非微扰弦与矩阵理论
- **分层**：`[分支拓展]` | **前置依赖**：`TH1.2`, `TH3.1`, `TH3.2`, `TH3.3`, `TH3.4` | **解锁下游**：`TH6.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **世界面微扰弦论的局限与弦场论（SFT）动机**：传统世界面微扰展开仅在壳、无法处理质量重整化/真空移位（Vacuum Shift，如快子凝聚与 D-膜衰变）、背景无关性（Background Independence）以及非微扰瞬子 $e^{-1/g_s}$ 贡献的严格归一化；弦场论将世界面一阶量子化理论提升为无限多场（由 BRST 量子数与鬼数标记的弦场 $|\Psi\rangle$）的时空/离壳二次量子化场论
- **Witten 立方开弦场论（OSFT）与闭弦场论（CSFT）**：
  - **OSFT**：以弦中点粘合星积 $*$ 定义作用量 $S = -\frac{1}{g_s}\left(\frac{1}{2}\langle \Psi, Q_B \Psi \rangle + \frac{1}{3}\langle \Psi, \Psi * \Psi \rangle\right)$，精确实现规范不变性 $\delta\Psi = Q_B \Lambda + \Psi * \Lambda - \Lambda * \Psi$；著名成就：**Sen 快子凝聚猜想（Tachyon Condensation）**——无张力 D-膜衰变后的真实真空解（Schnabl 解析解）精确消去 D-膜张力并消灭所有开弦微扰态
  - **CSFT（Zwiebach）**：由于闭弦黎曼面模空间的单元分解无法仅靠三点顶点覆盖，闭弦场论必须包含任意阶多点顶点（$L_\infty$ / Batalin-Vilkovisky 主方程代数结构）；用于严格计算**D-瞬子（ZZ 瞬子）对微扰振幅的规范固定与归一化常数**（解决世界面零模发散，与矩阵模型/局域化结果精确吻合，Sen 等人突破）
- **矩阵理论（BFSS 与 IKKT 矩阵模型）**：
  - **BFSS（Banks-Fischler-Shenker-Susskind）**：11 维 M-理论在无限动量系（DLCQ）中对偶于 $N$ 个 D0-膜的 0+1 维超对称矩阵量子力学（16 个超荷的 $SU(N)$ SYM）；时空坐标从矩阵本征值涌现，超引力子多体散射从矩阵单圈/双圈有效势浮现
  - **IKKT（Ishibashi-Kawai-Kitazawa-Tsuchiya）**：0+0 维纯矩阵积分（由 10D $\mathcal{N}=1$ SYM 维度约化至一点），被提议为非微扰 Type IIB 超弦理论的建设性定义（时空与因果结构在 $N \to \infty$ 鞍点处自发涌现）
- **无张力弦极限与高自旋引力接口**：$\text{AdS}_3 \times S^3 \times T^4$（$k=1$ 最小 NS-NS 通量）及 $\text{AdS}_5 \times S^5$（自由 $\mathcal{N}=4$ SYM 对偶 $\lambda \to 0$）极限下，弦张力趋于零，无限多高自旋无质量规范对称性（Vasiliev 高自旋引力理论与 Klebanov-Polyakov 临界 $O(N)$ 模型全息）显现

#### 硬核自检判据
- **L2 判据**：能讲清楚为什么普通世界面 Polyakov 路径积分在面对快子真空移位或有质量态圈图质量偏移时会出现红外发散，而弦场论通过引入离壳弦场和 BV 主方程可以系统消去这些伪奇点；能区分 BFSS（0+1D 矩阵量子力学，描述 11D M-理论 DLCQ）与 IKKT（0+0D 矩阵积分，提议描述 Type IIB 弦论）的维度与物理定位。
- **L3 判据**：合上书验证 Witten 立方 OSFT 作用量在规范变换 $\delta\Psi = Q_B\Lambda + \Psi*\Lambda - \Lambda*\Psi$ 下的不变性（用到 $Q_B^2 = 0$、导子律 $Q_B(A*B) = (Q_B A)*B + (-1)^{|A|}A*(Q_B B)$、结合律及环迹性）；在最低截断（Level-0 近似，只保留快子标量场 $T$）下计算 OSFT 的三次势能极小值，验证负势能密度已经逼近 D25-膜张力（$\sim 68\%$，高阶截断与 Schnabl 解析解精确达到 $100\%$）。
- **L4 判据**：能读懂 Zwiebach 闭弦场论的几何顶点分解（满足 BV 主方程 $\frac{1}{2}\{S, S\} + \hbar \Delta S = 0$），并解释 Sen 如何利用闭弦场论解决 $c=1$ 矩阵模型或 2D 弦论中 D-瞬子振幅的“超鬼数零模与开弦快子零模”对消问题，以严格算出非微扰阶系数 $e^{-1/g_s}$ 的前因子。

#### 常见“伪懂陷阱”
1. **认为“弦场论只是把无限多个粒子场塞进一个冗长拉格朗日量，没有实质物理进展”**：弦场论不仅是微扰论的离壳严格化工具（如解决质量偏移与真空移位），近年来更是首次通过**纯弦论内部工具**直接严谨算出非微扰 D-瞬子振幅的前置常数（无需绕道全息对偶），并在微扰展开中严格保持幺正性与交叉对称性。
2. **混淆 BFSS 矩阵模型的大 $N$ 极限与普通 AdS/CFT 的大 $N$ 极限**：BFSS 中的 $N$ 是离散光锥动量量子数（$P^+ = N/R$），在 $N \to \infty$ 且 $R \to \infty$ 极限下才恢复未紧化的 11D 洛伦兹对称平直 M-理论；而在 10D/0+1D 的 't Hooft 极限下（D0-膜黑洞全息），D0-膜量子力学对应的是非共形的近视界几何而非纯 AdS。

#### 经典教材与综述锚点
- Erbin, *String Field Theory: A Modern Introduction*, Lecture Notes in Physics 980
- Zwiebach, *Closed string field theory: Quantum action and the Batalin-Vilkovisky master equation*, Nucl. Phys. B 390 (1993)
- Banks, Fischler, Shenker, Susskind, *M Theory As A Matrix Model: A Conjecture*, Phys. Rev. D 55 (1997)
- Ishibashi, Kawai, Kitazawa, Tsuchiya, *A Large-N Reduced Model as Superstring*, Nucl. Phys. B 498 (1997)

---

### TH6.6 量子引力中的纠缠、因果与能量条件
- **分层**：`[核心必通]` | **前置依赖**：`TH3.4`, `TH3.7`, `TH4.4`, `TH5.3`, `TH5.4`, `COS1.2`, `COS1.4` | **解锁下游**：`TH6.1`, `TH6.3`, `TH6.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- **经典能量条件的量子失效与平均化**：量子场论由于 Casimir 效应与真空挤压态，局域点态能量条件（WEC, NEC $T_{kk} \ge 0$）必然在局部区域被负能量密度破坏；因而经典奇点定理、面积定理和拓扑监督依赖的局域 NEC 必须被替换为非局域/量子推广
- **平均零能量条件（ANEC）**：沿完整无界非共轭零测地线积分 $\int_{-\infty}^{+\infty} d\lambda \, T_{kk}(\lambda) \ge 0$；在平直时空中可由**相对熵单调性**（Faulkner-Leigh-Parrikar-Wang）及**因果性/光锥 OPE（Hartman-Kundu-Tajdini）**严格证明，并在 AdS/CFT 中由边界-体因果楔嵌套（Causal Wedge Inclusion，Gao-Wald 定理）得到非微扰几何支撑
- **量子零能量条件（QNEC）与量子聚焦猜想（QFC）**：
  - **QFC（Bousso-Fisher-Leichenauer-Wall）**：将经典广义相对论的聚焦定理（$\theta \equiv \frac{d A}{d\lambda}/A$ 满足 $\theta' \le 0$）量子化，定义**量子膨胀（Quantum Expansion）** $\Theta \equiv \frac{4 G_N}{\mathcal{A}} \frac{\delta S_{\text{gen}}}{\delta V(y)}$（变分包含面积项与体纠缠熵泛函导数），猜想沿零测地线汇满足 $\frac{d \Theta}{d \lambda} \le 0$
  - **QNEC**：在平直零面（$\theta = \sigma = 0$，且令 $G_N \to 0$ 解耦引力反作用）下，QFC 直接退化为纯量子场论的局域不等式——能动量张量零分量期望值下界由纠缠熵沿零方向的二阶泛函导数给出：$\langle T_{kk}(y) \rangle \ge \frac{\hbar}{2\pi} S''_{\text{out}}(y)$（已由半经典/代数 QFT 与全息双法严格证明）
- **广义第二定律（GSL）与全息 $c$-定理**：由 QFC 直接推导出黑洞及加速视界（含宇宙学视界）的**广义热力学第二定律** $\frac{d S_{\text{gen}}}{d\lambda} \ge 0$（Wall）；在 AdS/CFT 中，体空间经典 NEC 结合 Einstein 方程与全息纠缠熵，推导出全息 **$c/a$-定理**（Myers-Sinha），并建立量子能量条件与**信息论因果约束（No-bulk-shortcuts / 纠缠楔包含因果楔）**之间的严密闭环

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚为什么经典 NEC 在量子世界中失效（真空负能量涨落，如挤压真空与 Hawking 辐射通量）却没有破坏黑洞热力学与阻止时间机器禁令；能精确说出 ANEC（沿整条零测地线的全局积分非负）与 QNEC（单点局域能量密度可以被负的，但负值幅度受限于该点纠缠熵的二阶零导数 $S''$）的物理区别。
- **L3 判据**：合上书从经典 Raychaudhuri 方程 $\frac{d\theta}{d\lambda} = -\frac{1}{d-2}\theta^2 - \sigma_{ab}\sigma^{ab} - 8\pi G_N T_{kk}$ 出发，说明经典聚焦如何依赖 $T_{kk} \ge 0$；通过将面积替换为 $4G_N S_{\text{gen}}$ 对零切片形变求一阶和二阶变分，显式展示如何在 $G_N \to 0$ 与平坦零超平面（$\theta = \sigma = 0$）极限下从量子聚焦猜想 $\frac{d\Theta}{d\lambda} \le 0$ 导出 QNEC 不等式 $\langle T_{kk} \rangle \ge \frac{1}{2\pi} S''_{\text{out}}$；利用全息 Ryu-Takayanagi 曲面或径向流方程在 $\text{AdS}_{d+1}$ 畴壁解中利用经典 NEC（$T^t_t - T^z_z \le 0$）推导全息 $a$-定理函数 $a(z) \propto (A'(z))^{1-d}$ 的单调性 $a'(z) \ge 0$。
- **L4 判据**：能追踪利用半空间/零截断模哈密顿量（Half-sided Modular Inclusion, `TH5.4`）与相对熵单调性证明 ANEC 与 QNEC 的代数路径（Faulkner-Balakrishnan-Khandker-Wang），理解为何 QNEC 中的“对角二阶导数项”在光锥上与局部算符 OPE（Light-ray operators）相关联，以及如何用受限 QFC（Restricted QFC）规避早期局部奇异形变引起的反例。

#### 常见“伪懂陷阱”
1. **认为“量子零能量条件 QNEC 证明了单点能量密度 $\langle T_{kk} \rangle$ 必须非负，或者必须等于某个正数”**：QNEC **允许** $\langle T_{kk}(y) \rangle < 0$（事实上自由标量场的某些双粒子态可以构造局域负能量密度），它约束的是：若某处出现负能量密度，其量子态的纠缠熵在沿零面形变时必须相应地具有足够大的负曲率（凹性 $S''_{\text{out}} < 0$），从而防止构造可穿越虫洞或违反广义第二定律。
2. **忽略 QFC 中高阶导数/有效场论修正或非微扰视界交叉的适用边界**：标准的 QFC 在半经典爱因斯坦引力 + 局域 QFT 框架下成立；当存在强曲率高导数引力修正（如 Gauss-Bonnet 项或弦论 $\alpha'$ 修正）时，广义熵中的面积项 $\frac{A}{4G_N}$ 必须替换为带外曲率修正的 Dong/Wall 全息动力学熵，且需要附加有效场论截断条件（Restricted QFC）。

#### 经典教材与综述锚点
- Bousso, Fisher, Leichenauer, Wall, *Quantum focusing conjecture*, Phys. Rev. D 93 (2016)
- Bousso, Fisher, Koeller, Leichenauer, Wall, *Proof of the Quantum Null Energy Condition*, Phys. Rev. D 93 (2016)
- Balakrishnan, Faulkner, Khandker, Wang, *A General Proof of the Quantum Null Energy Condition*, JHEP 09 (2019)
- Hartman, Kundu, Tajdini, *Averaged Null Energy Condition from Causality*, JHEP 07 (2017)
- Myers & Sinha, *Holographic c-theorems in arbitrary dimensions*, JHEP 01 (2011)

---

### TH6.7 广义黑洞微态与 Fuzzball / 弦星前沿
- **分层**：`[分支拓展]` | **前置依赖**：`TH3.3`, `TH3.4`, `TH5.5`, `TH6.3`, `TH6.5`, `COS1.4` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **Strominger-Vafa 里程碑与弦/黑洞对应原理**：利用 Type IIB 弦论在 $K3 \times S^1$ 或 $T^5$ 上的 D1-D5-P 束缚态在弱耦合开弦 D-膜极限下的 BPS 态计数（2D $\mathcal{N}=(4,4)$ 超共形场论的 Cardy 公式），首次从微观量子自由度精确复现了 5D 极值黑洞的 Bekenstein-Hawking 宏观视界熵 $S = 2\pi\sqrt{N_1 N_5 N_p}$；Horowitz-Polchinski 提出任意非超对称黑洞在引力耦合 $g_s^2 N \sim 1$ 处平滑过渡为自引力激发长弦团（**String Correspondence Principle**）
- **Mathur Fuzzball 提案与微态几何（Microstate Geometries）**：为彻底消除信息悖论，Fuzzball 认为经典带平滑无毛视界的黑洞只是粗粒几何平均，每一个真实的量子黑洞纯微态对应一个**无视界（Horizonless）、无奇点、由弦论紧化与拓扑泡泡（Topological Bubbles / Fluxes）支撑的光滑或微扰弦尺度几何（Superstrata 等）**；经典视界处实际存在结构化量子边界，反射并编码出射辐射信息，而宏观黑洞热力学面积对应所有微态几何包裹包络线的粗粒大小
- **Horowitz-Polchinski 弦星（String Stars）与 Hagedorn 极限**：紧致欧氏时间圆周 $S^1_\beta$ 上的热缠绕模（Thermal Winding Modes）在接近 Hagedorn 温度 $\beta_H$ 时变轻并发生凝聚，在 $d < 7$ 非紧空间维数下形成空间延展的自引力束缚态解（Horowitz-Polchinski 鞍点）；近年 Chen-Maldacena-Witten 深入剖析非超对称弦星与小黑洞在欧氏热力学相图中的拓扑连接以及其与无缠绕电荷约束（Index vs 拓扑保护）的张力
- **近极端黑洞的量子修正（Schwarzian 零模崩溃）**：近极端 Reissner-Nordström 与 Kerr 黑洞长期被半经典直觉认为在零温极限存在巨大简并基态熵 $e^{S_0}$ 且存在有限质量能隙；Iliesiu-Turiaci 等将近视界 $\text{AdS}_2 \times S^2$ 喉部的 **Schwarzian 软模量子涨落**（`TH4.6`, `TH6.3`）精确量子化，证明非超对称近极端黑洞在极低温 $T \lesssim M_{\text{gap}} \sim (G_N M^3)^{-1}$ 处半经典热力学彻底崩溃：温度-熵关系由线性变为 $S \sim S_0 + \frac{3}{2}\ln T$（状态密度在极值阈值处连续趋零，非超对称黑洞**没有**微观简并基态能隙，与超对称 BPS 黑洞受保护的大简并截然不同）

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚 Strominger-Vafa 微观计数是如何靠“超对称 BPS 保护跨越弱-强耦合”实现的，以及它为何不足以直接回答“黑洞蒸发过程中的幺正信息编码机制”；能讲清楚为什么非超对称近极端黑洞（如接近极端的带电/旋转天体黑洞）一旦把 $\text{AdS}_2$ 颈部的 Schwarzian 量子涨落算进去，就不会像早期半经典图像认为的那样拥有宏观的零温简并基态。
- **L3 判据**：合上书用 D1-D5-P 系统在 $T^4 \times S^1$ 紧化下的 2D 有效西格玛模型中心荷 $c = 6 N_1 N_5$ 结合 2D CFT Cardy 公式 $S = 2\pi\sqrt{\frac{c}{6} N_p}$，显式推导 5D 极值黑洞熵 $S_{\text{BH}} = 2\pi\sqrt{N_1 N_5 N_p}$；在 4D 欧氏时空中写下 Horowitz-Polchinski 耦合了引力的缠绕态（Winding Mode $\chi$）与度规扰动 $\varphi$ 的有效作用量，由标度平衡估计弦星特征尺寸 $R_* \sim \ell_s / \sqrt{T_H - T}$（或随质量/耦合变化的标度律）并在 $g_s M \ell_s \sim 1$ 处验证熵与黑洞量级匹配 $S_{\text{string}} \sim S_{\text{BH}}$。
- **L4 判据**：能跟踪近极端 Kerr/Reissner-Nordström 黑洞向 $\text{AdS}_2 \times S^2$ 的维度约化，识别导致 $T \to 0$ 经典行为崩溃的零模（包括 $SL(2,\mathbb{R})$ 边界引力软模与 $SU(2)/U(1)$ 旋转/规范零模），从 JT 引力单圈配分函数推导态密度 $\rho(E) \sim e^{S_0}\sinh(2\pi\sqrt{2 C E})$ 的低能平方根边缘行为 $\sqrt{E}$（无能隙），并能客观对比 Fuzzball 微态几何（能显式构造大族 D1-D5-P Superstrata 解，但一般认为超引力光滑解能否覆盖全量子熵 $\sim e^{S_{\text{BH}}}$ 的全部方向尚有争议）与量子极端面/岛屿范式的互补与张力。

#### 常见“伪懂陷阱”
1. **误以为“Fuzzball 提案已经被证明涵盖了所有黑洞微观态，所以不存在光滑视界”**：对于超对称 D1-D5-P 体系，Bena-Warner 等人确实构筑了规模宏大的光滑无视界微态几何（Superstrata），但严格统计计数表明光滑无视界**经典超引力几何**只捕捉到全部黑洞熵的一小部分或特定扇区，真正的一般微观态包含高度量子/弦尺度激发（非几何态），且 Fuzzball 与“有效低能观察者穿过视界的互补性/ER=EPR”之间仍有活跃碰撞。
2. **把超对称 BPS 近极端黑洞的性质直接套用到非超对称（如现实天体物理近极端 Kerr）黑洞**：在 $\mathcal{N} \ge 2$ 超对称情形，超群 Schwarzian（$\mathcal{N}=2$ 或 $\mathcal{N}=4$ JT 引力）确实保护了一个与极值能量严格分离的能隙以及宏观 $e^{S_0}$ 零能简并基态；但对没有超对称保护的普通带电/旋转近极端黑洞，单圈 Schwarzian 修正直接抹平了能隙并压低低温态密度至连续趋零。

#### 经典教材与综述锚点
- Strominger & Vafa, *Microscopic Origin of the Bekenstein-Hawking Entropy*, Phys. Lett. B 379 (1996)
- Mathur, *The fuzzball proposal for black holes: An elementary review*, Fortsch. Phys. 53 (2005)
- Bena, Martinec, Mathur, Warner, *Fuzzballs and Microstate Geometries: Black-Hole Structure in String Theory*
- Horowitz & Polchinski, *A Correspondence Principle for Black Holes and Strings*, Phys. Rev. D 55 (1997)
- Iliesiu & Turiaci, *The statistical mechanics of near-extremal black holes*, Adv. Theor. Math. Phys. 25 (2021)
