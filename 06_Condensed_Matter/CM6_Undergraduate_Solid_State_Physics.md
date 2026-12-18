---
module: "CM6"
domain: "06_Condensed_Matter"
title: 本科固体物理基础
node_count: 7
core_count: 6
branch_count: 1
interface_count: 0
tags:
  - condensed-matter
  - solid-state-physics
  - crystallography
  - phonons
  - band-theory
  - semiconductors
  - magnetism
---

# CM6 · 本科固体物理基础（Undergraduate Solid State Physics）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构建面向凝聚态物理与量子材料研究生阶段之前的**高年级本科固体物理核心体系**，系统打通晶体几何与倒空间衍射、晶格动力学与声子热力学、自由电子费米气体、周期势能带起源与半经典动力学、半导体物理与器件桥梁、固体磁性与介电光学响应以及晶体缺陷与扩散力学。此处若存在「伪懂」（如把结构因子几何消光误以为布拉菲格子对称性破缺、混淆电子正则动量与晶体准动量 $\hbar\mathbf{k}$、把空穴仅仅看作“正电荷电子”而忽略价带顶负有效质量曲率、或把局域电场 Lorentz 修正与居里-外斯分子场等同），会在后续研究生量子多体（`CM1`）、拓扑能带（`CM2`）与非线性输运/磁性前沿（`CM4`, `CM5`）中埋下根深蒂固的直觉误区。

---

## 模块内部依赖图

```mermaid
flowchart LR
    CM6_1["CM6.1 晶体几何与倒易点阵"]
    CM6_2["CM6.2 晶体结合与晶格声子"]
    CM6_3["CM6.3 金属自由电子气模型"]
    CM6_4["CM6.4 周期势电子与能带起源"]
    CM6_5["CM6.5 半导体物理与器件桥梁"]
    CM6_6["CM6.6 固体磁性与介电光学"]
    CM6_7["CM6.7 晶体缺陷与扩散力学"]

    CM6_1 --> CM6_2
    CM6_1 --> CM6_4
    CM6_1 --> CM6_6
    CM6_1 --> CM6_7
    CM6_2 --> CM6_4
    CM6_2 --> CM6_6
    CM6_2 --> CM6_7
    CM6_3 --> CM6_4
    CM6_3 --> CM6_5
    CM6_3 --> CM6_6
    CM6_4 --> CM6_5
    CM6_4 --> CM6_6
    CM6_5 --> CM6_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **CM6.1** | 晶体几何、布拉菲格子与倒易点阵 | `[核心必通]` | — | `CM1.1`, `CM6.2`, `CM6.4`, `CM6.6`, `CM6.7` | 待测 | L3 |
| **CM6.2** | 晶体结合与晶格动力学声子 | `[核心必通]` | `F3.5`, `CM6.1` | `CM1.2`, `CM1.4`, `CM6.4`, `CM6.6`, `CM6.7` | 待测 | L3 |
| **CM6.3** | 金属自由电子气模型 | `[核心必通]` | `F3.2`, `F3.5` | `CM1.2`, `CM1.3`, `CM5.3`, `CM6.4`, `CM6.5`, `CM6.6` | 待测 | L3 |
| **CM6.4** | 周期势中的电子与能带起源 | `[核心必通]` | `CM6.1`, `CM6.2`, `CM6.3` | `CM1.1`, `CM2.1`, `CM5.2`, `CM6.5`, `CM6.6` | 待测 | L3 |
| **CM6.5** | 半导体物理基础与器件桥梁 | `[核心必通]` | `CM6.3`, `CM6.4` | `CM5.2`, `CM5.3`, `CM6.7` | 待测 | L3 |
| **CM6.6** | 固体磁性与介电光学基础 | `[核心必通]` | `F3.2`, `CM6.1`, `CM6.2`, `CM6.3`, `CM6.4` | `CM1.5`, `CM4.3` | 待测 | L3 |
| **CM6.7** | 晶体缺陷、位错与扩散力学基础 | `[分支拓展]` | `F3.5`, `CM6.1`, `CM6.2`, `CM6.5` | `CM1.7`, `CM3.4` | 待测 | L2 |

---

## 节点详细档案

### CM6.1 晶体几何、布拉菲格子与倒易点阵
- **分层**：`[核心必通]` | **前置依赖**：无 | **解锁下游**：`CM1.1`, `CM6.2`, `CM6.4`, `CM6.6`, `CM6.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 晶体结构基本公理：Bravais 格子（三维 14 种布拉菲格子与 7 大晶系）与“格子 + 基元（Lattice + Basis）”严格区分；典型结构（SC, BCC, FCC, HCP 理想轴比 $c/a = \sqrt{8/3}$ 与堆垛顺序 ABAB vs ABCABC、金刚石结构与闪锌矿 ZnS 结构）的配位数与堆积密度
- 原胞（Primitive cell）、常规晶胞（Conventional cell）与 Wigner-Seitz 原胞的几何构造；密勒指数（Miller indices $(hkl)$）与正空间晶面间距 $d_{hkl}$ 算术公式
- 倒易点阵（Reciprocal Lattice）严格构造：$\mathbf{b}_i \cdot \mathbf{a}_j = 2\pi\delta_{ij}$、$\mathbf{b}_1 = 2\pi \frac{\mathbf{a}_2 \times \mathbf{a}_3}{\mathbf{a}_1 \cdot (\mathbf{a}_2 \times \mathbf{a}_3)}$；倒格矢 $\mathbf{G}_{hkl} = h\mathbf{b}_1 + k\mathbf{b}_2 + l\mathbf{b}_3$ 与晶面 $(hkl)$ 法向垂直及 $d_{hkl} = \frac{2\pi}{|\mathbf{G}_{hkl}|}$ 的对偶证明；BCC 与 FCC 互为倒易点阵、第一布里渊区（First Brillouin Zone，即倒空间的 Wigner-Seitz 原胞，如 FCC 正格子对应的截角八面体）
- 晶体衍射理论：Bragg 定律 $2d\sin\theta = n\lambda$ 与 Laue 方程 $\Delta\mathbf{k} = \mathbf{G}$ 的精确等价性、Ewald 球几何图解（单晶旋转 vs 粉末 Debye-Scherrer 衍射环）
- 原子形状因子（Form Factor $f_j(\mathbf{G})$）与几何结构因子（Structure Factor $S_{\mathbf{G}} = \sum_j f_j e^{-i\mathbf{G}\cdot\mathbf{d}_j}$）：常规晶胞选取下的系统消光法则（BCC：$h+k+l$ 偶数；FCC：$h,k,l$ 全奇或全偶；金刚石结构附加条件 $h+k+l = 4n$ 或全奇）及热振动导致的 Debye-Waller 衰减因子 $e^{-\langle (\mathbf{G}\cdot\mathbf{u})^2 \rangle}$

#### 硬核自检判据
- **L2 判据**：看到一张 XRD 粉末衍射峰的 $\sin^2\theta$ 比值序列（如 $1:2:3:4:5:6\dots$ vs $3:4:8:11:12\dots$ vs $3:8:11:16:19\dots$），能立刻判别晶体属于 SC、BCC、FCC 还是金刚石结构，并解释金刚石与闪锌矿在 $(200)$ 衍射峰上的差异。
- **L3 判据**：合上书用矢量代数从 $\mathbf{b}_i \cdot \mathbf{a}_j = 2\pi\delta_{ij}$ 严格证明：(1) $\mathbf{G}_{hkl}$ 垂直于密勒指数为 $(hkl)$ 的晶面且 $|\mathbf{G}_{hkl}| = 2\pi/d_{hkl}$；(2) FCC 格子的倒易点阵是 BCC 格子；(3) 分别在常规立方晶胞与原胞基矢下计算 BCC、FCC 与金刚石结构的几何结构因子，并说明为何热振动只压低 Bragg 峰强度而不展宽峰位。
- **L4 判据**：能区分 X 射线弹性散射（探测电子密度傅里叶分量）与非极化/极化中子弹性衍射（探测原子核与磁矩分布，包含反铁磁倍周期磁布拉格峰）以及低能电子衍射（LEED，表面二维倒易晶格杆）。

#### 常见“伪懂陷阱”
1. **认为“HCP 结构或金刚石结构本身就是一个布拉菲格子”**：在金刚石和 HCP 中，并非所有原子周围的晶格环境取向相同（存在两个子格的相对旋转或反演偏移），它们必须描述为“简单六角/FCC 布拉菲格子 + 双原子基元”。
2. **误以为结构因子消光（如 BCC 出现 $h+k+l$ 奇数消光）意味着这些倒格矢根本不存在于倒易点阵中**：消光仅仅是因为我们为了方便采用了非原胞的**常规立方晶胞**来指标化密勒指数 $(hkl)$；如果改用真正的原胞基矢，所有整数倒格矢均允许衍射（只不过对应的平面间距指标不同）。
3. **混淆 Debye-Waller 因子效应与微晶尺寸/应变展宽**：热振动使晶格原子偏离平衡位置但保持长程平均周期性严格成立，因此 Bragg 峰仍为 $\delta$ 峰（仅积分强度被 $e^{-2W}$ 指数压低，能量转移到连续声子非弹性背景），并不会使峰宽变宽。

#### 经典教材与综述锚点
- Ashcroft & Mermin, *Solid State Physics*, Ch. 4–6
- Kittel, *Introduction to Solid State Physics* (8th ed.), Ch. 1–2
- Simon, *The Oxford Solid State Basics*, Ch. 12–14

---

### CM6.2 晶体结合与晶格动力学声子
- **分层**：`[核心必通]` | **前置依赖**：`F3.5`, `CM6.1` | **解锁下游**：`CM1.2`, `CM1.4`, `CM6.4`, `CM6.6`, `CM6.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 晶体五类结合能与平衡体积/体弹模量估算：离子晶体（库仑 Madelung 常数 $\alpha$ 级数收敛技巧 + Born-Mayer 指数排斥）、分子范德华晶体（Lennard-Jones 6-12 势与晶格和系数）、共价键（方向性杂化轨道）、金属键与氢键
- 简谐近似（Harmonic Approximation）与 Born-von Karman (BvK) 周期性边界条件（解释为何 $N$ 个原胞恰好给出第一布里渊区内 $N$ 个独立允许波矢 $\mathbf{q}$）
- 一维单原子链与双原子链色散关系 $\omega(\mathbf{q})$：声学支（$\omega = v_s q$ 长波极限）与光学支（$q=0$ 非零频率 $\omega_0$，相邻子格异向振动）、群速度 $v_g = d\omega/dq$ 在布里渊区边界 $\pm\pi/a$ 处为零的驻波 Bragg 反射机制、长波纵光学支（LO）与横光学支（TO）劈裂（极性晶体宏观电场）
- 三维晶格动力学矩阵与声子（Phonon）量子化：简正模式展开、零点能 $\frac{1}{2}\hbar\omega_{\mathbf{q}s}$、Planck 分布与非弹性中子散射测声子谱；声子态密度 $g(\omega) = \sum_s \int_{S_\omega} \frac{dS}{(2\pi)^3} \frac{1}{|\nabla_{\mathbf{q}}\omega_s|}$ 与 van Hove 奇点（1D 平方根发散、2D 对数奇点、3D 导数扭折）
- 晶格热容理论：Dulong-Petit 经典极限（$3Nk_B$）、Einstein 独立振子模型（低温 $e^{-\hbar\omega_E/k_B T}$ 过快衰减偏差）与 Debye 模型（线性色散 $\omega = v_s q$、Debye 频率 $\omega_D$ 与 Debye 温度 $\Theta_D$ 截断保持总模式数 $3N$ 不变，导出低温 $C_V \propto (T/\Theta_D)^3$ 严格定律）
- 非谐效应（Anharmonicity）：三阶、四阶势能项的物理后果——纯简谐晶体为何热膨胀为零且热导率无穷大；三声子散射中 Normal 过程（$\mathbf{q}_1 + \mathbf{q}_2 = \mathbf{q}_3$ 保持总准动量守恒，不能产生有限热阻）与 Umklapp 倒格过程（$\mathbf{q}_1 + \mathbf{q}_2 = \mathbf{q}_3 + \mathbf{G}$ 导致低温热导率呈指数峰值后按 $1/T$ 衰减）以及 Grüneisen 参数 $\gamma = -\frac{\partial\ln\omega}{\partial\ln V}$ 导出热膨胀系数与比热正比关系

#### 硬核自检判据
- **L2 判据**：能画出双原子链声学支与光学支色散曲线，解释为何 $q \to 0$ 时光学支产生电偶极矩因而能被红外光直接吸收（而单原子晶体无一阶红外吸收），并说明绝缘体低温热导率为什么先随 $T^3$ 上升、达到峰值后再随温度升高呈 $e^{\Theta_D/(bT)}$ / $T^{-1}$ 下降。
- **L3 判据**：合上书用离子一维链交错级数 $\sum_{n=1}^\infty \frac{(-1)^{n+1}}{n} = \ln 2$ 算出 1D Madelung 常数 $\alpha = 2\ln 2$；独立推导出含两种质量 $M_1, M_2$ 和交替力常数的双原子链色散方程，求出 $q=0$ 和 $q=\pi/a$ 处的全部频率与极化振幅比；从三维简谐声子配分函数出发完整推导 Debye 低温 $T^3$ 热容公式（包括数值系数 $\frac{12\pi^4}{5}Nk_B (T/\Theta_D)^3$）；计算 1D/2D/3D 声子（及一般能带）van Hove 奇点的局域奇异行为。
- **L4 判据**：能写出三维晶体的动力学矩阵 $D_{\alpha\beta}(\mathbf{q})$ 并说明声学和规则（Acoustic sum rule）如何由整体平移不变性保证三条 $\omega(\mathbf{q}\to 0) \to 0$ 声学支的存在；能结合 Peierls-Boltzmann 输运方程区分 Casimir 边界散射（低温 $T^3$）、点缺陷瑞利散射（$\omega^4$）与 Umklapp 散射主导的热导率温区。

#### 常见“伪懂陷阱”
1. **将声子动量 $\hbar\mathbf{q}$ 当作真实的机械动量**：只有 $q=0$ 的整体质心平动才携带真实机械动量；对于 $q\neq 0$ 的内部晶格振动模式，所有原子的真实机械动量之和严格为零（简正坐标振幅周期求和为 0），$\hbar\mathbf{q}$ 仅是离散平移对称性下的准动量（仅在模倒格矢 $\mathbf{G}$ 下守恒）。
2. **混淆光学支与声学支的命名起源**：光学支之所以叫“光学支”，是因为离子晶体中正负离子反向运动产生振荡电偶极矩且频率在红外光学波段，而非只有光子才能产生它——非极性金刚石或硅同样因为原胞有两个原子而拥有光学支声子（只是无单声子红外吸收，需用拉曼或非弹性中子散射探测）。
3. **认为简谐势能仅靠量子化就能解释热膨胀**：即使考虑声子零点能与玻色统计，纯二次型简谐振子的平衡位置期望值 $\langle x \rangle \equiv 0$ 与温度无关；热膨胀必然源于立方非谐项 $\propto x^3$ 或声子频率对体积的依赖（Grüneisen 参数 $\gamma \neq 0$）。

#### 经典教材与综述锚点
- Ashcroft & Mermin, *Solid State Physics*, Ch. 20–25
- Simon, *The Oxford Solid State Basics*, Ch. 2, 8–10
- Kittel, *Introduction to Solid State Physics*, Ch. 3–5

---

### CM6.3 金属自由电子气模型
- **分层**：`[核心必通]` | **前置依赖**：`F3.2`, `F3.5` | **解锁下游**：`CM1.2`, `CM1.3`, `CM5.3`, `CM6.4`, `CM6.5`, `CM6.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 经典 Drude 金属模型：弛豫时间近似（$\tau$）、DC 电导率 $\sigma_0 = \frac{ne^2\tau}{m}$、AC 复电导率与介电函数 $\varepsilon(\omega) = 1 - \frac{\omega_p^2}{\omega(\omega + i/\tau)}$、等离子体频率 $\omega_p = \sqrt{\frac{ne^2}{\varepsilon_0 m}}$（解释金属紫外透明阈值与体等离激元）、经典 Hall 效应（$R_H = -\frac{1}{ne}$ 与磁阻 $\rho_{xx}$ 为零的稳态抵消）及经典 Wiedemann-Franz 定律（两个巧合误差相互抵消的历史物理图像）
- Sommerfeld 自由电子费米气体（0 K 基态）：三维箱中粒子边界条件与 $k$-空间态密度 $g(\varepsilon) = \frac{V}{2\pi^2}\left(\frac{2m}{\hbar^2}\right)^{3/2}\varepsilon^{1/2}$、费米波矢 $k_F = (3\pi^2 n)^{1/3}$、费米能 $\varepsilon_F$、费米温度 $T_F \sim 10^4\text{–}10^5\,\text{K}$、基态平均动能 $\frac{3}{5}\varepsilon_F$ 与简并电子气对金属体弹模量 $B = \frac{2}{3}\frac{E_0}{V} = \frac{2}{5}n\varepsilon_F$ 的贡献
- 有限温 Sommerfeld 展开与金属热容/输运修正：Fermi-Dirac 积分渐近展开（至 $(k_B T/\varepsilon_F)^2$ 阶，含化学势温度修正 $\mu(T) = \varepsilon_F\left[1 - \frac{\pi^2}{12}\left(\frac{k_B T}{\varepsilon_F}\right)^2\right]$）、低温电子比热 $C_V^{\text{el}} = \frac{\pi^2}{3}k_B^2 T g(\varepsilon_F) = \frac{\pi^2}{2} n k_B \frac{T}{T_F} = \gamma T$（实验上用 $C_V/T$ 对 $T^2$ 作图分离 $\gamma$ 与晶格 Debye 项 $\beta T^2$）、量子 Lorenz 数 $L = \frac{\kappa}{\sigma T} = \frac{\pi^2}{3}\left(\frac{k_B}{e}\right)^2$ 严格推导及半经典金属电导率的费米面图像（仅 $\sim k_B T/\varepsilon_F$ 电子可激发，但它们的漂移速度由整个费米面平移获得，导致 $\sigma \propto n e^2 \tau(\varepsilon_F)/m$）
- 散射率与 Matthiessen 规则：残余电阻（$T \to 0$ 杂质散射）与声子散射（高温 $\rho \propto T$ vs 低温 Bloch $T^5$ 定律：大角度背散射因子 $(q/k_F)^2 \propto T^2$ 乘以声子数/相空间 $T^3$）
- 自由电子气的弱磁场响应：Pauli 自旋顺磁化率 $\chi_P = \mu_B^2 g(\varepsilon_F)$（与温度无关，远小于经典 Curie 定律的 $\sim T/T_F$ 压低效应）与 Landau 抗磁化率 $\chi_L = -\frac{1}{3}\chi_P$（源于 Landau 能级量子化改变自由能），以及强磁场低温下磁化率与电阻随 $1/B$ 周期性振荡的 de Haas-van Alphen (dHvA) / Shubnikov-de Haas (SdH) 量子振荡与费米面截面积测量原理

#### 硬核自检判据
- **L2 判据**：能清晰解释为什么经典金属电子对室温热容几乎没有贡献（压低因子 $\sim T/T_F$）但却能保持巨大的电导率和热导率，以及为什么 $C_V/T$-$T^2$ 曲线的截距直接给出费米能态密度 $g(\varepsilon_F)$。
- **L3 判据**：合上书用分部积分与留数/Taylor 级数导出 Sommerfeld 展开前两项 $\int_0^\infty H(\varepsilon)f(\varepsilon)d\varepsilon = \int_0^\mu H(\varepsilon)d\varepsilon + \frac{\pi^2}{6}(k_B T)^2 H'(\mu) + \dots$，并据此算出化学势移位 $\mu(T)-\varepsilon_F$、电子比热系数 $\gamma$ 与量子 Lorenz 数 $L$；独立推导 Drude 交流电导张量与 Hall 系数 $R_H$；推导出三维自由电子 Pauli 顺磁化率 $\chi_P = \frac{3}{2} n \frac{\mu_B^2}{\varepsilon_F}$。
- **L4 判据**：能从 3D 磁化自由电子气 Landau 能级 $E_n(k_z) = \hbar\omega_c(n+1/2) + \frac{\hbar^2 k_z^2}{2m}$ 结合 Euler-Maclaurin 求和公式完整推导出 Landau 抗磁因子 $-1/3$（及随 $m^*/m_e$ 变化的关系：$\chi_L/\chi_P = -\frac{1}{3}(m_e/m^*)^2$），并理解 Bloch $T^5$ 电阻率定律在低温极小动量转移下的几何起源。

#### 常见“伪懂陷阱”
1. **认为“只有费米面附近 $\Delta n \sim n(k_B T/\varepsilon_F)$ 个电子参与导电，所以载流子数应该乘以 $T/T_F$”**：实际在电场作用下，整个费米球整体平移 $\delta\mathbf{k} = -e\mathbf{E}\tau/\hbar$，虽然内部电子被泡利原理锁死无法单独散射，但被移出与移入的净未配对态均具有高达费米速度 $v_F$ 的速度（而非热速度 $v_{\text{th}}$），两个效应的因子 $(k_B T/\varepsilon_F)$ 与 $(v_F/v_{\text{drift}})$ 组合后恰好等价于全部 $n$ 个电子以有效时间 $\tau(\varepsilon_F)$ 参与输运。
2. **用单自旋自由电子计算 Pauli 顺磁却忽略 Landau 抗磁中的有效质量修正**：对于简单自由电子 $\chi_L = -\frac{1}{3}\chi_P$，但在真实固体中，电子轨道响应依赖能带有效质量 $m^*$，而自旋塞曼分裂依赖裸电子 $g$-因子（或自旋轨道耦合后的有效 $g^*$），因此 $\chi_L/\chi_P \propto -(m_e/m^*)^2$，在有效质量极小的半金属（如铋）中 Landau 抗磁可远超 Pauli 顺磁。
3. **认为强金属体的体弹模量主要由离子核静电或共价键决定**：对碱金属等简单金属，零温费米简并电子的泡利排斥动能压贡献了绝大部分不可压缩性（体弹模量与 $\frac{2}{5}n\varepsilon_F$ 同量级）。

#### 经典教材与综述锚点
- Ashcroft & Mermin, *Solid State Physics*, Ch. 1–2, 31
- Simon, *The Oxford Solid State Basics*, Ch. 3–4, 21
- Kittel, *Introduction to Solid State Physics*, Ch. 6

---

### CM6.4 周期势中的电子与能带起源
- **分层**：`[核心必通]` | **前置依赖**：`CM6.1`, `CM6.2`, `CM6.3` | **解锁下游**：`CM1.1`, `CM2.1`, `CM5.2`, `CM6.5`, `CM6.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Bloch 定理的两种严格推导：晶格平移算符 $\hat{T}_{\mathbf{R}}$ 对易共本征函数推导 + 倒空间中心方程（Central Equation）平面波傅里叶级数展开，明确晶体波矢 $\mathbf{k}$ 限制在第一布里渊区及周期性条件 $\psi_{n\mathbf{k}}(\mathbf{r}) = e^{i\mathbf{k}\cdot\mathbf{r}}u_{n\mathbf{k}}(\mathbf{r})$；严辨晶体准动量 $\hbar\mathbf{k}$ 与真实机械动量 $\mathbf{p}$
- 精确可解一维周期势模型：Kronig-Penney 矩形势垒与 Dirac 梳（$\delta$-势垒阵列）模型求解，得到超越方程 $\cos(ka) = \cos(\alpha a) + P\frac{\sin(\alpha a)}{\alpha a}$，直观呈现能隙（Band Gap）的物理产生
- 近自由电子近似（Nearly Free Electron, NFE）：Bragg 平面 $\mathbf{k}\cdot\hat{\mathbf{G}} = G/2$ 处的简并微扰论劈裂，导出带隙宽度 $E_g = 2|U_{\mathbf{G}}|$ 与驻波态密度在带底/带顶的聚积（解释物理起源：$\cos(\pi x/a)$ 避开或靠近离子实势阱）；简约（Reduced）、扩展（Extended）与周期（Periodic）能带图表示及多价金属的 Harrison 准自由费米面构造
- 紧束缚近似（Tight-Binding Approximation, TBA）基础：原子轨道线性组合（LCAO）构造一维及二维正方/三维简单立方 $s$-带色散关系 $E(\mathbf{k}) = E_0 - \beta - 2t\sum_i \cos(k_i a)$、跃迁积分 $t$ 决定带宽 $W = 4zt$ 及带边抛物线近似
- 金属、绝缘体与半导体的微观能带填充判据：每个原胞价电子数奇偶性规则（奇数必为金属，偶数可能为带绝缘体或因能带交叠形成的半金属/碱土金属）、能隙大小对热激发的敏感度
- 半经典电子动力学与有效质量/空穴概念：波包群速度 $\mathbf{v}_n(\mathbf{k}) = \frac{1}{\hbar}\nabla_{\mathbf{k}}E_n(\mathbf{k})$、外电磁场加速度定理 $\hbar\dot{\mathbf{k}} = -e(\mathbf{E} + \mathbf{v}_n\times\mathbf{B})$（为何只出现外场力而非晶格周期内场！）、逆有效质量张量 $(m^{*-1})_{ij} = \frac{1}{\hbar^2}\frac{\partial^2 E_n(\mathbf{k})}{\partial k_i \partial k_j}$、半满以上/接近带顶的负有效质量电子整体动力学等价于带正电荷正质量的**空穴（Hole）**（$\mathbf{k}_h = -\mathbf{k}_e, E_h = -E_e, m_h^* = -m_e^* > 0$，解释金属如 Al/Be 为何可测出正 Hall 系数）以及无散射理想晶体中的 Bloch 振荡

#### 硬核自检判据
- **L2 判据**：面对任意给定晶格结构与元素价电子数（例如 Na, Mg, Si, GaAs, 石墨烯），能立刻判断每个原胞填充几个能带，并解释为什么二价碱土金属（Mg, Ca）是良导体而四价金刚石是宽禁带绝缘体；能说明为什么在 Hall 测量中空穴表现为正电荷载流子。
- **L3 判据**：合上书独立完成：(1) 用 Bloch 中心方程与 $2\times 2$ 简并微扰论求解任意布里渊区边界 $\mathbf{k}=\mathbf{G}/2$ 处的能带劈裂和波函数驻波相位；(2) 求解 Kronig-Penney Dirac 梳模型的特征方程并检验 $P\to 0$（自由电子）与 $P\to\infty$（无限深方势阱）两个极限；(3) 证明满带对电流密度和热流没有任何净贡献（$\int_{\text{BZ}} \nabla_{\mathbf{k}}E(\mathbf{k}) d^3k = 0$），并严格从满带缺一电子的动力学方程 $\frac{d}{dt}\sum_{i\neq j}\mathbf{v}_i$ 导出空穴的电荷 $+e$、波矢 $-\mathbf{k}_e$ 与正有效质量 $-m_e^*$；(4) 求解无碰撞恒定电场下一维紧束缚电子的实空间 Bloch 振荡幅度与周期。
- **L4 判据**：能讨论半经典加速度定理 $\hbar\dot{\mathbf{k}} = \mathbf{F}_{\text{ext}}$ 成立的绝热条件（电场足够弱以抑制 Zener 带间隧穿，$e E a \ll E_g^2 / \varepsilon_F$），并意识到实际常规金属中为何看不到 Bloch 振荡（因散射时间 $\tau \ll \tau_{\text{Bloch}} = h/(eEa)$，需在人工超晶格大晶格常数 $a$ 中实现）。

#### 常见“伪懂陷阱”
1. **将空穴错误理解成“真实带正电的离子实移动”或“价带本身携带正电荷”**：空穴是一个量子多体准粒子概念——它等价于**整个几乎填满的价带中唯一缺失电子的状态**所导致的集体电流响应；真正移动的依然是价带中的负电电子，只是因为带顶 $d^2 E/dk^2 < 0$，外电场使电子向反向加速（Bragg 反射主导），总电流变化等效于一个 $+e, +m_h^*$ 粒子在运动。
2. **把晶体准动量 $\hbar\mathbf{k}$ 等同于电子平均机械动量 $\langle \hat{\mathbf{p}} \rangle$**：实际上 $\langle \psi_{n\mathbf{k}} | \hat{\mathbf{p}} | \psi_{n\mathbf{k}} \rangle = m_e \mathbf{v}_n(\mathbf{k}) = \frac{m_e}{\hbar}\nabla_{\mathbf{k}} E_n(\mathbf{k})$，它在布里渊区边界处为零（驻波平均机械动量为零），而准动量 $\hbar\mathbf{G}/2$ 却非零！
3. **认为能隙只能由原子分立能级演化（紧束缚视角）或只能由 Bragg 散射产生（NFE 视角）**：两者是同一量子力学周期势哈密顿量在弱势与强势两端的不同展开，且由 Wigner-Seitz 边界条件平滑连续过渡。

#### 经典教材与综述锚点
- Ashcroft & Mermin, *Solid State Physics*, Ch. 8–12
- Simon, *The Oxford Solid State Basics*, Ch. 11, 15–16
- Kittel, *Introduction to Solid State Physics*, Ch. 7

---

### CM6.5 半导体物理基础与器件桥梁
- **分层**：`[核心必通]` | **前置依赖**：`CM6.3`, `CM6.4` | **解锁下游**：`CM5.2`, `CM5.3`, `CM6.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 半导体能带拓扑分类与有效质量：直接带隙（GaAs，垂直光跃迁效率高）vs 间接带隙（Si, Ge，光学吸收边缘需声子辅助提供动量转移 $\mathbf{q}$）；各向异性导带椭球谷（$M_c$ 个等价极小值）与价带自旋-轨道耦合劈裂（重空穴 HH、轻空穴 LH 与自旋劈裂带 SO）的态密度有效质量 $m_{de}^*, m_{dh}^*$ 与电导有效质量区分
- 热平衡载流子统计与质量作用定律：非简并极限（Boltzmann 近似，$E_c - \mu \gg k_B T$）导带电子浓度 $n = N_c e^{-(E_c-\mu)/k_B T}$ 与价带空穴浓度 $p = N_v e^{-(\mu-E_v)/k_B T}$、有效状态密度 $N_c, N_v \propto (m^* T)^{3/2}$、质量作用定律 $np = n_i^2 = N_c N_v e^{-E_g / k_B T}$（与掺杂无关的严格热平衡恒等式）及本征费米能级 $\mu_i = \frac{E_c+E_v}{2} + \frac{3}{4}k_B T \ln\frac{m_{dh}^*}{m_{de}^*}$
- 掺杂与浅杂质能级物理：类氢原子有效质量理论估计施主/受主电离能 $E_d = \frac{m^*}{m_e \varepsilon_r^2} \times 13.6\,\text{eV} \sim 10\text{–}50\,\text{meV}$ 与巨大有效 Bohr 半径 $a_B^* \sim 3\text{–}10\,\text{nm}$；利用电中性方程结合杂质占有统计（含自旋简并因子 $g_d=2, g_a=4$）完整描绘 $n(T)$ 与 $\mu(T)$ 的三个温区（低温杂质冻结区 $n \propto e^{-E_d/2k_B T}$、室温耗尽/饱和区 $n \approx N_d - N_a$、高温本征激增区）
- 载流子输运、迁移率与非平衡统计：电离杂质 Brooks-Herring 散射（$\mu_{\text{imp}} \propto T^{3/2}$）与声学形变势声子散射（$\mu_{\text{ph}} \propto T^{-3/2}$）竞争；准费米能级（Quasi-Fermi levels $\mu_n, \mu_p$）描述光注入/电注入非平衡态（$np = n_i^2 e^{(\mu_n-\mu_p)/k_B T}$）；漂移-扩散电流方程 $\mathbf{J}_n = q n \mu_n \mathbf{E} + q D_n \nabla n$ 及 Einstein 关系 $D/\mu = k_B T/q$、少数载流子连续性方程与扩散长度 $L_n = \sqrt{D_n \tau_n}$
- p-n 结与金属-半导体接触（器件桥梁）：突变 p-n 结在耗尽层近似（Depletion Approximation）下求解一维泊松方程，导出内建电势 $V_{bi} = \frac{k_B T}{q}\ln\frac{N_a N_d}{n_i^2}$、耗尽层宽度 $W(V)$ 与势垒电容 $C \propto (V_{bi}-V)^{-1/2}$；正/反偏压下少子边界注射浓度（Shockley 边界条件）推导出理想二极管整流方程 $I = I_0(e^{qV/k_B T} - 1)$

#### 硬核自检判据
- **L2 判据**：能画出重掺杂或轻掺杂 $n$ 型硅在 $\ln n$ 对 $1/T$ 坐标下的完整三段折线图，准确标出各段斜率对应的能量（$E_d/2$ vs $E_g/2$），并解释为什么 LED 与激光二极管必须采用直接带隙半导体而硅主要用于微电子逻辑与光伏。
- **L3 判据**：合上书独立推导出：(1) 本征载流子浓度 $n_i(T)$ 与本征化学势 $\mu_i(T)$ 精确表达式；(2) 包含补偿掺杂（$N_d > N_a$）时低温冻结区的电中性方程渐近解（注意无补偿极限下系数 $1/2$ 与高补偿极限下系数 $1$ 的差别！）；(3) 由平衡条件 $\mathbf{J}_n = 0$ 推导非简并半导体的 Einstein 关系 $D_n/\mu_n = k_B T/q$（以及简并极限的广义形式 $D/\mu = n/(q \frac{\partial n}{\partial\mu})$）；(4) 用耗尽层近似求解一维突变 p-n 结的电场三角形分布、内建电势与总耗尽宽度公式。
- **L4 判据**：能分析重掺杂（$N_d \gtrsim (a_B^*)^{-3}$）触发 Mott 金属-绝缘体转变导致杂质带并入导带、Boltzmann 近似失效及带隙变窄（Bandgap narrowing）效应，以及实际 p-n 结中耗尽区复合电流（产生 $n_{\text{ideal}} \approx 2$ 理想因子）对 Shockley 方程的修正。

#### 常见“伪懂陷阱”
1. **将施主态电子占有概率直接套用无简并因子的标准 Fermi 分布 $\frac{1}{1+e^{(E_d-\mu)/k_B T}}$**：孤立施主能级可容纳自旋向上或自旋向下**一个**电子（因强库仑排斥 $U$ 禁止双占据），因此激发配分函数使分母变为 $1 + \frac{1}{2} e^{(E_d-\mu)/k_B T}$（对于受主则通常含重轻空穴简并 $g_a = 4$）。
2. **认为低温冻结区 $\ln n$ 对 $1/T$ 的斜率永远是 $-E_d/(2k_B)$**：仅在未补偿纯净 $n$ 型（$N_a \ll n \ll N_d$）时如此；一旦存在哪怕微量受主补偿且温度足够低使得 $n \ll N_a < N_d$，冻结区斜率变为 $-E_d/k_B$！
3. **混淆半导体中“多数载流子输运”与“少数载流子注入”在 p-n 结电流中的角色**：正向偏压下 p-n 结耗尽区外中性区的电阻极小，限制电流指数增长的核心物理过程是**少数载流子跨过势垒后在准中性区内的扩散与复合**（而非多子漂移）。

#### 经典教材与综述锚点
- Ashcroft & Mermin, *Solid State Physics*, Ch. 28–29
- Sze & Ng, *Physics of Semiconductor Devices* (3rd ed.), Ch. 1–2
- Simon, *The Oxford Solid State Basics*, Ch. 17–18
- Kittel, *Introduction to Solid State Physics*, Ch. 8

---

### CM6.6 固体磁性与介电光学基础
- **分层**：`[核心必通]` | **前置依赖**：`F3.2`, `CM6.1`, `CM6.2`, `CM6.3`, `CM6.4` | **解锁下游**：`CM1.5`, `CM4.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 原子抗磁与顺磁性微观机制：外磁场矢势诱导电子 Larmor 进动产生 Langevin/Larmor 抗磁化率 $\chi_{\text{dia}} = -\frac{\mu_0 n Z e^2}{6m}\langle r^2 \rangle < 0$；孤立离子磁性基态确定（Hund 三规则确定 $S, L, J$）、由量子态配分函数导出 Brillouin 顺磁磁化曲线 $M = n g_J \mu_B J B_J(x)$ 与高温 Curie 定律 $\chi = \frac{C}{T}$；晶体场导致的**轨道角动量淬灭（Orbital Quenching）**（解释为何 $3d$ 过渡金属离子顺磁矩实验值接近纯自旋 $2\sqrt{S(S+1)}$ 而 $4f$ 稀土离子保留完整 $g_J\sqrt{J(J+1)}$）及 Van Vleck 温度无关顺磁性
- 协作磁性（铁磁与反铁磁）及分子场理论：证明磁偶极-偶极相互作用能量（$\sim 1\,\text{K}$）远不足以解释室温铁磁性，磁有序真正起源于泡利不相容原理与库仑排斥结合的量子**海森堡交换相互作用** $H = -\sum_{i<j} J_{ij}\mathbf{S}_i\cdot\mathbf{S}_j$；Weiss 分子场平均场近似（$B_{\text{eff}} = B_{\text{ext}} + \lambda M$）导出自发磁化序参量方程、居里温度 $T_C$（$M \propto (T_C - T)^{1/2}$ 临界指数）及顺磁区 Curie-Weiss 定律 $\chi = \frac{C}{T - \theta_P}$；双子格 Néel 平均场理论导出反铁磁 Néel 温度 $T_N$（顺磁外推 $\theta_P < 0$）与亚铁磁特性
- 铁磁磁畴与磁滞物理图像：铁磁体为何不自发呈现宏观单畴（减小静磁退磁能 $\frac{1}{2}\mu_0 \int H_d^2 dV$ 与生成磁畴壁能量代偿）；磁晶各向异性（Anisotropy energy $K$）与交换刚度 $A$ 竞争决定 Bloch/Néel 畴壁宽度 $\delta \sim \pi\sqrt{A/K}$ 及壁能 $\sigma_w \sim 4\sqrt{AK}$；单畴极限尺度与矫顽力、磁滞回线物理机制
- 固体介电理论与光学响应：电介质局域电场（Lorentz 空腔球修正 $\mathbf{E}_{\text{loc}} = \mathbf{E} + \frac{\mathbf{P}}{3\varepsilon_0}$）推导出 Clausius-Mossotti 宏观介电常数与微观极化率关系 $\frac{\varepsilon_r - 1}{\varepsilon_r + 2} = \frac{n\alpha}{3\varepsilon_0}$；离子极化、电子极化与取向极化（Debye 弛豫 $\propto 1/(1-i\omega\tau)$）频率色散窗口
- 极性晶体红外光学与声子极化激元（Phonon-Polariton）：耦合长波光学声子位移与麦克斯韦横电磁波方程，导出 Lyddane-Sachs-Teller (LST) 关系 $\frac{\omega_{\text{LO}}^2}{\omega_{\text{TO}}^2} = \frac{\varepsilon(0)}{\varepsilon(\infty)}$；揭示 $\omega_{\text{TO}} < \omega < \omega_{\text{LO}}$ 频段内介电函数 $\varepsilon(\omega) < 0$ 导致的 Reststrahlen 全反射禁带，以及光子与 TO 声子强耦合杂化形成声子极化激元的两支色散曲线（免交叉反交叉特征）

#### 硬核自检判据
- **L2 判据**：面对一块未知磁材料的 $1/\chi$ 对 $T$ 实验曲线，能立刻通过纵轴/横轴截距 $\theta_P$ 符号与扭折特征判断顺磁、铁磁、反铁磁或亚铁磁；能画出离子晶体在远红外波段的反射率曲线并解释为何反射率在 $\omega_{\text{TO}}$ 与 $\omega_{\text{LO}}$ 之间几乎达到 $100\%$。
- **L3 判据**：合上书独立推导出：(1) 原子核外电子抗磁的 Langevin 磁化率公式；(2) Brillouin 函数在 $x \ll 1$ 时的展开与 Curie 常数表达式，以及加入 Weiss 分子场后的 Curie-Weiss 定律及两子格反铁磁的 $\chi_\perp$（温度无关）与 $\chi_\parallel(T \to 0) \to 0$；(3) Lorentz 局域场与 Clausius-Mossotti 关系（包括极端密度下的极化灾难/铁电软模不稳定性直觉）；(4) 离子晶体运动方程与极化率联合导出 $\varepsilon(\omega) = \varepsilon(\infty) + \frac{\varepsilon(0)-\varepsilon(\infty)}{1 - \omega^2/\omega_{\text{TO}}^2}$，从而证明 LST 关系并画出 $\omega(k)$ 极化激元色散渐近线。
- **L4 判据**：能解释为何 $3d$ 电子轨道磁矩被立方/八面体晶体场（对称性破缺使实波函数如 $d_{xy}, d_{x^2-y^2}$ 满足 $\langle L_z \rangle = 0$）有效淬灭，而时间反演与自旋-轨道耦合又如何使有效 $g$-因子微偏离 $2$；能理解一维/二维各向同性海森堡磁体在平均场下错误预言有限 $T_C$（Mermin-Wagner 定理的物理限制）与三维长程有序的临界行为差异。

#### 常见“伪懂陷阱”
1. **认为铁磁体的 Weiss 分子场是真实存在的巨大磁场**：如果用磁偶极子计算邻近磁矩产生的经典磁场，最多只有 $\sim 0.1\,\text{T}$，对应居里温度不足 $1\,\text{K}$；等效高达上千特斯拉的 Weiss 分子场本质上是静电库仑排斥与波函数反对称性联合产生的量子交换能参数化，对中子或非自旋电荷并不施加真实洛伦兹力。
2. **混淆 Clausius-Mossotti 方程与金属或强极性水分子液体**：Lorentz 空腔球局部场假设在各向同性/立方对称局域格点上周围偶极子净场为零，且仅适用于定域束缚电子/离子极化；对于自由巡游金属或存在氢键关联的极性分子液体（需 Onsager/Kirkwood 修正），直接套用会得出错误的“极化灾变”。
3. **认为横光学声子与光子杂化后 $\omega_{\text{LO}}$ 也会变成极化激元**：由于麦克斯韦自由空间电磁波是横波（$\mathbf{k}\cdot\mathbf{E}=0$），它只能与横光学支（TO）耦合形成极化激元；纵光学支（LO）在宏观长波下虽由退极化场抬高频率至 $\omega_{\text{LO}}$，但不与横电磁波耦合。

#### 经典教材与综述锚点
- Ashcroft & Mermin, *Solid State Physics*, Ch. 27, 31–33
- Blundell, *Magnetism in Condensed Matter*, Ch. 1–6
- Kittel, *Introduction to Solid State Physics*, Ch. 11–12, 16
- Simon, *The Oxford Solid State Basics*, Ch. 19–20, 22

---

### CM6.7 晶体缺陷、位错与扩散力学基础
- **分层**：`[分支拓展]` | **前置依赖**：`F3.5`, `CM6.1`, `CM6.2`, `CM6.5` | **解锁下游**：`CM1.7`, `CM3.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 零维热力学点缺陷：Schottky 缺陷（晶格内部移出原子至表面形成空位）与 Frenkel 缺陷（原子离位进入间隙形成空位-填隙对）；通过构型熵 $S = k_B\ln\Omega$ 极大化与形成焓竞争，严格导出热平衡缺陷浓度 Arrhenius 关系 $n_S/N \approx e^{-E_S/(k_B T)}$ 及 $n_F/\sqrt{N N'} \approx e^{-E_F/(2k_B T)}$；离子晶体电荷补偿的 Kröger-Vink 缺陷化学符号与色心（F-center：阴离子空位捕获电子的箱中粒子光学吸收带）
- 一维线缺陷（位错）与晶体塑性力学：理想完整晶体理论切变强度估算（Frenkel 模型 $\tau_{\text{th}} \sim G/(2\pi)$）比实验实测屈服强度大 $3\text{–}4$ 个数量级的历史矛盾解决；刃位错（Edge dislocation，额外半原子面，滑移方向 $\parallel \mathbf{b}$）与螺位错（Screw dislocation，螺旋面，滑移方向 $\perp$ 位错线方向）几何拓扑构造；Burgers 回路与 Burgers 矢量 $\mathbf{b}$ 的拓扑守恒律（类比拓扑涡旋卷绕数）
- 位错动力学、应变能与材料强化机制：位错滑移（Slip，保守运动，沿密排面与密排方向）vs 位错攀移（Climb，需空位扩散的非保守运动）；Peierls-Nabarro 晶格摩擦势垒；单位长度位错弹性应变能 $E_{\text{el}} \sim \frac{Gb^2}{4\pi}\ln(R/r_0)$（解释为何晶格倾向能量最小的短 Burgers 矢量以及滑移时 $b$ 最小）；Frank-Read 位错增殖源机制、加工硬化（位错缠结互相钉扎）、固溶强化与晶界 Hall-Petch 强化（$\sigma_y \propto d^{-1/2}$）
- 二维面缺陷与三维体缺陷：小角度倾侧晶界（由一排刃位错阵列构成，$E_{\text{gb}} \propto \theta(A - \ln\theta)$ Read-Shockley 公式）、大角度晶界、孪晶界与 FCC 密排面堆垛层错（Intrinsic/Extrinsic stacking faults）
- 固体中的原子扩散与二元相图基础：Fick 第一定律 $\mathbf{J} = -D\nabla c$ 与第二定律 $\frac{\partial c}{\partial t} = D\nabla^2 c$（误差函数与高斯扩散解）、空位与间隙扩散机制的随机行走微观推导 $D = \frac{1}{6}z a^2 \nu_0 e^{-(\Delta G_m + \Delta G_f)/k_B T}$（高温本征空位扩散 vs 低温外征杂质固定空位浓度斜率转折）；二元相图 Gibbs 相律 $F = C - P + 1$（恒压）、固溶体与共晶相图读图及杠杆规则（Lever Rule）质量分数定量计算

#### 硬核自检判据
- **L2 判据**：能用拓扑绕数（Burgers 回路）解释为什么位错线不能在完美晶体内部突然中断（只能闭合、交汇于节点或终止于表面/晶界）；能从原子扩散激活能解释为什么空位机制的扩散激活能等于“空位形成能 + 迁移势垒”，而间隙小原子扩散仅含迁移势垒，以及为何离子晶体中掺杂二价阳离子会使电导率出现斜率折转。
- **L3 判据**：合上书独立完成：(1) 利用 Stirling 近似与自由能极小化推导出 Schottky 缺陷与 Frenkel 缺陷（特别注意根号内 $2k_B T$ 因子差异的配对统计来源）的热平衡浓度表达式；(2) 用 Frenkel 正弦切应力近似估计理想剪切强度 $\tau_{\text{max}} \approx G/(2\pi)$；(3) 对螺位错周围柱对称剪应变场进行弹性力学积分，推导出其弹性应变能公式 $E/L = \frac{G b^2}{4\pi}\ln(R/r_0)$ 及两平行位错间的作用力（$F \propto \frac{Gb_1 b_2}{2\pi r}$）；(4) 求解半无限大介质恒定表面浓度扩散的 Fick 第二定律误差函数解，并用能量守恒推出二元相图杠杆规则。
- **L4 判据**：能理解位错线张力在拓扑几何上与二维超流/XY 模型涡旋线的数学同构性（`CM3.4` 软物质与拓扑缺陷流体力学前奏），并分析极端尺度（如纳米晶 Hall-Petch 反常软化或单晶微柱无位错饥饿强化）下连续位错统计模型的失效机制。

#### 常见“伪懂陷阱”
1. **将 Schottky 缺陷与 Frenkel 缺陷的指数分母一律写成 $e^{-E/(2k_B T)}$**：在单原子晶体中形成 $n$ 个单纯表面空位（Schottky），自由能增量由单一独立集合 $\binom{N}{n}$ 决定，浓度为 $e^{-E_S/(k_B T)}$（**无因子 2**）；只有成对产生正负离子空位（如 NaCl 型离子晶体中必须保持电中性而同时产生一对阴阳离子空位）或成对产生空位与间隙原子（Frenkel 对）时，构型熵产生 $\binom{N}{n}^2$ 的平方，极值条件才出现分母中的因子 $2$！
2. **认为“冷加工越多、位错密度越高，金属就会越脆越容易被剪断”**：适度冷加工通过大量位错交割钉扎阻碍了滑移系开动，反而显著提高了材料屈服强度（加工硬化），直到极限密度后才会丧失延展性导致开裂。
3. **混淆螺位错与刃位错的滑移平面约束**：刃位错的 $\mathbf{b}$ 与位错线 $\boldsymbol{\xi}$ 垂直，两者唯一张成确定的滑移面（因此交滑移困难）；而螺位错的 $\mathbf{b} \parallel \boldsymbol{\xi}$，围绕它的任意包含 $\mathbf{b}$ 的晶面都可以作为滑移面（极易发生交滑移 Cross-slip）。

#### 经典教材与综述锚点
- Kittel, *Introduction to Solid State Physics*, Ch. 20–21
- Ashcroft & Mermin, *Solid State Physics*, Ch. 30
- Hull & Bacon, *Introduction to Dislocations* (5th ed.), Ch. 1–4, 9
- Porter, Easterling & Sherif, *Phase Transformations in Metals and Alloys* (3rd ed.), Ch. 1–2
