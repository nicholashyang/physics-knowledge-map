---
module: "F9"
domain: "01_Foundations"
title: 热力学与统计力学
node_count: 7
core_count: 6
branch_count: 1
interface_count: 0
tags:
  - foundations
  - thermodynamics
  - statistical-mechanics
  - phase-transitions
  - quantum-statistics
  - kinetic-theory
---

# F9 · 热力学与统计力学（Thermodynamics & Statistical Mechanics）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构成现代理论物理（凝聚态多体、有限温场论、重整化群与早期宇宙热历史）的**宏观热力学与平衡/动理学统计底座**（资格考与 Landau-Lifshitz 严密度标准）。从热力学势的凸性与 Legendre 变换，到热力学极限下的系综等价性破缺、Mayer 集团展开与量子简并统计，再到临界涨落的 Ginzburg 判据与 Boltzmann 不可逆性起源，此处若存在「伪懂」，会在后续学习 Wilson RG（`F3.5`）、有限温量子场论（`F3.6`）、随机过程（`F4.4`）与强相互作用致密物质（`QCD7`）时频繁失准。

---

## 模块内部依赖图

```mermaid
flowchart LR
    F9_1["F9.1 热力学定律、熵与热力学势"]
    F9_2["F9.2 热力学稳定性与相平衡"]
    F9_3["F9.3 平衡态统计系综基础"]
    F9_4["F9.4 非理想气体与团簇展开"]
    F9_5["F9.5 量子统计与费米玻色气体"]
    F9_6["F9.6 相变、Ising 与平均场"]
    F9_7["F9.7 动理学与 Boltzmann 方程"]

    F9_1 --> F9_2
    F9_1 --> F9_3
    F9_2 --> F9_6
    F9_3 --> F9_4
    F9_3 --> F9_5
    F9_3 --> F9_6
    F9_3 --> F9_7
    F9_4 --> F9_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **F9.1** | 宏观热力学定律、熵与热力学势 | `[核心必通]` | `F6.1`, `F7.1`, `F7.5`, `F7.6` | `F9.2`, `F9.3`, `COS1.4`, `QP1.6` | 待测 | L3 |
| **F9.2** | 热力学稳定性、相平衡与临界点 | `[核心必通]` | `F6.1`, `F6.3`, `F6.4`, `F6.6`, `F7.4`, `F9.1` | `F3.5`, `F9.6`, `QCD7.4`, `COS3.5` | 待测 | L3 |
| **F9.3** | 平衡态统计系综基础 | `[核心必通]` | `F6.3`, `F6.5`, `F7.2`, `F9.1` | `F3.5`, `F3.6`, `F9.4`, `F9.5`, `F9.6`, `F9.7`, `QP1.5`, `QP1.6` | 待测 | L3 |
| **F9.4** | 经典非理想气体与团簇展开 | `[核心必通]` | `F7.3`, `F9.3` | `F3.5`, `F9.6`, `COS2.2`, `CM1.2` | 待测 | L3 |
| **F9.5** | 量子统计与理想费米/玻色气体 | `[核心必通]` | `F6.5`, `F7.2`, `F7.6`, `F9.3` | `F3.6`, `QCD7.4`, `COS2.2`, `COS2.5`, `CM1.1`, `CM1.3`, `CM1.4`, `QP3.4` | 待测 | L3 |
| **F9.6** | 相变、Ising 模型与平均场近似 | `[核心必通]` | `F9.2`, `F9.3`, `F9.4` | `F3.5`, `F5.6`, `EW5.5`, `COS3.5`, `CM1.5`, `CM3.1`, `CM5.4` | 待测 | L3 |
| **F9.7** | 经典动理学与 Boltzmann 输运方程 | `[分支拓展]` | `F9.3` | `F3.6`, `F4.4`, `F4.7`, `QCD7.6`, `COS2.2`, `COS2.5`, `COS3.1`, `CM5.3` | 待测 | L2 |

---

## 节点详细档案

### F9.1 宏观热力学定律、熵与热力学势
- **分层**：`[核心必通]` | **前置依赖**：`F6.1`, `F7.1`, `F7.5`, `F7.6` | **解锁下游**：`F9.2`, `F9.3`, `COS1.4`, `QP1.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 热力学第零至第三定律的公理化表述（Callen 熵最大原理 / Carathéodory 绝热不可达原理 / Nernst-Planck 绝对零度不可达定理）
- 可逆与不可逆过程、Carnot 定理、Clausius 不等式 $\oint \frac{\delta Q}{T} \le 0$、最大功定理与有效能（Availability / Exergy）
- 内能 $U(S,V,N)$ 与熵 $S(U,V,N)$ 的广延性（一次齐次函数）及 Euler 关系、Gibbs-Duhem 关系 $S\,dT - V\,dP + N\,d\mu = 0$
- Legendre 变换与热力学势族：焓 $H(S,P,N)$、Helmholtz 自由能 $F(T,V,N)$、Gibbs 自由能 $G(T,P,N)$、巨热力学势 $\Omega(T,V,\mu)$ 及其凹凸性（Convexity/Concavity）
- Maxwell 关系、Jacobian 变换技巧、热容差 $C_P - C_V = -T \frac{(\partial V/\partial T)_P^2}{(\partial V/\partial P)_T}$ 与焦耳-汤姆逊（Joule-Thomson）节流系数

#### 硬核自检判据
- **L2 判据**：给定任意热力学势（含外磁场 $\mathbf{H}$ 或极化场 $\mathbf{E}$ 耦合项），能立刻写出自然变量全微分、对应 Maxwell 关系，并辨别 $U(S,V)$ 的凸性与 $F(T,V)$ 对 $T$ 的凹性、对 $V$ 的凸性。
- **L3 判据**：合上书用 Carathéodory 或 Carnot 循环论证导出绝对温标与态函数熵 $S$；利用 Jacobian 行列式方法在三分钟内导出任意偏导数关系（如 $C_P - C_V$、$(\partial U/\partial V)_T$、磁致冷绝热退磁斜率 $(\partial T/\partial H)_S$）；从 Gibbs-Duhem 关系证明化学势 $\mu$ 不能与 $T, P$ 独立变化。
- **L4 判据**：能处理带非广延变量或长程相互作用（如自引力系统或表面张力占优的纳米系统）时 Euler 关系的修正，以及有简并基态残余熵（如水冰/自旋冰）时热力学第三定律的精确适用边界。

#### 常见“伪懂陷阱”
1. **混淆“绝热”与“等熵”**：只有**准静态可逆绝热**过程才满足 $dS = 0$；绝热自由膨胀（如 Joule 膨胀）满足 $\delta Q = 0$，但不可逆性导致 $\Delta S > 0$。
2. **在恒温恒压外场问题中滥用 $\Delta F \le 0$ 或忽略外功定义**：恒定外压 $P_{\text{ext}}$ 下最小化的是 $G$（严格说是 $U - T_{\text{res}}S + P_{\text{ext}}V$），而非 $F$；且计算电磁介质热力学功时 $\delta W = \mathbf{H}\cdot d\mathbf{B}$ 还是 $-\mathbf{M}\cdot d\mathbf{B}$ 取决于是否扣除真空场能量。
3. **认为热力学第三定律要求 $C_V \to 0$ 是独立公设**：在低温极限下只要 $S(T\to 0) \to S_0$ 为有限常数，由 $S(T) - S(0) = \int_0^T \frac{C_V}{T'} dT'$ 的积分收敛性即可直接推出 $C_V(T\to 0) \to 0$。

#### 经典教材与综述锚点
- Callen, *Thermodynamics and an Introduction to Thermostatistics* (2nd ed.), Ch. 1–7
- Landau & Lifshitz, *Statistical Physics Part 1* (Vol. 5), Ch. 2 (§9–24)
- Fermi, *Thermodynamics*

---

### F9.2 热力学稳定性、相平衡与临界点
- **分层**：`[核心必通]` | **前置依赖**：`F6.1`, `F6.3`, `F6.4`, `F6.6`, `F7.4`, `F9.1` | **解锁下游**：`F3.5`, `F9.6`, `QCD7.4`, `COS3.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 局域与全局热力学稳定性条件：熵矩阵 $\partial^2 S$ 负定性与内能 Hessian 矩阵正定性（$C_V \ge 0$、等温压缩率 $\kappa_T \ge 0$）及 Le Chatelier-Braun 原理（$C_P \ge C_V, \kappa_T \ge \kappa_S$）
- 多组分开放系统的相平衡条件（$T^\alpha = T^\beta, P^\alpha = P^\beta, \mu_i^\alpha = \mu_i^\beta$）与 Gibbs 相律 $f = c - \phi + 2$
- 一级相变与 Ehrenfest 分类局限：Clausius-Clapeyron 方程 $\frac{dP}{dT} = \frac{\Delta s}{\Delta v} = \frac{L}{T\Delta v}$
- van der Waals 状态方程、亚稳态（过热/过冷）、Spinodal 失稳线（$(\partial P/\partial V)_T = 0$）、双节线（Binodal）与 Maxwell 等面积构造（本质为自由能 $F(T,V)$ 的凸包构造 Convex hull）
- 临界乳光、临界点处的经典幂律行为（van der Waals 临界指数 $\beta=1/2, \gamma=1, \delta=3$）与渗流/多元混合相图（共沸点、共晶点）

#### 硬核自检判据
- **L2 判据**：面对非单调的范德瓦尔斯等温线或自由能曲线，能立刻指出机械不稳定区（Spinodal 内部，$(\partial P/\partial V)_T > 0$）、亚稳区（Binodal 与 Spinodal 之间）和真正平衡共存区，并说明为何纯热力学不禁止过冷液体却绝对禁止 Spinodal 内均匀态。
- **L3 判据**：合上书用二元二次型正定性严格推导 $C_P \ge C_V$ 与 $\kappa_T \ge \kappa_S$；从共存两相 $\mu_1(T,P) = \mu_2(T,P)$ 导出 Clausius-Clapeyron 方程及稀溶液凝固点降低/沸点升高公式；独立证明在 $P$-$V$ 图上的 Maxwell 等面积法则等价于保证两共存相的化学势 $\mu(T,P)$ 相等及 Helmholtz 自由能取凸包络线。
- **L4 判据**：能分析重离子碰撞 QCD 相图或早期宇宙电弱相变中一级相变成核（Nucleation barrier）与 Spinodal 分解的动力学区别，以及二元合金相分离中的 Cahn-Hilliard 自由能泛函稳定性条件。

#### 常见“伪懂陷阱”
1. **认为“亚稳态就是不稳定态”**：过冷水、过饱和蒸汽在局域上仍满足 $\kappa_T > 0, C_V > 0$（对小涨落稳定），只对超过临界半径的液滴/气泡核涨落不稳定；真正局域失稳从 Spinodal 线开始。
2. **把 Ehrenfest 按自由能导数阶数的相变分类当作现代通用分类**：在 Ising 模型（$d=2$ 时比热对数发散）或 $\lambda$-相变中，二阶导数直接发散而非有限跳变，现代物理严格按“是否存在潜热/序参量跳变”分为一级相变与连续相变。
3. **机械套用 Gibbs 相律却忘记化学反应约束或外场独立变量**：若存在 $r$ 个独立化学反应平衡或额外独立磁场变量 $H$，自由度公式必须修正为 $f = c - r - \phi + 2$（或 $+3$）。

#### 经典教材与综述锚点
- Callen, *Thermodynamics and an Introduction to Thermostatistics* (2nd ed.), Ch. 8–10
- Landau & Lifshitz, *Statistical Physics Part 1* (Vol. 5), Ch. 2 (§21), Ch. 8 (§81–84)
- Pathria & Beale, *Statistical Mechanics* (4th ed.), Ch. 12 (§12.1–12.3)

---

### F9.3 平衡态统计系综基础
- **分层**：`[核心必通]` | **前置依赖**：`F6.3`, `F6.5`, `F7.2`, `F9.1` | **解锁下游**：`F3.5`, `F3.6`, `F9.4`, `F9.5`, `F9.6`, `F9.7`, `QP1.5`, `QP1.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 相空间 $\Gamma$、Liouville 定理（相空间体积元守恒 $\frac{d\rho}{dt} = 0$）、各态历经假说（Ergodic hypothesis）、Poincaré 复现定理与量子本征态热化假说（ETH）接口
- 微正则系综（Microcanonical, $N,V,E$）：Boltzmann 熵 $S = k_B \ln \Omega(E,V,N)$、相空间体积 $\Gamma(E)$ 与态密度 $\Omega(E)$ 的等价性、Gibbs 佯谬与全同粒子 $1/N!$ 因子（量子相空间格胞 $h^{3N}$）
- 正则系综（Canonical, $N,V,T$）：配分函数 $Z = \sum_n e^{-\beta E_n}$、Helmholtz 自由能 $F = -k_B T \ln Z$、能量涨落与比热关系 $\langle (\Delta E)^2 \rangle = k_B T^2 C_V$
- 巨正则系综（Grand Canonical, $\mu,V,T$）：巨配分函数 $\mathcal{Z} = \text{Tr}\, e^{-\beta(H - \mu N)}$、粒子数涨落与压缩率关系 $\langle (\Delta N)^2 \rangle = \frac{N^2}{V} k_B T \kappa_T$ 及压敏相变临界乳光起源
- 热力学极限下的系综等价性（鞍点法 Laplace 近似）与不等价情形（有限系统、一级相变共存点、引力等长程相互作用引发负比热 $C_V < 0$）

#### 硬核自检判据
- **L2 判据**：能立刻说清为什么在热力学极限下通常三种系综给出相同热力学函数，但在相变共存点或自引力星团中微正则系综可以出现正则系综无法描述的凹熵区域（负比热）。
- **L3 判据**：合上书用微正则、正则与巨正则三种系综分别独立推导三维（以及极端相对论性 $E=pc$）经典理想气体的状态方程与熵（Sackur-Tetrode 公式）；通过鞍点近似严格证明正则配分函数 $Z(\beta)$ 与微正则态密度 $\Omega(E)$ 通过 Laplace 变换关联且涨落相对尺度为 $\mathcal{O}(1/\sqrt{N})$；推导 $\langle(\Delta N)^2\rangle$ 与 $\kappa_T$ 的涨落-响应关系。
- **L4 判据**：能推导并应用能量均分定理的广义形式 $\langle x_i \frac{\partial H}{\partial x_j} \rangle = \delta_{ij} k_B T$（及量子低温失效条件），以及在负温度系统（有限能谱上界如核自旋体系）中区分正则与微正则系综的物理语义。

#### 常见“伪懂陷阱”
1. **将相空间表面积 $\Omega(E)\delta E$ 与累积相体积 $\Sigma(E)$ 在有限自由度下混为一谈**：只有当 $N \gg 1$ 时高维球体体积才几乎全部集中在表层薄壳内；对小系统（如 $N=1,2$）两者给出的微正则温度截然不同。
2. **用经典“全同性因子 $1/N!$”解释一切混合熵问题却不理解量子统计起源**：经典上如果两种分子性质连续趋同，只有量子力学波函数对称/反对称性才能真正消除 Gibbs 佯谬的连续性疑难。
3. **认为 $C_V < 0$ 绝对违背物理规律**：正则系综下 $C_V = \langle (\Delta E)^2 \rangle / (k_B T^2) \ge 0$ 恒成立，但这是与无限大恒温热库接触的稳定性要求；孤立微正则自引力系统（如恒星或黑洞）完全可以拥有负比热，此时正则系综发散失效。

#### 经典教材与综述锚点
- Pathria & Beale, *Statistical Mechanics* (4th ed.), Ch. 1–4
- Landau & Lifshitz, *Statistical Physics Part 1* (Vol. 5), Ch. 1 & Ch. 3 (§28–36)
- Kardar, *Statistical Physics of Particles*, Ch. 3–4

---

### F9.4 经典非理想气体与团簇展开
- **分层**：`[核心必通]` | **前置依赖**：`F7.3`, `F9.3` | **解锁下游**：`F3.5`, `F9.6`, `COS2.2`, `CM1.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 经典相互作用流体的配分函数因式分解：动量积分与构型积分 $Q_N(V,T) = \frac{1}{N!}\int \prod_{i=1}^N d^3r_i\, e^{-\beta U(\mathbf{r}_1,\dots,\mathbf{r}_N)}$
- Mayer $f$-函数 $f_{ij} = e^{-\beta u(r_{ij})} - 1$ 与 Mayer 集团展开（Cluster expansion）：不可约集团（1PI）图与可约集团图的组合计数
- 维里状态方程（Virial expansion）$\frac{P}{k_B T} = n + B_2(T) n^2 + B_3(T) n^3 + \dots$，第二维里系数 $B_2(T) = -\frac{1}{2}\int f(r)\,d^3r$、Boyle 温度与对分布函数 $g(r)$
- 硬球模型与 Sutherland 势对 van der Waals 参数 $a, b$ 的微观导出
- 长程库仑系统的发散危机与 Debye-Hückel 屏蔽理论：Poisson-Boltzmann 方程线性化、Debye 屏蔽长度 $\lambda_D = \sqrt{\varepsilon_0 k_B T / (n e^2)}$、等离子体参数与自由能的 $\mathcal{O}(n^{3/2})$ 非解析修正

#### 硬核自检判据
- **L2 判据**：能立刻解释为什么对纯 $1/r$ 库仑势计算第二维里系数 $B_2(T)$ 会红外发散，以及如何通过环图求和（Ring diagram resummation）在长程屏蔽下得到按 $n^{3/2}$ 展开而非 $n^2$ 展开的修正项。
- **L3 判据**：合上书从巨正则配分函数导出 Mayer 集团展开 $\ln \mathcal{Z} = V \sum_{l=1}^\infty b_l z^l$ 及前三阶集群积分表达式；通过隐函数反演消去逸度 $z$ 导出第二、第三维里系数 $B_2(T), B_3(T)$ 的积分表达式；独立求解点电荷周围的线性化 Poisson-Boltzmann 方程并计算库仑等离子体的 Debye-Hückel 自由能修正。
- **L4 判据**：能利用 Percus-Yevick 或 HNC（Hypernetted Chain）积分方程、Ornstein-Zernike 关系将直接关联函数 $c(r)$ 与全关联函数 $h(r) = g(r)-1$ 联系起来，并理解高温高密（或强耦合）下维里级数的收敛半径局限（Lee-Yang 零点定理视角）。

#### 常见“伪懂陷阱”
1. **将维里展开的 $B_2(T)$ 表达式直接用于量子或强简并气体而不计交换修正**：在热德布罗意波长 $\lambda_{\text{th}}$ 可比于粒子间距时，即使无相互作用的理想费米/玻色气体也有非零的纯量子统计“有效”第二维里系数（$B_2^{\text{ideal}} = \pm 2^{-5/2} \lambda_{\text{th}}^3$）。
2. **忽视长程相互作用导致巨配分函数非广延性与环图发散**：对于 $u(r) \sim r^{-\alpha}$ 当 $\alpha \le d$ 时（如三维引力或未屏蔽纯单组分电荷），常规 Mayer 展开的每阶集群积分各自发散，必须重求和环图（等价于随机相近似 RPA / Debye 屏蔽）。
3. **把径向分布函数 $g(r)$ 直接当成裸玻尔兹曼因子 $e^{-\beta u(r)}$**：仅在极端稀薄极限 $n\to 0$ 时 $g(r) \approx e^{-\beta u(r)}$ 成立；一般稠密流体中 $g(r) = e^{-\beta w(r)}$ 包含周边多体关联的平均力势（Potential of mean force）。

#### 经典教材与综述锚点
- Pathria & Beale, *Statistical Mechanics* (4th ed.), Ch. 10 (§10.1–10.5)
- Kardar, *Statistical Physics of Particles*, Ch. 5 (§5.1–5.5)
- Landau & Lifshitz, *Statistical Physics Part 1* (Vol. 5), Ch. 7 (§74–78 气体非理想性与等离子体)

---

### F9.5 量子统计与理想费米/玻色气体
- **分层**：`[核心必通]` | **前置依赖**：`F6.5`, `F7.2`, `F7.6`, `F9.3` | **解锁下游**：`F3.6`, `QCD7.4`, `COS2.2`, `COS2.5`, `CM1.1`, `CM1.3`, `CM1.4`, `QP3.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 密度算符 $\hat{\rho}$、量子全同粒子 Fock 空间与 Fermi-Dirac / Bose-Einstein 分布函数；经典极限判据 $n \lambda_{\text{th}}^3 \ll 1$
- 理想费米气体：Fermi 能量 $\varepsilon_F$ 与简并压、Sommerfeld 低温渐近展开（计算 $\mu(T), U(T)$ 与电子线性比热 $C_V \propto \gamma T$）、Pauli 顺磁性与 Landau 抗磁性（能带/回旋量子化 $\chi_{\text{Landau}} = -\frac{1}{3}\chi_{\text{Pauli}}$）、极端相对论简并电子气与白矮星 Chandrasekhar 质量极限
- 玻色子量子气体与零化学势辐射：Planck 黑体辐射谱与 Stefan-Boltzmann 定律、晶体晶格振动声子（Einstein 模型与 Debye $T^3$ 比热定律）
- 玻色-爱因斯坦凝聚（BEC）：$d$ 维无相互作用玻色气体凝聚条件（$d=3$ 存在有限 $T_c$ 凝聚 vs 均匀二维 $d=2$ 及一维无 BEC）、凝聚体分数 $N_0/N = 1 - (T/T_c)^{3/2}$、比热在 $T_c$ 处的尖点（$\lambda$-like cusp）与弱相互作用 Bogoliubov 准粒子谱前导

#### 硬核自检判据
- **L2 判据**：能立刻说明为什么固体金属室温下自由电子对总比热的贡献远小于晶格声子（$T/T_F$ 压低）；能解释为什么在数学上做连续态密度积分 $\int g(\varepsilon) n_B(\varepsilon) d\varepsilon$ 时必须单独分离出 $\varepsilon=0$ 基态占据数 $N_0$。
- **L3 判据**：合上书推导 Fermi-Dirac 积分的 Sommerfeld 展开至 $(k_B T/\varepsilon_F)^2$ 阶，并算出三维金属的低温电子比热和化学势红移；独立计算自由电子气在弱磁场中的 Pauli 顺磁磁化率；导出三维均匀理想玻色气体的临界温度 $T_c$（含黎曼 $\zeta(3/2)$ 常数）、临界线以下与以上的热容曲线及 $P(T)$ 恒定性；推导谐振势阱中三维理想玻色气的 $T_c$ 与凝聚指数 $(T/T_c)^3$。
- **L4 判据**：能处理极端相对论正负电子对等离子体（$\mu_{e^-} + \mu_{e^+} = 0$）在早期宇宙热历史（$T \sim m_e c^2$）中的平衡数密度、自由度权重 $g_*$（$7/8$ 费米因子起源），以及从 BCS 弱耦合或 Bogoliubov 变换视角解释为何真正液氦超流转变比理想 BEC 具有不同的普适类与线性声子谱。

#### 常见“伪懂陷阱”
1. **在任何维度都盲目套用理想 BEC 发生条件**：在自由空间均匀色散 $\varepsilon \propto k^2$ 下，$d \le 2$ 时态密度发散/常数导致积分 $\int_0^\infty \frac{\varepsilon^{d/2-1}}{e^{\beta\varepsilon}-1} d\varepsilon$ 在下限发散，故均匀 2D/1D 理想玻色气在非零温度无长程序 BEC（但在谐振子囚禁势下 2D 态密度 $g(\varepsilon)\propto \varepsilon$ 使有限 $T_c$ BEC 恢复！）。
2. **混淆“超流性”与“BEC 凝聚”**：理想无相互作用玻色气体虽然发生 BEC，但因激发谱为 $\varepsilon_k = \hbar^2 k^2/(2m)$（临界速度 $v_c = 0$），**并不具有超流性**；必须引入排斥相互作用把低能激发变为线性声子 $\varepsilon_k = c_s \hbar k$ 才满足 Landau 超流判据。
3. **遗漏费米气体在温度升高时化学势 $\mu(T)$ 随 $(T/T_F)^2$ 下降且在经典区变负**：常误以为 $\mu(T) = \varepsilon_F$ 恒成立，实际为保持总粒子数不变且态密度随能量递增，$\mu(T)$ 必须低于 $\varepsilon_F$。

#### 经典教材与综述锚点
- Pathria & Beale, *Statistical Mechanics* (4th ed.), Ch. 5–8
- Landau & Lifshitz, *Statistical Physics Part 1* (Vol. 5), Ch. 5 (§53–63)
- Huang, *Statistical Mechanics* (2nd ed.), Ch. 11–12

---

### F9.6 相变、Ising 模型与平均场近似
- **分层**：`[核心必通]` | **前置依赖**：`F9.2`, `F9.3`, `F9.4` | **解锁下游**：`F3.5`, `F5.6`, `EW5.5`, `COS3.5`, `CM1.5`, `CM3.1`, `CM5.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 连续相变基本概念：自发对称性破缺（$\mathbb{Z}_2, O(n)$）、序参量 $m$、关联函数 $G(r) = \langle s_0 s_r \rangle - \langle s \rangle^2$、关联长度 $\xi$ 与临界指数 $(\alpha, \beta, \gamma, \delta, \nu, \eta)$ 及标度律（Rushbrooke, Widom, Fisher, Josephson 超标度律）
- Ising 模型精确定性与解析结果：一维 Ising 链的传输矩阵（Transfer matrix）精确解（证明 $T>0$ 无相变）、Peierls 轮廓论证（Peierls argument 严格证明 $d\ge 2$ 存在有限温长程序）、Kramers-Wannier 高低温对偶确定 2D 正方格子临界点 $\sinh(2\beta_c J) = 1$
- 平均场理论（Mean-Field Theory, Bragg-Williams / Weiss 分子场 / 变分自由能法）与 Landau 唯象自由能展开 $f(m) = f_0 + \frac{1}{2}a(T-T_c)m^2 + \frac{1}{4}b m^4 - hm$
- 平均场临界指数 $(\alpha=0, \beta=1/2, \gamma=1, \delta=3, \nu=1/2, \eta=0)$ 与空间涨落的 Ornstein-Zernike 关联函数 $G(r) \sim \frac{e^{-r/\xi}}{r^{d-2}}$
- Ginzburg 判据（Ginzburg criterion）与上临界维度 $d_u = 4$（解释为何平均场在 $d < 4$ 临界区失效而高维有效）及 Mermin-Wagner 定理定性认知

#### 硬核自检判据
- **L2 判据**：能立刻说明为什么一维短程相互作用系统在非零温下不可能发生自发对称性破缺（熵增 $-T\Delta S \sim -k_B T \ln L$ 压倒畴壁能量代价 $2J$），而二维以上畴壁自由能随边界长度 $L$ 增长从而能维持长程序；能区分 $d=1, 2, 3, 4$ 中 Ising 模型的临界行为差异。
- **L3 判据**：合上书用传输矩阵法精确求解带外场 $h$ 的 1D Ising 模型（导出自由能、磁化强度及零场关联长度 $\xi = -1/\ln\tanh(\beta J)$）；用自洽平均场方程与 Landau 展开分别计算 $T_c$ 及全套平均场临界指数，验证它们满足标度关系；利用 Landau-Ginzburg 泛函通过高斯涨落积分导出关联函数与 Ginzburg 判据（推出 $d_u = 4$）。
- **L4 判据**：能用 Kramers-Wannier 对偶显式映射二维正方格 Ising 模型的低温与高温展开求出精确 $T_c$，并理解 Onsager 精确解的自由费米子（Jordan-Wigner 变换）结构及如何衔接至 `F3.5` 的 Wilson 重整化群 $\epsilon = 4 - d$ 展开。

#### 常见“伪懂陷阱”
1. **认为“平均场在 $T_c$ 处给出错误数值只是近似不够精确”，而忽视维度决定性的定性失效**：平均场对 $d=1$ 预言存在有限 $T_c = zJ$，对 $d=2,3$ 预言错误的普适临界指数；真正原因是忽略了 $\xi \to \infty$ 时长波临界涨落之间的非线性耦合（在 $d < 4$ 成为相关算符）。
2. **用有限尺寸系统的精确配分函数寻找非解析相变奇点**：任何有限体积 $V < \infty$ 下的配分函数 $Z(T,h)$ 都是解析函数，只有热力学极限 $N \to \infty$（Lee-Yang 零点夹逼实轴）才能产生自发对称性破缺与热力学奇异性。
3. **混淆连续对称性破缺（Mermin-Wagner）与离散对称性破缺**：Mermin-Wagner 定理禁止 $d \le 2$ 短程相互作用系统在 $T>0$ 发生**连续对称性**（如 $O(2)$ XY 模型、Heisenberg 模型）的自发破缺（但允许 BKT 拓扑相变），并不禁止 2D 离散 $\mathbb{Z}_2$ Ising 模型相变。

#### 经典教材与综述锚点
- Kardar, *Statistical Physics of Fields*, Ch. 2–4; *Statistical Physics of Particles*, Ch. 6–7
- Pathria & Beale, *Statistical Mechanics* (4th ed.), Ch. 12–14
- Landau & Lifshitz, *Statistical Physics Part 1* (Vol. 5), Ch. 14 (§142–151)

---

### F9.7 经典动理学与 Boltzmann 输运方程
- **分层**：`[分支拓展]` | **前置依赖**：`F9.3` | **解锁下游**：`F3.6`, `F4.4`, `F4.7`, `QCD7.6`, `COS2.2`, `COS2.5`, `COS3.1`, `CM5.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 约化分布函数与 BBGKY 链式方程组（从 $N$-体 Liouville 方程截断导出单体分布函数 $f_1(\mathbf{r},\mathbf{p},t)$ 演化）
- 分子混沌假设（Stosszahlansatz，$f_2(\mathbf{r}_1,\mathbf{p}_1,\mathbf{r}_2,\mathbf{p}_2) \approx f_1(1)f_1(2)$）与 Boltzmann 输运方程 $\left(\partial_t + \mathbf{v}\cdot\nabla_{\mathbf{r}} + \mathbf{F}\cdot\nabla_{\mathbf{p}}\right)f = C[f]$
- 碰撞不变量（质量/粒子数、动量、能量）、局部平衡 Maxwell-Boltzmann 分布与从微观守恒率导出宏观流体力学 Euler 方程
- Boltzmann $H$-定理（$H = \int f\ln f\, d^3p$ 单调递减与时间箭头起源）及 Loschmidt 时间反演佯谬、Zermelo Poincaré 复现佯谬的统计解析
- 弛豫时间近似（RTA / BGK 模型）与 Chapman-Enskog 展开一阶近似：计算粘滞系数 $\eta$、热导率 $\kappa$、扩散系数 $D$（及粘滞系数几乎与气体压强无关的 Maxwell 著名预言）与线性化碰撞算符本征谱

#### 硬核自检判据
- **L2 判据**：能立刻说明不可逆性并非来自牛顿力学的底层动力学，而是源于分子混沌假设在碰撞前因子化（碰撞后粒子产生关联）与极低熵初始条件；能解释为什么稀薄气体剪切粘滞系数 $\eta \sim \frac{1}{3} n m \bar{v} \ell$ 不依赖于密度 $n$。
- **L3 判据**：合上书独立验证 Boltzmann $H$-定理 $\frac{dH}{dt} \le 0$（利用碰撞积分的初末态置换对称性 $(1,2) \leftrightarrow (1',2')$ 及 $(x-y)\ln(x/y) \ge 0$ 不等式）并证明 $dH/dt = 0$ 唯一对应局部 Maxwell 分布；将 Boltzmann 方程乘以 $1, \mathbf{p}, p^2/2m$ 积分导出连续性方程、Navier-Stokes 动量流方程及能量方程；利用弛豫时间近似手算经典稀薄气体的剪切粘滞系数 $\eta$ 和电导率 $\sigma$（Drude 模型接口）。
- **L4 判据**：能将 Boltzmann 方程推广至量子 Uehling-Uhlenbeck 碰撞项（含泡利阻塞因子 $1-f$ 与玻色受激因子 $1+f$）和相对论协变 Boltzmann 方程（应用于 `COS2.2` 早期宇宙中微子/暗物质热退耦及 `QCD7.6` 夸克胶子等离子体输运）。

#### 常见“伪懂陷阱”
1. **认为 $H$-定理从纯粹力学方程严格“证明”了时间反演不对称**：实际时间箭头是由 Stosszahlansatz 对“碰撞前无关联、碰撞后有关联”的非对称概率赋值引入的粗粒化近似，若对所有粒子速度反演，短期内 $H$ 确实会反向增长。
2. **在弛豫时间近似 $C[f] = -(f - f_{\text{eq}})/\tau$ 中随意选择局域参考平衡态而破坏守恒律**：若 $\tau$ 依赖能量或 $f_{\text{eq}}$ 参数（局域 $n, \mathbf{u}, T$）未按 Landau-Lifshitz 匹配条件自洽选取，RTA 碰撞项不再满足 $\int C[f] (1, \mathbf{p}, E)\, d^3p = 0$，导致粒子数/能量不守恒。
3. **把稀薄气体 Boltzmann 方程直接套用到强耦合稠密液体或等离子体小角长程散射**：稠密系统违反二体瞬时碰撞假设，而等离子体长程库仑碰撞以小角多体散射为主，必须改用 Landau-Fokker-Planck 或 Balescu-Lenard 碰撞算符。

#### 经典教材与综述锚点
- Kardar, *Statistical Physics of Particles*, Ch. 3 (§3.4–3.8)
- Huang, *Statistical Mechanics* (2nd ed.), Ch. 3–6
- Lifshitz & Pitaevskii, *Physical Kinetics* (Landau & Lifshitz Vol. 10), Ch. 1–2
