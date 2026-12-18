---
module: "F8"
domain: "01_Foundations"
title: 经典电动力学与光学
node_count: 7
core_count: 6
branch_count: 1
interface_count: 0
tags:
  - foundations
  - electrodynamics
  - optics
  - special-relativity
  - boundary-value-problems
  - radiation
---

# F8 · 经典电动力学与光学（Classical Electrodynamics & Optics）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块确立理论物理与高能物理研究者的**经典电动力学、波动光学与狭义相对论场论底座**（资格考与 Landau-Lifshitz 严密度标准）。看似初等的静电磁边界问题、介质宏观平均与推迟势中潜藏着大量高阶物理根基：规范自由度与约束、接触超精细奇异项、场动量与隐藏机械动量（Hidden momentum）、因果性与 Kramers-Kronig 解析结构、以及推迟辐射自作用悖论。此处若存在「伪懂」，将直接导致在学习协变场论（`F3.2`）、规范量子化（`F1.3`）、量子光学（`QP3`）与致密天体/宇宙学辐射（`COS`）时出现概念断裂。

---

## 模块内部依赖图

```mermaid
flowchart LR
    F8_1["F8.1 静电学边值与多极展开"]
    F8_2["F8.2 静磁学、磁矢量势与感应"]
    F8_3["F8.3 介质 Maxwell 与守恒律"]
    F8_4["F8.4 电磁波、波导与谐振腔"]
    F8_5["F8.5 波动光学与衍射理论"]
    F8_6["F8.6 狭义相对论与协变电动力学"]
    F8_7["F8.7 加速电荷辐射与经典散射"]

    F8_1 --> F8_2
    F8_1 --> F8_3
    F8_2 --> F8_3
    F8_3 --> F8_4
    F8_4 --> F8_5
    F8_2 --> F8_6
    F8_3 --> F8_6
    F8_6 --> F8_7
    F8_3 --> F8_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **F8.1** | 静电学边值问题、格林函数与多极展开 | `[核心必通]` | `F6.2` | `F3.2`, `F8.2`, `F8.3`, `COS1.6` | 待测 | L3 |
| **F8.2** | 静磁学、磁矢量势与电磁感应 | `[核心必通]` | `F6.2`, `F6.3`, `F6.4`, `F8.1` | `F1.3`, `F3.2`, `F8.3`, `F8.6`, `CM1.1`, `QP3.3` | 待测 | L3 |
| **F8.3** | 介质 Maxwell 方程与能量动量守恒 | `[核心必通]` | `F6.5`, `F8.1`, `F8.2` | `F3.2`, `F8.4`, `F8.6`, `F8.7`, `CM1.2`, `CM5.2`, `QP3.1` | 待测 | L3 |
| **F8.4** | 电磁波传播、反射折射与波导谐振腔 | `[核心必通]` | `F6.4`, `F6.6`, `F8.3` | `F8.5`, `EW4.5`, `CM5.2`, `QP3.2`, `QP3.5` | 待测 | L3 |
| **F8.5** | 波动光学、相干性与衍射理论 | `[核心必通]` | `F6.6`, `F7.7`, `F8.4` | `COS4.6`, `COS4.7`, `QP3.1`, `QP3.2` | 待测 | L3 |
| **F8.6** | 狭义相对论与四维协变电动力学基础 | `[核心必通]` | `F6.7`, `F7.1`, `F7.7`, `F8.2`, `F8.3` | `F1.3`, `F1.8`, `F2.1`, `F3.1`, `F3.2`, `F8.7`, `COS1.1` | 待测 | L3 |
| **F8.7** | 加速电荷辐射与经典散射基础 | `[分支拓展]` | `F8.3`, `F8.6` | `F3.2`, `COS1.3`, `COS1.6`, `COS2.5`, `QP5.4` | 待测 | L2 |

---

## 节点详细档案

### F8.1 静电学边值问题、格林函数与多极展开
- **分层**：`[核心必通]` | **前置依赖**：`F6.2` | **解锁下游**：`F3.2`, `F8.2`, `F8.3`, `COS1.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 静电场基本方程（$\nabla\cdot\mathbf{E}=\rho/\varepsilon_0, \nabla\times\mathbf{E}=0$）、Gauss 定理与 Earnshaw 定理（调和函数无局域极值）
- 静电边值问题唯一性定理（Dirichlet、Neumann 及混合 Robin 边界条件）与 Thomson 静电能极小定理
- Green 恒等式与静电影像法（平面、接地/等势导体球、介质半空间）、Dirichlet/Neumann 格林函数 $G_D(\mathbf{x},\mathbf{x}')$ 与 $G_N(\mathbf{x},\mathbf{x}')$ 的互易对称性
- 正交坐标系分离变量法：球坐标系勒让德多项式 $P_l(\cos\theta)$ 与球谐函数 $Y_{lm}(\theta,\phi)$ 完备正交展开、柱坐标系 Bessel 函数 $J_\nu(kr), I_\nu(kr), K_\nu(kr)$ 展开
- 静电势的笛卡尔张量多极展开（单极、偶极、无迹四极矩 $Q_{ij} = \int (3x'_i x'_j - r'^2\delta_{ij})\rho\, d^3x'$）与球张量多极矩 $q_{lm}$ 及其外场力矩/相互作用能

#### 硬核自检判据
- **L2 判据**：能立刻区分 Dirichlet 格林函数（边界上 $G_D=0$）与 Neumann 格林函数（孤立有限区域须满足 Gauss 相容条件 $\oint_{\partial V} \frac{\partial G_N}{\partial n'} da' = -4\pi$ 而不能令法向导数为零）；知道多极矩何时依赖于坐标原点选择（总电荷或低阶矩非零时）。
- **L3 判据**：合上书用镜像法导出接地导体球与等势孤立导体球外点电荷的势分布及感应电荷分布；用球谐展开推导 $1/|\mathbf{x}-\mathbf{x}'|$ 的加和定理与球形空腔内外一般边值问题；在柱坐标下利用 Bessel-Fourier 积分或级数解出有限长接地圆柱筒内的电势分布；证明局部化电荷分布的自能与外场互作用能的多极展开。
- **L4 判据**：能用复变保角映射（Conformal mapping）或混合边值对偶积分方程处理带尖锐边缘的薄导体圆盘/狭缝问题（如边缘场强奇异性 $r^{-1/2}$），并在正则化意义下提取线/点电荷源的自能重整化。

#### 常见“伪懂陷阱”
1. **误以为 Neumann 边界条件总能取 $\partial G_N/\partial n' = 0$**：在有限闭区域内，由散度定理 $\int_V \nabla'^2 G_N\, d^3x' = -4\pi$，若令边界法向导数为零则会直接矛盾，必须设为均匀常数 $-4\pi/S$。
2. **忽略表面束缚电荷或偶极层（Dipole layer）带来的电势跃变**：只背诵“电势跨界面连续”，却忘记理想双电层会导致电势发生 $\Delta \Phi = D/\varepsilon_0$ 的阶跃，或把无穷大带电面/球壳的任意零势面误当作 $r\to\infty$ 处 $\Phi=0$。
3. **混用笛卡尔四极矩的迹约定**：不同教材对 $Q_{ij}$ 是否含系数 $1/3$ 或 $1/2$ 约定不同（Jackson 定义 $Q_{ij}=\int (3x_ix_j-r^2\delta_{ij})\rho\, d^3x$），交叉套用会导致相互作用能差出 $1/2$ 或 $1/6$ 因子。

#### 经典教材与综述锚点
- Jackson, *Classical Electrodynamics* (3rd ed.), Ch. 1–4
- Zangwill, *Modern Electrodynamics*, Ch. 3–8
- Landau & Lifshitz, *The Classical Theory of Fields* (Vol. 2), Ch. 5 (§40–42); *Electrodynamics of Continuous Media* (Vol. 8), Ch. 1

---

### F8.2 静磁学、磁矢量势与电磁感应
- **分层**：`[核心必通]` | **前置依赖**：`F6.2`, `F6.3`, `F6.4`, `F8.1` | **解锁下游**：`F1.3`, `F3.2`, `F8.3`, `F8.6`, `CM1.1`, `QP3.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 恒定电流方程（$\nabla\cdot\mathbf{J}=0$）、Biot-Savart 定律与 Ampère 环路定理
- 磁矢量势 $\mathbf{A}$、规范变换 $\mathbf{A} \to \mathbf{A} + \nabla\chi$、Coulomb 规范（$\nabla\cdot\mathbf{A}=0$）与磁标势 $\Phi_M$（无传导电流单连通区）
- 磁多极展开：磁偶极矩 $\mathbf{m} = \frac{1}{2}\int \mathbf{x}'\times\mathbf{J}\,d^3x'$、磁偶极场中的 $\delta$-函数接触项 $\frac{2\mu_0}{3}\mathbf{m}\delta^3(\mathbf{x})$（原子超精细结构费米接触项起源）
- Faraday 电磁感应定律（动生电动势 vs 感生电动势的统一协变视角）、自感与互感（Neumann 公式）、准稳态磁能 $U_B = \frac{1}{2}\int \mathbf{J}\cdot\mathbf{A}\,d^3x$
- Aharonov-Bohm 相位的经典磁通前导结构（无 $\mathbf{B}$ 区非零 $\mathbf{A}$ 与单值规范势拓扑）

#### 硬核自检判据
- **L2 判据**：能讲清为什么无限长螺线管外部 $\mathbf{B}=0$ 但 $\mathbf{A} \neq 0$ 并不违背物理可观测量规范不变性；能分辨运动导体切割磁力线时，在实验室系归因于 Lorentz 力而在导体静止系归因于感生电场。
- **L3 判据**：合上书严格推导任意局域化电流分布的磁偶极场，并利用积分球平均技术证明电偶极场和磁偶极场在原点处的 $\delta^3(\mathbf{x})$ 项系数（电偶极 $-\frac{1}{3\varepsilon_0}\mathbf{p}\delta^3(\mathbf{x})$ vs 磁偶极 $+\frac{2\mu_0}{3}\mathbf{m}\delta^3(\mathbf{x})$）；从 $\int \mathbf{B}\cdot\delta\mathbf{B}/\mu_0\, d^3x$ 导出电流系统磁能变分关系与受外场固定电流下的磁力 $\mathbf{F} = +\nabla(\mathbf{m}\cdot\mathbf{B})$（与固定磁通符号对比）。
- **L4 判据**：能推导并处理有磁荷（Dirac 磁单极）时的推广 Maxwell 方程、Dirac 弦奇异性及规范补丁（Wu-Yang 纤维丛构造前导），以及磁静力学边值问题中的矢量球谐函数展开。

#### 常见“伪懂陷阱”
1. **对含源多极偶极场直接求导却漏掉原点 $\delta^3(\mathbf{x})$ 奇异项**：在计算原子 $S$-态超精细劈裂或偶极自能时若仅用点外公式 $\frac{3(\mathbf{m}\cdot\hat{r})\hat{r}-\mathbf{m}}{r^3}$，会直接丢失决定 $S$-波接触相互作用的 $\frac{2\mu_0}{3}\mathbf{m}\delta^3(\mathbf{x})$ 项。
2. **混淆“固定电流源”与“固定磁通/孤立超导环”下的虚功原理符号**：求磁铁或载流线圈受力时，若不扣除电源维持恒定电流所做的功，直接套用 $\mathbf{F} = -\nabla U_B$ 会得到完全相反的力的方向。
3. **认为磁单连通区外仍可全局定义单值磁标势**：有电流线穿过环路时 $\Phi_M$ 是多值的，每绕电流一周跳变 $\mu_0 I$（恰对应电磁对偶中的割面跃变）。

#### 经典教材与综述锚点
- Jackson, *Classical Electrodynamics* (3rd ed.), Ch. 5
- Zangwill, *Modern Electrodynamics*, Ch. 10–14
- Landau & Lifshitz, *Electrodynamics of Continuous Media* (Vol. 8), Ch. 4–5 & Ch. 7

---

### F8.3 介质 Maxwell 方程与能量动量守恒
- **分层**：`[核心必通]` | **前置依赖**：`F6.5`, `F8.1`, `F8.2` | **解锁下游**：`F3.2`, `F8.4`, `F8.6`, `F8.7`, `CM1.2`, `CM5.2`, `QP3.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 宏观电磁场的空间平均过程（Russakoff 方法）、自由与束缚电荷电流分解、电极化强度 $\mathbf{P}$、磁化强度 $\mathbf{M}$ 与辅助场 $\mathbf{D}, \mathbf{H}$
- 宏观 Maxwell 方程组与介质交界面边界条件；Clausius-Mossotti 关系（局域场 Lorentz 修正）与高频极限下 $\mathbf{M}$ 描述的失效（高阶多极与空间色散 $\varepsilon(\omega,\mathbf{k})$）
- Poynting 定理、能量密度与能流密度；色散无耗散介质中的电磁能量密度修正（Brillouin 公式 $\frac{1}{2}\frac{\partial(\omega\varepsilon)}{\partial\omega}|\mathbf{E}|^2$）
- Maxwell 应力张量 $T_{ij}$、电磁场动量密度 $\mathbf{g} = \varepsilon_0(\mathbf{E}\times\mathbf{B})$、场角动量 $\mathbf{L}_{\text{em}}$（含静电场+静磁场系统的 Feynman 圆盘佯谬与隐藏机械动量）
- 因果性与线性响应：介电函数 $\varepsilon(\omega)$ 在上半复平面的解析性、Kramers-Kronig 色散关系、Drude-Lorentz 模型与等离子体振荡 $\omega_p$

#### 硬核自检判据
- **L2 判据**：能立刻说明为什么在高频（如光频段）通常设 $\mu(\omega) = 1$ 而把全部响应吸收进广义 $\varepsilon(\omega,\mathbf{k})$ 中；能用因果律定性解释为什么介质不可能在所有频率无损耗却有反常色散。
- **L3 判据**：合上书推导包含色散介质的 Poynting 能量守恒方程（导出群速度与能流关系及 $\partial(\omega\varepsilon)/\partial\omega$ 因子）；利用闭合路径上的静电场与磁偶极子模型，定量算出电磁场动量 $\int \varepsilon_0(\mathbf{E}\times\mathbf{B})d^3x$ 并显式证明其与载流环路中的相对论隐藏机械动量 $\mathbf{P}_{\text{hid}} = -\frac{1}{c^2}(\mathbf{m}\times\mathbf{E})$ 精确抵消；从 $\varepsilon(\omega)$ 解析性推导 Kramers-Kronig 关系与求和规则（f-sum rule）。
- **L4 判据**：能辨析介质中 Abraham 动量与 Minkowski 动量之争的物理实质（总动量 = 场动量 + 物质响应动量，能量动量张量分裂的非唯一性），并处理各向异性晶体或非互易手征介质（$\mathbf{D}=\boldsymbol{\varepsilon}\mathbf{E}$）中的电磁波本征模。

#### 常见“伪懂陷阱”
1. **认为静态电磁场中没有能流就没有动量**：实际上只要正交的静 $\mathbf{E}$ 和静 $\mathbf{B}$ 共存，场动量密度 $\varepsilon_0 \mathbf{E}\times\mathbf{B} \neq 0$；对静态有限系统，总电磁动量必须与系统内部的相对论隐藏机械动量平衡，以保证质心静止定理（Center-of-energy theorem）。
2. **在强色散或负折射率介质中套用非色散能量密度 $\frac{1}{2}(\varepsilon E^2 + \mu H^2)$**：不仅数值错误，甚至可能在负 $\varepsilon(\omega)$ 区给出负能量，必须使用考虑频散导数的 Brillouin 表达式（仅在弱耗散区有明确能量密度定义）。
3. **混用“局域场”与“宏观平均场”**：在计算稀薄气体外的稠密电介质极化率时，忽略了分子处空腔退极化修正 $\mathbf{E}_{\text{loc}} = \mathbf{E} + \frac{1}{3\varepsilon_0}\mathbf{P}$。

#### 经典教材与综述锚点
- Jackson, *Classical Electrodynamics* (3rd ed.), Ch. 6 & Ch. 7 (§7.10)
- Landau & Lifshitz, *Electrodynamics of Continuous Media* (Vol. 8), Ch. 9–11
- Zangwill, *Modern Electrodynamics*, Ch. 15–18 (含 Hidden momentum 专节)

---

### F8.4 电磁波传播、反射折射与波导谐振腔
- **分层**：`[核心必通]` | **前置依赖**：`F6.4`, `F6.6`, `F8.3` | **解锁下游**：`F8.5`, `EW4.5`, `CM5.2`, `QP3.2`, `QP3.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 平面电磁波、横波条件、圆/椭圆偏振与 Stokes 参数（Poincaré 球）
- 平面界面的反射与折射：Snell 定律、Fresnel 公式（$s$/TE 极化 vs $p$/TM 极化）、Brewster 角、全内反射（TIR）、Goos-Hänchen 位移与消逝波（Evanescent wave）
- 良导体中的电磁波：复折射率、趋肤深度（Skin depth）$\delta = \sqrt{2/(\mu\sigma\omega)}$、表面阻抗与 Hagen-Rubens 反射公式
- 金属波导（矩形与圆柱形）：纵横场分解、TE/TM/TEM 模的存在条件（单连通空心波导无 TEM 模）、截止频率 $\omega_c$、相速度 $v_p > c$ 与群速度 $v_g < c$、色散关系 $\omega^2 = \omega_c^2 + c^2 k_z^2$
- 微波谐振腔（Resonant Cavities）：本征模式简并度、微扰法计算器壁欧姆损耗与品质因数 $Q$ 值

#### 硬核自检判据
- **L2 判据**：能立刻判断矩形波导的主模（$\text{TE}_{10}$）为何不是 $\text{TM}$ 模；能解释为什么全内反射的消逝波沿着平行界面方向携带能流却没有净垂直能流。
- **L3 判据**：合上书从 Maxwell 边界条件完整导出 Fresnel 反射透射系数（含 $s$ 偏振与 $p$ 偏振相位反转条件）；对矩形/圆柱波导导出纵向场 Helmholtz 方程与横向场 $\mathbf{E}_t, \mathbf{H}_t$ 表达式，证明任意单连通金属波导不支持 TEM 模；利用良导体表面阻抗边界条件手算矩形或圆柱谐振腔 $\text{TE}_{101}$ / $\text{TM}_{010}$ 模的 $Q$ 值。
- **L4 判据**：能分析有损耗金属包层或介质波导（如光纤 $\text{HE}_{11}$ 混合模）的耦合模方程、单轴各向异性晶体中的双折射（o 光与 e 光波矢面），以及光子晶体周期结构中的 Bloch 电磁能带隙。

#### 常见“伪懂陷阱”
1. **将谐振腔 $Q$ 值微扰法直接套用到任意强耗散介质**：壁损耗微扰法假设场型仍近似于理想导体模且趋肤深度远小于腔体尺寸；当 $\delta$ 与腔尺寸可比时必须求解全耦合复本征值问题。
2. **误以为相速度大于光速违反因果性，或在反常色散区把群速度直接等同于信号速度**：在波导或吸收线附近，群速度可超光速甚至为负（脉冲峰重塑效应），唯有 Sommerfeld-Brillouin 前驱波（波前速度 $v_{\text{front}} = c$）才严格受因果性约束。
3. **忘记金属反射中的切向磁场不连续是由真实表面电流 $\mathbf{K}$ 引起**：在理想导体近似下用 $\hat{n}\times\mathbf{H} = \mathbf{K}$ 求壁损耗，必须先求无损耗理想解的 $\mathbf{H}_{\parallel}$ 再代入有限电导率表面电阻 $R_s = \sqrt{\mu\omega/(2\sigma)}$。

#### 经典教材与综述锚点
- Jackson, *Classical Electrodynamics* (3rd ed.), Ch. 7–8
- Landau & Lifshitz, *Electrodynamics of Continuous Media* (Vol. 8), Ch. 10 & Ch. 12
- Born & Wolf, *Principles of Optics*, Ch. 1 & Ch. 13–14

---

### F8.5 波动光学、相干性与衍射理论
- **分层**：`[核心必通]` | **前置依赖**：`F6.6`, `F7.7`, `F8.4` | **解锁下游**：`COS4.6`, `COS4.7`, `QP3.1`, `QP3.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 标量与矢量衍射理论基础：Huygens-Fresnel 原理、Helmholtz-Kirchhoff 积分定理、Rayleigh-Sommerfeld 格林函数解法（克服 Kirchhoff 边界过约束矛盾）与 Babinet 互补屏原理
- Fresnel 近场衍射与 Fraunhofer 远场衍射近似（及衍射图案与孔径透射函数的二维傅里叶变换关系）
- 傅里叶光学与成像系统：薄透镜相位调制函数、空间频率滤波、点扩散函数（PSF）、光学传递函数（OTF）与 Abbe 衍射极限
- 多光束干涉与精密干涉仪：Michelson 干涉仪、Fabry-Pérot 标准具（Airy 函数、精细度 Finesse、自由光谱程 FSR）
- 相干性理论（Coherence Theory）：一阶时空相干函数 $\Gamma(\mathbf{r}_1,\mathbf{r}_2,\tau)$、复相干度 $\gamma_{12}(\tau)$、Wiener-Khinchin 定理与 Van Cittert-Zernike 定理（非相干拓展光源的空间相干演化）

#### 硬核自检判据
- **L2 判据**：能立刻判断给定孔径尺寸 $a$、波长 $\lambda$ 和传播距离 $z$ 下处于几何光学区、Fresnel 区还是 Fraunhofer 区（Fresnel 数 $N_F = a^2/(\lambda z)$ 判据）；能说出单色性与空间相干性的本质区别。
- **L3 判据**：合上书用 Rayleigh-Sommerfeld 第一类格林函数导出平面屏衍射积分及倾斜因子 $\cos\theta$；手算单缝、矩孔与圆孔（Airy 斑 $J_1(x)/x$）的 Fraunhofer 衍射强度分布；独立推导 Fabry-Pérot 透射 Airy 公式并给出精细度 $\mathcal{F}$ 与反射率 $R$ 的关系；推导非相干圆盘光源在远场产生的空间相干度（Van Cittert-Zernike 定理）。
- **L4 判据**：能处理激光高斯光束的傍轴波动方程解（Gouy 相位、ABCD 矩阵传播法则）、部分相干光的广义辐射度传输，以及强偏振/高数值孔径聚焦下的矢量 Richards-Wolf 衍射积分。

#### 常见“伪懂陷阱”
1. **将 Kirchhoff 边界条件视为数学严格自洽解**：同时指定孔径面上场强 $\psi$ 及其法向导数 $\partial_n \psi$ 违反二阶椭圆型/双曲型方程边值唯一性（会迫使整个屏后场恒为零），实际依赖 Rayleigh-Sommerfeld 选择 Dirichlet 或 Neumann 格林函数才严格自洽。
2. **混淆“时间相干（纵向）”与“空间相干（横向）”**：把激光的高空间相干度直接归因于窄线宽，忽略了即使用宽带白光滤过针孔也能获得极高空间相干性（Van Cittert-Zernike 定理）。
3. **误用标量 Babinet 原理于亚波长金属光栅**：当特征尺度接近波长 $\lambda$ 时，电磁矢量边界条件不可忽略，互补金属屏与介质孔隙不再共享同一简单衍射强度分布，必须使用矢量 Babinet 对偶（$\mathbf{E} \leftrightarrow c\mathbf{B}$）。

#### 经典教材与综述锚点
- Born & Wolf, *Principles of Optics* (7th ed.), Ch. 7–10
- Goodman, *Introduction to Fourier Optics*, Ch. 3–6
- Jackson, *Classical Electrodynamics* (3rd ed.), Ch. 10 (§10.5–10.7 矢量衍射)

---

### F8.6 狭义相对论与四维协变电动力学基础
- **分层**：`[核心必通]` | **前置依赖**：`F6.7`, `F7.1`, `F7.7`, `F8.2`, `F8.3` | **解锁下游**：`F1.3`, `F1.8`, `F2.1`, `F3.1`, `F3.2`, `F8.7`, `COS1.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Minkowski 时空度规 $\eta_{\mu\nu} = \text{diag}(+1,-1,-1,-1)$（或相反号约定）、Lorentz 群 $O(1,3)$、Boost 与旋转生成元及不交换性（Wigner 旋转）
- 相对论运动学：四维速度 $u^\mu$、四维动量 $p^\mu = (E/c, \mathbf{p})$、Mandelstam 不变量、阈值能量计算、相对论 Doppler 频移与光行差
- 电磁场的四维张量形式：四维流密度 $J^\mu = (c\rho, \mathbf{J})$、四维势 $A^\mu = (\Phi/c, \mathbf{A})$、电磁场张量 $F^{\mu\nu} = \partial^\mu A^\nu - \partial^\nu A^\mu$ 与对偶张量 $\tilde{F}^{\mu\nu} = \frac{1}{2}\epsilon^{\mu\nu\rho\sigma}F_{\rho\sigma}$
- Lorentz 不变量 $\mathbf{E}^2 - c^2\mathbf{B}^2$ 与 $\mathbf{E}\cdot\mathbf{B}$ 及其对粒子漂移运动分类的应用；电磁场变分作用量 $S = -\frac{1}{4}\int F_{\mu\nu}F^{\mu\nu} d^4x - \int J_\mu A^\mu d^4x$ 与对称能动张量 $T^{\mu\nu}_{\text{em}}$
- Thomas 进动（非共线连续 Boost 导致的坐标系进动 $\boldsymbol{\omega}_T = \frac{\gamma^2}{\gamma+1}\frac{\mathbf{a}\times\mathbf{v}}{c^2}$）及对自旋-轨道耦合（BMT 方程）的物理贡献

#### 硬核自检判据
- **L2 判据**：给定任意参考系中的 $\mathbf{E}, \mathbf{B}$，能立即利用两个 Lorentz 不变量判断是否存在某个惯性系使得纯电场或纯磁场为零（或使 $\mathbf{E}\parallel\mathbf{B}$）；能熟练完成高能粒子对撞阈值与衰变角分布的 Lorentz 变换。
- **L3 判据**：合上书从 $F^{\mu\nu}$ 的 Lorentz 变换矩阵导出 $\mathbf{E}, \mathbf{B}$ 的变换公式；由相对论点粒子+电磁场作用量变分同时导出齐次/非齐次 Maxwell 方程与协变 Lorentz 力方程 $dp^\mu/d\tau = q F^{\mu\nu}u_\nu$；独立推导对称电磁能动张量 $T^{\mu\nu} = F^{\mu\alpha}F_\alpha^{\;\nu} + \frac{1}{4}\eta^{\mu\nu}F_{\alpha\beta}F^{\alpha\beta}$ 并验证其无迹性 $T^\mu_{\;\mu} = 0$（对应共形不变性）；由两个无穷小 Boost 对易子导出 Thomas 进动角速度。
- **L4 判据**：能推导并求解一般电磁场中经典自旋进动的 Bargmann-Michel-Telegdi (BMT) 方程（解释为何 $(g-2)$ 精密实验直接测量反常磁矩），并分析匀加速参考系（Rindler 坐标）中的经典电磁场与辐射视界问题。

#### 常见“伪懂陷阱”
1. **将三力与三加速度按同一 Lorentz 因子变换**：由于 $\mathbf{a} = d\mathbf{v}/dt$ 而非对固有时 $\tau$ 求导，静止瞬时参考系与实验室系的横向/纵向力变换完全不同（如加速电子在实验室系受到的纵向电场与磁场变换）。
2. **忽略 Thomas 进动中的因子 $1/2$ 起源**：用朴素静止系瞬时 Lorentz 变换计算原子自旋-轨道相互作用时得到两倍错误结果，本质是电子做圆周加速运动时瞬时静止系并非单一惯性系，连续 Boost 产生空间旋转反冲。
3. **混淆经典正则能动张量与对称 Belinfante 能动张量**：直接对 $F_{\mu\nu}$ 作用量做 Noether 平移变分得到的正则能动张量既不对称也不规范不变，必须借助电磁规范对称性改进项才能得到无迹对称的 $T^{\mu\nu}$。

#### 经典教材与综述锚点
- Jackson, *Classical Electrodynamics* (3rd ed.), Ch. 11–12
- Landau & Lifshitz, *The Classical Theory of Fields* (Vol. 2), Ch. 1–4
- Goldstein, Poole, Safko, *Classical Mechanics*, Ch. 7 (Lorentz 群与 Thomas 进动)

---

### F8.7 加速电荷辐射与经典散射基础
- **分层**：`[分支拓展]` | **前置依赖**：`F8.3`, `F8.6` | **解锁下游**：`F3.2`, `COS1.3`, `COS1.6`, `COS2.5`, `QP5.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 非齐次波动方程的推迟格林函数 $G_{\text{ret}}(\mathbf{x},t;\mathbf{x}',t') = \frac{\delta(t-t'-|\mathbf{x}-\mathbf{x}'|/c)}{4\pi|\mathbf{x}-\mathbf{x}'|}$ 与 Lorenz 规范下的推迟势
- 运动点电荷的 Liénard-Wiechert 势与速度场（$1/R^2$）/加速度辐射场（$1/R$）分解
- Larmor 辐射功率公式与相对论 Liénard 推广（纵向加速 vs 横向回旋同步辐射的 $\gamma^4$ 与前向聚束角 $\Delta\theta \sim 1/\gamma$）
- 辐射多极展开（非相对论慢变源）：电偶极（E1）、磁偶极（M1）与电四极（E2）辐射功率与角分布
- 经典散射与辐射阻尼：自由电子 Thomson 散射截面 $\sigma_T$、束缚电子 Rayleigh 散射（$\omega^4$ 律）与共振散射、Abraham-Lorentz-Dirac (ALD) 辐射反作用方程及其失控解（Runaway solutions）与预加速（Pre-acceleration）悖论

#### 硬核自检判据
- **L2 判据**：能立刻区分带电粒子的“速度场”（不可脱离粒子传播、总能流为零）与“辐射场”（$1/R$ 衰减、向无穷远带走不可逆能量）；能说出为什么环形电子加速器（同步辐射）能量损失比直线加速器严重得多（$\gamma^4$ 压低 vs $\gamma^2$）。
- **L3 判据**：合上书从 Liénard-Wiechert 势对推迟时间 $t_r$ 求导完整导出辐射场 $\mathbf{E}_{\text{rad}}$，由此给出相对论 Liénard 功率公式与角分布 $dP/d\Omega$；利用推迟势做 $k d \ll 1$ 展开，系统推导 E1、M1 和 E2 辐射矢量势及总功率（精确包含 E2 的 $1/180$ 因子）；求解阻尼谐振子的受迫散射截面并分别在 $\omega \gg \omega_0$ 与 $\omega \ll \omega_0$ 极限下还原 Thomson 与 Rayleigh 散射。
- **L4 判据**：能用 Landau-Lifshitz 微扰降阶法消除 ALD 方程的三阶导数失控解，并分析经典电子半径 $r_e = e^2/(4\pi\varepsilon_0 m_e c^2)$ 尺度处经典自能与量子电动力学（QED）对传播子重整化的衔接界限。

#### 常见“伪懂陷阱”
1. **将推迟时间 $t_r$ 对观测时间 $t$ 求导时遗漏多普勒因子 $1 - \hat{n}\cdot\boldsymbol{\beta}$**：这是导致 Liénard-Wiechert 辐射场在高速前向（$\boldsymbol{\beta}\parallel\hat{n}$）出现高度聚束和 $\gamma^6$ 强度尖峰的真正来源，漏掉 $(1-\hat{n}\cdot\boldsymbol{\beta})^{-3}$ 会算错角分布。
2. **误以为匀速直线运动的电荷在某瞬间静止系外一定不辐射，或以为均加速（双曲运动）电荷绝对不辐射**：Larmor 功率公式是 Lorentz 标量不变量，任何惯性系测得加速度非零就必然对应无穷远光锥处的辐射流；围绕“均匀加速电荷的等效原理佯谬”需区分局域共动加速观测者与惯性渐近光锥观测者。
3. **把 Abraham-Lorentz 方程的三阶时间导数当作基本运动方程直接数值积分**：该方程作为非局域自相互作用展开的截断，超过 $\tau_0 \sim r_e/c$ 尺度必定出现非因果预加速和指数发散解，物理上只能做微扰降阶处理。

#### 经典教材与综述锚点
- Jackson, *Classical Electrodynamics* (3rd ed.), Ch. 9, Ch. 14 & Ch. 16
- Landau & Lifshitz, *The Classical Theory of Fields* (Vol. 2), Ch. 8–9 (§62–76)
- Rohrlich, *Classical Charged Particles* (辐射阻尼与自作用经典专著)
