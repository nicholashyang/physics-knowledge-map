---
module: "COS2"
domain: "05_Gravity_Cosmology"
title: 标准宇宙学与暴胀理论
node_count: 7
core_count: 5
branch_count: 2
interface_count: 0
tags:
  - cosmology
  - inflation
  - cmb
  - lss
  - cosmological-perturbations
---

# COS2 · 标准宇宙学与暴胀理论（Standard Cosmology & Inflation）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构建从标准热大爆炸（$\Lambda$CDM）、暴胀动力学、原初量子涨落到宇宙微波背景辐射（CMB）与大尺度结构（LSS）精密观测的完整因果链。现代宇宙学早已进入百分之几乃至千分之几的精密时代，博士生必须跨越“只背 Friedmann 方程与 Planck 拟合数”的科普层，亲手打通**共动视界、规范不变微扰、Mukhanov-Sasaki 量子化、声学振荡转移以及有效场论非高斯性**的严格数学链路。

---

## 模块内部依赖图

```mermaid
flowchart LR
    COS2_1["COS2.1 FLRW、Friedmann 与宇宙学距离"]
    COS2_2["COS2.2 早期宇宙热历史与脱耦物理"]
    COS2_3["COS2.3 暴胀理论与慢滚动力学"]
    COS2_4["COS2.4 线性微扰理论与原初量子涨落"]
    COS2_5["COS2.5 宇宙微波背景辐射 CMB 物理"]
    COS2_6["COS2.6 大尺度结构 LSS 与 EFTofLSS"]
    COS2_7["COS2.7 非高斯性、暴胀 EFT 与宇宙学对撞机"]

    COS2_1 --> COS2_2
    COS2_1 --> COS2_3
    COS2_1 --> COS2_4
    COS2_2 --> COS2_5
    COS2_3 --> COS2_4
    COS2_3 --> COS2_7
    COS2_4 --> COS2_5
    COS2_4 --> COS2_6
    COS2_4 --> COS2_7
    COS2_5 --> COS2_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **COS2.1** | FLRW 度规、Friedmann 方程与宇宙学距离 | `[核心必通]` | `COS1.1`, `COS6.7` | `COS2.2`, `COS2.3`, `COS2.4`, `COS3.1`, `COS3.2`, `COS5.1` | 待测 | L3 |
| **COS2.2** | 早期宇宙热历史与脱耦物理 | `[核心必通]` | `F9.4`, `F9.5`, `F9.7`, `QCD4.7`, `QCD8.3`, `QCD8.4`, `COS2.1` | `EW4.2`, `COS2.5`, `COS3.1`, `COS3.2`, `COS3.4`, `COS3.5`, `COS5.2`, `COS5.3` | 待测 | L3 |
| **COS2.3** | 宇宙学暴胀理论与慢滚动力学 | `[核心必通]` | `F1.4`, `COS2.1` | `EW5.1`, `TH6.1`, `COS2.4`, `COS2.7`, `COS3.2`, `COS3.6`, `COS5.6` | 待测 | L3 |
| **COS2.4** | 宇宙学线性微扰理论与原初量子涨落 | `[核心必通]` | `F1.2`, `F3.3`, `F4.1`, `F6.5`, `COS1.3`, `COS1.4`, `COS2.1`, `COS2.3` | `COS2.5`, `COS2.6`, `COS2.7`, `COS3.6`, `COS5.3`, `COS5.4`, `COS5.5`, `COS5.6` | 待测 | L3 |
| **COS2.5** | 宇宙微波背景辐射（CMB）物理 | `[核心必通]` | `F4.3`, `F8.7`, `F9.5`, `F9.7`, `COS2.2`, `COS2.4`, `COS6.3` | `COS2.6`, `COS3.1`, `COS3.2`, `COS5.1`, `COS5.2`, `COS5.4` | 待测 | L3 |
| **COS2.6** | 大尺度结构（LSS）、非线性演化与结构形成 EFT | `[分支拓展]` | `F4.4`, `QCD3.1`, `COS2.4`, `COS2.5`, `COS6.5` | `COS3.1`, `COS3.2`, `COS5.1`, `COS5.2`, `COS5.3`, `COS5.4` | 待测 | L2 |
| **COS2.7** | 非高斯性、暴胀有效场论与宇宙学对撞机 | `[分支拓展]` | `F1.2`, `QCD3.1`, `COS1.7`, `COS2.3`, `COS2.4` | `TH6.1`, `COS5.5` | 待测 | L2 |

---

## 节点详细档案

### COS2.1 FLRW 度规、Friedmann 方程与宇宙学距离
- **分层**：`[核心必通]` | **前置依赖**：`COS1.1`, `COS6.7` | **解锁下游**：`COS2.2`, `COS2.3`, `COS2.4`, `COS3.1`, `COS3.2`, `COS5.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 宇宙学原理（均匀性与各向同性）、最大对称三维空间切片与 FLRW 度规（共动坐标与共形时间 $d\tau = dt/a(t)$）
- Friedmann 方程 $H^2 = \frac{8\pi G}{3}\rho - \frac{k}{a^2} + \frac{\Lambda}{3}$、加速方程 $\frac{\ddot{a}}{a} = -\frac{4\pi G}{3}(\rho + 3p) + \frac{\Lambda}{3}$ 与流体连续性方程 $\dot{\rho} + 3H(\rho + p) = 0$
- 宇宙组分状态方程 $w = p/\rho$ 与标度律：辐射 $\rho_r \propto a^{-4}$、非相对论物质 $\rho_m \propto a^{-3}$、空间曲率 $\propto a^{-2}$、暗能量 $\rho_\Lambda \propto a^0$；物质-辐射相等红移 $z_{\text{eq}} \approx 3400$
- 宇宙学红移 $1 + z = a_0/a(t)$、自由粒子物理动量红移 $p \propto a^{-1}$ 与宇宙学距离梯：共动距离 $\chi(z)$、角直径距离 $d_A(z)$、光度距离 $d_L(z)$ 与 Etherington 对偶关系 $d_L = (1+z)^2 d_A$
- 粒子视界（Particle Horizon）、事件视界（Event Horizon）与哈勃半径（Hubble Radius $H^{-1}$）的区别；热大爆炸的视界问题、平坦性问题与磁单极问题

#### 硬核自检判据
- **L2 判据**：能立刻解释为什么遥远星系的退行速度 $v = H d$ 可以超过光速而不违背狭义相对论，以及为何角直径距离 $d_A(z)$ 在高红移（$z \gtrsim 1.6$）反常减小（遥远天体在天球上反而显得“更大”）。
- **L3 判据**：合上教材从 FLRW 度规算出 Christoffel 符号、Ricci 张量并导出两条 Friedmann 方程；在平坦宇宙中解析求出辐射主导（$a \propto t^{1/2}$）、物质主导（$a \propto t^{2/3}$）、混合（辐射+物质，用共形时间解析解）及 $\Lambda$ 主导的演化解；严格推导 $d_L = (1+z)^2 d_A$ 与平坦性问题中 $|\Omega(t) - 1| \propto (aH)^{-2}$ 随时间的发散率。
- **L4 判据**：能精准处理现代宇宙学张力（如 $H_0$ 张力：早期逆距离梯 CMB+BAO 与晚期 Ia 型超新星 SH0ES 测量之间的声学视界 $r_s$ 退简并分析），以及任意弯曲空间与暗能量状态方程 $w(z)$ 下的距离-红移精确积分。

#### 常见“伪懂陷阱”
1. **混淆哈勃球（Hubble Sphere, $d_H = c/H$）与粒子视界（Particle Horizon）**：哈勃半径是瞬时退行速度等于光速的界面，光子完全可以从哈勃球外进入内部（在减速宇宙中 $d_H$ 增长比 $a$ 快）；真正限定因果联系最大距离的是粒子视界 $\tau = \int_0^t \frac{dt'}{a(t')}$。
2. **把宇宙学红移简单等同于狭义相对论多普勒红移**：虽然在局部微小距离内可等效为一系列无穷小惯性系多普勒频移的累积，但在宇宙学全局尺度上，红移直接反映发射与接收时刻空间标度因子之比 $a(t_0)/a(t_e)$，不存在跨越弯曲时空的唯一相对速度矢量。
3. **误以为“空间膨胀拉大了原子或星系尺寸”**：FLRW 度规仅适用于大尺度均匀背景；已脱离哈勃流形成引力或电磁束缚的系统（原子、太阳系、星系内部）由局域 Schwarzschild/牛顿势主导，几乎不受背景膨胀拉伸。

#### 经典教材与综述锚点
- Baumann, *Cosmology*, Ch. 2
- Weinberg, *Cosmology*, Ch. 1
- Dodelson & Schmidt, *Modern Cosmology*, Ch. 1–2
- Kolb & Turner, *The Early Universe*, Ch. 2

---

### COS2.2 早期宇宙热历史与脱耦物理
- **分层**：`[核心必通]` | **前置依赖**：`F9.4`, `F9.5`, `F9.7`, `QCD4.7`, `QCD8.3`, `QCD8.4`, `COS2.1` | **解锁下游**：`EW4.2`, `COS2.5`, `COS3.1`, `COS3.2`, `COS3.4`, `COS3.5`, `COS5.2`, `COS5.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 早期宇宙局域热平衡判据（$\Gamma_{\text{int}} \gtrsim H$）、Fermi-Dirac / Bose-Einstein 分布积分（费米子 $7/8$ 能量密度与 $3/4$ 数密度因子）
- 有效相对论自由度数 $g_*(T)$ 与熵自由度数 $g_{*S}(T)$：标准模型粒子谱在电弱相变（$g_* = 106.75$）、QCD 过渡（$T \sim 150\text{ MeV}$）与 $e^+e^-$ 湮灭处的阶梯演化
- 共动熵守恒 $s a^3 = \text{const}$ 及其在粒子非相对论化/湮灭释放潜热时的应用
- 中微子脱耦（$T_{\nu,\text{dec}} \sim 1\text{ MeV}$）、$e^+e^-$ 湮灭加热光子导致 $T_\nu / T_\gamma = (4/11)^{1/3}$ 及有效中微子代数 $N_{\text{eff}} \approx 3.044$（含非瞬时脱耦与 QED 等离子体修正）
- 大爆炸核合成（BBN）：中子-质子弱作用冻结（$T_n \sim 0.8\text{ MeV}$）、氘瓶颈（Deuterium bottleneck, $T_{\text{nuc}} \sim 0.07\text{ MeV}$）、原初 $^4\text{He}$ 质量丰度 $Y_p \approx 0.25$ 与 $\text{D}/\text{H}$ 对重子数密度 $\Omega_b h^2$ 及 $\Delta N_{\text{eff}}$ 的强约束
- 复合期（Recombination）与光子最后散射面（$z_* \approx 1100$）：Saha 方程的失效、Peebles 三能级原子模型与双光子 $2s \to 1s$ 跃迁瓶颈

#### 硬核自检判据
- **L2 判据**：能不查表报出标准模型热历史的四大标志能标与红移（EWPT、QCD crossover、中微子脱耦/BBN、复合期），并解释为何 BBN 对新轻相对论自由度 $\Delta N_{\text{eff}}$ 极其敏感（通过加快膨胀率 $H$ 提前冻结 $n/p$ 比，提升 $^4\text{He}$ 丰度）。
- **L3 判据**：合上教材从玻色/费米分布积分算出 $g_* = 106.75$（完整点算 SM 所有夸克、轻子、规范玻色子与 Higgs 自由度）；利用共动熵守恒严格推导 $T_\nu = (4/11)^{1/3} T_\gamma$；手算 BBN 中 $n/p$ 冻结比（含自由中子 $\beta$ 衰变至氘瓶颈）并估算 $Y_p \approx \frac{2(n/p)}{1+(n/p)} \approx 0.25$；写出 Saha 方程并估算氢原子电离度 $X_e = 0.5$ 对应的复合温度 $T_{\text{rec}} \approx 0.3\text{ eV}$（解释为何远低于氢电离能 $13.6\text{ eV}$）。
- **L4 判据**：能在存在额外熵注入（如长寿命重粒子晚时衰变）或低再加热温度（$T_{\text{RH}} \sim \text{MeV}$）情景下，耦合求解 Boltzmann 方程追踪 $T_\nu/T_\gamma$、$N_{\text{eff}}$ 及对轻元素丰度与 CMB 阻尼尾的联合约束。

#### 常见“伪懂陷阱”
1. **在 $e^+e^-$ 湮灭后仍令 $g_*(T) = g_{*S}(T)$**：中微子脱耦后温度 $T_\nu \neq T_\gamma$，能量密度按 $(T_\nu/T_\gamma)^4$ 加权（$g_* \approx 3.36$），而熵密度按 $(T_\nu/T_\gamma)^3$ 加权（$g_{*S} \approx 3.91$），两者不再相等！
2. **认为氢原子在 $T \approx 13.6\text{ eV}$ 就发生复合**：由于宇宙重子光子数比极小（$\eta_B \approx 6\times 10^{-10}$），黑体谱高能维恩尾仍有海量能量高于 $13.6\text{ eV}$ 的光子，因此复合被推迟到 $T \approx 0.3\text{ eV}$ 才发生（同理氘瓶颈将 BBN 从 $2.2\text{ MeV}$ 推迟至 $\sim 0.07\text{ MeV}$）。
3. **认为复合期直接复合到基态 $1s$ 即可完成**：直接复合至 $1s$ 会释放 $13.6\text{ eV}$ 光子立刻电离邻近中性氢，净复合率为零；实际复合必须通过 $n=2$ 激发态经 Lyman-$\alpha$ 红移逃逸或禁戒双光子 $2s \to 1s$ 衰变完成（这也是 Saha 方程在低 $X_e$ 失效、必须用 Peebles/RECFAST 非平衡方程的原因）。

#### 经典教材与综述锚点
- Baumann, *Cosmology*, Ch. 3
- Kolb & Turner, *The Early Universe*, Ch. 3–4
- Weinberg, *Cosmology*, Ch. 3
- Dodelson & Schmidt, *Modern Cosmology*, Ch. 3

---

### COS2.3 宇宙学暴胀理论与慢滚动力学
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `COS2.1` | **解锁下游**：`EW5.1`, `TH6.1`, `COS2.4`, `COS2.7`, `COS3.2`, `COS3.6`, `COS5.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 暴胀核心条件：共动哈勃半径缩小 $\frac{d}{dt}(aH)^{-1} < 0 \iff \ddot{a} > 0 \iff \epsilon_H \equiv -\frac{\dot{H}}{H^2} < 1$（等价于 $w < -1/3$）
- 视界问题与平坦性问题的暴胀解、最小 e-fold 数 $N_{\text{min}} \approx 50\text{--}60$（对暴胀能标与再加热历史的依赖）
- 单场正则暴胀子（Inflaton）动力学：Klein-Gordon 方程 $\ddot{\phi} + 3H\dot{\phi} + V'(\phi) = 0$、哈勃慢滚参数（$\epsilon_H, \eta_H$）与势能慢滚参数（$\epsilon_V = \frac{M_{\text{Pl}}^2}{2}(V'/V)^2$, $\eta_V = M_{\text{Pl}}^2 V''/V$）及其等价性边界
- 慢滚吸引子（Slow-roll Attractor）与超慢滚（Ultra-Slow-Roll, USR, $V' \approx 0$）动力学对比
- 经典暴胀模型谱系与观测检验：大场模型（Chaotic $\phi^p$、自然暴胀）、小场模型（Hilltop）、平台型模型（Starobinsky $R + R^2$、Higgs 非最小耦合暴胀、$\alpha$-attractors）与 Lyth 界（$\Delta\phi / M_{\text{Pl}} \gtrsim \mathcal{O}(1)\sqrt{r/0.01}$）
- 暴胀结束后的再加热（Reheating）与预加热（Preheating）：微扰衰变（$T_{\text{RH}} \sim \sqrt{\Gamma_\phi M_{\text{Pl}}}$）vs 参数共振（Mathieu 方程、宽/窄共振与非微扰粒子产生）

#### 硬核自检判据
- **L2 判据**：看到 $(n_s, r)$ 平面上的 Planck+BICEP/Keck 限制图时，能立刻判断为何纯单项式大场模型 $V \propto \phi^2, \phi^4$ 已被强烈排除，而 Starobinsky / $\alpha$-attractor 平台模型稳居甜点区；能解释 Lyth 界为何将可探测原初引力波（$r \gtrsim 0.01$）与超普朗克场程（$\Delta\phi > M_{\text{Pl}}$，对紫外完备敏感）绑定在一起。
- **L3 判据**：合上教材从暴胀子作用量导出运动方程与慢滚条件，计算一般势能 $V(\phi)$ 下的 $N(\phi) = \int \frac{d\phi}{M_{\text{Pl}}\sqrt{2\epsilon_V}}$；分别手算 Starobinsky 模型（先从 $R + \frac{R^2}{6M^2}$ 做 Weyl 变换到 Einstein 框得到 $V(\phi) = \frac{3}{4}M^2 M_{\text{Pl}}^2(1 - e^{-\sqrt{2/3}\phi/M_{\text{Pl}}})^2$）的 $\epsilon_V, \eta_V$，导出 $n_s \approx 1 - \frac{2}{N}$ 与 $r \approx \frac{12}{N^2}$；推导 Lyth 界。
- **L4 判据**：能分析慢滚的量子紫外敏感性（$\eta$-problem：来自 $\Delta V \sim c H^2 \phi^2$ 等普朗克压低六维算符对 $\eta_V$ 的 $\mathcal{O}(1)$ 破坏），以及在超慢滚或转弯多场势中如何规避标准慢滚近似以放大短尺度曲率微扰（通向 PBH 形成）。

#### 常见“伪懂陷阱”
1. **认为“只要 $\epsilon_V \ll 1$ 和 $|\eta_V| \ll 1$ 就一定满足慢滚”**：这是势能的必要条件而非轨迹的充分条件！如果初始动能很大，或进入超慢滚（USR，此时 $V'=0$ 故 $\epsilon_V = 0$ 但 $\eta_H \approx -6$ 极大），$\ddot{\phi}$ 项不可忽略，势能慢滚近似会彻底崩溃。
2. **以为暴胀需要能量密度达到普朗克标度**：实际上 CMB 上限 $r < 0.036$ 限制了暴胀能标 $V^{1/4} \lesssim 1.6 \times 10^{16}\text{ GeV} \ll M_{\text{Pl}}$，哈勃参数 $H_{\text{inf}} \lesssim 6 \times 10^{13}\text{ GeV}$，因此经典引力 + 有效场论处理在暴胀期间高度自洽。
3. **把再加热温度 $T_{\text{RH}}$ 等同于宇宙达到过的最高温度 $T_{\max}$**：在暴胀子振荡衰变初期，辐射浴可以短暂达到远高于最终再加热温度的峰值温度 $T_{\max} \sim (H_{\text{end}} M_{\text{Pl}} T_{\text{RH}}^2)^{1/4} \gg T_{\text{RH}}$，这对 Freeze-in 暗物质和热轻子生成至关重要。

#### 经典教材与综述锚点
- Baumann, *TASI Lectures on Inflation* & *Cosmology*, Ch. 6
- Mukhanov, *Physical Foundations of Cosmology*, Ch. 5
- Weinberg, *Cosmology*, Ch. 4
- Kofman, Linde, Starobinsky, *Towards the Theory of Reheating After Inflation*

---

### COS2.4 宇宙学线性微扰理论与原初量子涨落
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F3.3`, `F4.1`, `F6.5`, `COS1.3`, `COS1.4`, `COS2.1`, `COS2.3` | **解锁下游**：`COS2.5`, `COS2.6`, `COS2.7`, `COS3.6`, `COS5.3`, `COS5.4`, `COS5.5`, `COS5.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 标量-矢量-张量（SVT）分解定理：线性阶上三种模式在旋转群 $SO(3)$ 下完全解耦
- 规范变换与规范选择：共形牛顿规范（Conformal Newtonian / Longitudinal gauge，$\Psi, \Phi$）、同步规范（Synchronous gauge）、空间平坦规范（Spatially flat gauge）与共动规范（Comoving gauge）
- 规范不变微扰量：Bardeen 势 $\Phi_B, \Psi_B$、等密度面曲率微扰 $\zeta$、共动曲率微扰 $\mathcal{R}$；绝热模式（Adiabatic）超视界守恒定理（$\dot{\zeta} \to 0$ when $k \ll aH$）vs 等曲率模式（Isocurvature）
- 单场暴胀二阶作用量（利用 ADM 约束求解 $N, N^i$）：$S_{(2)} = \frac{1}{2}\int d\tau\, d^3x\, z^2\left[(\mathcal{R}')^2 - (\nabla\mathcal{R})^2\right]$（$z^2 \equiv 2a^2 M_{\text{Pl}}^2 \epsilon_H$）
- Mukhanov-Sasaki 变量 $v = z\mathcal{R}$ 与方程 $v_k'' + \left(k^2 - \frac{z''}{z}\right)v_k = 0$、Bunch-Davies 真空初始条件（$-k\tau \to \infty$）与 Hankel 函数精确解
- 标量与张量原初功率谱：$\Delta_\mathcal{R}^2(k) = \frac{H^2}{8\pi^2 M_{\text{Pl}}^2 \epsilon_H}\big|_{k=aH}$、$\Delta_t^2(k) = \frac{2H^2}{\pi^2 M_{\text{Pl}}^2}\big|_{k=aH}$、谱指数 $n_s - 1 = -6\epsilon_V + 2\eta_V$、张标比 $r = 16\epsilon_V$ 与单场慢滚自洽关系 $r = -8 n_t$

#### 硬核自检判据
- **L2 判据**：看到宇宙学文献中的 $\zeta, \mathcal{R}, \Psi, \Phi$ 时，能迅速辨认各自对应的规范与物理意义，并在超视界极限下立刻写出绝热模与牛顿势的转换关系（如物质主导期 $\Phi = -\frac{3}{5}\mathcal{R}$，辐射主导期 $\Phi = -\frac{2}{3}\mathcal{R}$）。
- **L3 判据**：合上教材完成 SVT 规范变换，构造规范不变组合 $\mathcal{R} = \psi + \frac{H}{\dot{\phi}}\delta\phi$；利用 ADM 形式推导（或从线性爱因斯坦方程导出）Mukhanov-Sasaki 方程，在 de Sitter 慢滚极限下用 Bunch-Davies 真空求得模式函数 $v_k(\tau) = \frac{e^{-ik\tau}}{\sqrt{2k}}\left(1 - \frac{i}{k\tau}\right)$，完整算出 $\Delta_\mathcal{R}^2(k)$、$\Delta_t^2(k)$、$n_s$、$n_t$ 与 $r = 16\epsilon_H$。
- **L4 判据**：能推导多场暴胀（弯曲场空间）中的绝热/等曲率耦合演化方程（解释为何超视界 $\dot{\mathcal{R}} \neq 0$），或能追踪非慢滚期（如 USR 阶段 $z''/z$ 剧变）中原本衰减的次主导模如何反转为增长模从而放大功率谱。

#### 常见“伪懂陷阱”
1. **在暴胀微扰计算中忽略度规涨落只算 $\delta\phi$**：虽然在空间平坦规范下 $\delta\phi$ 与 $\mathcal{R} = \frac{H}{\dot{\phi}}\delta\phi$ 直接成正比且在领头阶近似退耦，但在求 $\mathcal{O}(\epsilon, \eta)$ 修正（即推导 $n_s - 1$）或非高斯性时，度规消逝分量 $\delta N, N^i$ 与 $\delta\phi$ 的引力耦合给出同阶贡献，丢掉它们会算错谱倾斜系数！
2. **盲信“超视界 $\mathcal{R}$ 永远守恒”**：超视界守恒依赖两个隐含前提——纯绝热微扰（无非绝热压强 $\delta p_{\text{nad}} = 0$）且衰减模可忽略；在多场暴胀或单场超慢滚（USR）期间，衰减模变得增长或等曲率源驱动曲率模，$\mathcal{R}$ 在超视界尺度上会发生剧烈演化。
3. **混淆量子涨落退相干与经典随机场**：原初模式在出视界后被极度压缩（Squeezed state），共轭动量与场算符的对易子相对方差被 $e^{-2N}$ 压低，但在严格意义上它仍处于纯压缩态，其经典化需要环境退相干机制的补充解释（尽管关联函数预言与经典随机场不可区分）。

#### 经典教材与综述锚点
- Baumann, *Cosmology*, Ch. 5–6 & *TASI Lectures on Inflation*
- Mukhanov, *Physical Foundations of Cosmology*, Ch. 7–8
- Dodelson & Schmidt, *Modern Cosmology*, Ch. 5–7
- Malik & Wands, *Cosmological perturbations* (Physics Reports)

---

### COS2.5 宇宙微波背景辐射（CMB）物理
- **分层**：`[核心必通]` | **前置依赖**：`F4.3`, `F8.7`, `F9.5`, `F9.7`, `COS2.2`, `COS2.4`, `COS6.3` | **解锁下游**：`COS2.6`, `COS3.1`, `COS3.2`, `COS5.1`, `COS5.2`, `COS5.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 爱因斯坦-Boltzmann 耦合方程体系：光子分布函数多极矩展开 $\Theta_\ell(k,\tau)$、暗物质、重子与中微子的演化及紧耦合近似（Tight-coupling approximation）
- 视向积分（Line-of-sight integration）与温度各向异性四大物理来源：内禀单极涨落 + 引力红移（Sachs-Wolfe 效应 $\frac{1}{4}\delta_\gamma + \Psi = \frac{1}{3}\Psi$）、多普勒偶极项、积分 Sachs-Wolfe（ISW）效应（早期辐射残余与晚期暗能量驱动）
- 重子-光子流体的声学振荡：声速 $c_s^2 = \frac{1}{3(1 + R)}$（$R = \frac{3\rho_b}{4\rho_\gamma}$）、角声学尺度 $\theta_s = r_s(z_*)/d_A(z_*)$、偶奇峰高度不对称（重子拖拽 Baryon loading 增强奇数压缩峰）
- 丝绸阻尼（Silk Damping / 扩散阻尼）：光子随机游走平均自由程与高 $\ell$ 指数压低；有限厚度最后散射面效应
- CMB 偏振物理：汤姆逊散射与局域四极各向异性产生线偏振、自旋 $\pm 2$ 球谐分解为宇称偶的 $E$-模与宇称奇的 $B$-模；标量微扰只产生 $E$-模，原初张量（引力波）与引力透镜（Lensing）产生 $B$-模
- Planck 精密宇宙学参数提取逻辑（六参数 $\Lambda$CDM：$\Omega_b h^2, \Omega_c h^2, \theta_s, \tau_{\text{reio}}, A_s, n_s$）与参数简并（如几何简并、$A_s e^{-2\tau}$ 简并）

#### 硬核自检判据
- **L2 判据**：面对任意修改 $\Lambda$CDM 参数（如增大 $\Omega_b h^2$、增加 $\Omega_k$、增加 $N_{\text{eff}}$ 或增大再电离光深 $\tau$）的问题，能不依赖数值程序，直接从物理机制准确说出 CMB $C_\ell^{TT}$ 峰位左右移动、奇偶峰比值及阻尼尾的变化方向。
- **L3 判据**：合上书推导大尺度 Sachs-Wolfe 平台公式 $\frac{\Delta T}{T} = \frac{1}{3}\Psi = -\frac{1}{5}\mathcal{R}$ 及对应的平坦谱 $D_\ell = \frac{\ell(\ell+1)}{2\pi}C_\ell \approx \text{const}$；在紧耦合近似下从光子-重子流体方程导出受迫谐振子方程 $\Theta_0'' + \frac{R'}{1+R}\Theta_0' + k^2 c_s^2 \Theta_0 = F(\Psi,\Phi)$，并解析论证为何增大 $R$ 会打破压缩峰（奇峰）与稀疏峰（偶峰）的对称性；证明标量微扰由于围绕波矢 $\mathbf{k}$ 的轴对称性不可能产生 $B$-模偏振。
- **L4 判据**：能用 `CLASS` / `CAMB` 追踪新物理（如早暗能量 EDE、自相互作用中微子、原初磁场或等曲率模）在 $TT, TE, EE$ 与引力透镜势 $C_\ell^{\phi\phi}$ 谱上的特征信号，并区分物理效应与宇宙方差（Cosmic Variance）及前景尘埃污染。

#### 常见“伪懂陷阱”
1. **认为 Sachs-Wolfe 效应 $\frac{\Delta T}{T} = \frac{1}{3}\Psi$ 里“高密度势阱区看起来更热”**：正好相反！在过密区域引力势 $\Psi < 0$，虽然内禀光子更热（$\Theta_0 = -\frac{2}{3}\Psi > 0$），但光子爬出引力势阱损失的能量（引力红移 $+\Psi < 0$）更大，净效应 $\Theta_0 + \Psi = +\frac{1}{3}\Psi < 0$——大尺度过密区在 CMB 天图上表现为**冷斑**！
2. **把 $B$-模偏振探测直接等同于发现原初引力波**：大尺度（$\ell \lesssim 100$）有银河系极化尘埃前景，中小尺度（$\ell \sim 1000$）有大尺度结构引力透镜把原初 $E$-模扭曲成的透镜 $B$-模（Lensing $B$-mode），必须做多频去前景与去透镜（Delensing）才能提取原初张标比 $r$。
3. **认为 $N_{\text{eff}}$ 仅通过改变物质-辐射相等红移 $z_{\text{eq}}$ 影响 CMB**：即便固定 $z_{\text{eq}}$ 和 $\theta_s$，增大 $N_{\text{eff}}$ 仍会显著增强丝绸阻尼（因为声学视界与阻尼尺度的标度依赖不同：$r_s \propto H^{-1}$ 而 $r_D \propto H^{-1/2}$），同时自由流中微子的超光速各向异性应力会引起声学峰的相移（Neutrino phase shift）。

#### 经典教材与综述锚点
- Dodelson & Schmidt, *Modern Cosmology*, Ch. 8–10
- Weinberg, *Cosmology*, Ch. 2 & Ch. 7
- Baumann, *Cosmology*, Ch. 7
- Hu & Dodelson, *Cosmic Microwave Background Anisotropies* (Annu. Rev. Astron. Astrophys.)

---

### COS2.6 大尺度结构（LSS）、非线性演化与结构形成 EFT
- **分层**：`[分支拓展]` | **前置依赖**：`F4.4`, `QCD3.1`, `COS2.4`, `COS2.5`, `COS6.5` | **解锁下游**：`COS3.1`, `COS3.2`, `COS5.1`, `COS5.2`, `COS5.3`, `COS5.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 线性增长方程：Meszaros 效应（辐射主导期次视界暗物质对数增长）、物质主导期 $\delta \propto a$、暗能量抑制增长因子 $D(a)$ 与增长率 $f = \frac{d\ln D}{d\ln a} \approx \Omega_m^{0.55}$
- 线性物质功率谱 $P_{\text{lin}}(k)$ 与转移函数 $T(k)$（在 $k_{\text{eq}} \approx 0.01\,h\text{ Mpc}^{-1}$ 处转折）、重子声学振荡（BAO）标准尺与中微子自由流对小尺度功率谱的压低（约束 $\sum m_\nu$）
- 球形塌缩模型（Spherical Collapse，临界线性过密 $\delta_c \approx 1.686$，维里过密 $\Delta_{\text{vir}} \approx 178$）、Press-Schechter / Sheth-Tormen 晕质量函数与星系偏置展开（Bias expansion）
- 红移空间畸变（RSD）：大尺度 Kaiser 压扁效应（$P_s(k,\mu) = (b + f\mu^2)^2 P(k)$）与小尺度上帝之指（Finger-of-God）效应
- 标准微扰理论（SPT）单圈修正与紫外敏感性缺陷；大尺度结构有效场论（EFTofLSS）：粗粒化积分掉短尺度非线性物理引入有效声速反项 $c_s^2 k^2 P_{\text{lin}}(k)$、粘滞与随机噪声项，及其在 BOSS/DESI 全形状分析（Full-Shape Analysis）中的应用

#### 硬核自检判据
- **L2 判据**：看到线性物质功率谱 $P(k)$ 的倒 V 形状时，能立刻解释大尺度 $P(k) \propto k^{n_s}$、小尺度 $P(k) \propto k^{n_s - 4}\ln^2(k/k_{\text{eq}})$ 的起源，以及重子振荡波纹与热中微子质量压低各自出现在哪段 $k$ 区间；能说清为什么标准微扰理论（SPT）在准非线性尺度失效而必须引入 EFTofLSS 反项。
- **L3 判据**：合上教材在牛顿极限下推导暗物质线性密度扰动方程 $\ddot{\delta} + 2H\dot{\delta} - 4\pi G\bar{\rho}_m \delta = 0$，分别求解辐射主导（Meszaros 冻结）与物质主导解；推导出球形塌缩的临界线性过密 $\delta_c = \frac{3}{5}\left(\frac{3\pi}{2}\right)^{2/3} \approx 1.686$ 与红移空间的线性 Kaiser 因子 $(b + f\mu^2)^2$；写出 SPT 的二阶核函数 $F_2(\mathbf{k}_1, \mathbf{k}_2)$ 并说明其满足动量守恒与伽利略不变性（等势移位抵消）。
- **L4 判据**：能在 EFTofLSS 框架下系统处理单圈重整化（IR-resummation 重求和以准确描述长波整体位移对 BAO 峰的展宽），并处理偏置算符基底（$\delta, \delta^2, \mathcal{G}_2, \nabla^2\delta$）与重子反馈（Baryonic feedback）的简并破除。

#### 常见“伪懂陷阱”
1. **把星系功率谱直接等同于底层暗物质功率谱**：星系形成在暗物质晕的峰值处，存在尺度依赖和非线性偏置（Galaxy Bias $b_1, b_2, b_{\mathcal{G}_2}$），仅用常数线性偏置 $P_g = b_1^2 P_m$ 在准非线性尺度（$k \gtrsim 0.1\,h\text{ Mpc}^{-1}$）会引入严重的系统误差。
2. **认为 EFTofLSS 的单圈积分中的大动量贡献可以直接算准**：SPT 圈积分在 $q \gg k_{\text{NL}}$ 处对实际已经高度非线性的晕内部物理（重子反馈、壳层交叉）完全错误；EFTofLSS 并非“修正了微扰论的紫外计算”，而是将所有不可算的短尺度物理参数化为局域有效应力张量反项，靠数据拟合确定。
3. **忽略长波整体流位移（IR displacements）对 BAO 峰的阻尼**：由于等效原理，长波均匀引力加速度不改变局部小尺度物理，因此在平滑功率谱中 IR 发散精确抵消；但在 BAO 这种带有特征振荡尺度 $r_s$ 的结构上，长波位移会真实地抹平振荡峰，必须做 IR 重求和（IR Resummation）。

#### 经典教材与综述锚点
- Dodelson & Schmidt, *Modern Cosmology*, Ch. 11–13
- Mo, van den Bosch, White, *Galaxy Formation and Evolution*, Ch. 4–7
- Bernardeau, Colombi, Gaztanaga, Scoccimarro, *Large-Scale Structure of the Universe and Cosmological Perturbation Theory* (Physics Reports)
- Baumann, Nicolis, Senatore, Zaldarriaga, *Cosmological Non-Linearities as an Effective Fluid* (EFTofLSS)

---

### COS2.7 非高斯性、暴胀有效场论与宇宙学对撞机
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `QCD3.1`, `COS1.7`, `COS2.3`, `COS2.4` | **解锁下游**：`TH6.1`, `COS5.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 原初非高斯性（Primordial Non-Gaussianity, PNG）：三点关联函数与双谱（Bispectrum）$B_\zeta(k_1, k_2, k_3)$、无量纲幅度 $f_{\text{NL}}$ 与典型动量三角形模板（Local 挤压型、Equilateral 等边型、Orthogonal 正交型）
- Maldacena 一致性关系（Consistency Relation）：单场吸引子暴胀在挤压极限（$k_1 \ll k_2 \approx k_3$）满足 $f_{\text{NL}}^{\text{local}} = -\frac{5}{12}(n_s - 1) \sim \mathcal{O}(0.01)$（且可被物理共动坐标变换消去大部分），因此观测到 $|f_{\text{NL}}^{\text{local}}| \gtrsim 1$ 将一举排除所有单场慢滚暴胀模型
- 暴胀有效场论（Cheung et al. EFT of Inflation）：时间平移对称性自发破缺、幺正规范（Unitary gauge $\delta\phi = 0$）构造与 Stückelberg 技巧恢复 Goldstone 玻色子 $\pi(x)$；低声速 $c_s \ll 1$（如 DBI 暴胀）如何自然产生大等边非高斯性 $f_{\text{NL}}^{\text{equil}} \sim 1/c_s^2$
- In-In（Schwinger-Keldysh）形式：暴胀期间关联函数的微扰计算框架（与平坦时空 S 矩阵 In-Out 形式的本质区别）
- 宇宙学对撞机物理（Cosmological Collider Physics, Arkani-Hamed & Maldacena）：暴胀时期虚/实交换质量 $m \sim H_{\text{inf}}$、自旋 $s$ 的超重粒子，在双谱挤压极限留下特征振荡与角分布信号 $(k_1/k_3)^{3/2 \pm i\mu} P_s(\cos\theta)$（$\mu = \sqrt{m^2/H^2 - 9/4}$），探测高达 $10^{13}\text{ GeV}$ 能标的新物理谱学
- 宇宙学自助法（Cosmological Bootstrap）：利用 de Sitter 对称性、解析性与宇宙学光学定理（Cosmological Optical Theorem）无需繁琐时间积分直接确定原初关联函数

#### 硬核自检判据
- **L2 判据**：看到双谱挤压极限的幂次与角依赖时，能立刻区分单场模型、多场局部非高斯性（$f_{\text{NL}}^{\text{local}}$）以及超重粒子交换的宇宙学对撞机振荡信号（并从振荡频率读出粒子质量 $m/H$、从勒让德多项式阶数读出自旋 $s$）。
- **L3 判据**：合上教材用 In-In 形式的一阶交换公式 $\langle \mathcal{O}(t) \rangle = -i\int_{-\infty}^t dt'\langle [\mathcal{O}_I(t), H_I(t')] \rangle$ 计算暴胀中一个简单三次导数相互作用（如 $\dot{\pi}^3$）在 de Sitter 背景下的三点函数，并验证其峰值出现在等边构型；在暴胀 EFT 中用 Stückelberg 变换 $t \to t + \pi$ 从幺正规范算符 $M_2^4 (\delta g^{00})^2$ 导出 Goldstone 声速 $c_s^2$ 与三次顶点 $\dot{\pi}(\nabla\pi)^2$ 的耦合锁定关系。
- **L4 判据**：能独立推导或应用宇宙学光学定理检验树图/单圈宇宙学波函数系数（Wavefunction coefficients $\psi_n$）的解析连续性与幺正性切割，或计算带化学势/自发破缺增强的宇宙学对撞机信号以评估未来 LSS/21cm 巡天的探测灵敏度。

#### 常见“伪懂陷阱”
1. **在暴胀关联函数里套用 QFT 的 In-Out 费曼规则**：宇宙学观测的是固定晚期等时面 $\tau \to 0$ 的期望值 $\langle \text{in}|\mathcal{O}(\tau)|\text{in}\rangle$ 而非渐近态跃迁振幅 $\langle \text{out}|\text{in}\rangle$，必须使用带时间反演支路的 In-In（Schwinger-Keldysh）形式，否则会漏掉复共轭项并破坏实数性。
2. **以为 Maldacena $f_{\text{NL}}^{\text{local}} = -\frac{5}{12}(n_s-1)$ 能被单场模型直接观测到**：在共动物理观测者（Conformal Fermi Coordinates）看来，长波模式在局部只是坐标重标度，单场模型中挤压极限的 $\mathcal{O}(n_s - 1)$ 信号大部分是规范投影假象，真实局部物理效应被 $(k_L/k_S)^2$ 额外压低！
3. **认为低声速 $c_s \ll 1$ 可以任意小而不破坏微扰论**：在暴胀 EFT 中，声速减小会同步拉低强耦合截断标度 $\Lambda_{\text{strong}} \propto c_s^{5/4}$，若 $c_s$ 过小会导致强耦合标度低于哈勃尺度 $H$，微扰暴胀 EFT 彻底失效。

#### 经典教材与综述锚点
- Baumann, *Cosmology*, Ch. 6 & *TASI Lectures on Primordial Cosmology*
- Cheung, Fitzpatrick, Kaplan, Senatore, Weinberg, *The Effective Field Theory of Inflation* (JHEP)
- Maldacena, *Non-Gaussian features of primordial fluctuations in single field inflationary models* (JHEP)
- Arkani-Hamed & Maldacena, *Cosmological Collider Physics*
- Meerburg et al., *Primordial Non-Gaussianity* (Astro2020 Science White Paper / review)
