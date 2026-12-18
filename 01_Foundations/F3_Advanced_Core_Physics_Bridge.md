---
module: "F3"
domain: "01_Foundations"
title: 高阶基础物理桥接
node_count: 6
core_count: 5
branch_count: 1
interface_count: 0
tags:
  - foundations
  - mechanics
  - electrodynamics
  - quantum-mechanics
  - statistical-physics
  - thermal-qft
---

# F3 · 高阶基础物理桥接（Advanced Core Physics Bridge）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块并非本科四大力学的简单复述，而是面向理论物理博士生的**高阶深化与场论桥接层**：将经典分析力学升维至辛几何与 Dirac 约束系统，将经典电动力学连接至协变格林函数与经典软定理，将高阶量子力学对接至 $S$-矩阵解析性与几何相位，并通过路径积分鞍点/瞬子、Wilson 重整化群以及有限温/非平衡场论，无缝衔接上游数学底座与下游 QCD、电弱相变、形式场论与早期宇宙学研究。

---

## 模块内部依赖图

```mermaid
flowchart LR
    F3_1["F3.1 分析力学、辛几何与 Noether"]
    F3_2["F3.2 协变电动力学与经典辐射"]
    F3_3["F3.3 散射理论与几何相位"]
    F3_4["F3.4 路径积分与瞬子量子力学"]
    F3_5["F3.5 统计力学与 Wilson 重整化群"]
    F3_6["F3.6 有限温与非平衡量子场论"]

    F3_1 --> F3_2
    F3_1 --> F3_3
    F3_1 --> F3_4
    F3_2 --> F3_3
    F3_3 --> F3_4
    F3_4 --> F3_5
    F3_4 --> F3_6
    F3_5 --> F3_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **F3.1** | 分析力学、辛几何与 Noether 定理 | `[核心必通]` | `F2.1`, `F6.7`, `F7.1`, `F7.2`, `F7.3`, `F7.5`, `F7.6`, `F7.7`, `F8.6` | `F1.3`, `F3.2`, `F3.3`, `F3.4`, `F4.3`, `EW6.1`, `TH1.1`, `TH7.1`, `TH7.2`, `COS1.1`, `COS4.2`, `COS6.5` | 待测 | L3 |
| **F3.2** | 协变电动力学、格林函数与经典辐射 | `[核心必通]` | `F1.2`, `F2.1`, `F3.1`, `F6.2`, `F6.3`, `F6.4`, `F6.5`, `F6.6`, `F7.7`, `F8.1`, `F8.2`, `F8.3`, `F8.6`, `F8.7` | `F1.5`, `F3.3`, `QCD7.7`, `QCD8.3`, `EW6.1`, `EW6.4`, `EW6.5`, `EW6.6`, `TH4.5`, `TH7.1`, `TH7.3`, `COS1.6`, `COS4.3`, `COS6.3`, `COS6.4`, `COS6.6`, `CM6.3`, `CM6.6`, `QP5.4` | 待测 | L3 |
| **F3.3** | 高阶量子力学：散射理论与几何相位 | `[核心必通]` | `F1.2`, `F2.1`, `F3.1`, `F3.2`, `F6.5`, `F6.6`, `QP6.1`, `QP6.4`, `QP6.6`, `QP6.7` | `F1.5`, `F3.4`, `QCD4.3`, `QCD8.1`, `QCD8.2`, `QCD8.3`, `QCD8.4`, `EW6.2`, `EW6.3`, `EW6.5`, `TH4.6`, `COS2.4` | 待测 | L3 |
| **F3.4** | 路径积分量子化进阶 | `[核心必通]` | `F1.2`, `F3.1`, `F3.3`, `F6.7`, `F7.5`, `TH7.1`, `TH7.5`, `QP6.1`, `QP6.2` | `F1.3`, `F1.7`, `F3.5`, `F3.6`, `F4.4`, `F5.4`, `QCD4.6`, `TH1.2`, `COS3.3`, `QP5.4` | 待测 | L3 |
| **F3.5** | 统计力学、相变与 Wilson 重整化群 | `[核心必通]` | `F1.4`, `F3.4`, `F9.2`, `F9.3`, `F9.4`, `F9.6` | `F3.6`, `F4.4`, `F5.4`, `QCD3.1`, `QCD4.6`, `QCD8.1`, `TH1.5`, `TH1.6`, `TH5.3`, `COS3.2`, `COS6.1`, `COS6.2`, `COS6.3`, `CM6.2`, `CM6.3`, `CM6.7` | 待测 | L3 |
| **F3.6** | 有限温与非平衡量子场论 | `[分支拓展]` | `F1.4`, `F3.4`, `F3.5`, `F9.3`, `F9.5`, `F9.7` | `F4.7`, `QCD4.7`, `QCD7.3`, `QCD7.5`, `QCD7.6`, `EW3.7`, `EW5.5`, `TH5.4`, `COS3.1`, `COS3.2`, `COS3.5` | 待测 | L2 |

---

## 节点详细档案

### F3.1 分析力学、辛几何与 Noether 定理
- **分层**：`[核心必通]` | **前置依赖**：`F2.1`, `F6.7`, `F7.1`, `F7.2`, `F7.3`, `F7.5`, `F7.6`, `F7.7`, `F8.6` | **解锁下游**：`F1.3`, `F3.2`, `F3.3`, `F3.4`, `F4.3`, `EW6.1`, `TH1.1`, `TH7.1`, `TH7.2`, `COS1.1`, `COS4.2`, `COS6.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 变分原理、奇异拉格朗日量的 Legendre 变换、Hamilton 正则方程与相空间流
- 辛几何语言：辛 2-形式 $\omega = dp_i \wedge dq^i$、正则变换与母函数、Poisson 括号 $\{f,g\}_{\text{PB}}$、Liouville 定理、Hamilton-Jacobi 方程与可积系统的作用量-角变量
- Dirac-Bergmann 约束系统分析：初级与次级约束、第一类约束（First-class，规范对称性生成元）vs 第二类约束（Second-class）、Dirac 括号 $\{f,g\}_D$ 构造及其向规范场量子化与 BRST 的过渡
- Noether 第一定理（整体连续对称性与在壳守恒流 $\partial_\mu J^\mu = 0$、Belinfante-Rosenfeld 对称化能动张量）与 Noether 第二定理（局域规范对称性与离壳微分恒等式，如 Bianchi 恒等式与流恒等式）
- 经典场论中的正则对易结构、Hilbert 能动张量 $T_{\mu\nu} = \frac{2}{\sqrt{-g}}\frac{\delta S}{\delta g^{\mu\nu}}$ 与对称性生成元的相空间实现

#### 硬核自检判据
- **L2 判据**：能立刻识别一个经典场论中的第一类与第二类约束（如 Maxwell 场的 $\Pi^0 \approx 0$ 与高斯律 $\nabla\cdot\mathbf{E} \approx 0$ 为第一类约束，而 Proca 有质量矢量场中二者构成第二类约束），并能清晰区分 Noether 第一定理（全局对称性 $\to$ 守恒荷）与第二定理（局域规范对称性 $\to$ 微分恒等式）。
- **L3 判据**：合上书完成自由 Maxwell 场的完整 Dirac 约束分析：验证 $\Pi^0 \approx 0$ 的时间演化导出高斯律约束，并在辐射规范 $A^0 = 0, \nabla\cdot\mathbf{A} = 0$ 下显式计算 Dirac 括号 $\{A_i(\mathbf{x}), \Pi^j(\mathbf{y})\}_D = \left(\delta_i^j - \frac{\partial_i\partial^j}{\nabla^2}\right)\delta^3(\mathbf{x}-\mathbf{y})$；推导电磁场的 Noether 正则能动张量并通过加上 Belinfante 超势项证明其与 Hilbert 能动张量一致。
- **L4 判据**：能将 Dirac 约束分析与辛几何方法应用于广义相对论的 ADM $3+1$ 分解（Hamiltonian 约束与动量约束的 Dirac 代数）、带渐近边界的协变相空间形式（Covariant Phase Space / Wald-Zoupas 荷），或相对论点粒子/超对称粒子的重参数化与 $\kappa$-对称性约束系统。

#### 常见“伪懂陷阱”
1. **误以为正则能动张量自动对称且规范不变**：由 Noether 第一定理直接算出的 Maxwell 正则 $T^{\mu\nu}_{\text{can}}$ 既不对称也不规范不变，必须补加散度恒为零的 Belinfante 改进项 $\partial_\lambda \chi^{\lambda\mu\nu}$（$\chi^{\lambda\mu\nu} = -\chi^{\mu\lambda\nu}$）才能得到物理能动张量。
2. **遗漏对称变换下的全散度项**：Noether 定理只需作用量不变，允许 $\delta \mathcal{L} = \partial_\mu K^\mu$（如 Galilei 变换、时空平移或超对称变换）；忽略 $K^\mu$ 会直接算错守恒流并漏掉中心荷或关键边界项。
3. **在求 Poisson 括号之前直接代入约束**：所有约束都是相空间子流形上的弱等式（Weak equality $\approx 0$），必须在完成 Poisson 括号求导后才能代入；只有过渡到 Dirac 括号后，才允许将第二类约束作为强等式消元。

#### 经典教材与综述锚点
- Arnold, *Mathematical Methods of Classical Mechanics*
- Goldstein, Poole & Safko, *Classical Mechanics*, Ch. 8–10 & Ch. 13
- Henneaux & Teitelboim, *Quantization of Gauge Systems*, Ch. 1–3
- Dirac, *Lectures on Quantum Mechanics*

---

### F3.2 协变电动力学、格林函数与经典辐射
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F2.1`, `F3.1`, `F6.2`, `F6.3`, `F6.4`, `F6.5`, `F6.6`, `F7.7`, `F8.1`, `F8.2`, `F8.3`, `F8.6`, `F8.7` | **解锁下游**：`F1.5`, `F3.3`, `QCD7.7`, `QCD8.3`, `EW6.1`, `EW6.4`, `EW6.5`, `EW6.6`, `TH4.5`, `TH7.1`, `TH7.3`, `COS1.6`, `COS4.3`, `COS6.3`, `COS6.4`, `COS6.6`, `CM6.3`, `CM6.6`, `QP5.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 麦克斯韦理论的显式洛伦兹协变表述：$F_{\mu\nu} = \partial_\mu A_\nu - \partial_\nu A_\mu$、对偶张量 $\tilde{F}^{\mu\nu}$、电磁不变量（$\mathbf{E}^2 - \mathbf{B}^2$ 与 $\mathbf{E}\cdot\mathbf{B}$）、Lorentz 力与电磁场应力-能量张量
- 达朗贝尔算符 $\Box$ 的格林函数：推迟（Retarded $G_R$）、超前（Advanced $G_A$）与费曼（Feynman $G_F$）格林函数的复频率极点绕行处方、因果性及 Huygens 原理在偶维与奇维时空中的差异
- 相对论运动点电荷的 Liénard-Wiechert 势、近区速度场与远区 $1/R$ 辐射场分解、Larmor 公式的协变推广（Liénard 功率公式）与同步辐射角分布/频谱特征
- 多极辐射展开（电偶极/磁偶极/电四极）与线性化引力四极辐射类比；Abraham-Lorentz-Dirac (ALD) 辐射反作用方程、跑飞解（Runaway solutions）、预加速与有效场论视角的 Landau-Lifshitz 约化
- 经典低频韧致辐射（Soft Bremsstrahlung）向 Weinberg 软光子定理及渐近电磁记忆效应（Electromagnetic Memory Effect）的经典接口

#### 硬核自检判据
- **L2 判据**：看到复 $\omega$-平面上的传播子极点移位（$\omega \pm i\varepsilon$ 等），能立刻指认对应的时域边界条件（推迟/超前/费曼）；能从洛伦兹因子快速判断超相对论粒子垂直加速（同步辐射功率 $\propto \gamma^4$）与平行加速的辐射差异。
- **L3 判据**：合上书用复围道积分严格导出 4 维推迟格林函数 $G_R(x) = \frac{\theta(x^0)}{2\pi}\delta(x^2) = \frac{\delta(x^0 - |\mathbf{x}|)}{4\pi |\mathbf{x}|}$，并由此推导 Liénard-Wiechert 势与加速电荷的远区辐射场；计算瞬时散射（初四速 $u_i^\mu \to$ 末四速 $u_f^\mu$）在低频 $\omega \to 0$ 极限下的经典辐射振幅，导出经典软因子 $\propto \left(\frac{u_f^\mu}{u_f\cdot k} - \frac{u_i^\mu}{u_i\cdot k}\right)$ 并验证其满足 $k_\mu \tilde{J}^\mu(k) = 0$。
- **L4 判据**：能把 ALD 方程中的电磁自能发散（$\propto 1/r_0$）与跑飞解理解为一个经典的 EFT 紫外截断与高阶导数算符约化问题（利用微扰阶次约化导出无病态解的 Landau-Lifshitz 方程），并将推迟格林函数方法推广到弯曲时空（DeWitt-Brehme 尾项）或后闵可夫斯基经典引力波辐射计算。

#### 常见“伪懂陷阱”
1. **误以为“信号严格在光锥面上传播”对所有时空维度成立**：严格 Huygens 原理仅在 $D = 4, 6, 8, \dots$（偶维 $\ge 4$）平直时空成立；在 $D = 3$ 维平直时空（如无限长导线柱对称辐射）或任意弯曲时空中，推迟格林函数在光锥内部具有非零尾项（Tail）。
2. **把“加速电荷辐射”与“等效原理”简单对立**：均匀引力场中静止电荷与自由落体电荷是否被探测到辐射，取决于渐近辐射区的定义与观察者的世界线（Rindler 视界与非局域场构型），不能脱离全局时空与观察者只谈局域四加速度。
3. **把 ALD 方程的跑飞解或预加速当作真实物理效应**：病态特征时间 $\tau_0 = \frac{2e^2}{3mc^3} \sim \alpha \frac{\hbar}{mc^2}$ 远小于电子康普顿时间，经典点粒子电动力学在该标度下早已被 QED 替代，高阶导数项只应在微扰意义下按 Landau-Lifshitz 方案迭代处理。

#### 经典教材与综述锚点
- Jackson, *Classical Electrodynamics*, Ch. 6, 9, 11, 14 & 16
- Landau & Lifshitz, *The Classical Theory of Fields* (Vol. 2), Ch. 3–4 & Ch. 8–9
- Zangwill, *Modern Electrodynamics*, Ch. 20 & Ch. 23
- Weinberg, *Gravitation and Cosmology* / *The Quantum Theory of Fields* Vol. 1, Ch. 13 (软光子经典-量子对照)

---

### F3.3 高阶量子力学：散射理论与几何相位
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F2.1`, `F3.1`, `F3.2`, `F6.5`, `F6.6`, `QP6.1`, `QP6.4`, `QP6.6`, `QP6.7` | **解锁下游**：`F1.5`, `F3.4`, `QCD4.3`, `QCD8.1`, `QCD8.2`, `QCD8.3`, `QCD8.4`, `EW6.2`, `EW6.3`, `EW6.5`, `TH4.6`, `COS2.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 形式散射理论：Møller 波算符 $\Omega_\pm$、Lippmann-Schwinger 方程 $|\psi^{(\pm)}\rangle = |\phi\rangle + \frac{1}{E - H_0 \pm i\varepsilon} V |\psi^{(\pm)}\rangle$、$T$-矩阵与 Born 级数收敛条件
- 分波展开（Partial-wave expansion）、相移 $\delta_l(k)$、光学定理 $\operatorname{Im} f(0) = \frac{k}{4\pi}\sigma_{\text{tot}}$、有效力程展开（Effective Range Expansion: $k\cot\delta_0 = -\frac{1}{a_0} + \frac{1}{2} r_0 k^2 + \cdots$）与低能散射长度/幺正极限
- $S$-矩阵的复动量与复能量解析结构：束缚态（正虚 $k$ 轴极点）、虚态（负虚 $k$ 轴极点）、共振态（第二黎曼面下半平面 Breit-Wigner 极点）与 Levinson 定理
- 绝热演化与几何相位：参数空间中的 Berry 联络 $\mathcal{A}_n(\mathbf{R}) = i\langle n(\mathbf{R})|\nabla_{\mathbf{R}} n(\mathbf{R})\rangle$、Berry 曲率 $\mathcal{F}_n = d\mathcal{A}_n$、简并态的非阿贝尔 Wilczek-Zee 联络与参数空间磁单极/Chern 数
- 开放量子系统与量子信息接口：密度矩阵 $\rho$、约化密度矩阵 $\rho_A = \operatorname{Tr}_B \rho$、冯·诺依曼纠缠熵 $S_A = -\operatorname{Tr}(\rho_A \ln \rho_A)$、环境诱导退相干（Decoherence）与 Lindblad 主方程结构

#### 硬核自检判据
- **L2 判据**：看到强子谱学、核物理或冷原子文献中的散射振幅参数化（如有效力程展开、Flatté 或 K-matrix），能立刻判断束缚态、虚态与共振态在复 $k$-平面与第一/第二复 $E$-黎曼面上的极点位置；能把 Berry 联络严格对应到主 $U(1)$-丛上的规范联络。
- **L3 判据**：合上书由 Lippmann-Schwinger 方程推导出 $s$-波短程势（如方势阱或正规化 $\delta$ 势）的相移与有效力程展开，并验证分波幺正性 $S_l(k) = e^{2i\delta_l(k)}$ 与光学定理；独立计算二能级自旋在缓变外磁场 $\mathbf{B}(t)$ 下的 Berry 联络与曲率，证明其在 $\mathbf{B}$-空间表现为原点处的“电荷 $1/2$ 磁单极”并导出闭合回路 Berry 相位 $\gamma = -\frac{1}{2}\Omega$；计算两比特纯态的约化密度矩阵与纠缠熵并检验 Schmidt 分解。
- **L4 判据**：能在奇特强子态与低能核有效场论（如近阈值 $X(3872)$、氘核与多道耦合问题）中运用 Weinberg 复合度判据与多道 $S$-矩阵解析延拓，或在场论与早期宇宙退相干研究中处理绝热 Berry 曲率诱导的有效 Wess-Zumino 项与开放系统约化密度矩阵演化。

#### 常见“伪懂陷阱”
1. **误把共振态极点画在第一（物理）黎曼面**：因果性与幺正性禁止 $S$-矩阵在第一黎曼面复能量平面出现实轴以外的极点；不稳定粒子与共振态的极点必然藏在穿过正实轴幺正割线后的**第二黎曼面**（$E_R = M - i\Gamma/2$）。
2. **以为 Berry 相位能靠重新定义波函数相位消除**：本征态的局域规范变换 $|n(\mathbf{R})\rangle \to e^{i\alpha(\mathbf{R})}|n(\mathbf{R})\rangle$ 仅使 Berry 联络作规范移动 $\mathcal{A}_n \to \mathcal{A}_n - \nabla_{\mathbf{R}}\alpha$，沿闭合回路的积分（模 $2\pi$）等于曲面内的 Berry 曲率通量，是严格可测的规范不变量。
3. **盲信低能区 Born 近似一定可靠**：当势阱存在近阈值浅束缚态或虚态（散射长度 $|a_0| \gg r_0$）时，低能散射进入非微扰强耦合区，一阶 Born 近似完全失效且破坏分波幺正性，必须对气泡链全阶重求和。

#### 经典教材与综述锚点
- Sakurai & Napolitano, *Modern Quantum Mechanics*, Ch. 5–6
- Taylor, *Scattering Theory: The Quantum Theory of Nonrelativistic Collisions*
- Weinberg, *Lectures on Quantum Mechanics*, Ch. 8 & Ch. 12
- Shapere & Wilczek (eds.), *Geometric Phases in Physics*

---

### F3.4 路径积分量子化进阶
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F3.1`, `F3.3`, `F6.7`, `F7.5`, `TH7.1`, `TH7.5`, `QP6.1`, `QP6.2` | **解锁下游**：`F1.3`, `F1.7`, `F3.5`, `F3.6`, `F4.4`, `F5.4`, `QCD4.6`, `TH1.2`, `COS3.3`, `QP5.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 实时与欧几里得（虚时 $t = -i\tau$）路径积分、时间排序算符的自然涌现与 $T \to \infty(1-i\varepsilon)$ 基态投影机制
- 鞍点近似（Steepest Descent / 半经典 WKB 展开）：涨落泛函行列式 $\det(-\partial_\tau^2 + V''(x_{\text{cl}}))$、Gel'fand-Yaglom 行列式求值定理与焦点/Maslov 指标
- 欧几里得隧穿与瞬子量子力学（对称双势阱）：单瞬子解、时间平移零模的集体坐标（Collective coordinate）提取与雅可比因子、稀薄瞬子气近似（DIGA）导出指数压低能级劈裂 $\Delta E \propto e^{-S_0/\hbar}$
- 假真空衰变（False vacuum decay / Bounce 解）：涨落算符唯一负本征模（Negative mode）经解析延拓给出基态能量虚部与隧穿衰变率 $\Gamma = -2 \operatorname{Im} E_0$（Callan-Coleman 理论）
- 费米子相干态与 Grassmann 代数：Berezin 积分规则（$\int d\theta = 0, \, \int d\theta\,\theta = 1$）、高斯积分导出行列式正幂（$\det M$）与 Majorana 费米子的 Pfaffian（$\operatorname{Pf} A$）

#### 硬核自检判据
- **L2 判据**：能用涨落算符谱结构讲清为什么对称双势阱的瞬子（0 个负模、1 个平移零模）贡献实的基态能级劈裂，而亚稳态假真空的 Bounce 解（恰有 1 个负模、1 个平移零模）贡献能量的虚部（即衰变宽度）。
- **L3 判据**：合上书求解 1 维对称双势阱 $V(x) = \lambda(x^2 - a^2)^2$ 的欧几里得瞬子解与经典作用量 $S_0$，严格推导用集体坐标 $\tau_0$ 替换平移零模 $\dot{x}_{\text{cl}}$ 时产生的雅可比因子 $\sqrt{S_0/(2\pi)}$，并通过稀薄瞬子气求和导出 $\Delta E = 2 K e^{-S_0}$；利用 Berezin 积分证明 $\int \prod_i d\bar{\psi}_i d\psi_i \, e^{-\bar{\psi}_i M_{ij} \psi_j} = \det M$，并由此解释费米子闭圈为何自带额外负号。
- **L4 判据**：能将集体坐标与 Gel'fand-Yaglom 定理推广到 4 维场论中的 Coleman-De Luccia 引力假真空衰变、BPST 规范瞬子（处理尺度零模与全局规范定向零模）或复鞍点分解（Lefschetz thimbles 与 Resurgence 超越级数）。

#### 常见“伪懂陷阱”
1. **在瞬子涨落展开中把零模直接放进高斯行列式**：时间平移不变性保证 $\dot{x}_{\text{cl}}(\tau)$ 是二阶变分算符的精确零本征模，直接取 $(\det)^{-1/2}$ 会发散；必须把沿零模方向的积分改写为对瞬子中心 $\tau_0 \in [-T/2, T/2]$ 的集体坐标积分。
2. **误把 Bounce 解的负模当成病态或漏掉因子 $1/2$**：在 Callan-Coleman 假真空衰变推导中，唯一负模通过最速下降围道解析延拓只覆盖半条虚轴，从而自动产生因子 $\frac{i}{2}$；若一个欧几里得鞍点存在 2 个及以上负模，则它不主导隧穿衰变率。
3. **搞反 Grassmann 变量换元的雅可比行列式次幂**：实变量线性换元 $x = A y$ 带来 $|\det A|$，而 Grassmann 变量的 Berezin 积分在 $\theta = A \eta$ 下反而产生 $(\det A)^{-1}$（逆行列式），在 Fujikawa 路径积分手征反常推导中弄反次幂会直接算错反常符号。

#### 经典教材与综述锚点
- Coleman, *Aspects of Symmetry*, Ch. 7 (*The Uses of Instantons*)
- Kleinert, *Path Integrals in Quantum Mechanics, Statistics, Polymer Physics, and Financial Markets*
- Altland & Simons, *Condensed Matter Field Theory*, Ch. 3–4
- Marino, *Instantons and Large $N$: An Introduction to Non-Perturbative Methods in Quantum Field Theory*

---

### F3.5 统计力学、相变与 Wilson 重整化群
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `F3.4`, `F9.2`, `F9.3`, `F9.4`, `F9.6` | **解锁下游**：`F3.6`, `F4.4`, `F5.4`, `QCD3.1`, `QCD4.6`, `QCD8.1`, `TH1.5`, `TH1.6`, `TH5.3`, `COS3.2`, `COS6.1`, `COS6.2`, `COS6.3`, `CM6.2`, `CM6.3`, `CM6.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 欧几里得量子场论与经典统计力学的精确映射：配分函数 $Z = \int \mathcal{D}\phi \, e^{-S_E[\phi]}$、关联长度 $\xi = 1/m_{\text{phys}}$ 与格点场论的连续极限（调至二阶相变临界点使 $\xi / a \to \infty$）
- Landau-Ginzburg 理论、序参量与自发对称性破缺（SSB）、平均场临界指数、Ginzburg 判据与上临界维度 $d_c = 4$（及下临界维度与 Mermin-Wagner-Coleman 定理）
- Kadanoff 块自旋标度与 Wilson 动量壳层粗粒化重整化群（Momentum-shell RG）：积分掉快模 $\Lambda/b < |k| < \Lambda$、场与坐标重标及有效作用量流
- RG 不动点（高斯不动点 vs Wilson-Fisher 不动点）、临界流形、算符分类（Relevant / Marginal / Irrelevant）、普适类（Universality classes）与临界指数标度律（Scaling & Hyperscaling）
- $d = 4 - \epsilon$ 维的 Wilson-Fisher $\epsilon$-展开，以及 Wilsonian RG 与高能物理有效场论（EFT 幂次计数与“可重整化理论作为红外吸引子”）的统一范式

#### 硬核自检判据
- **L2 判据**：能用 Wilsonian RG 的不动点与算符分类图像阐明“为什么低能物理对紫外微观细节不敏感（普适性）”，并能说明传统高能物理中“可重整化理论”本质上是无关算符被 $(E/\Lambda)^{\Delta - d}$ 压低后在低能区自动幸存的有效理论。
- **L3 判据**：合上书用 Landau 平均场理论导出 Ising 模型的全部临界指数 $\alpha, \beta, \gamma, \delta, \nu, \eta$，并用 Ginzburg 判据证明在 $d < 4$ 维临界点附近涨落必然压倒平均场；对 $O(N)$ 对称 $\phi^4$ 理论完成单圈动量壳层 RG 推导，求出耦合常数 $\beta$-函数、$d = 4 - \epsilon$ 维的 Wilson-Fisher 非平凡不动点 $u^* = \mathcal{O}(\epsilon)$ 以及 $\mathcal{O}(\epsilon)$ 阶关联长度临界指数 $\nu$。
- **L4 判据**：能把 Wilsonian 截断 RG、微扰场论的 Callan-Symanzik 方程、非微扰泛函重整化群（FRG / Wetterich 方程）以及格点 QCD 连续极限（渐近自由对应 $g_0 \to 0$ 的紫外高斯不动点）精准贯通，并分析危险无关算符（Dangerously irrelevant operators）对超标度律（Hyperscaling）的破坏。

#### 常见“伪懂陷阱”
1. **把高能 UV 重整化与统计物理 Wilsonian RG 当成两套割裂理论**：微扰场论通过吸收 $\Lambda \to \infty$ 发散构造 RGE，统计物理则固定微观截断 $\Lambda$ 向长波红外流动；二者共享同一套 RG 流与反常维度结构，Wilsonian 观点恰恰彻底澄清了非重整化 EFT 的合法性与适用窗口。
2. **误以为经典边缘算符（Marginal）在量子层面永远保持边缘**：单圈量子修正会打破经典标度不变性，使其分化为边缘相关（Marginally relevant，如 4 维 QCD 耦合常数，驱动渐近自由与 $\Lambda_{\text{QCD}}$ 涌现）或边缘无关（Marginally irrelevant，如 4 维 $\phi^4$ 与 QED，导致红外自由与紫外 Landau 极点）。
3. **在 $d \le 2$ 维机械套用连续对称性自发破缺**：Mermin-Wagner-Coleman 定理证明 $d \le 2$ 维中无质量 Goldstone 涨落的红外对数发散会破坏任何长程序；2 维 $O(2)$ 模型发生的是由涡旋解绑驱动的拓扑 Berezinskii-Kosterlitz-Thouless (BKT) 相变，而非传统 Landau 对称性破缺。

#### 经典教材与综述锚点
- Kardar, *Statistical Physics of Fields*
- Cardy, *Scaling and Renormalization in Statistical Physics*
- Peskin & Schroeder, *An Introduction to Quantum Field Theory*, Ch. 12–13
- Goldenfeld, *Lectures on Phase Transitions and the Renormalization Group*

---

### F3.6 有限温与非平衡量子场论
- **分层**：`[分支拓展]` | **前置依赖**：`F1.4`, `F3.4`, `F3.5`, `F9.3`, `F9.5`, `F9.7` | **解锁下游**：`F4.7`, `QCD4.7`, `QCD7.3`, `QCD7.5`, `QCD7.6`, `EW3.7`, `EW5.5`, `TH5.4`, `COS3.1`, `COS3.2`, `COS3.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 热平衡虚时形式（Matsubara Formalism）：紧致欧几里得时间 $\tau \in [0, \beta = 1/T]$、玻色子周期（$\omega_n = 2n\pi T$）与费米子反周期（$\omega_n = (2n+1)\pi T$）边界条件、KMS 关系与 Matsubara 频率求和围道技巧
- 有限温单圈有效势（Thermal Effective Potential）与高温展开、高温对称性恢复（Symmetry Restoration）、一阶/二阶热相变（电弱相变与早期宇宙气泡成核接口）
- 有限温红外发散与热重求和：玻色子 $n=0$ 零模的红外放大、Debye 屏蔽质量 $m_D \sim gT$、Daisy（Ring）图重求和、硬热圈（Hard Thermal Loop, HTL）有效理论及非阿贝尔磁标度 $g^2 T$ 的 Linde 非微扰障碍
- 实时非平衡形式：Schwinger-Keldysh 闭合时间路径（Closed-Time-Path, CTP / In-In formalism）、$2\times 2$ 路径排序传播子矩阵及 Keldysh 旋转（$G_R, G_A, G_K$）在输运理论与宇宙学暴胀关联函数中的应用
- 线性响应理论、谱函数 $\rho(\omega, \mathbf{p})$、Kubo 输运公式（剪切粘滞系数 $\eta$、体粘滞系数 $\zeta$、电导率）与涨落-耗散定理（Fluctuation-Dissipation Theorem）

#### 硬核自检判据
- **L2 判据**：看到电弱相变或 QGP 文献中的高温有效势 $V_{\text{eff}}(\phi, T) \supset c T^2 \phi^2 - E T \phi^3 + \cdots$ 时，能立刻指出 $-E T \phi^3$ 源自玻色子 $n=0$ 零模（是驱动一阶相变势垒的关键项）以及为何必须进行 Daisy 热质量重求和；能区分何时必须使用 In-In 闭合时间路径而非标准 In-Out 散射矩阵。
- **L3 判据**：合上书用复频围道积分完成自由标量与 Dirac 费米子的 Matsubara 求和，导出单圈有限温有效势的高温展开（验证玻色子给出 $\Delta m^2 \propto T^2$ 且产生非解析项 $-\frac{T}{12\pi}(m^2)^{3/2}$，而费米子因无 $n=0$ 零模不含 $m^3 T$ 项）；写出 Schwinger-Keldysh 闭合时间轮廓并经 Keldysh 旋转验证热平衡下的涨落-耗散关系 $G_K(\omega, \mathbf{p}) = (1 + 2 n_B(\omega))[G_R(\omega, \mathbf{p}) - G_A(\omega, \mathbf{p})]$。
- **L4 判据**：能在电弱相变、重子/轻子生成、重离子碰撞输运或暴胀原初非高斯性研究中，熟练运用高温三维有效场论维度约化（Dimensional Reduction at high $T$）、HTL 重求和，或从 Schwinger-Keldysh 有效作用量导出 Kadanoff-Baym 量子动力学方程与 Boltzmann 输运极限。

#### 常见“伪懂陷阱”
1. **误以为高温场论微扰展开参数永远只是 $g^2$**：在软动量 $p \sim gT$ 处，玻色子分布函数 $n_B(E) \approx T/E \sim 1/g$ 将有效圈图展开参数放大为 $g$（甚至出现 $g^3$ 与 $g^4\ln g$ 项）；在超软磁标度 $p \sim g^2 T$ 处，非阿贝尔规范场所有高阶环图同量级（Linde 障碍），纯微扰论彻底失效，必须借助 3D 格点模拟。
2. **试图直接用零温 In-Out 路径积分算非平衡期望值或随意解析延拓欧几里得关联函数**：非平衡演化与暴胀量子期望值必须采用 Schwinger-Keldysh In-In 轮廓（时间向前再向后返回）；此外，由欧几里得 Matsubara 关联函数数值反演实时谱函数以提取输运系数（如 $\eta/s$）是高度病态的反问题。
3. **把简单 Daisy 重求和误当成无规范依赖的精确理论**：常规 Parwani / Arnold-Espinosa 环图重求和在强一阶相变临界点附近存在显著的规范参数 $\xi$ 依赖与重整化标度敏感性，现代高精度研究通常改用规范不变的高温 3D 维度约化 EFT。

#### 经典教材与综述锚点
- Laine & Vuorinen, *Basics of Thermal Field Theory: A Tutorial on Perturbative Computations*
- Kapusta & Gale, *Finite-Temperature Field Theory: Principles and Applications*
- Bellac, *Thermal Field Theory*
- Kamenev, *Field Theory of Non-Equilibrium Systems*
