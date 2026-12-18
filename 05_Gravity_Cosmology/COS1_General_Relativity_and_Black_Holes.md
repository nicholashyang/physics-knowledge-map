---
module: "COS1"
domain: "05_Gravity_Cosmology"
title: 广义相对论与黑洞物理
node_count: 7
core_count: 4
branch_count: 3
interface_count: 0
tags:
  - gravity
  - general-relativity
  - black-holes
  - gravitational-waves
  - qft-in-curved-space
---

# COS1 · 广义相对论与黑洞物理（General Relativity & Black Holes）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构成引力物理、黑洞理论与宇宙学的经典及半经典底座。对于理论物理博士生而言，广义相对论绝非“套用 Christoffel 符号算测地线”的本科习题集，而是一个以**微分同胚不变性、时空因果结构、有效场论截断以及弯曲时空量子化**为核心的现代几何场论。若在边界项、规范固定、全局延拓或真空态定义上存在「伪懂」，将直接阻塞引力波波形计算、暴胀微扰量子化以及黑洞信息与全息理论的深入研究。

---

## 模块内部依赖图

```mermaid
flowchart LR
    COS1_1["COS1.1 等效原理、场方程与作用量"]
    COS1_2["COS1.2 经典精确解与因果结构"]
    COS1_3["COS1.3 线性化引力、引力波与后牛顿"]
    COS1_4["COS1.4 弯曲时空 QFT 与黑洞热力学"]
    COS1_5["COS1.5 奇点定理、宇宙监督与 ADM"]
    COS1_6["COS1.6 黑洞微扰论与铃振 QNMs"]
    COS1_7["COS1.7 修正引力理论与 EFT 检验"]

    COS1_1 --> COS1_2
    COS1_1 --> COS1_3
    COS1_1 --> COS1_5
    COS1_1 --> COS1_7
    COS1_2 --> COS1_4
    COS1_2 --> COS1_5
    COS1_2 --> COS1_6
    COS1_3 --> COS1_6
    COS1_3 --> COS1_7
    COS1_5 --> COS1_4
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **COS1.1** | 等效原理、爱因斯坦场方程与作用量原理 | `[核心必通]` | `F1.3`, `F2.1`, `F2.2`, `F3.1`, `F5.5`, `F6.2`, `F6.7`, `F7.1`, `F8.6`, `TH7.1`, `TH7.2` | `QCD7.4`, `COS1.2`, `COS1.3`, `COS1.5`, `COS1.7`, `COS2.1`, `COS4.1`, `COS5.1`, `COS5.4`, `QP5.5` | 待测 | L3 |
| **COS1.2** | 经典精确解与时空因果结构 | `[核心必通]` | `F2.2`, `F6.4`, `F7.2`, `F7.6`, `COS1.1`, `COS6.1`, `COS6.2` | `TH6.2`, `TH6.6`, `COS1.4`, `COS1.5`, `COS1.6`, `COS3.6`, `COS4.1`, `COS4.3`, `COS4.4`, `COS4.6` | 待测 | L3 |
| **COS1.3** | 线性化引力、引力波与后牛顿近似 | `[核心必通]` | `F1.3`, `F1.8`, `F2.2`, `F7.2`, `F8.7`, `COS1.1` | `COS1.6`, `COS1.7`, `COS2.4`, `COS3.5`, `COS3.6`, `COS4.1`, `COS4.2`, `COS4.5`, `COS4.7`, `QP5.5` | 待测 | L3 |
| **COS1.4** | 弯曲时空量子场论与黑洞热力学 | `[核心必通]` | `F1.2`, `F1.4`, `F6.3`, `F9.1`, `COS1.2`, `COS1.5` | `TH6.1`, `TH6.6`, `TH6.7`, `COS2.4`, `COS3.6`, `COS5.6` | 待测 | L3 |
| **COS1.5** | 奇点定理、宇宙监督与 ADM 哈密顿形式 | `[分支拓展]` | `F2.3`, `F4.7`, `F7.3`, `COS1.1`, `COS1.2` | `COS1.4`, `COS4.1`, `COS5.6` | 待测 | L2 |
| **COS1.6** | 黑洞微扰论与铃振（QNMs 与潮汐勒夫数） | `[分支拓展]` | `F1.2`, `F3.2`, `F8.1`, `F8.7`, `COS1.2`, `COS1.3` | `COS3.6`, `COS4.2`, `COS4.3`, `COS4.4`, `COS4.5`, `COS4.6`, `COS4.7` | 待测 | L2 |
| **COS1.7** | 修正引力理论与 EFT 检验 | `[分支拓展]` | `F1.4`, `QCD3.1`, `COS1.1`, `COS1.3` | `COS2.7`, `COS4.7`, `COS5.1` | 待测 | L2 |

---

## 节点详细档案

### COS1.1 等效原理、爱因斯坦场方程与作用量原理
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F2.1`, `F2.2`, `F3.1`, `F5.5`, `F6.2`, `F6.7`, `F7.1`, `F8.6`, `TH7.1`, `TH7.2` | **解锁下游**：`QCD7.4`, `COS1.2`, `COS1.3`, `COS1.5`, `COS1.7`, `COS2.1`, `COS4.1`, `COS5.1`, `COS5.4`, `QP5.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 弱/爱因斯坦/强等效原理（WEP / EEP / SEP）的层次区分与实验检验（Eötvös 实验、Nordtvedt 效应）
- 黎曼几何核心工具：Levi-Civita 联络、Riemann 曲率张量对称性与第一/第二 Bianchi 恒等式、Weyl 张量与共形不变性、Killing 矢量与守恒量
- Einstein-Hilbert 作用量 $S_{\text{EH}} = \frac{1}{16\pi G}\int_{\mathcal{M}} d^4x\sqrt{-g}\,(R - 2\Lambda)$ 及其变分、Palatini 形式（度规与联络独立变分）
- Gibbons-Hawking-York (GHY) 边界项 $S_{\text{GHY}} = \frac{1}{8\pi G}\int_{\partial\mathcal{M}} d^3y\,\epsilon\sqrt{|h|}\,K$ 与适定 Dirichlet 变分原理
- Hilbert 能动张量 $T_{\mu\nu} = -\frac{2}{\sqrt{-g}}\frac{\delta S_m}{\delta g^{\mu\nu}}$ vs 经典 Noether 能动张量；微分同胚不变性与协变守恒 $\nabla_\mu T^{\mu\nu} = 0$
- 经典能量条件：弱/零/强/主导能量条件（WEC, NEC, SEC, DEC）及其物理含义与量子违背（Casimir 效应、暴胀）

#### 硬核自检判据
- **L2 判据**：能清晰区分 WEP 与 SEP（说明为何带标量场的 Brans-Dicke 理论满足 EEP 却违背 SEP）；看到带边界时空的作用量计算时，能立刻指出为什么丢掉 GHY 项会导致变分原理不适定且黑洞欧氏作用量算错。
- **L3 判据**：合上教材独立完成 $S_{\text{EH}} + S_{\text{GHY}}$ 对 $g^{\mu\nu}$ 的完整变分，明确写出 $\delta R_{\mu\nu} = \nabla_\rho(\delta\Gamma^\rho_{\mu\nu}) - \nabla_\nu(\delta\Gamma^\rho_{\mu\rho})$ 产生的边界法向导数项如何与 $\delta S_{\text{GHY}}$ 精确相消；利用微分同胚下 $S_m$ 不变性推导 $\nabla_\mu T^{\mu\nu} = 0$；对一般理想流体写出 WEC/NEC/SEC/DEC 对应的 $\rho, p$ 不等式。
- **L4 判据**：能处理带费米子耦合的标架场（Tetrad / Vierbein）与自旋联络形式（Einstein-Cartan 理论与挠率 Torsion 的出现），并能在渐近平坦或渐近 AdS 时空中构造全息重整化/背景减除（Background subtraction）后的有限作用量。

#### 常见“伪懂陷阱”
1. **认为“局部惯性系里所有曲率效应都能消掉”**：局部惯性系只能令某一点（或一条测地线附近 Fermi 正常坐标）的 $g_{\mu\nu} = \eta_{\mu\nu}$ 与 $\Gamma^\rho_{\mu\nu} = 0$，但二阶导数（Riemann 张量/潮汐力）绝不可能通过坐标变换消除；且含非最小耦合项 $\xi R \phi^2$ 的场在局部惯性系中仍直接感知曲率。
2. **把 $\nabla_\mu T^{\mu\nu} = 0$ 当成“全局能量守恒”**：协变散度为零并不直接给出积分形式的全局守恒荷，只有在存在类时 Killing 矢量 $\xi^\mu$（使 $J^\mu = T^{\mu\nu}\xi_\nu$ 满足 $\nabla_\mu J^\mu = 0$）或在渐近平坦无穷远（ADM/Bondi 能量）时才有良定义的守恒总能量。
3. **忽略 Palatini 变分与度规变分的差异**：在纯 Einstein-Hilbert 作用量下两者等价，但一旦引入 $f(R)$、非最小标量耦合或费米子，Palatini 形式与度规形式给出**不同**的场方程。

#### 经典教材与综述锚点
- Wald, *General Relativity*, Ch. 3–4 & Appendix E
- Carroll, *Spacetime and Geometry: An Introduction to General Relativity*, Ch. 3–4
- Poisson, *A Relativist's Toolkit: The Mathematics of Black-Hole Mechanics*, Ch. 4 (Hypersurfaces & GHY term)

---

### COS1.2 经典精确解与时空因果结构
- **分层**：`[核心必通]` | **前置依赖**：`F2.2`, `F6.4`, `F7.2`, `F7.6`, `COS1.1`, `COS6.1`, `COS6.2` | **解锁下游**：`TH6.2`, `TH6.6`, `COS1.4`, `COS1.5`, `COS1.6`, `COS3.6`, `COS4.1`, `COS4.3`, `COS4.4`, `COS4.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Birkhoff 定理与 Schwarzschild 解：坐标奇点（$r = 2GM$）vs 真实曲率奇点（Kretschmann 标量 $R_{\mu\nu\rho\sigma}R^{\mu\nu\rho\sigma} = 48G^2M^2/r^6$）、ISCO（$r=6GM$）与光子球（$r=3GM$）
- 测地线完备性与最大解析延拓：乌龟坐标 $r_*$、Eddington-Finkelstein 坐标、Kruskal-Szekeres 坐标（四象限与 Einstein-Rosen 桥）
- 共形紧致化与 Penrose-Carter 图：Minkowski、Schwarzschild、Reissner-Nordström（外视界与柯西内视界 Cauchy horizon 的不稳定性 / 质量暴胀 Mass inflation）、de Sitter 与 Anti-de Sitter 因果结构
- Kerr 旋转黑洞（Boyer-Lindquist 坐标）：视界 $r_\pm = GM \pm \sqrt{(GM)^2 - a^2}$、无限红移面与能层（Ergosphere）$r_E(\theta) = GM + \sqrt{(GM)^2 - a^2\cos^2\theta}$、参考系拖拽（Frame dragging）与 ZAMO 观测者
- Penrose 能量提取过程、超辐射（Superradiance, $\omega < m\Omega_H$）与不可约质量 $M_{\text{irr}}$、黑洞无毛定理（No-hair theorems）的适用前提

#### 硬核自检判据
- **L2 判据**：给定一张 Penrose 图，能立刻读出类光无穷远 $\mathscr{I}^\pm$、类时无穷远 $i^\pm$、类空无穷远 $i^0$、事件视界、表观视界与柯西视界的区别，并判断光锥倾角与物理观测者的因果可达域。
- **L3 判据**：合上书从静态球对称度规推导 Schwarzschild 解及 Kruskal-Szekeres 延拓坐标变换，画出完整四象限 Penrose 图并标出等 $r$ 与等 $t$ 线；从 Kerr 度规的 Killing 矢量 $\xi_{(t)}^\mu, \xi_{(\phi)}^\mu$ 推导出视界角速度 $\Omega_H = \frac{a}{2GMr_+}$、能层边界及 Penrose 过程中 $\delta M \ge \Omega_H \delta J$（对应视界面积不减）。
- **L4 判据**：能分析极值黑洞（$a = GM$ 或 $Q = GM$）近视界几何（如 NHEK 几何与 $\text{AdS}_2 \times S^2$），并理解为何黑洞无毛定理在引入自相互作用标量/矢量场（如超辐射形成标量云、Gauss-Bonnet 标量化）时会被规避。

#### 常见“伪懂陷阱”
1. **把事件视界（Event Horizon）等同于局域几何特征**：事件视界是**全局遥因果（Teleological）**定义（$\partial J^-(\mathscr{I}^+)$），依赖整个未来时空演化；在动态坍缩中，视界甚至可以在物质尚未到达的平坦区域提前形成与扩张，局部可测的是表观视界（Apparent Horizon / Trapped Surface）。
2. **认为自由落体观测者永远看不到自己跨过视界，或外部观测者看到的黑洞“永不形成”**：自由落体者在有限固有时内平滑穿过 $r=2GM$（无局部异常）；外部观测者虽看到信号红移趋于无穷，但光子发射是离散的，亮度在 $\Delta t \sim GM$ 时间内指数衰减至不可探测，黑洞在物理上迅速变黑。
3. **混淆 Kerr 黑洞的静态极限面（能层外边界）与事件视界**：静态极限面处 $\xi_{(t)}^2 = g_{tt} = 0$，但该面是类时的（除两极外），物体进入能层后仍可逃逸至无穷远；真正单向膜是 $\Delta = r^2 - 2GMr + a^2 = 0$ 的事件视界。

#### 经典教材与综述锚点
- Wald, *General Relativity*, Ch. 6 & Ch. 12
- Carroll, *Spacetime and Geometry*, Ch. 5–6
- Poisson, *A Relativist's Toolkit*, Ch. 5 (Black Holes & Kerr Geometry)
- Hawking & Ellis, *The Large Scale Structure of Space-Time*, Ch. 5

---

### COS1.3 线性化引力、引力波与后牛顿近似
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F1.8`, `F2.2`, `F7.2`, `F8.7`, `COS1.1` | **解锁下游**：`COS1.6`, `COS1.7`, `COS2.4`, `COS3.5`, `COS3.6`, `COS4.1`, `COS4.2`, `COS4.5`, `COS4.7`, `QP5.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 弱场线性化 $g_{\mu\nu} = \eta_{\mu\nu} + h_{\mu\nu}$、迹反转微扰 $\bar{h}_{\mu\nu} = h_{\mu\nu} - \frac{1}{2}\eta_{\mu\nu}h$、Fierz-Pauli 作用量与线性微分同胚规范变换
- Lorenz（谐和）规范 $\partial^\mu \bar{h}_{\mu\nu} = 0$ 与真空中的横向无迹规范（TT gauge）：两种物理螺旋度 $\pm 2$ 极化态（$h_+, h_\times$）的自由度计数
- 四极辐射公式：推迟格林函数解、低速远区近似 $h_{ij}^{\text{TT}} = \frac{2G}{r}\ddot{Q}_{ij}^{\text{TT}}(t-r)$、Isaacson 短波平均引力波能动张量 $t_{\mu\nu}^{\text{GW}} = \frac{1}{32\pi G}\langle \partial_\mu h_{ij}^{\text{TT}} \partial_\nu h^{ij,\text{TT}}\rangle$ 与辐射功率 $P = \frac{G}{5}\langle \dddot{Q}_{ij}\dddot{Q}^{ij}\rangle$
- 双星旋进（Inspiral）波形基础：啁啾质量（Chirp mass）$\mathcal{M}_c = \frac{(m_1 m_2)^{3/5}}{(m_1+m_2)^{1/5}}$、频率演化 $\dot{f} \propto \mathcal{M}_c^{5/3} f^{11/3}$、轨道相位与 LIGO/Virgo 匹配滤波
- 后牛顿（PN）展开（$v^2/c^2 \sim GM/(rc^2)$）与后闵可夫斯基（PM）展开（$G$ 展开，连接散射振幅方法）、NRGR（非相对论广义相对论有效场论）框架、引力波记忆效应（GW Memory）

#### 硬核自检判据
- **L2 判据**：能立刻说明为什么引力辐射没有单极（质量守恒）与偶极（动量与角动量守恒）贡献，最低阶为四极辐射；看到双星并合引力波波形 $h(t)$ 时，能从频率演化率与振幅分别读出啁啾质量与光度距离的依赖关系。
- **L3 判据**：合上教材从线性化爱因斯坦张量出发，在 Lorenz 规范下导出波动方程 $\Box \bar{h}_{\mu\nu} = -16\pi G T_{\mu\nu}$，证明残余规范变换可将真空平面波化为 TT 规范（仅留 2 个自由度）；推导出四极辐射功率公式，并据此算出圆轨道双星的引力辐射功率、频率演化 $\dot{f}(f)$ 及并合时间 $\tau_c$。
- **L4 判据**：能用有效场论方法（Goldberger-Rothstein NRGR）区分势引力子（Potential gravitons）与辐射引力子（Radiation gravitons），理解高阶 PN 中的尾项（Tail terms，引力波在背景曲率上的背散射）与自旋-轨道耦合项；或能用现代散射振幅与 Eikonal 近似联系 1PM/2PM 有效势。

#### 常见“伪懂陷阱”
1. **以为 TT 规范可以在有源区域（$T_{\mu\nu} \neq 0$）全局施加**：残余规范变换满足 $\Box \xi_\mu = 0$，只能在真空区域将非辐射的 4 个冗余分量全部消掉；在源内部，$h_{00}$ 包含非辐射的牛顿势，不能直接置零。
2. **混淆“引力波拉伸了测距尺子所以测不到”**：干涉仪臂长远小于引力波波长（$L \ll \lambda_{\text{GW}}$）时，自由悬挂的反射镜沿测地线运动，在 TT 规范下镜子坐标不变但固有距离改变（导致光子往返时间差）；而在探测器局部惯性系（Proper detector frame）下，引力波表现为真实的潮汐力 $\ddot{\xi}^i = \frac{1}{2}\ddot{h}^i{}_{j,\text{TT}}\xi^j$，刚性尺子受电磁内力束缚不随潮汐自由伸缩，因此可测。
3. **误以为 $t_{\mu\nu}^{\text{GW}}$ 在单点有良定义**：由于等效原理，局域引力场能动张量不存在，Isaacson 能动张量必须在跨越多个波长（$\lambda_{\text{GW}} \ll \ell \ll L_{\text{bg}}$）的时空尺度上做平均才具有规范不变性与物理意义。

#### 经典教材与综述锚点
- Maggiore, *Gravitational Waves, Vol. 1: Theory and Experiments*, Ch. 1–5
- Maggiore, *Gravitational Waves, Vol. 2: Astrophysics and Cosmology* (PN/EOB/Binary coalescence)
- Poisson & Will, *Gravity: Newtonian, Post-Newtonian, Relativistic*, Ch. 9–12
- Goldberger & Rothstein, *An Effective Field Theory of Gravity for Extended Objects*

---

### COS1.4 弯曲时空量子场论与黑洞热力学
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F1.4`, `F6.3`, `F9.1`, `COS1.2`, `COS1.5` | **解锁下游**：`TH6.1`, `TH6.6`, `TH6.7`, `COS2.4`, `COS3.6`, `COS5.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 弯曲时空自由标量场正则量子化：Klein-Gordon 内积、正频模的选取模糊性与粒子概念的观测者依赖性
- Bogoliubov 变换（$\alpha_{ij}, \beta_{ij}$）与粒子产生数 $\langle 0_{\text{in}} | N_i^{\text{out}} | 0_{\text{in}} \rangle = \sum_j |\beta_{ij}|^2$
- Rindler 时空与 Unruh 效应：匀加速观测者看到的 Minkowski 真空呈现温度 $T_U = \frac{a}{2\pi}$ 的热谱；欧氏路径积分与虚时间周期性 $\beta = 1/T$（消除锥奇点 Conical singularity）
- Hawking 辐射推导：引力坍缩背景下的几何光学近似与指数红移（Bogoliubov 系数 $|\alpha_{\omega\omega'}| = e^{\pi\omega/\kappa}|\beta_{\omega\omega'}|$）、Hawking 温度 $T_H = \frac{\kappa}{2\pi} = \frac{1}{8\pi GM}$ 与灰体因子（Greybody factors）
- 黑洞真空态区分：Boulware 态、Hartle-Hawking 态与 Unruh 态的物理边界条件与视界处 $\langle T_{\mu\nu}\rangle_{\text{ren}}$ 行为
- 黑洞热力学四定律（表面引力 $\kappa$ 恒定、$dM = \frac{\kappa}{8\pi G}dA + \Omega_H dJ + \Phi_H dQ$、广义第二定律 $\delta(S_{\text{BH}} + S_{\text{out}}) \ge 0$、极端黑洞不可达）与 Bekenstein-Hawking 熵 $S_{\text{BH}} = \frac{A}{4G\hbar}$
- 弯曲时空重整化初步（点分裂法 Point-splitting / 绝热减除 / Schwinger-DeWitt 展开、迹反常 Trace anomaly）与黑洞信息悖论（Page 曲线）接口

#### 硬核自检判据
- **L2 判据**：能准确分辨 Boulware、Hartle-Hawking、Unruh 三种真空态中哪一种描述天体物理坍缩形成的蒸发黑洞、哪一种在视界上 $\langle T_{\mu\nu}\rangle$ 发散；能从量纲和欧氏周期性快速心算任意静态球对称黑洞的 $T_H$。
- **L3 判据**：合上教材用欧氏延拓消去锥奇点的方法导出 Rindler 时空的 $T_U = \frac{a}{2\pi}$ 以及 Schwarzschild/Kerr 黑洞的 $T_H = \frac{\kappa}{2\pi}$；用 Bogoliubov 变换结合坍缩黑洞视界附近出射光线的指数剥离关系 $u(v) \approx -\frac{1}{\kappa}\ln\frac{v_0 - v}{C}$ 完整推导热谱分布 $\langle N_\omega \rangle = (e^{2\pi\omega/\kappa} - 1)^{-1}$；推导黑洞蒸发寿命 $\tau_{\text{evap}} \propto G^2 M^3$。
- **L4 判据**：能在动态或非平凡黑洞背景（如带电荷/带宇宙学常数的 Schwarzschild-de Sitter 双视界时空）中计算重整化能动张量 $\langle T_{\mu\nu}\rangle_{\text{ren}}$ 或灰体因子，并深刻理解跨普朗克问题（Trans-Planckian problem）为何在视界附近不破坏低能热谱稳健性。

#### 常见“伪懂陷阱”
1. **迷信科普版“视界外虚粒子对一正一负，一个掉进去一个逃出来”**：这只是极粗糙的启发式类比。严格来说，Hawking 辐射源自全局时变几何引起的模混合（$\beta_{ij} \neq 0$），出射光子波长为 $\lambda \sim r_s$（远非视界处局域点状产生），且“粒子对产生”无法解释为何自由落体观测者在视界处看到的真空是冷的（Unruh 态在未来视界正则）。
2. **忽略灰体因子（Greybody Factor）把黑洞当成完美黑体**：视界外有效势垒（Regge-Wheeler 势）会将大部分低频模式反射回黑洞，真正到达 $\mathscr{I}^+$ 的辐射谱为 $\frac{\Gamma_{\ell}(\omega)}{e^{\omega/T_H} \mp 1}$，在高频几何光学极限下 $\Gamma_\ell$ 才趋近于有效吸收截面 $\sigma_{\text{abs}} = 27\pi G^2 M^2$。
3. **认为黑洞热容为正从而能与无限大热浴稳定平衡**：渐近平坦 Schwarzschild 黑洞的比热 $C = \frac{dM}{dT_H} = -8\pi G M^2 < 0$，在正则系综中不稳定（需放入有限反射盒或渐近 AdS 空间才有 Hawking-Page 相变与稳定大黑洞相）。

#### 经典教材与综述锚点
- Birrell & Davies, *Quantum Fields in Curved Space*, Ch. 3, 6, 8
- Wald, *Quantum Field Theory in Curved Spacetime and Black Hole Thermodynamics*, Ch. 4–7
- Mukhanov & Winitzki, *Introduction to Quantum Effects in Gravity*, Ch. 6–9
- Hawking, *Particle Creation by Black Holes* (1975)

---

### COS1.5 奇点定理、宇宙监督与 ADM 哈密顿形式
- **分层**：`[分支拓展]` | **前置依赖**：`F2.3`, `F4.7`, `F7.3`, `COS1.1`, `COS1.2` | **解锁下游**：`COS1.4`, `COS4.1`, `COS5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 测地线汇（Geodesic Congruences）：膨胀 $\theta$、剪切 $\sigma_{\mu\nu}$、涡度 $\omega_{\mu\nu}$ 的分解（类时与类光情形）
- Raychaudhuri 方程：$\frac{d\theta}{d\lambda} = -\frac{1}{2}\theta^2 - \sigma_{\mu\nu}\sigma^{\mu\nu} + \omega_{\mu\nu}\omega^{\mu\nu} - R_{\mu\nu}k^\mu k^\nu$（类光）与聚焦定理（Focusing Theorem）
- 全局双曲性（Global Hyperbolicity）、焦散点（Conjugate points）、俘获面（Trapped Surface）与 Penrose（黑洞）/ Hawking（宇宙学）奇点定理逻辑链
- 弱/强宇宙监督猜想（WCCC / SCCC）与黑洞面积定理（Hawking Area Theorem）的证明思路
- ADM 3+1 分解：时移函数（Lapse $N$）、移位矢量（Shift $N^i$）、诱导三维空间度规 $\gamma_{ij}$ 与外禀曲率 $K_{ij}$
- 引力哈密顿约束 $\mathcal{H} = 0$ 与动量约束 $\mathcal{H}_i = 0$、ADM 质量与角动量（边界项贡献）、Bondi 质量与新闻函数（News function）

#### 硬核自检判据
- **L2 判据**：能复述 Penrose 奇点定理的三条核心假设（零能量条件 NEC、非紧柯西面/全局双曲性、存在闭合俘获面），并准确说明定理证明的结论是“类光测地线不完备”而非“曲率标量发散”；能看懂数值相对论与量子引力论文中的 ADM 分解符号 $ds^2 = -N^2 dt^2 + \gamma_{ij}(dx^i + N^i dt)(dx^j + N^j dt)$。
- **L3 判据**：合上书推导类光测地线汇的 Raychaudhuri 方程，并据此证明只要满足 NEC（$R_{\mu\nu}k^\mu k^\nu \ge 0$）且无涡度，初始 $\theta_0 < 0$ 必然在有限仿射参数 $\lambda \le 2/|\theta_0|$ 内发散；完成 ADM 作用量的 Legendre 变换，显式写出哈密顿约束与动量约束，并验证黑洞 Schwarzschild 度规的 ADM 质量边界积分精确等于 $M$。
- **L4 判据**：能处理强宇宙监督猜想在带正宇宙学常数 Reissner-Nordström-de Sitter 黑洞中与准简正模衰减率（$\beta = -\text{Im}\,\omega / \kappa_-$）的竞争关系，或运用 ADM/Covariant Phase Space（Wald Noether Charge）形式证明黑洞热力学第一定律。

#### 常见“伪懂陷阱”
1. **认为奇点定理依赖球对称或高对称性假设**：恰恰相反，Penrose 定理的革命性在于完全去掉了对称性假设，证明引力坍缩形成奇点是广义相对论在一般初始条件下的稳健预言（只要存在俘获面与 NEC）。
2. **以为 ADM 哈密顿量在满足约束后恒为零所以总能量为零**：在渐近平坦空间中，体积分 $\int d^3x (N\mathcal{H} + N^i\mathcal{H}_i)$ 在壳上确实为零，但为了保证正则变分原理适定而必须添加的无穷远二维球面边界项（Regge-Teitelboim 项）在壳上非零，其值恰恰就是 ADM 质量 $M_{\text{ADM}}$！
3. **混淆 ADM 质量与 Bondi 质量**：ADM 质量定义在类空无穷远 $i^0$，是守恒常量（包含了所有已经辐射出去但尚未到达 $i^0$ 的引力波能量）；Bondi 质量定义在未来类光无穷远 $\mathscr{I}^+$ 的切片上，随推迟时间 $u$ 单调递减（Bondi 质量损失公式）。

#### 经典教材与综述锚点
- Wald, *General Relativity*, Ch. 9 & Appendix E.2
- Poisson, *A Relativist's Toolkit*, Ch. 2 & Ch. 4
- Hawking & Ellis, *The Large Scale Structure of Space-Time*, Ch. 8
- Witten, *Light Rays, Singularities, and All That* (Rev. Mod. Phys.)

---

### COS1.6 黑洞微扰论与铃振（QNMs 与潮汐勒夫数）
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `F3.2`, `F8.1`, `F8.7`, `COS1.2`, `COS1.3` | **解锁下游**：`COS3.6`, `COS4.2`, `COS4.3`, `COS4.4`, `COS4.5`, `COS4.6`, `COS4.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- Schwarzschild 黑洞度规微扰的张量球谐函数分解：奇宇称（轴向 / Axial）Regge-Wheeler 方程与偶宇称（极向 / Polar）Zerilli 方程
- Chandrasekhar 变换与等谱性（Isospectrality）：奇偶宇称有效势不同却拥有完全相同的反射/透射系数与准简正模谱
- Kerr 黑洞微扰与 Newman-Penrose 零标架形式：Weyl 标量 $\psi_0, \psi_4$ 与可分离的 Teukolsky 主方程（径向方程与自旋加权椭球谐函数）
- 准简正模（Quasinormal Modes, QNMs）：纯入视界与纯出无穷远边界条件、复频率 $\omega_{n\ell m} = \omega_R - i\omega_I$、黑洞铃振（Ringdown）与黑洞光谱学（检验无毛定理）
- WKB / 光子球（Light Ring）对应图像（$\omega_R \approx \ell \Omega_c, \omega_I \approx (n+1/2)\lambda_L$）与晚时幂律尾（Price's Law, $t^{-(2\ell+3)}$）
- 潮汐形变与潮汐勒夫数（Tidal Love Numbers, TLNs）：四维广义相对论中渐近平坦黑洞静态潮汐勒夫数精确为零（$k_\ell = 0$）及其隐藏阶梯对称性（Ladder symmetries）vs 中子星非零 TLN（GW170817）

#### 硬核自检判据
- **L2 判据**：看到双黑洞并合后的铃振信号时，能解释基频模式（$\ell=2, m=2, n=0$）的振荡频率与阻尼时间如何唯一锁定残余黑洞的 $(M_f, a_f)$，以及为何探测至少两个 QNM 模式即可检验无毛定理；能解释为何静态黑洞 TLN 为零是区分黑洞与奇特致密星（ECOs）/中子星的关键观测量。
- **L3 判据**：从 Schwarzschild 背景下的奇宇称线性微扰推导出 Regge-Wheeler 薛定谔型方程 $\frac{d^2\Psi}{dr_*^2} + [\omega^2 - V_{\text{RW}}(r)]\Psi = 0$；利用光子球附近倒置谐振子近似估算大 $\ell$ 极限下的 $\omega_R$ 与 $\omega_I$；对静真空标量或引力潮汐场求解拉普拉斯/超几何方程，验证四维 Schwarzschild 黑洞静态潮汐勒夫数为零（响应项与源项之间无对数跑动与静态极化项）。
- **L4 判据**：能用 Leaver 连分式法计算任意自旋 Kerr 黑洞的 QNM 频谱，或利用世界线有效场论（Worldline EFT）将黑洞潮汐响应算符与 Teukolsky 静态解做规范不变匹配（处理 $\ell$ 解析延拓与动力学勒夫数）。

#### 常见“伪懂陷阱”
1. **把准简正模当成完备正交的厄米本征态基**：由于视界和无穷远的能量耗散边界条件，微扰算符是非厄米的，QNM 既不正交也不完备！晚期信号由复频率平面上负虚轴的割线（Branch cut）主导，呈现幂律衰减（Price's tail）而非指数衰减。
2. **在坐标中盲目读出 $r^{-\ell-1}$ 系数当作潮汐勒夫数**：由于坐标规范选择的不同，线性 $r^{-\ell-1}$ 项与非线性后牛顿修正容易混合；严格定义潮汐勒夫数必须借助规范不变的散射振幅或世界线 EFT 匹配系数。
3. **认为所有维度或所有引力理论中黑洞的潮汐勒夫数都为零**：四维 GR 黑洞静态 TLN 精确为零是一个高度精细的对称性结果，在 $D \ge 5$ 维黑洞（一般非零且出现经典重整化群对数跑动）或修正引力理论中通常不再为零。

#### 经典教材与综述锚点
- Chandrasekhar, *The Mathematical Theory of Black Holes*, Ch. 4 & Ch. 9
- Maggiore, *Gravitational Waves, Vol. 2: Astrophysics and Cosmology*, Ch. 12 (Black-hole perturbation theory & QNMs)
- Berti, Cardoso, Starinets, *Quasinormal modes of black holes and black branes* (Class. Quant. Grav. review)
- Konoplya & Zhidenko, *Quasinormal modes of black holes: From astrophysics to string theory* (Rev. Mod. Phys.)

---

### COS1.7 修正引力理论与 EFT 检验
- **分层**：`[分支拓展]` | **前置依赖**：`F1.4`, `QCD3.1`, `COS1.1`, `COS1.3` | **解锁下游**：`COS2.7`, `COS4.7`, `COS5.1`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- Lovelock 定理与广义相对论的唯一性（4维、二阶场方程、局域微分同胚不变、纯度规自由度）及绕过 Lovelock 定理的四条路径（额外场、高阶导数、额外维、打破洛伦兹/微分同胚不变性）
- 广义相对论作为量子有效场论（Donoghue 框架）：$S = \int d^4x\sqrt{-g}\left[\frac{M_{\text{Pl}}^2}{2}R + c_1 R^2 + c_2 R_{\mu\nu}^2 + \dots\right]$，红外非解析量子修正与紫外截断 $M_{\text{Pl}}$
- 标量-张量理论谱系：Brans-Dicke 理论、$f(R)$ 引力（及其向标量-张量理论的共形等价变换）、Horndeski 最一般无 Ostrogradsky 鬼的二阶标量-张量理论与 DHOST 理论
- 大质量引力（Massive Gravity）：Fierz-Pauli 质量项、vDVZ 不连续性、Vainshtein 机制、Boulware-Deser 鬼与 dRGT 无鬼大质量引力
- 筛选机制（Screening Mechanisms）：Chameleon、Symmetron 与 Vainshtein 筛选如何同时满足太阳系 PPN 极高精度约束（$\gamma_{\text{PPN}} - 1 \lesssim 10^{-5}$）与宇宙学尺度修正
- 多信使引力波约束：GW170817 + GRB 170817A 对引力波速度 $|c_T/c - 1| \lesssim 10^{-15}$ 的致命裁决（大幅排除 Horndeski $G_4(X), G_5$ 暗能量参数空间）与引力波偏振检验

#### 硬核自检判据
- **L2 判据**：面对一篇提出新修正引力模型的宇宙学论文，能迅速对照 Lovelock 定理识别其新增传播自由度（标量/矢量/张量），检查是否存在 Ostrogradsky 鬼或梯度不稳定性（$c_s^2 < 0$），并核验其是否与 GW170817 的 $c_T = c$ 约束以及太阳系 PPN 限制冲突。
- **L3 判据**：合上书将 $f(R)$ 作用量通过辅助标量场与 Weyl 共形变换 $\tilde{g}_{\mu\nu} = f'(R)g_{\mu\nu}$ 显式映射至 Einstein 框下的正则标量-张量理论；推导 Fierz-Pauli 线性大质量引力传播子并演示 $m_g \to 0$ 时为何出现 vDVZ 不连续性（光线偏折与 GR 差 $3/4$ 倍）；写出 Einstein-Hilbert + 高维曲率算符的幂次计数，证明单圈纯引力 $R^2, R_{\mu\nu}^2$ 紫外发散在壳上可被场重定义吸收（'t Hooft-Veltman 结论）。
- **L4 判据**：能在引力有效场论中运用正定性约束（Positivity Bounds，基于散射振幅解析性与幺正性）限定 Wilson 系数符号，并能分析当 $c_T$ 约束逼近 EFT 截断标度 $\Lambda_3$ 时，高频 LIGO 频段与低频宇宙学频段之间色散关系可能引起的 EFT 适用性细微差别（de Rham-Melville 论证）。

#### 常见“伪懂陷阱”
1. **认为“高阶导数作用量一定等价于有 Ostrogradsky 鬼”**：在 EFT 意义下，只要高阶算符（如 $c_1 R^2/M^2$）被视为低能微扰展开且只在 $E \ll M$ 使用，其鬼态极点位于截断标度 $M$ 以上，不属于低能物理谱；此外，Horndeski / DHOST 通过简并条件也能在非微扰层面精确消除额外鬼自由度。
2. **直接把无量纲 $f(R)$ 势能参数套到宇宙加速膨胀却忘掉太阳系筛选**：若没有 Chameleon 或 Vainshtein 筛选机制，任何在哈勃尺度起作用的轻量级标量场都会传递长程第五力，立刻被 Cassini 雷达测距实验（$\gamma_{\text{PPN}} - 1 = (2.1 \pm 2.3)\times 10^{-5}$）否决。
3. **混淆 Jordan 框（Jordan Frame）与 Einstein 框（Einstein Frame）的物理等价性**：在经典层面，两者只是场重定义，所有无量纲物理观测量完全等价；但在 Jordan 框中物质沿度规测地线运动（无第五力，但引力耦合跑动），在 Einstein 框中引力是标准爱因斯坦引力，但物质质量依赖标量场 $\phi$（出现共形第五力）。

#### 经典教材与综述锚点
- Clifton, Ferreira, Padilla, Skordis, *Modified Gravity and Cosmology* (Physics Reports)
- Will, *Theory and Experiment in Gravitational Physics* (PPN formalism & experimental tests)
- Donoghue, *General Relativity as an Effective Field Theory: The Leading Quantum Corrections*
- de Rham, *Massive Gravity* (Living Reviews in Relativity)
