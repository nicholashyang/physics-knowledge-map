---
module: "F7"
domain: "01_Foundations"
title: 分析力学与经典力学
node_count: 7
core_count: 6
branch_count: 1
interface_count: 0
tags:
  - physics
  - classical-mechanics
  - analytical-mechanics
  - hamiltonian
  - foundations
---

# F7 · 分析力学与经典力学（Analytical & Classical Mechanics）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构成从高年级本科经典力学通向高阶分析力学、量子力学、统计力学及规范场论（[[F3_Advanced_Core_Physics_Bridge]] `F3.1`）的核心力学底座。此处若存在「伪懂」（如把非完整约束直接代回拉氏量再变分、把 Jacobi 能量积分 $h$ 与总机械能 $T+V$ 混为一谈、在简正模分析中用欧氏内积代替质量矩阵加权正交，或把绝热不变量当成严格守恒量），会在后续约束量子化、相空间统计、可积系统及经典场论中导致本质性概念偏差。

---

## 模块内部依赖图

```mermaid
flowchart LR
    F7_1["F7.1 广义坐标与 Lagrange 力学"]
    F7_2["F7.2 对称性、守恒律与中心力场"]
    F7_3["F7.3 刚体动力学与非惯性系"]
    F7_4["F7.4 微振动理论与简正模"]
    F7_5["F7.5 Hamilton 力学与泊松括号"]
    F7_6["F7.6 正则变换与作用-角变量"]
    F7_7["F7.7 连续介质与经典场论过渡"]

    F7_1 --> F7_2
    F7_1 --> F7_3
    F7_1 --> F7_4
    F7_1 --> F7_5
    F7_1 --> F7_7
    F7_2 --> F7_3
    F7_2 --> F7_5
    F7_2 --> F7_6
    F7_3 --> F7_6
    F7_4 --> F7_7
    F7_5 --> F7_6
    F7_5 --> F7_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **F7.1** | 广义坐标、虚功原理与 Lagrange 力学（完整/非完整约束、D'Alembert 原理、最小作用量与规范自由度 $\mathcal{L}\to\mathcal{L}+dF/dt$） | `[核心必通]` | `F6.2`, `F6.7` | `F3.1`, `F7.2`, `F7.3`, `F7.4`, `F7.5`, `F7.7`, `F8.6`, `F9.1`, `COS1.1` | 待测 | L3 |
| **F7.2** | 对称性、守恒律与中心力场散射（循环坐标、能量函数 $h$ vs $H$、Kepler 问题与 Runge-Lenz 矢量、Rutherford 散射） | `[核心必通]` | `F6.2`, `F7.1` | `F3.1`, `F7.3`, `F7.5`, `F7.6`, `F9.3`, `F9.5`, `COS1.2`, `COS1.3` | 待测 | L3 |
| **F7.3** | 刚体动力学与非惯性系（欧拉角、惯量张量与主轴、Euler 方程与中间轴失稳、科里奥利力） | `[核心必通]` | `F6.1`, `F6.2`, `F7.1`, `F7.2` | `F3.1`, `F4.3`, `F7.6`, `F9.4`, `COS1.5` | 待测 | L3 |
| **F7.4** | 微振动理论与简正模分析（耦合振子、简正坐标、参量共振、受迫阻尼与连续弦色散关系） | `[核心必通]` | `F6.1`, `F6.3`, `F6.6`, `F7.1` | `F4.3`, `F7.7`, `F9.2`, `F10.2`, `CM1.1`, `QP1.2` | 待测 | L3 |
| **F7.5** | Hamilton 力学、Legendre 变换与泊松括号（相空间流、Liouville 定理、奇异拉氏量与初级约束雏形、泊松括号生成元） | `[核心必通]` | `F6.1`, `F7.1`, `F7.2` | `F3.1`, `F3.4`, `F4.3`, `F7.6`, `F7.7`, `F9.1`, `F10.1`, `TH1.1`, `QP1.1` | 待测 | L3 |
| **F7.6** | 正则变换、生成函数与作用-角变量（四类生成函数、Hamilton-Jacobi 方程、作用-角变量与绝热不变量） | `[核心必通]` | `F7.2`, `F7.3`, `F7.5` | `F3.1`, `F4.1`, `F4.3`, `F9.1`, `F9.5`, `F10.1`, `COS1.2`, `QP1.4` | 待测 | L3 |
| **F7.7** | 连续介质拉氏量与经典场论过渡（弹性波、场动量密度与经典能动张量、离散链连续极限） | `[分支拓展]` | `F6.4`, `F6.7`, `F7.1`, `F7.4`, `F7.5` | `F3.1`, `F3.2`, `F4.7`, `F8.5`, `F8.6`, `TH1.1`, `CM1.1` | 待测 | L2 |

---

## 节点详细档案

### F7.1 广义坐标、虚功原理与 Lagrange 力学（完整/非完整约束、D'Alembert 原理、最小作用量与规范自由度 $\mathcal{L}\to\mathcal{L}+dF/dt$）
- **分层**：`[核心必通]` | **前置依赖**：`F6.2`, `F6.7` | **解锁下游**：`F3.1`, `F7.2`, `F7.3`, `F7.4`, `F7.5`, `F7.7`, `F8.6`, `F9.1`, `COS1.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 位形空间（Configuration Space）与广义坐标 $q^i$；稳定（Scleronomic）vs 含时（Rheonomic）约束
- 完整约束（Holonomic）与非完整约束（Nonholonomic，如 Pfaff 微分形式 $\sum a_{\alpha i}\dot{q}^i + a_{\alpha t} = 0$ 的 Frobenius 不可积条件：无滑动滚动圆盘/球体）
- 虚位移 $\delta\mathbf{r}$ 与真实位移 $d\mathbf{r}$ 的区分、虚功原理与 D'Alembert 原理（理想约束力不做虚功 $\sum \mathbf{R}_a\cdot\delta\mathbf{r}_a = 0$）
- 第一类（带 Lagrange 乘子 $\lambda_\alpha$ 求约束反力）与第二类 Lagrange 方程；Rayleigh 耗散函数
- Hamilton 最小作用量原理 $\delta S = \delta\int \mathcal{L}(q,\dot{q},t)\,dt = 0$、作用量的规范自由度 $\mathcal{L} \to \mathcal{L} + \frac{dF(q,t)}{dt}$ 与广义速度相关势（如电磁 Lorentz 力拉氏量 $\mathcal{L} = \frac{1}{2}m\mathbf{v}^2 + q\mathbf{v}\cdot\mathbf{A} - q\phi$）

#### 硬核自检判据
- **L2 判据**：给定一个含几何或滚动约束的力学系统，能立刻判定约束是完整还是非完整、稳定还是含时，并指出哪些系统不能直接消去坐标而必须使用 Lagrange 乘子。
- **L3 判据**：合上书从 D'Alembert 原理出发完整导出第二类 Lagrange 方程与第一类带乘子非完整方程；计算球面上无滑动滚动圆盘或斜面纯滚圆柱脱离面处的约束反力（乘子 $\lambda$）；验证电磁场广义势 $\mathcal{L}_{\text{int}} = q\mathbf{v}\cdot\mathbf{A} - q\phi$ 在规范变换 $\mathbf{A}\to\mathbf{A}+\nabla\chi, \phi\to\phi-\partial_t\chi$ 下仅改变全导数 $q\frac{d\chi}{dt}$ 且方程严格给出 Lorentz 力。
- **L4 判据**：能清晰区分 D'Alembert 非完整力学（先变分后代约束）与 Vakonomic 力学（约束作用量极值，先代约束或带动态乘子变分），并能处理任意含时曲面上运动粒子的几何诱导有效势。

#### 常见“伪懂陷阱”
1. **将非完整约束直接代回拉氏量后再求 Euler-Lagrange 方程**：对纯滚动圆盘或冰刀问题，若在求变分前就把 $\dot{x} = R\dot{\theta}\cos\phi$ 代入 $\mathcal{L}$，得到的是“Vakonomic”错误方程而非牛顿力学/D'Alembert 真实动力学方程！非完整约束 $\sum a_i \delta q^i = 0$ 必须通过 Lagrange 乘子进入运动方程。
2. **混淆虚位移 $\delta\mathbf{r}$ 与真实位移 $d\mathbf{r}$**：在含时约束（如移动斜面或转动圆环）中，虚功 $\mathbf{R}\cdot\delta\mathbf{r} = 0$ 成立，但真实功 $\mathbf{R}\cdot d\mathbf{r} \neq 0$，因此约束反力会向系统输入或抽走能量。
3. **死记 $\mathcal{L} = T - V$**：忽略了相对论自由粒子 $\mathcal{L} = -mc^2\sqrt{1-v^2/c^2}$、电磁耦合以及不同全时间导数差下拉氏量的非唯一性。

#### 经典教材与综述锚点
- Landau & Lifshitz, *Mechanics* (Vol. 1), Ch. 1
- Goldstein, Poole & Safko, *Classical Mechanics*, Ch. 1–2
- José & Saletan, *Classical Dynamics: A Contemporary Approach*, Ch. 2

---

### F7.2 对称性、守恒律与中心力场散射（循环坐标、能量函数 $h$ vs $H$、Kepler 问题与 Runge-Lenz 矢量、Rutherford 散射）
- **分层**：`[核心必通]` | **前置依赖**：`F6.2`, `F7.1` | **解锁下游**：`F3.1`, `F7.3`, `F7.5`, `F7.6`, `F9.3`, `F9.5`, `COS1.2`, `COS1.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 空间均匀性、各向同性与时间均匀性对应的动量、角动量与能量守恒（Noether 对称性初级原型）
- 循环坐标（Cyclic / Ignorable Coordinates）与 Routh 函数（Routhian）降维消元
- Jacobi 能量积分（广义能量函数）$h(q,\dot{q},t) = \dot{q}^i \frac{\partial \mathcal{L}}{\partial \dot{q}^i} - \mathcal{L}$：何时光滑守恒（$\partial\mathcal{L}/\partial t = 0$），以及何时 $h$ 偏离总机械能 $T + V$（含时坐标变换/旋转参考系中的 $T = T_2 + T_1 + T_0$）
- 维里定理（Virial Theorem，含周期轨线与幂律势能平均关系 $2\langle T \rangle = k \langle V \rangle$）
- 两体折合质量、中心力场有效势 $V_{\text{eff}}(r) = V(r) + \frac{L^2}{2\mu r^2}$、Binet 方程与 Bertrand 定理（仅 $r^2$ 与 $-1/r$ 给出所有有界轨道闭合）
- Kepler 问题与隐含 $SO(4)$ 对称性：Laplace-Runge-Lenz（LRL）矢量 $\mathbf{A} = \mathbf{p}\times\mathbf{L} - m k \hat{r}$ 守恒与轨道偏心率推导
- 弹性散射理论：瞄准距 $b(\theta)$、微分散射截面 $\frac{d\sigma}{d\Omega}$、Rutherford 散射公式、质心系与实验室系截面换算，以及彩虹散射（Rainbow, $d\theta/db=0$）与辉煌散射（Glory）奇点

#### 硬核自检判据
- **L2 判据**：面对旋转圆环上的珠子等典型问题，能不看书直接判断总机械能 $E = T + V$ 是否守恒、Jacobi 能量函数 $h$ 是否守恒，并写出 $h = T_2 - T_0 + V$ 的显式物理含义（含离心势）。
- **L3 判据**：合上书用 LRL 矢量纯代数方法推导出 Kepler 轨道极坐标方程 $r(\theta)$；从 Binet 方程推导近心点进动角 $\Delta\phi$（如在 $V(r) = -k/r - \beta/r^2$ 或 $-k/r - \gamma/r^3$ 微扰下）；计算硬球、软幂律势或 Yukawa 截断库仑势在小角散射下的微分截面 $\frac{d\sigma}{d\Omega}$ 并验证 Rutherford 散射总截面发散原因。
- **L4 判据**：能独立证明 Bertrand 定理（通过轨道微扰谐振频率比 $\omega_r/\omega_\phi$ 的一阶与高阶展开），并能导出 LRL 矢量分量之间在固定负能量面上的 $\mathfrak{so}(4)$ 泊松代数结构。

#### 常见“伪懂陷阱”
1. **将守恒的能量函数 $h$ 等同于物理总机械能 $T+V$**：只要广义坐标的变换显含时间（如转台或匀角速旋转圆环），动能 $T = T_2 + T_1 + T_0$ 含一次和零次速度项，此时守恒的广义能量是 $h = T_2 - T_0 + V$，而非 $T + V$！
2. **微分散射截面漏加多值支贡献与绝对值**：当偏转角 $\Theta(b)$ 非单调时（存在彩虹极值或轨道绕圈 $\Theta > \pi$），$\frac{d\sigma}{d\Omega} = \sum_i \frac{b_i}{\sin\theta}\left|\frac{db_i}{d\theta}\right|$ 必须对所有映射到同一散射角 $\theta \in [0,\pi]$ 的瞄准距支求和。
3. **质心系与实验室系散射角混用**：当靶粒子质量与入射粒子相当（$m_1 \ge m_2$）时，实验室系可能存在最大散射角 $\sin\theta_{\max} = m_2/m_1$，且同一实验室角对应两个质心系散射角支，不能直接代换 $\theta_{\text{lab}} \leftrightarrow \theta_{\text{cm}}$。

#### 经典教材与综述锚点
- Landau & Lifshitz, *Mechanics* (Vol. 1), Ch. 2–4
- Goldstein, Poole & Safko, *Classical Mechanics*, Ch. 3
- Arnold, *Mathematical Methods of Classical Mechanics*, Ch. 2 (§8–10)

---

### F7.3 刚体动力学与非惯性系（欧拉角、惯量张量与主轴、Euler 方程与中间轴失稳、科里奥利力）
- **分层**：`[核心必通]` | **前置依赖**：`F6.1`, `F6.2`, `F7.1`, `F7.2` | **解锁下游**：`F3.1`, `F4.3`, `F7.6`, `F9.4`, `COS1.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 非惯性参考系运动学：矢量时间导数算符转换 $\left(\frac{d\mathbf{A}}{dt}\right)_{\text{space}} = \left(\frac{d\mathbf{A}}{dt}\right)_{\text{body}} + \boldsymbol{\omega}\times\mathbf{A}$
- 惯性力全景：平动惯性力、离心力 $-m\boldsymbol{\omega}\times(\boldsymbol{\omega}\times\mathbf{r})$、科里奥利力 $-2m\boldsymbol{\omega}\times\mathbf{v}'$、Euler 力 $-m\dot{\boldsymbol{\omega}}\times\mathbf{r}$；地球自转效应（东偏与傅科摆进动率 $-\Omega_\oplus\sin\lambda$）
- 刚体转动群 $SO(3)$、有限转动不可交换性、Euler 角 $(\phi,\theta,\psi)$ 参数化、体轴角速度 $(\omega_1,\omega_2,\omega_3)$ 表达式及万向节锁（Gimbal Lock, $\theta=0,\pi$）坐标奇异性
- 惯量张量 $I_{ij}$、平行轴（Steiner）定理、主轴与主转动惯量（三角不等式 $I_1 + I_2 \ge I_3$ 与平面垂直轴定理）
- Euler 动力学方程 $\mathbf{I}\dot{\boldsymbol{\omega}} + \boldsymbol{\omega}\times(\mathbf{I}\boldsymbol{\omega}) = \boldsymbol{\tau}$；自由不对称陀螺的 Poinsot 几何与中间轴失稳（Dzhanibekov / 网球拍定理）；对称重陀螺（规则进动、章动与直立睡眠陀螺稳定阈值 $\omega_3^2 > 4I_1 Mgl / I_3^2$）

#### 硬核自检判据
- **L2 判据**：能立刻说明为什么一般刚体的 $\mathbf{L}$ 与 $\boldsymbol{\omega}$ 不共线，并能利用三角不等式判别给定三个数字是否能成为真实刚体的主转动惯量；能解释为什么刚体绕最大或最小主轴自由旋转稳定而绕中间主轴失稳。
- **L3 判据**：合上书用对称矩阵对角化求解不对称几何体（如斜切立方体或直角折杆）的主转动惯量与主轴；从体轴 Euler 方程线性化严格证明中间轴失稳（并写出椭球与能量椭球交线翻滚图像）；用有效势能法（$L_z, L_3, E$ 守恒）求解对称重陀螺的章动转折角与睡眠陀螺临界转速；推导傅科摆慢变进动角速度。
- **L4 判据**：能通过转动矩阵的 Cayley-Klein 参数 / $SU(2)$ 四元数避开 Euler 角奇异性，并能用 Jacobi 椭圆函数写出自由不对称陀螺体轴角速度的精确解析解。

#### 常见“伪懂陷阱”
1. **直接在实验室固定系中对惯量张量求导忽略 $\mathbf{I}(t)$ 的时变性**：刚体在空间系中的惯量张量随转动实时变化，直接写 $\mathbf{L} = \mathbf{I}\boldsymbol{\omega}$ 求导容易漏掉 $\boldsymbol{\omega}\times(\mathbf{I}\boldsymbol{\omega})$；必须转换到固连主轴系或用空间系角动量方程。
2. **忽略离心力引起的有效重力垂线偏移**：在计算地球表面落体东偏或傅科摆时，误以为重力 $\mathbf{g}_{\text{eff}}$ 指向地心，忽视 $\mathcal{O}(\Omega_\oplus^2 R_\oplus)$ 的离心加速度已经定义在局域铅垂线之中。
3. **认为睡眠陀螺的稳定条件仅由静态势能决定**：静态倒立摆不稳定，但高速旋转的对称陀螺因陀螺耦合（角动量守恒的离心势垒）在 $\omega_3^2 > 4I_1 Mgl/I_3^2$ 时动力学稳定，且一阶线性化微扰呈现中性虚特征值（非渐近稳定，若存在摩擦会先掉入章动再倒下）。

#### 经典教材与综述锚点
- Landau & Lifshitz, *Mechanics* (Vol. 1), Ch. 6
- Goldstein, Poole & Safko, *Classical Mechanics*, Ch. 4–5
- Arnold, *Mathematical Methods of Classical Mechanics*, Ch. 6

---

### F7.4 微振动理论与简正模分析（耦合振子、简正坐标、参量共振、受迫阻尼与连续弦色散关系）
- **分层**：`[核心必通]` | **前置依赖**：`F6.1`, `F6.3`, `F6.6`, `F7.1` | **解锁下游**：`F4.3`, `F7.7`, `F9.2`, `F10.2`, `CM1.1`, `QP1.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 平衡点稳定性判定与二次型展开：$T = \frac{1}{2}\dot{q}^T M \dot{q}$，$V = \frac{1}{2}q^T K q$
- 广义本征值问题 $K\mathbf{a}_\alpha = \omega_\alpha^2 M\mathbf{a}_\alpha$、质量矩阵加权正交性 $\mathbf{a}_\alpha^T M \mathbf{a}_\beta = \delta_{\alpha\beta}$、简正坐标 $Q_\alpha$ 解耦与简并模 / 零频模（刚体平动或转动 Goldstone 模）
- 阻尼与受迫耦合振动（比例阻尼与一般复模态、共振响应函数、品质因数 $Q$ 与半高宽）
- 含时参数驱动与参量共振（Parametric Resonance）：Mathieu 方程 $\ddot{x} + \omega_0^2(1 + h\cos\gamma t)x = 0$、主不稳定区 $\gamma \approx 2\omega_0$、失稳阈值与 Arnold 舌
- 快速振荡场中的运动与 Kapitza 摆（倒立摆高频振动稳定有效势 $V_{\text{eff}}$）
- 一维单原子与双原子周期晶格链简正模：色散关系 $\omega(k)$、声学支与光学支、第一 Brillouin 区与相速度/群速度，及连续弦极限

#### 硬核自检判据
- **L2 判据**：给定含对称性（如 $\text{CO}_2$ 直线分子或环状三原子分子）的耦合振子，能不经繁琐计算先用对称性/零模正交性直接读出全部简正模频率与振型；能区分常规受迫共振（$\omega \approx \omega_0$）与参量共振（$\omega \approx 2\omega_0/n$）。
- **L3 判据**：合上书用广义本征值方法完整求解非平庸非对称动能矩阵 $M$（如双摆或车-摆耦合系统）的简正频率与简正坐标；用多尺度微扰法或 Floquet 理论推导 Mathieu 方程在 $\gamma = 2\omega_0 + \epsilon$ 处的指数增长率与临界阻尼阈值；推导 Kapitza 倒立摆的有效势并给出稳定条件；导出双原子链色散关系与带隙宽度。
- **L4 判据**：能处理绕定态运动（而非静止平衡点）线性化时出现的陀螺力项（反对称速度项 $q^T G \dot{q}$，如旋转系振动或拉格朗日点 $L_4/L_5$ 稳定性），以及非简谐弱耦合振子的长期项消除（Poincaré-Lindstedt 法）。

#### 常见“伪懂陷阱”
1. **将简正模本征矢按普通欧氏内积正交化**：当动能矩阵 $M$ 非对角（如广义坐标含角度耦合项 $\dot{\theta}_1\dot{\theta}_2$）时，$\mathbf{a}_\alpha^T \mathbf{a}_\beta \neq 0$，真正正交的是 $\mathbf{a}_\alpha^T M \mathbf{a}_\beta = 0$！误用欧氏正交会算错初始条件投影系数。
2. **混淆强迫共振与参量共振的物理机制**：无阻尼强迫共振振幅线性增长（$\propto t$），且有阻尼时稳态振幅有限；而参量共振只要调制度 $h$ 超过阻尼阈值，振幅将按指数 $e^{s t}$ 失控增长，即使从 $x(0)\approx 0$ 的微小扰动出发亦然。
3. **在转动定态附近线性化忽略陀螺项的稳定性效应**：认为 $V_{\text{eff}}$ 有极大值（鞍点）系统就必然不稳定，忽略了足够强的科里奥利/陀螺项（如 $L_4/L_5$ 特洛伊点）可以使势能极大点实现动力学稳定。

#### 经典教材与综述锚点
- Landau & Lifshitz, *Mechanics* (Vol. 1), Ch. 5 (§21–30, including Kapitza pendulum & parametric resonance)
- Goldstein, Poole & Safko, *Classical Mechanics*, Ch. 6
- José & Saletan, *Classical Dynamics*, Ch. 4

---

### F7.5 Hamilton 力学、Legendre 变换与泊松括号（相空间流、Liouville 定理、奇异拉氏量与初级约束雏形、泊松括号生成元）
- **分层**：`[核心必通]` | **前置依赖**：`F6.1`, `F7.1`, `F7.2` | **解锁下游**：`F3.1`, `F3.4`, `F4.3`, `F7.6`, `F7.7`, `F9.1`, `F10.1`, `TH1.1`, `QP1.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Legendre 变换 $H(q,p,t) = p_i \dot{q}^i - \mathcal{L}(q,\dot{q},t)$、正则动量 $p_i = \frac{\partial \mathcal{L}}{\partial \dot{q}^i}$ 与正则性（Hessian 矩阵 $W_{ij} = \frac{\partial^2 \mathcal{L}}{\partial \dot{q}^i \partial \dot{q}^j}$ 非奇异条件）
- Hamilton 正则方程 $\dot{q}^i = \frac{\partial H}{\partial p_i}, \dot{p}_i = -\frac{\partial H}{\partial q^i}$ 及修正 Hamilton 原理 $\delta\int (p_i \dot{q}^i - H)\,dt = 0$
- 相空间（Phase Space）流与 Liouville 定理（相体积不可压缩 $\nabla_{\text{phase}}\cdot\mathbf{v} = 0$）、Poincaré 回归定理及其与统计力学微正则系综的衔接
- 泊松括号（Poisson Brackets）$\{f,g\} = \frac{\partial f}{\partial q^i}\frac{\partial g}{\partial p_i} - \frac{\partial f}{\partial p_i}\frac{\partial g}{\partial q^i}$：反对称性、Leibniz 律、Jacobi 恒等式与 Poisson 定理（两守恒量的泊松括号仍守恒）
- 对称性与无穷小正则变换生成元（$\delta f = \epsilon \{f, G\}$）：角动量代数 $\{L_i, L_j\} = \epsilon_{ijk} L_k$ 与对称性向算符对易子的过渡
- 奇异拉氏量（$\det W_{ij} = 0$，如一阶导数线性拉氏量或重参数化不变相对论粒子）与初级约束（Primary Constraints）$\phi_m(q,p) \approx 0$ 雏形，直接衔接 [[F3_Advanced_Core_Physics_Bridge]] `F3.1` Dirac-Bergmann 约束理论

#### 硬核自检判据
- **L2 判据**：给定任意拉氏量 $\mathcal{L}$，能立刻检查 Hessian 矩阵是否非奇异，判断是否可直接构造唯一 Hamilton 量还是会出现初级约束；能说出正则动量与机械动量在磁场中（$p_i = m v_i + q A_i$）的本质区别。
- **L3 判据**：合上书完成旋转坐标系或带电磁场带电粒子的 Legendre 变换导出 $H(q,p,t)$；证明 Liouville 定理及 Jacobi 恒等式；用泊松括号证明若 $\{H, f\} = 0$ 且 $\{H, g\} = 0$，则 $\{H, \{f, g\}\} = 0$；验证自由相对论粒子 $\mathcal{L} = -m\sqrt{-\dot{x}^\mu \dot{x}_\mu}$ 的正则 Hamilton 量恒为零（$H \equiv 0$）并写出其质壳初级约束 $p^2 + m^2 \approx 0$。
- **L4 判据**：能用相空间矢量流与 Poisson 括号构造任意群对称性（如 Galileo 群提升生成元 $K_i = m x_i - p_i t$ 与中心荷、Kepler 问题的 $SO(4)$ 生成元）并检验其封闭代数。

#### 常见“伪懂陷阱”
1. **在 $H$ 中残留未消去的广义速度 $\dot{q}$**：或者忘记区分 $\left(\frac{\partial \mathcal{L}}{\partial t}\right)_{q,\dot{q}} = -\left(\frac{\partial H}{\partial t}\right)_{q,p}$ 中保持不变的自变量集合不同，导致直接求偏导时漏掉链式法则贡献。
2. **以为 Liouville 定理需要能量守恒才能成立**：只要系统是正则 Hamilton 流，即使 $H(q,p,t)$ 显含时间（能量不守恒！），相空间流速散度依然恒为零，相体积依然严格守恒。
3. **面对奇异拉氏量强行试图求解 $\dot{q}(q,p)$**：遇到速度一次项或齐次一阶拉氏量导致 $p$ 与 $\dot{q}$ 无关时，直接卡死或强加正则项，未能识别相空间动力学被限制在初级约束子流形 $\phi(q,p) \approx 0$ 上。

#### 经典教材与综述锚点
- Goldstein, Poole & Safko, *Classical Mechanics*, Ch. 8–9
- Landau & Lifshitz, *Mechanics* (Vol. 1), Ch. 7 (§40–42)
- Arnold, *Mathematical Methods of Classical Mechanics*, Ch. 3, 8

---

### F7.6 正则变换、生成函数与作用-角变量（四类生成函数、Hamilton-Jacobi 方程、作用-角变量与绝热不变量）
- **分层**：`[核心必通]` | **前置依赖**：`F7.2`, `F7.3`, `F7.5` | **解锁下游**：`F3.1`, `F4.1`, `F4.3`, `F9.1`, `F9.5`, `F10.1`, `COS1.2`, `QP1.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 正则变换（Canonical Transformations, CT）的等价判据：辛矩阵条件 $M^T J M = J$、基本泊松括号不变性 $\{Q_i, P_j\}_{q,p} = \delta_{ij}$ 与微分形式条件 $p_i dq^i - H dt - (P_i dQ^i - K dt) = dF$
- 四类母函数（Generating Functions）：$F_1(q,Q,t)$、$F_2(q,P,t)$、$F_3(p,Q,t)$、$F_4(p,P,t)$ 及其与新旧哈密顿量变换关系 $K = H + \frac{\partial F}{\partial t}$
- Poincaré 积分不变量 $\oint_{\gamma} p_i dq^i$ 与 Liouville 体积不变量的几何联系
- Hamilton-Jacobi（HJ）理论：主函数 $S(q,\alpha,t)$ 满足 $H\left(q, \frac{\partial S}{\partial q}, t\right) + \frac{\partial S}{\partial t} = 0$；保守系统的特征函数 $W(q,\alpha)$、正交可分离坐标系与 Stäckel 判据
- Liouville-Arnold 可积性（$n$ 自由度具有 $n$ 个对合独立守恒量 $\{F_i, F_j\}=0$ 构成不变环面 $T^n$）
- 作用-角变量（Action-Angle Variables）：$I_k = \frac{1}{2\pi}\oint p_k dq^k$、基频 $\nu_k = \frac{\partial H}{\partial I_k}$、简并度与经典-量子半经典 Bohr-Sommerfeld 对应
- 绝热不变量（Adiabatic Invariants）：参数缓变（$\dot{\lambda}/\lambda \ll \omega$）时作用量 $I$ 保持不变的阶数与物理应用（磁镜、缓变摆长单摆）

#### 硬核自检判据
- **L2 判据**：给定一个相空间坐标变换 $(q,p) \to (Q,P)$，能用最快的方法（泊松括号或辛 Jacobian）判定其是否正则（或仅在特定标度变换下为广义正则变换）；能利用作用-角变量直接求出周期系统的振动频率而无需显式解出轨道 $q(t)$。
- **L3 判据**：合上书熟练使用四类母函数求解典型正则变换（如谐振子 $q,p$ 化为作用-角变量）；独立用 Hamilton-Jacobi 方程分离变量求解球坐标 Kepler 问题与抛物线坐标 Stark 效应（外加匀强电场下的 Kepler 问题）；计算一维非简谐势（如四次方势或线性势反弹球）的 $I(E)$ 并由 $\omega = dE/dI$ 求频率；证明缓变谐振子中 $I = E/\omega$ 的绝热不变性至一阶微扰。
- **L4 判据**：能区分 Liouville 严格守恒量与绝热不变量在解析光滑变化下的指数精确度（$\Delta I \sim e^{-c/\epsilon}$），并解释轨道穿越分界线（Separatrix，如摆从振荡转为旋转）时因周期 $T \to \infty$ 导致绝热不变量发生 $\mathcal{O}(\epsilon)$ 不可逆跳变的机理。

#### 常见“伪懂陷阱”
1. **通过“代入某个特定 $H$ 保持正则方程形式不变”来误判变换是否正则**：存在对特定 $H$ 巧合保持方程形式但破坏泊松括号的非正则变换；真正的判据必须是独立于 $H$ 的 $\{Q_i, P_j\} = \delta_{ij}$ 或 $p dq - P dQ = dF$（至多差一个常数标度乘子）。
2. **含时正则变换忘记加 $\partial F/\partial t$**：直接令新哈密顿量 $K(Q,P,t) = H(q(Q,P,t), p(Q,P,t), t)$ 是错误的，含时变换必须计入 $K = H + \partial F/\partial t$（例如旋转系或 Hamilton-Jacobi 中令 $K \equiv 0$ 全靠 $\partial S/\partial t$ 抵消 $H$）。
3. **把绝热不变量当成绝对精确的守恒量**：不仅光滑缓变下仍有微弱非绝热修正（阶梯函数分段光滑时甚至为幂律误差 $\mathcal{O}(\epsilon^n)$），而且在参数穿越分界线或进入共振（频率成简单有理比）时绝热近似会彻底失效。

#### 经典教材与综述锚点
- Goldstein, Poole & Safko, *Classical Mechanics*, Ch. 9–10
- Landau & Lifshitz, *Mechanics* (Vol. 1), Ch. 7 (§43–50)
- Arnold, *Mathematical Methods of Classical Mechanics*, Ch. 9–10

---

### F7.7 连续介质拉氏量与经典场论过渡（弹性波、场动量密度与经典能动张量、离散链连续极限）
- **分层**：`[分支拓展]` | **前置依赖**：`F6.4`, `F6.7`, `F7.1`, `F7.4`, `F7.5` | **解锁下游**：`F3.1`, `F3.2`, `F4.7`, `F8.5`, `F8.6`, `TH1.1`, `CM1.1`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 从离散自由度到连续场：一维弹性链（间距 $a \to 0$，$m/a \to \rho$，$k a \to Y$）的连续极限与广义坐标向场量 $\phi(\mathbf{x}, t)$ 的过渡
- 拉格朗日密度 $\mathcal{L}(\phi, \partial_\mu \phi)$、作用量 $S = \int d^4x\,\mathcal{L}$ 与场论 Euler-Lagrange 方程 $\partial_\mu \frac{\partial\mathcal{L}}{\partial(\partial_\mu\phi)} - \frac{\partial\mathcal{L}}{\partial\phi} = 0$
- 经典弹性波与标量场方程：非色散波动方程（弦振动、三维各向同性弹性体纵波/横波分离）与色散 Klein-Gordon 方程（带局域恢复力链）
- 连续场正则形式：共轭场动量密度 $\pi(\mathbf{x},t) = \frac{\partial\mathcal{L}}{\partial \dot{\phi}}$、Hamilton 密度 $\mathcal{H} = \pi\dot{\phi} - \mathcal{L}$、泛函导数与等时场泊松括号 $\{\phi(\mathbf{x},t), \pi(\mathbf{y},t)\} = \delta^3(\mathbf{x}-\mathbf{y})$
- 经典正则能动张量（Energy-Momentum Tensor）$T^\mu{}_\nu = \frac{\partial\mathcal{L}}{\partial(\partial_\mu\phi)}\partial_\nu\phi - \delta^\mu{}_\nu \mathcal{L}$：能量密度 $T^0{}_0$、能流密度（Poynting 矢量原型）与场动量密度、应力张量 $T^i{}_j$ 的物理意义

#### 硬核自检判据
- **L2 判据**：给定一个经典连续介质或标量场拉氏量密度 $\mathcal{L}$，能独立通过变分写出其场方程（PDE），计算其正则共轭动量密度与能量密度，并解释为什么连续场的广义坐标指标是连续空间坐标 $\mathbf{x}$。
- **L3 判据**：合上书从离散耦合质点链（含或不含在位谐振恢复力）取连续极限导出弦波动方程或 Klein-Gordon 拉氏量密度；通过时空平移不变性推导经典正则能动张量 $T^\mu{}_\nu$ 并直接验证在壳连续性方程 $\partial_\mu T^\mu{}_\nu = 0$；对离散自由度有限长弦验证其能量与简正模能量的帕塞瓦尔等价性。
- **L4 判据**：能处理经典电磁场或三维线性弹性介质的多分量张量场拉氏量，发现正则能动张量非对称性问题并衔接至 [[F3_Advanced_Core_Physics_Bridge]] `F3.1` 的 Belinfante-Rosenfeld 对称化与 Noether 第二定理。

#### 常见“伪懂陷阱”
1. **将连续场的 Hamilton 方程中的泛函导数 $\frac{\delta H}{\delta\phi(\mathbf{x})}$ 误当成普通偏导数 $\frac{\partial\mathcal{H}}{\partial\phi}$**：忽略了 $\mathcal{H}$ 对空间梯度 $\nabla\phi$ 的依赖经分部积分后贡献 $-\nabla\cdot\frac{\partial\mathcal{H}}{\partial(\nabla\phi)}$，导致丢失波方程中的拉普拉斯项 $\nabla^2\phi$。
2. **推导能动张量守恒时混淆全导数与偏导数**：在计算 $\partial_\mu T^\mu{}_\nu$ 时，必须对 $\mathcal{L}(\phi(x), \partial\phi(x))$ 使用链式法则的总时空导数，才能结合 Euler-Lagrange 方程消去场导数项得到 $\partial_\mu T^\mu{}_\nu = -\left.\frac{\partial\mathcal{L}}{\partial x^\nu}\right|_{\text{explicit}}$。
3. **把离散晶格的高频色散（Brillouin 区边界）直接套用到最低阶连续场**：取朴素 $a \to 0$ 极限会丢失格子色散，若要保留晶格频散效应，拉氏量密度中必须保留高阶空间导数修正项（如 $(\partial_x^2\phi)^2$）。

#### 经典教材与综述锚点
- Goldstein, Poole & Safko, *Classical Mechanics*, Ch. 13
- Landau & Lifshitz, *Theory of Elasticity* (Vol. 7), Ch. 1 & *The Classical Theory of Fields* (Vol. 2), Ch. 4
- José & Saletan, *Classical Dynamics*, Ch. 9
