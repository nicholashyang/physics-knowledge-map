---
module: "COS5"
domain: "05_Gravity_Cosmology"
title: 暗能量、宇宙学张力与观测前沿
node_count: 6
core_count: 1
branch_count: 4
interface_count: 1
tags:
  - dark-energy
  - cosmology
  - hubble-tension
  - 21cm-cosmology
  - weak-lensing
  - cosmological-bootstrap
---

# COS5 · 暗能量、宇宙学张力与观测前沿（Dark Energy, Tensions & Observational Frontiers）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块聚焦现代物理宇宙学最尖锐的理论危机与下一代观测前沿。尽管标准 $\Lambda$CDM 模型在 CMB 尺度上取得了惊人成功，但宇宙学常数 120 个数量级的自然性难题、**DESI BAO 最新揭示的动力学暗能量 $w_0$-$w_a$ 偏离迹象、持续超过 $5\sigma$ 的 $H_0$ 哈勃张力与 $S_8$ 结构增长张力**，正共同推动宇宙学走向深刻范式审视。本模块要求博士生既能掌握 Weinberg 无去定理与暗能量动力学稳定性判据、弱引力透镜与 21 厘米巡天的观测理论，又能驾驭**宇宙学自举（Cosmological Bootstrap）**与真空衰变瞬子等最前沿形式理论工具。

---

## 模块内部依赖图

```mermaid
flowchart LR
    COS5_1["COS5.1 宇宙学常数与暗能量模型"]
    COS5_2["COS5.2 宇宙学主要观测张力解析"]
    COS5_3["COS5.3 21厘米宇宙学与再电离"]
    COS5_4["COS5.4 弱引力透镜与星系巡天前沿"]
    COS5_5["COS5.5 宇宙学自举与波函数解析性"]
    COS5_6["COS5.6 替代宇宙学与早期时空奇点"]

    COS5_1 --> COS5_2
    COS5_1 --> COS5_4
    COS5_1 --> COS5_6
    COS5_4 --> COS5_2
    COS5_5 --> COS5_3
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **COS5.1** | 宇宙学常数问题与暗能量模型 | `[核心必通]` | `F1.4`, `COS1.1`, `COS1.7`, `COS2.1`, `COS2.5`, `COS2.6` | `COS5.2`, `COS5.4`, `COS5.6` | 待测 | L3 |
| **COS5.2** | 宇宙学主要观测张力解析 | `[分支拓展]` | `COS2.2`, `COS2.5`, `COS2.6`, `COS3.1`, `COS4.7`, `COS5.1`, `COS5.4`, `COS6.7` | — | 待测 | L2 |
| **COS5.3** | 21 厘米宇宙学与再电离时代 | `[分支拓展]` | `F4.6`, `F10.3`, `F10.5`, `F10.6`, `COS2.2`, `COS2.4`, `COS2.6`, `COS3.1`, `COS3.2`, `COS5.5`, `COS6.3` | — | 待测 | L2 |
| **COS5.4** | 弱引力透镜、CMB 透镜与星系巡天前沿 | `[跨界接口]` | `EW2.5`, `EW2.6`, `COS1.1`, `COS2.4`, `COS2.5`, `COS2.6`, `COS5.1`, `COS6.5`, `COS6.7` | `COS5.2` | 待测 | L2 |
| **COS5.5** | 宇宙学自举（Cosmological Bootstrap）与波函数解析性 | `[分支拓展]` | `F1.2`, `F4.6`, `F10.5`, `TH2.1`, `TH2.3`, `TH2.7`, `COS2.4`, `COS2.7` | `COS5.3` | 待测 | L2 |
| **COS5.6** | 替代宇宙学与早期时空奇点前沿 | `[分支拓展]` | `TH1.1`, `TH3.6`, `COS1.4`, `COS1.5`, `COS2.3`, `COS2.4`, `COS5.1` | — | 待测 | L2 |

---

## 节点详细档案

### COS5.1 宇宙学常数问题与暗能量模型
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `COS1.1`, `COS1.7`, `COS2.1`, `COS2.5`, `COS2.6` | **解锁下游**：`COS5.2`, `COS5.4`, `COS5.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- **“旧”与“新”宇宙学常数问题**：量子场论紫外截断与重整化跑动引发的辐射不稳定真空能（每经历一次相变如电弱/QCD 真空能跳变远超 $\rho_{\Lambda,\text{obs}} \sim (2.3\text{ meV})^4$）vs 巧合问题（Coincidence problem，为何 $\Omega_\Lambda \sim \Omega_m$ 恰好发生在当前宇宙时期）
- **Weinberg 无去定理（No-Go Theorem）**：任何仅依赖少数几个满足一般平移与标度不变性假定的局域经典标量场，都无法在不微调参数的前提下动态自调节（Self-tune）消除宇宙学常数；绕过无去定理的现代尝试（人择原理与弦景观、单模引力 Unimodular Gravity、隔离机制 Sequestering）
- **标量场动力学暗能量**：**精质（Quintessence，解冻型 Thawing vs 冻结型 Freezing 势能，Tracker 解）**、K-essence（非正则动能项声速 $c_s^2 \neq 1$）、魅影暗能量（Phantom $w < -1$ 及其 Ostrogradsky 鬼不稳定性与有效场论跨越 $w = -1$“幽灵分界线”的暗能量 EFT / Horndeski 方案）
- 暗能量与修正引力的统一描述：**暗能量有效场论（EFT of Dark Energy）**及屏蔽机制（Chameleon、Symmetron 与 Vainshtein 屏蔽，满足太阳系精密检验与 GW170817 光速约束 $c_T = 1$）
- 动力学暗能量唯象参数化与最新观测前沿：Chevallier-Polarski-Linder（CPL）参数化 $w(a) = w_0 + w_a(1 - a)$、状态方程几何简并，以及 **DESI BAO 联合 CMB 与 Ia 型超新星（Pantheon+ / Union3 / DES-SN5YR）给出的 $w_0 > -1, w_a < 0$（偏离 $\Lambda$CDM 约 $2.5\sigma\text{--}3.9\sigma$ 的“幽灵穿越”或早期解冻倾向）**的严格统计与系统误差审视

#### 硬核自检判据
- **L2 判据**：能清晰阐明为什么在维数正规化（DimReg + $\overline{\text{MS}}$）中虽然看似没有 $\Lambda_{\text{UV}}^4$ 发散，但仍存在由粒子物理质量标度 $m^4 \ln(m^2/\mu^2)$ 贡献的极端微调（即重粒子质量阈值跨越时裸 $\Lambda_0$ 必须以数十位有效数字精度精确抵消圈图真空能）；能解释为何 DESI 数据中看似偏好 $w_0 > -1, w_a < 0$ 会在早期 $z \gtrsim 0.5$ 穿越 $w = -1$ 幽灵线，以及单正则标量场 Quintessence 为何无法实现这种穿越。
- **L3 判据**：合上书严格重现 **Weinberg 无去定理**的数学证明（由静态平移不变场方程的迹条件推导出势能对复合场必须满足特定指数标度律，从而给出 $V_{\text{eff}} = 0$ 要么退化要么须极端微调）；在 FLRW 背景下推导正则标量场 Quintessence 的自治动力系统方程（$(\Omega_\phi, \gamma_\phi)$ 相平面分析），求出指数势 $V(\phi) = V_0 e^{-\lambda \phi/M_{\text{Pl}}}$ 的标度解（Scaling solution）稳定条件；写出 CPL 参数化下哈勃参数 $H(z)$ 的解析积分形式。
- **L4 判据**：能在 Horndeski / 暗能量 EFT 作用量框架下计算无鬼条件（$Q_T > 0, Q_S > 0$）与梯度稳定性条件（$c_T^2 > 0, c_s^2 > 0$），并论证在 $c_T = 1$ 观测约束下如何构造既能穿越幽灵线（$w < -1$）又不产生真空衰变鬼场的动力学暗能量模型（如多场 Quintom 或非极小耦合 $G_3$ 编织模型）。

#### 常见“伪懂陷阱”
1. **以为“用维数正规化消除了四次发散，宇宙学常数问题就不存在了”**：这是只看紫外幂次发散而忽略有限重整化阈值匹配的典型误区；即使在 DimReg 中，希格斯场、顶夸克乃至 QCD 手征凝聚对真空能的贡献仍分别为 $\sim v^4, m_t^4, \Lambda_{\text{QCD}}^4$，与 $\rho_\Lambda \sim (10^{-3}\text{ eV})^4$ 相差至少 60 至 120 个数量级，每引入一个新重标度都需要重新微调裸抵消项。
2. **把单场 Quintessence 强行拟合 $w_0 > -1, w_a < 0$ 区域并忽略早期 $w < -1$ 鬼场违背**：单个正则标量场总满足 $w_\phi = \frac{\dot{\phi}^2/2 - V}{\dot{\phi}^2/2 + V} \ge -1$，在背景演化中绝不可能穿越幽灵线；讨论 DESI 的 CPL 拟合结果时，必须区分“线性 $w_0$-$w_a$ 外推的数学参数化伪影”与“物理允许的 $w \ge -1$ 解冻暗能量模型拟合度”。

#### 经典教材与综述锚点
- Weinberg, *The cosmological constant problem* (Rev. Mod. Phys.)
- Copeland, Sami & Tsujikawa, *Dynamics of dark energy* (Int. J. Mod. Phys. D)
- Amendola & Tsujikawa, *Dark Energy: Theory and Observations*
- Chevallier & Polarski, *Accelerating universes with scaling dark matter* (Int. J. Mod. Phys. D); Linder, *Exploring the expansion history of the universe* (Phys. Rev. Lett.)
- DESI Collaboration, *DESI 2024 VI: Cosmological Constraints from the Measurements of Baryon Acoustic Oscillations*

---

### COS5.2 宇宙学主要观测张力解析
- **分层**：`[分支拓展]` | **前置依赖**：`COS2.2`, `COS2.5`, `COS2.6`, `COS3.1`, `COS4.7`, `COS5.1`, `COS5.4`, `COS6.7` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **$H_0$ 哈勃张力（早期 vs 晚期宇宙测量分歧）**：Planck CMB 声学尺度推断（$H_0 \approx 67.4 \pm 0.5\text{ km/s/Mpc}$）与 SH0ES（几何锚点 + 造父变星 + Ia 型超新星距离阶梯，$H_0 \approx 73.0 \pm 1.0\text{ km/s/Mpc}$）超过 $5\sigma$ 差异；JWST 对造父变星拥挤效应检验及 TRGB / JAGB / 强引力透镜时间延迟（TDCOSMO）与引力波标准汽笛（`COS4.7`）独立交叉检验
- **几何核心矛盾（声视界锁死机制）**：BAO 与未校准超新星固定了 $H(z)$ 相对演化形状与无量纲乘积 $H_0 r_s$（逆距离阶梯 Inverse Distance Ladder）；任何**纯晚期新物理**（$z \lesssim 2$ 修改 $H(z)$）均受 BAO + SNe 刚性挤压，几乎无法单独解决 $H_0$ 张力
- **早期方案评估与“$H_0$ 奥林匹克竞赛”**：缩短复合前声视界 $r_s = \int_{z_*}^\infty \frac{c_s(z)}{H(z)} dz$ 的机理——**早期暗能量（Early Dark Energy, EDE）**、额外相对论自由度（$\Delta N_{\text{eff}}$ + 自由流阻尼与相移效应）、原初磁场与复合期变电子质量（Varying $m_e$）
- **$S_8$ 结构增长张力（$S_8 \equiv \sigma_8 \sqrt{\Omega_m / 0.3}$）**：CMB 预测值（$S_8 \approx 0.83$）vs KiDS / DES / HSC 宇宙剪切弱引力透镜巡天（倾向 $S_8 \approx 0.76\text{--}0.79$，含重子反馈与内禀排列系统误差讨论）；**为什么大多数缩短 $r_s$ 的早期 $H_0$ 方案会进一步推高 $\omega_m$ 而恶化 $S_8$ 张力**
- 交互暗区（Interacting Dark Sector：暗能量-暗物质耦合、暗辐射-暗物质散射）、衰变暗物质（Decaying DM）与“早期+晚期联合模型”的贝叶斯模型选择（AIC / $\Delta \chi^2$ 惩罚评估）

#### 硬核自检判据
- **L2 判据**：能立刻画清“距离阶梯锚点 → 造父变星/TRGB → SNe Ia → $H_0$”与“早期声学物理 → $r_s$ → CMB $\theta_*$ + BAO → $H_0$”两条独立测定链，并讲清楚为什么仅靠在红移 $z < 1$ 处改动暗能量状态方程 $w(z)$ 无法同时兼容 SH0ES 与 DESI/BOSS BAO 数据。
- **L3 判据**：从 CMB 声学角尺度 $\theta_* = r_s(z_*) / D_A(z_*)$ 与低红移 BAO 横向/径向观测量（$D_M(z)/r_s, H(z)r_s$）出发，推导在保持 $\theta_*$ 与物质-辐射相等红移 $z_{\text{eq}}$ 不变时，减小声视界 $\Delta r_s / r_s < 0$ 如何严格要求增大 $H_0$ 并定量牵动 $\Omega_m h^2$ 与阻尼尾（Silk damping）比值 $r_s / r_D$，进而解释 EDE 为何面临来自高 $l$ CMB 偏振与 LSS $\sigma_8$ 的联合压制。
- **L4 判据**：能诊断具体新物理模型在全套联合似然（Planck TTTEEE + ACT/SPT + BAO + Pantheon+ + Weak Lensing）下的退化方向与过拟合风险，评估重子反馈强度（如 AGN 反馈压低非线性物质功率谱 $P(k)$）与物理新自由度在解释 $S_8$ 张力时的统计学可区分性。

#### 常见“伪懂陷阱”
1. **认为“只要构造一个今天迅速膨胀加速的晚期幻影暗能量模型就能轻松把 $H_0$ 抬高到 73”**：实际上 BAO 与非校准超新星已经把 $z \in [0.1, 2]$ 范围内的 $E(z) = H(z)/H_0$ 形状锁死；抬高 $H_0$ 而不改动 $r_s$ 会直接破坏 $D_M(z)/r_s$ 与 $H(z)r_s$ 的 BAO 标尺，因此单纯晚期方案在“逆距离阶梯”面前几乎全军覆没。
2. **把 $S_8$ 张力与 $H_0$ 张力视为完全独立的两个问题**：提升早期能量密度（如 EDE 或 $\Delta N_{\text{eff}}$）为维持物质-辐射相等红移 $z_{\text{eq}}$（由 CMB 峰高比锁死）往往被迫增加暗物质物理密度 $\omega_c = \Omega_c h^2$，这会增强引力势阱增长并推高 $S_8$，使两个张力形成著名的“跷跷板”耦合。

#### 经典教材与综述锚点
- Knox & Millea, *Hubble constant hunter's guide* (Phys. Rev. D)
- Schöneberg, Franco Abellán, Pérez Sánchez, Witte, Poulin & Lesgourgues, *The $H_0$ Olympics: A fair ranking of proposed models* (Physics Reports)
- Di Valentino et al., *In the realm of the Hubble tension—a review of solutions* (Class. Quant. Grav.)
- Abdalla et al., *Cosmology intertwined: A review of the particle physics, astrophysics, and cosmology associated with the cosmological tensions and anomalies* (JHEAp)

---

### COS5.3 21 厘米宇宙学与再电离时代
- **分层**：`[分支拓展]` | **前置依赖**：`F4.6`, `F10.3`, `F10.5`, `F10.6`, `COS2.2`, `COS2.4`, `COS2.6`, `COS3.1`, `COS3.2`, `COS5.5`, `COS6.3` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 中性氢（HI）基态**超精细分裂跃迁（21 cm 谱线，$\nu_0 = 1420.4\text{ MHz}$）**物理与辐射传输：亮温度涨落 $\delta T_b(\nu) \propto x_{\text{HI}}(1 + \delta_b) \left(1 - \frac{T_\gamma}{T_S}\right) \frac{H(z)}{(1+z)\partial_r v_r}$
- **自旋温度（Spin Temperature）$T_S$ 的三大耦合竞争**：CMB 光子吸收/受激发射（$T_\gamma$）、粒子碰撞耦合（$T_K$，黑暗时代高密度区主导）与 **Wouthuysen-Field 效应**（Lyman-$\alpha$ 光子共振散射将 $T_S$ 强耦合至气体动力学温度 $T_K$，标志着宇宙黎明 Cosmic Dawn 开启）
- 宇宙学全局信号与三维功率谱 $\Delta^2_{21}(k, z)$ 演化四阶段：黑暗时代（Dark Ages, $z \sim 30\text{--}200$，纯洁净原初物质功率谱探针）、宇宙黎明（$z \sim 15\text{--}30$，吸收谷与 X 射线加热反转）、再电离时代（Epoch of Reionization, EoR, $z \sim 6\text{--}12$，电离泡拓扑与 21cm 断层扫描）及低红移 HI 强度映射（Intensity Mapping）
- 红移空间畸变（RSD）与线性/非线性分离（$\mu^4, \mu^2, \mu^0$ 角度分解提取纯粹物质功率谱 $P_m(k)$）、Alcock-Paczyński 效应
- 前沿探测与新物理接口：强前景污染（银河系同步辐射比信号高 $10^4\text{--}10^5$ 倍）下的**前景楔形区（Foreground Wedge）**与延迟谱分析；HERA / LOFAR / **SKA（Square Kilometre Array）**对原初非高斯性（$f_{\text{NL}}$，连接 `COS5.5`）、温暗物质/模糊暗物质自由流截断及暗物质湮灭/重子-暗物质散射额外冷却的极高灵敏度约束

#### 硬核自检判据
- **L2 判据**：能解释为什么在 $z \sim 15\text{--}20$ 宇宙黎明时期中性氢 21 cm 全局信号表现为相对于 CMB 背景的“吸收槽”（$T_S \approx T_K < T_\gamma$，因为气体绝热冷却 $\propto (1+z)^2$ 比光子 $\propto (1+z)$ 更快），随后被第一代恒星/X 射线双星加热反转成发射信号；能讲出为什么 21 cm 断层扫描在未来能包含比 CMB 多出数个数量级的独立傅里叶模式数（三维体积 vs 二维球面 + 无 Silk 阻尼截断）。
- **L3 判据**：从精细结构统计权重（$g_1/g_0 = 3$）与爱因斯坦 $A_{10}, B_{10}, B_{01}$ 系数出发，手推自旋温度平衡方程 $T_S^{-1} = \frac{T_\gamma^{-1} + x_c T_K^{-1} + x_\alpha T_\alpha^{-1}}{1 + x_c + x_\alpha}$ 与微分亮温度公式 $\delta T_b \approx 27\, x_{\text{HI}}(1+\delta_b)\left(\frac{\Omega_b h^2}{0.023}\right)\left(\frac{0.15}{\Omega_m h^2}\frac{1+z}{10}\right)^{1/2}\left(1 - \frac{T_\gamma}{T_S}\right)\text{ mK}$；推导干涉仪基线色散在 $(k_\perp, k_\parallel)$ 平面内产生的“前景楔（Foreground wedge）”斜率边界公式。
- **L4 判据**：能分析 Wouthuysen-Field 效应中 Lyman-$\alpha$ 光子多次散射的动力学反冲修正（导致色温度 $T_c \neq T_K$），或建立非高斯原初功率谱/暗物质微扰加热（如 PBH 吸积辐射或超轻暗物质衰变）对 21 cm 功率谱 $\Delta^2_{21}(k,z)$ 尺度依赖性的预测管线。

#### 常见“伪懂陷阱”
1. **以为 21 cm 信号的极限角分辨率与观测灵敏度受限于 CMB 同样的 Silk 阻尼尺度**：实际上在重子退耦之后、复合时期之后的黑暗时代，重子脱离光子压，Jeans 尺度远小于 CMB 阻尼尺度，21 cm 功率谱可以一直延伸到 $k \sim 10\text{--}100\text{ Mpc}^{-1}$ 的极小尺度，是研究小尺度暗物质与原初谱的绝佳场所。
2. **忽略 21 cm 功率谱中“天体物理电离拓扑”与“基础宇宙学参数”的强简并性**：在再电离时代（$z \sim 6\text{--}12$），$\delta T_b$ 的涨落同时混入了物质密度 $\delta_b$、中性分数 $x_{\text{HI}}$ 与 $T_S$ 空间非均匀性；提取精密宇宙学信息必须利用高阶统计量、RSD 角度分解（$\mu$ 依赖）或避开电离期的黑暗时代/低红移强度映射。

#### 经典教材与综述锚点
- Pritchard & Loeb, *21 cm cosmology in the 21st century* (Rep. Prog. Phys.)
- Furlanetto, Oh & Briggs, *Cosmology at low frequencies: The 21 cm transition and the high-redshift Universe* (Physics Reports)
- Barkana & Loeb, *In the beginning: the first sources of light and the reionization of the universe* (Physics Reports)

---

### COS5.4 弱引力透镜、CMB 透镜与星系巡天前沿
- **分层**：`[跨界接口]` | **前置依赖**：`EW2.5`, `EW2.6`, `COS1.1`, `COS2.4`, `COS2.5`, `COS2.6`, `COS5.1`, `COS6.5`, `COS6.7` | **解锁下游**：`COS5.2`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 宇宙学弱引力透镜形式（Limber 近似与 Born 近似）：引力透镜势 $\psi(\hat{\mathbf{n}})$、会聚（Convergence）$\kappa$ 与复剪切（Cosmic Shear）$\gamma = \gamma_1 + i\gamma_2$ 的 Jacobians 形变矩阵分解；$E$-模（无旋梯度场，引力透镜物理主导）与 $B$-模（有旋场，用于系统误差与多散射检查）分解
- 剪切角功率谱 $C_\ell^{\kappa\kappa}$ 投影与层析巡天（Tomographic binning，利用测光红移 $z_{\text{ph}}$ 分箱追踪暗物质三维结构增长 $G(z)$ 与暗能量几何距离）
- **核心天体物理与测量系统误差控制**：**内禀排列（Intrinsic Alignment, IA，TATT / NLA 模型描述潮汐场引起的星系固有椭圆率关联 $GI$ 与 $II$ 项）**、重子反馈对非线性物质功率谱 $P_{\text{nl}}(k)$ 的小尺度抑制、测光红移定标偏差与切变乘性/加性测量偏差（Metacalibration）
- **CMB 弱引力透镜（CMB Lensing）**：最后散射面光子受前景大尺度结构（$z \sim 1\text{--}3$）偏折导致原初高斯 CMB 产生非高斯四点关联函数，通过 **Hu-Okamoto 最佳二次估计量（Quadratic Estimator）**与去透镜化（Delensing，释放原初引力波 $B$-模信噪比）重建引力势谱 $C_\ell^{\phi\phi}$
- **联合巡天精密约束中微子总质量 $\sum m_\nu$**：大质量中微子自由流（Free-streaming）压低 $k > k_{\text{fs}}$ 处物质功率谱（$\Delta P/P \approx -8 f_\nu$）；**Euclid / Vera C. Rubin LSST / Roman** 弱透镜+星系成团（$3\times 2\text{pt}$）与 **CMB-S4 / Simons Observatory** + **DESI** 联合打破 $\tau\text{-}A_s\text{-}\sum m_\nu$ 简并，逼近区分中微子质量正常序（NO, $\sum m_\nu \ge 0.06\text{ eV}$）与倒序（IO, $\sum m_\nu \ge 0.10\text{ eV}$）（连接 `EW2.5`, `EW2.6`）

#### 硬核自检判据
- **L2 判据**：能讲清为什么宇宙剪切与 CMB 透镜能够绕过“星系偏置（Galaxy bias $b_g$）”直接测量总物质分布（包括暗物质）；能说明内禀排列中的 $GI$ 交叉项为何是负关联（前景暗晕潮汐场将前景星系径向拉长，同时使背景星系图像沿切向剪切，从而产生系统性负污染而拉低表观 $S_8$）。
- **L3 判据**：从线性化度规零测地线偏折角方程出发，手推平坦宇宙下的透镜势 $\psi(\hat{\mathbf{n}})$ 与会聚场 $\kappa(\hat{\mathbf{n}}) = \frac{1}{2}\nabla^2\psi$ 表达式，利用 Poisson 方程与 Limber 近似导出层析剪切角功率谱 $C_\ell^{ij} = \int d\chi \frac{W_i(\chi)W_j(\chi)}{\chi^2} P_m\left(k = \frac{\ell + 1/2}{\chi}, z(\chi)\right)$；解释为何有质量中微子在非相对论化前自由流抹平了自身涨落却仍在背景膨胀中贡献辐射/物质密度，从而使物质增长率压低约 $-8 f_\nu$（而非仅仅 $-f_\nu$）。
- **L4 判据**：能写出超越 Born 近似的二阶透镜修正与线性内禀排列（NLA）/潮汐扭矩（TATT）非线性微扰展开，或推导 CMB $EB$ 二次估计量在原初 $B$-模极限去透镜化中的残余方差与迭代 MAP（最大后验）透镜重建方案。

#### 常见“伪懂陷阱”
1. **认为“CMB 透镜只对 CMB 本身敏感，和星系巡天是完全分开的”**：实际上 CMB 透镜核函数峰值恰好在 $z \sim 2$ 且覆盖高红移所有物质，将 CMB 透镜与低红移星系剪切/星系密度做交叉关联（$6\times 2\text{pt}$）能极其有效地自校准测光红移误差与剪切乘性偏差，并打破 $S_8$ 与 $b_g$ 简并。
2. **忽略宇宙学中微子质量约束对基础模型（$\Lambda$CDM vs $w_0$-$w_a$ / 曲率）的强烈依赖**：近期 DESI + Planck 联合分析之所以给出极紧的 $\sum m_\nu < 0.072\text{ eV}$ 上界，部分源于 $\Lambda$CDM 背景几何下观测到的低暗物质/高膨胀率倾向；一旦允许动力学暗能量（$w_0$-$w_a$）自由变动，中微子质量上界会显著放宽至 $\sim 0.15\text{--}0.2\text{ eV}$ 以上！

#### 经典教材与综述锚点
- Bartelmann & Schneider, *Weak gravitational lensing* (Physics Reports)
- Kilbinger, *Cosmology with cosmic shear observations: a review* (Rep. Prog. Phys.)
- Lewis & Challinor, *Weak gravitational lensing of the CMB* (Physics Reports)
- Lesgourgues & Pastor, *Massive neutrinos and cosmology* (Physics Reports)

---

### COS5.5 宇宙学自举（Cosmological Bootstrap）与波函数解析性
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `F4.6`, `F10.5`, `TH2.1`, `TH2.3`, `TH2.7`, `COS2.4`, `COS2.7` | **解锁下游**：`COS5.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 从时间演化 $\text{in-in}$ 积分转向**未来边界 $\eta \to 0$（Future Boundary）上的静力学观测量**：宇宙波函数 $\Psi[\varphi(\mathbf{k})]$ 的微扰系数 $\psi_n(\mathbf{k}_1,\dots,\mathbf{k}_n)$ 与原初关联函数 $\langle \zeta_{\mathbf{k}_1}\cdots \zeta_{\mathbf{k}_n}\rangle$ 之间的映射关系
- **共形与无质量/轻场自举（de Sitter Bootstrap）**：利用 $SO(4,1)$ de Sitter 等距群（空间平移、旋转、标度变换与特殊共形变换 Ward 恒等式）直接建立边界波函数满足的微分方程，绕开繁琐的体时空积分求得四点函数（Trispectrum）解析表达
- **奇点结构与平直空间振幅接口**：总能量极点（Total-energy pole $E_T = \sum k_i \to 0$）的留数精确等于对应**平直空间散射振幅（Flat-space scattering amplitude）**的极限！部分能量极点（Partial-energy poles $E_L, E_R \to 0$）与物理分支割线（Branch cuts）的因子化条件；局域性与 **Bunch-Davies 真空初始条件**（禁止在物理动量区出现“折叠极点 Folded singularities”，如 $k_1 + k_2 - k_3 \to 0$）
- **无偏破缺（Boostless）自举与宇宙学对撞机（`COS2.7` 深化）**：在一般单场暴胀 EFT（声速 $c_s \neq 1$，自发破缺 de Sitter Boost 对称性）下分类三点（Bispectrum）与四点波函数系数；重质量粒子交换产生的非解析振荡信号（Cosmological Collider oscillations）作为边界微分算子解的齐次解（Homogeneous solution）
- **宇宙学光学定理（Cosmological Optical Theorem, COT）**与单圈自举：利用体时间演化幺正性（$U^\dagger U = 1$）与波函数 Hermitian 解析性（$\psi_n^*(-\mathbf{k}^*) + \psi_n(\mathbf{k})$ 的跨解析延拓关系）导出的全阶微扰切割规则（Cutkosky rules for cosmology），直接由树图三点系数拼装四点交换图及圈图不连续性

#### 硬核自检判据
- **L2 判据**：能讲清为什么在边界（$\eta \to 0$）直接求解对称性与奇点约束（Cosmological Bootstrap）能比传统的 $\text{in-in}$ 时间积分大幅化简高阶多点关联函数计算，并解释“总能量极限 $E_T \to 0$ 恢复平直空间 S 矩阵振幅”背后的物理直觉（所有虚粒子波长远小于哈勃半径且在极限短时间内发生高频散射，曲率可忽略）。
- **L3 判据**：从 $\text{in-in}$ 形式或波函数路径积分 $\Psi[\varphi] = \exp(i S_{\text{cl}})$ 出发，验证自由标量场在 Bunch-Davies 真空下的两点波函数系数 $\psi_2(k)$；利用部分能量因子化条件与无折叠极点条件，重现无质量共形耦合标量场（或慢滚引力子）由 $s$-道标量交换产生的四点波函数满足的二阶常微分方程（边界共形微分方程）；推导最简树图四点函数的宇宙学光学定理关系式 $\text{Disc}_{k_s}[i\psi_4(k_1,k_2,k_3,k_4,s)] = P(s) \times \text{Disc}[i\psi_3] \times \text{Disc}[i\psi_3]$。
- **L4 判据**：能在自旋粒子交换或宇称破缺的 Boostless 暴胀 EFT 中构造完整的偏振张量基与权重升降算子（Weight-shifting operators），或利用宇宙学切割规则与 Mellin-Barnes 表示提取单圈水平上由重粒子产生的非解析对数/振荡尾部修正。

#### 常见“伪懂陷阱”
1. **认为“能量在宇宙学膨胀背景下不守恒，因此关联函数根本没有能量变量可用”**：虽然三动量守恒但物理能量确实随时间红移不守恒，但边界关联函数作为外线**空间动量模长 $k_i = |\mathbf{k}_i|$（相当于外腿能量）**的函数解析延拓至复平面时，$k_i$ 恰扮演了“虚拟总能量”的角色——它在实物理区 $E_T > 0$ 不为零，但在复延拓至 $E_T = \sum k_i \to 0$ 时必然涌现对应平直空间能量守恒的极点奇异性！
2. **把平直空间 S 矩阵正性边界（`TH2.7`）无条件照搬到暴胀四点关联函数**：在一般弯曲时空与 Boost 破缺暴胀有效场论中，没有 Lorentz 不变性与标准渐近平面波态，S 矩阵正性与因果解析性必须替换为满足宇宙学光学定理与 de Sitter/Boostless 幺正性约束的波函数正性条件。

#### 经典教材与综述锚点
- Baumann, Duaso Pueyo, Joyce, Lee & Pimentel, *Snowmass White Paper: The Cosmological Bootstrap*
- Arkani-Hamed, Baumann, Lee & Pimentel, *The Cosmological Bootstrap: Inflationary Correlators from Symmetries and Singularities* (JHEP)
- Baumann, Duaso Pueyo, Joyce, Lee & Pimentel, *The Cosmological Bootstrap: Spinning Correlators from Symmetries and Factorization* (SciPost Phys.)
- Goodhew, Jazayeri & Pajer, *The Cosmological Optical Theorem* (JCAP)

---

### COS5.6 替代宇宙学与早期时空奇点前沿
- **分层**：`[分支拓展]` | **前置依赖**：`TH1.1`, `TH3.6`, `COS1.4`, `COS1.5`, `COS2.3`, `COS2.4`, `COS5.1` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 暴胀测地线不完备性：**Borde-Guth-Vilenkin (BGV) 定理**证明只要膨胀历史在过去平均膨胀率 $H_{\text{av}} > 0$，类空或零测地线必然在有限仿射参数内终止于过去不完备边界（因此暴胀本身并未消除大爆炸初始奇点问题）
- **非奇异反弹宇宙学（Bouncing Cosmology）与 Ekpyrotic 模型**：从慢速收缩（$w \gg 1$，抑制各向异性 BKL 混沌主导！）过渡至非奇异反弹的动力学机制；违背零能量条件（NEC）导致的鬼场或梯度不稳定性挑战，以及通过 **Ghost Condensate / Galileon / Cuscuton** 等高阶标量-张量 EFT 构造稳定无鬼反弹的边界条件
- 替代早期宇宙模型的观测鉴别特征：Ekpyrotic 单场势能原本给出蓝倾斜曲率微扰，需通过**两场熵模转化机制（Entropic mechanism）**生成近标度不变谱；反弹宇宙学普遍压低极低张量-标量比（$r \ll 10^{-10}$ 且呈强蓝倾斜 $n_T > 0$），与标准慢滚暴胀形成可证伪对比
- **永恒暴胀（Eternal Inflation）与测度问题（Measure Problem）**：慢滚场在 $H/(2\pi) > |\dot{\phi}|/H$ 区域由量子随机涨落逆推上爬导致体积指数暴增，使相对频率 $N_A/N_B$ 在无限时空体积中发散（需要正则化截断：Proper-time cutoff、Scale-factor cutoff、Light-cone time / Causal patch 测度）及与青年悖论（Youngness paradox）、Boltzmann 大脑危机对抗
- **Coleman-De Luccia (CdL) 真空衰变瞬子与半经典量子宇宙学**：含引力效应的欧氏 $O(4)$ 对称弹跳解（Bounce solution，$S_B = S_E(\text{bounce}) - S_E(\text{false})$），引力对亚稳态伪真空向真真空（如向负宇宙学常数 AdS“大挤压”衰变或向平直空间衰变）的抑制条件（CdL 临界张力判据）；Hawking-Turok 开放暴胀与 Hartle-Hawking 无边界波函数 vs Vilenkin 隧穿波函数的争议

#### 硬核自检判据
- **L2 判据**：能清晰阐明为什么慢速收缩的 Ekpyrotic 模型（$w \gg 1$）能天然解决普通收缩宇宙灾难性的 BKL（Belinsky-Khalatnikov-Lifshitz）各向异性混沌不稳定性（由于 $\rho_\phi \propto a^{-3(1+w)}$ 比各向异性剪切项 $\propto a^{-6}$ 增长更快！）；能解释为什么所有产生可观测原初引力波的典型 Ekpyrotic/Bounce 模型在观测上与标准慢滚暴胀存在张量谱显著差异。
- **L3 判据**：合上书复述 BGV 定理核心积分不等式 $\int ds\, H_{\text{av}} \le \text{const}$ 如何阻止平均膨胀时空向过去无限延伸；在平直/弯曲背景薄壁近似（Thin-wall approximation）下，对比无引力 Coleman 瞬子与含引力的 **Coleman-De Luccia 瞬子**弹跳作用量 $S_B$，并推导在平坦伪真空向真真空（$\Delta V = \varepsilon$）衰变时，若气泡壁张力 $\sigma$ 超过临界值 $\sigma_c \sim \sqrt{\varepsilon} M_{\text{Pl}}$ 则引力完全淬灭真空衰变（Quenching of vacuum decay）；能用 Fokker-Planck 随机暴胀方程写出永恒暴胀的临界条件。
- **L4 判据**：能利用 Horndeski / Beyond-Horndeski 理论分析非奇异反弹穿越 NEC 破坏期时避免 $c_s^2 < 0$（梯度不稳定性）的“无奇点禁闭定理（No-Go theorem for stable non-singular cosmologies）”及其通过高阶导数耦合的绕过路径，或在多真空景观中计算局部因果补丁测度下的真空占居稳态概率。

#### 常见“伪懂陷阱”
1. **认为“只要宇宙暴胀时间足够长，就不需要解决奇点问题，可以无限追溯到过去”**：BGV 定理完全独立于爱因斯坦方程与能量条件，仅靠运动学平均哈勃膨胀率 $H_{\text{av}} > 0$ 即证明了测地线向过去的有限性，因此暴胀必须拥有一个非经典/非暴胀的起源（如量子创生、反弹或稳态前史）。
2. **以为在永恒暴胀中比较“哪个真空占据体积更大”就像普通概率一样明确**：由于不同共动体积随着时间呈双曲指数增长，若按固有时间切片（Proper-time cutoff）计算，几乎所有观测者都会被加权到刚刚完成衰变的极年轻区域（Youngness paradox），导致测度依赖性成为目前尚无第一性原理共识的开放难题。

#### 经典教材与综述锚点
- Lehners, *Ekpyrotic and Cyclic Cosmology* (Physics Reports)
- Brandenberger & Peter, *Bouncing Cosmologies: Progress and Problems* (Foundations of Physics)
- Guth, *Eternal inflation and its implications* (Journal of Physics A)
- Coleman & De Luccia, *Gravitational effects on and of vacuum decay* (Phys. Rev. D)
- Borde, Guth & Vilenkin, *Inflationary spacetimes are not geodesic complete* (Phys. Rev. Lett.)
