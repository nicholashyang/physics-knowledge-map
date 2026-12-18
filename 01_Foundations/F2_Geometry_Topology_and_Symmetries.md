---
module: "F2"
domain: "01_Foundations"
title: 几何、拓扑与对称性基础
node_count: 7
core_count: 5
branch_count: 2
interface_count: 0
tags:
  - foundations
  - geometry
  - topology
  - symmetry
  - hep-th
  - gravity
---

# F2 · 几何、拓扑与对称性基础（Geometry, Topology & Symmetries）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构建现代高能理论物理、广义相对论与规范场论的几何与拓扑骨架。从微分流形与黎曼几何出发，经由主纤维丛实现 Yang-Mills 规范场的全局几何化，并延伸至代数拓扑、示性类/指标定理、复几何与高阶李群/超代数表示论。此处若存在「伪懂」（如把局部规范势当成全局 1-形式套用 Stokes 定理、忽略 de Rham 上同调对挠群的盲区、或将 4 维旋量规则误用到高维），会在学习反常流入、拓扑孤子、超引力紧化与引力量子化时频繁碰壁。

---

## 模块内部依赖图

```mermaid
flowchart LR
    F2_1["F2.1 微分流形与微分形式"]
    F2_2["F2.2 黎曼与伪黎曼几何"]
    F2_3["F2.3 纤维丛与规范联络"]
    F2_4["F2.4 同伦群与上同调"]
    F2_5["F2.5 示性类与指标定理"]
    F2_6["F2.6 复流形与 Calabi-Yau"]
    F2_7["F2.7 李代数与超代数表示论"]

    F2_1 --> F2_2
    F2_1 --> F2_3
    F2_1 --> F2_4
    F2_1 --> F2_6
    F2_1 --> F2_7
    F2_2 --> F2_3
    F2_2 --> F2_5
    F2_2 --> F2_6
    F2_3 --> F2_4
    F2_3 --> F2_5
    F2_4 --> F2_5
    F2_4 --> F2_6
    F2_5 --> F2_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **F2.1** | 微分流形、张量分析与微分形式 | `[核心必通]` | `F6.1`, `F6.2`, `F8.6` | `F2.2`, `F2.3`, `F2.4`, `F2.6`, `F2.7`, `F3.1`, `F3.2`, `F3.3`, `F4.2`, `TH7.1`, `TH7.2`, `COS1.1` | 待测 | L3 |
| **F2.2** | 黎曼几何与伪黎曼几何 | `[核心必通]` | `F2.1` | `F2.3`, `F2.5`, `F2.6`, `F4.7`, `TH3.1`, `COS1.1`, `COS1.2`, `COS1.3` | 待测 | L3 |
| **F2.3** | 纤维丛、规范联络与曲率 | `[核心必通]` | `F1.1`, `F1.3`, `F2.1`, `F2.2`, `TH7.3` | `F2.4`, `F2.5`, `F5.4`, `QCD4.6`, `TH1.1`, `TH1.3`, `TH2.5`, `COS1.5` | 待测 | L3 |
| **F2.4** | 代数拓扑：同伦群与上同调 | `[核心必通]` | `F2.1`, `F2.3` | `F1.7`, `F2.5`, `F2.6`, `F5.3`, `F5.5`, `EW3.6`, `TH1.2`, `TH1.3`, `TH5.1`, `COS3.3`, `QP4.3` | 待测 | L3 |
| **F2.5** | 示性类与指标定理 | `[分支拓展]` | `F1.7`, `F2.2`, `F2.3`, `F2.4` | `F2.6`, `F5.5`, `QCD4.7`, `TH1.2`, `TH1.3`, `TH2.5`, `TH3.4`, `TH5.5` | 待测 | L2 |
| **F2.6** | 复流形、Kähler 几何与 Calabi-Yau 基础 | `[分支拓展]` | `F2.1`, `F2.2`, `F2.4`, `F2.5` | `TH2.2`, `TH2.4`, `TH3.4`, `TH3.5`, `TH5.6` | 待测 | L2 |
| **F2.7** | 李群、李代数与超代数表示论进阶 | `[核心必通]` | `F1.1`, `F1.8`, `F2.1` | `F5.2`, `F5.3`, `EW3.1`, `EW3.3`, `EW3.6`, `TH1.4`, `TH2.1`, `TH2.2`, `TH3.1` | 待测 | L3 |

---

## 节点详细档案

### F2.1 微分流形、张量分析与微分形式
- **分层**：`[核心必通]` | **前置依赖**：`F6.1`, `F6.2`, `F8.6` | **解锁下游**：`F2.2`, `F2.3`, `F2.4`, `F2.6`, `F2.7`, `F3.1`, `F3.2`, `F3.3`, `F4.2`, `TH7.1`, `TH7.2`, `COS1.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 光滑流形、图册（Atlas）与坐标转移函数、切空间 $T_p M$ 与余切空间 $T_p^* M$、推前（Pushforward）$f_*$ 与拉回（Pullback）$f^*$
- 外代数与 $p$-形式 $\Omega^p(M)$、外微分 $d$（$d^2 = 0$）、内积（Interior product）$\iota_X$、Lie 导数 $\mathcal{L}_X$ 与 Cartan 魔术公式 $\mathcal{L}_X = d\iota_X + \iota_X d$
- 矢量场的积分曲线、流（Flow）、Lie 括号 $[X, Y]$ 与 Frobenius 可积性定理
- 流形定向、体积形式 $\epsilon = \sqrt{|g|}\, dx^1 \wedge \cdots \wedge dx^n$、张量密度变换律与广义 Stokes 定理 $\int_M d\omega = \int_{\partial M} \omega$
- Hodge 星算子 $\star : \Omega^p(M) \to \Omega^{n-p}(M)$（含伪黎曼度规号差因子 $(-1)^s$）、余微分 $\delta = (-1)^{np+n+1+s}\star d\star$ 与 Hodge-de Rham 拉普拉斯算子 $\Delta = d\delta + \delta d$

#### 硬核自检判据
- **L2 判据**：能在分量指标记号与无坐标微分形式记号间无障碍互译；看到文献中的 $dF = 0$、$d\star F = \star J$、$\mathcal{L}_X g_{\mu\nu}$ 或 $\iota_X \omega$ 时，能迅速还原为带正确阶乘与度规符号的分量方程。
- **L3 判据**：合上书证明 Cartan 魔术公式 $\mathcal{L}_X \omega = (d\iota_X + \iota_X d)\omega$ 与 $[\mathcal{L}_X, \mathcal{L}_Y] = \mathcal{L}_{[X,Y]}$；证明 $n$ 维带负本征值个数 $s$ 的伪黎曼流形上 $\star^2 = (-1)^{p(n-p)+s}$；用微分形式写出 4 维弯曲时空中的 Maxwell 方程并推导出源守恒 $d\star J = 0$；在球坐标下显式计算 $\star (dr \wedge d\theta)$ 与标量拉普拉斯算子 $\Delta f = -\delta d f$。
- **L4 判据**：能将微分形式、外微分与广义 Stokes 定理推广到非坐标标架基、高形式规范场（$p$-form gauge fields / Higher-form symmetries）以及带类空/类光边界与角点项（Corner terms）的协变变分计算。

#### 常见“伪懂陷阱”
1. **混淆拉回与推前的方向性**：对一般光滑映射 $f: M \to N$（非微分同胚），协变张量与微分形式只能向后拉回 $f^*: \Omega^p(N) \to \Omega^p(M)$，切矢量只能逐点向前推前 $f_*: T_p M \to T_{f(p)} N$，无法对一般矢量场无条件定义推前矢量场。
2. **误以为 Lie 导数依赖联络或度规**：$\mathcal{L}_X T$ 仅由光滑流形结构与单参数微分同胚群决定；在无挠联络下将 $\mathcal{L}_X g_{\mu\nu}$ 中的偏导换成协变导数 $\nabla_\mu X_\nu + \nabla_\nu X_\mu$ 只是克氏符对称项相消的结果，若存在挠率（Torsion）则直接替换会漏掉挠率项。
3. **照搬欧氏空间的 $\star^2$ 符号到洛伦兹时空**：在 4 维欧氏空间中 2-形式满足 $\star^2 = +1$，但在 4 维洛伦兹时空（$s=1$）中满足 $\star^2 = -1$，因此实电磁场张量不存在实的自对偶/反自对偶解（必须复化为 $\star F = \pm i F$）。

#### 经典教材与综述锚点
- Nakahara, *Geometry, Topology and Physics*, Ch. 5 & Ch. 7
- Frankel, *The Geometry of Physics*, Ch. 1–4 & Ch. 14
- Carroll, *Spacetime and Geometry*, Ch. 2 & Appendix A–B

---

### F2.2 黎曼几何与伪黎曼几何
- **分层**：`[核心必通]` | **前置依赖**：`F2.1` | **解锁下游**：`F2.3`, `F2.5`, `F2.6`, `F4.7`, `TH3.1`, `COS1.1`, `COS1.2`, `COS1.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 仿射联络 $\Gamma^\lambda_{\mu\nu}$、协变导数 $\nabla_\mu$、度规相容性（$\nabla_\rho g_{\mu\nu} = 0$）、挠率张量 $T^\lambda_{\mu\nu}$ 与唯一 Levi-Civita 联络
- 黎曼曲率张量 $R^\rho{}_{\sigma\mu\nu}$ 的代数对称性、第一与第二 Bianchi 恒等式（$\nabla_{[\lambda} R_{|\rho\sigma|\mu\nu]} = 0$）、Ricci 张量、标量曲率与 Weyl 共形曲率张量分解
- 测地线方程（平行输运 vs 变分极值）、测地线偏离方程（Jacobi 方程）与 Raychaudhuri 方程几何结构
- Cartan 活动标架法（Vielbein/Tetrad $e^a$、自旋联络 $\omega^a{}_b$）与第一、第二结构方程：$T^a = de^a + \omega^a{}_b \wedge e^b$，$R^a{}_b = d\omega^a{}_b + \omega^a{}_c \wedge \omega^c{}_b$
- 等距变换、Killing 矢量方程（$\nabla_\mu \xi_\nu + \nabla_\nu \xi_\mu = 0$）、最大对称空间（$S^n, \mathbb{R}^n, \text{dS}_n, \text{AdS}_n$）与共形 Killing 矢量

#### 硬核自检判据
- **L2 判据**：给定任意度规与标架，能迅速读出显式 Killing 矢量与守恒量，并能清晰区分内禀曲率（Riemann/Weyl）与嵌入超曲面的外禀曲率（Extrinsic curvature $K_{\mu\nu}$）。
- **L3 判据**：合上书由无挠对易子 $[\nabla_\mu, \nabla_\nu] V^\rho = R^\rho{}_{\sigma\mu\nu} V^\sigma$ 导出黎曼张量分量式与缩并第二 Bianchi 恒等式 $\nabla^\mu G_{\mu\nu} = 0$；用 Cartan 结构方程手算球面 $S^2$ 与静态球对称度规（如 Schwarzschild 度规）的自旋联络 $\omega^a{}_b$ 与曲率 2-形式 $R^a{}_b$；证明沿测地线运动时 $u^\mu \xi_\mu$ 对任意 Killing 矢量 $\xi$ 守恒，并推导最大对称空间的曲率张量形式 $R_{\mu\nu\rho\sigma} = K (g_{\mu\rho} g_{\nu\sigma} - g_{\mu\sigma} g_{\nu\rho})$。
- **L4 判据**：能熟练运用 Gauss-Codazzi 方程处理任意维超曲面嵌入与 Gibbons-Hawking-York 边界项，处理含挠率的 Einstein-Cartan 几何，并分析 $D$ 维共形变换 $g_{\mu\nu} \to \Omega^2 g_{\mu\nu}$ 下 Weyl 张量与曲率不变量的变换规律。

#### 常见“伪懂陷阱”
1. **将坐标奇点误判为曲率奇点**：仅凭度规分量 $g_{\mu\nu}$ 或克氏符 $\Gamma^\lambda_{\mu\nu}$ 在某坐标面发散（如 Schwarzschild 视界 $r = 2GM$）就断定时空奇异，未检验坐标无关的曲率不变量（如 Kretschmann 标量 $R_{\mu\nu\rho\sigma} R^{\mu\nu\rho\sigma}$）与测地线完备性。
2. **混淆 Ricci 平坦与时空平坦**：$R_{\mu\nu} = 0 \implies R_{\mu\nu\rho\sigma} = 0$ 仅在 $D \le 3$ 维成立；在 $D \ge 4$ 维中，真空引力波、Schwarzschild 外部时空与 Calabi-Yau 流形均满足 $R_{\mu\nu} = 0$ 但 Weyl 曲率非零。
3. **认为不显含的坐标个数就是全部 Killing 矢量数**：坐标系中不显含的坐标只对应其坐标基的显式 Killing 矢量，高度对称流形（如 $S^2$ 或 $\text{AdS}_d$）拥有大量在标准坐标下显含坐标的 Killing 矢量。

#### 经典教材与综述锚点
- Carroll, *Spacetime and Geometry*, Ch. 3 & Appendix J
- Nakahara, *Geometry, Topology and Physics*, Ch. 7
- Wald, *General Relativity*, Ch. 3 & Appendix C

---

### F2.3 纤维丛、规范联络与曲率
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F1.3`, `F2.1`, `F2.2`, `TH7.3` | **解锁下游**：`F2.4`, `F2.5`, `F5.4`, `QCD4.6`, `TH1.1`, `TH1.3`, `TH2.5`, `COS1.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 纤维丛 $(E, \pi, M, F, G)$、局部平凡化、转移函数 $g_{\alpha\beta}: U_\alpha \cap U_\beta \to G$ 与上循环条件（Cocycle condition）$g_{\alpha\beta} g_{\beta\gamma} = g_{\alpha\gamma}$
- 主 $G$-丛 $P(M, G)$、伴随矢量丛 $E = P \times_\rho V$（物质场作为伴随丛截面 Section）以及切丛/标架丛 $LM$ 的主丛构造
- Ehresmann 联络 1-形式 $\omega \in \Omega^1(P, \mathfrak{g})$、沿局部截面拉回得到的规范势 $A_\alpha = s_\alpha^* \omega$ 与非阿贝尔规范变换律 $A_\beta = g_{\alpha\beta}^{-1} A_\alpha g_{\alpha\beta} + g_{\alpha\beta}^{-1} d g_{\alpha\beta}$
- 曲率 2-形式 $F = dA + A \wedge A$（数学反厄米生成元约定）、Bianchi 恒等式 $D_A F = dF + [A, F] = 0$ 与 Yang-Mills 运动方程 $D_A \star F = \star J$
- 水平提升（Horizontal lift）、平行输运、和乐群（Holonomy group）、路径有序 Wilson 线 $W_C = \mathcal{P}\exp(-\oint_C A)$ 以及 Singer 定理与 Gribov 模糊性的全局截面解释

#### 硬核自检判据
- **L2 判据**：能用主丛与伴随丛语言清晰解释“为什么规范势 $A_\mu$ 通常不是底流形 $M$ 上的全局 1-形式”、以及“为什么 Dirac 磁单极子等价于 $S^2$ 上以 Hopf 丛 $S^3 \to S^2$ 为最简例的非平凡主 $U(1)$-丛”。
- **L3 判据**：合上书由主丛联络的等变性 $R_g^* \omega = \operatorname{Ad}_{g^{-1}} \omega$ 与基本矢量场条件 $\omega(X^\#) = X$ 严格导出不同局部截面间的规范变换公式 $A_\beta = g^{-1} A_\alpha g + g^{-1} dg$，并由此验证曲率齐次变换 $F_\beta = g^{-1} F_\alpha g$；计算无穷小闭合矩形回路上的 Wilson 圈展开并导出曲率 2-形式 $F_{\mu\nu}$；在南北半球覆盖的 $S^2$ 上写出 Dirac 磁单极的 $U(1)$ 转移函数并导出磁荷量子化条件。
- **L4 判据**：能将引力（以 $SO(1, D-1)$ 标架丛与自旋联络 $\omega^a{}_b$ 表述）与非阿贝尔 Yang-Mills 场纳入统一主丛框架，分析非平凡瞬子/磁单极扇区上的量子化问题，并理解为何 $S^3$ 或 $S^4$ 上非阿贝尔规范群构型空间不存在全局连续的规范固定截面（Gribov 障碍）。

#### 常见“伪懂陷阱”
1. **将局部规范势 $A$ 当作全局 1-形式直接套用 Stokes 定理**：在非平凡主丛（如带磁单极的 $S^2$ 或带瞬子的 $S^4$）上，$A$ 无法单张坐标片全局光滑定义；若直接写 $\int_{S^2} F = \int_{S^2} dA = 0$ 会把非零磁通（第一陈数）错算为零，正确做法必须在赤道重叠区保留转移函数的边界跳跃积分。
2. **混淆“转移函数”与“局域规范变换”**：不同坐标片交集上的转移函数决定了主丛的拓扑等价类（不可通过光滑规范变换消除），而给定平凡化下的规范变换只是改变局部截面的选取。
3. **混用数学与物理的生成元反厄米/厄米约定**：数学文献常取反厄米生成元（$D = d + A, \, F = dA + A \wedge A$），物理文献常取厄米生成元（$D = d - igA, \, F = dA - ig A \wedge A$ 或 $+ig$），拼凑公式极易造成曲率二次项与协变导数符号错误。

#### 经典教材与综述锚点
- Nakahara, *Geometry, Topology and Physics*, Ch. 9–10
- Frankel, *The Geometry of Physics*, Ch. 17–19
- Eguchi, Gilkey & Hanson, *Gravitation, Gauge Theories and Differential Geometry*, Physics Reports 66 (1980)

---

### F2.4 代数拓扑：同伦群与上同调
- **分层**：`[核心必通]` | **前置依赖**：`F2.1`, `F2.3` | **解锁下游**：`F1.7`, `F2.5`, `F2.6`, `F5.3`, `F5.5`, `EW3.6`, `TH1.2`, `TH1.3`, `TH5.1`, `COS3.3`, `QP4.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 同伦等价、基本群 $\pi_1(X)$（万有覆盖空间、Aharonov-Bohm 相位与二维任意子统计）及高阶同伦群 $\pi_n(X)$
- 纤维丛的同伦长正合序列 $\cdots \to \pi_n(F) \to \pi_n(E) \to \pi_n(B) \to \pi_{n-1}(F) \to \cdots$ 及其在对称性破缺真空流形 $G/H$ 上的系统应用
- de Rham 上同调 $H_{\text{dR}}^p(M) = \ker d_p / \operatorname{im} d_{p-1}$、Poincaré 引理、Betti 数 $b_p$、Euler 示性数 $\chi(M) = \sum_p (-1)^p b_p$ 与紧无边流形上的 Hodge 分解定理
- 奇异同调/上同调 $H_p(M, \mathbb{Z}), H^p(M, \mathbb{Z})$、Čech 上同调 $\check{H}^p(M, \mathcal{F})$、de Rham 定理、Poincaré 对偶以及有限扭转子群（Torsion）的物理意义
- 拓扑荷与缺陷分类体系：畴壁（$\pi_0(G/H)$）、涡旋/宇宙弦（$\pi_1(G/H)$）、't Hooft-Polyakov 磁单极（$\pi_2(G/H)$）、Skyrmion 与 4 维瞬子（$\pi_3(G) = \mathbb{Z}$）

#### 硬核自检判据
- **L2 判据**：面对任意对称性破缺链 $G \to H$（如大统一破缺 $SU(5) \to (SU(3)\times SU(2)\times U(1))/\mathbb{Z}_6$ 或手征破缺 $SU(2)_L \times SU(2)_R \to SU(2)_V$），能快速运用同伦长正合序列判定哪些维度的拓扑缺陷/孤子存在。
- **L3 判据**：合上书用同伦长正合序列证明当 $G$ 单连通（$\pi_1(G) = \pi_2(G) = 0$）时 $\pi_2(G/H) \cong \pi_1(H)$（解释为何紧致单连通 GUT 破缺到含 $U(1)$ 因子必生磁单极），并验证 $\pi_1(SO(3)) = \mathbb{Z}_2$ 与 $\pi_3(SU(N)) = \mathbb{Z}$（$N \ge 2$）；显式求出 $S^n$ 与 $T^n$ 的全部 $H_{\text{dR}}^p$ 与 Betti 数；用 Hodge 分解证明紧致无边黎曼流形上 $\Delta \omega = 0 \iff d\omega = 0$ 且 $\delta \omega = 0$。
- **L4 判据**：能系统区分整系数上同调 $H^p(M, \mathbb{Z})$ 中的自由部分与扭转部分（如 $H^2(\mathbb{R}P^3, \mathbb{Z}) = \mathbb{Z}_2$），并将其应用于规范群全局拓扑结构区分（如 $SU(N)$ vs $PSU(N) = SU(N)/\mathbb{Z}_N$）、Stiefel-Whitney 障碍类 $w_2$ 与离散高形式对称性分类。

#### 常见“伪懂陷阱”
1. **误把 de Rham 上同调当成拓扑信息的全部**：de Rham 上同调定义在实系数 $\mathbb{R}$ 上，完全看不到有限挠群（Torsion，如 $\mathbb{Z}_n$），因此无法探测离散规范荷、$SO(3)$ 丛的 $w_2$ 阻碍类或非微扰全局反常。
2. **无条件套用 Poincaré 引理**：“闭形式必然是恰当形式（$d\omega = 0 \implies \omega = d\eta$）”仅在可缩（星形）局部区域成立；全局上闭而不恰当的微分形式恰恰刻画了流形的非平凡上同调（如 $S^1$ 上的 $d\theta$）。
3. **只看李代数而忽略李群的全局拓扑**：$SU(2)$ 与 $SO(3)$ 具有完全相同的李代数与局域微扰费曼规则，但 $\pi_1(SU(2)) = 0$ 而 $\pi_1(SO(3)) = \mathbb{Z}_2$，这直接改变了允许的 Wilson 线/'t Hooft 线谱、非平凡流形上的瞬子数分数化以及拓扑项取值。

#### 经典教材与综述锚点
- Nakahara, *Geometry, Topology and Physics*, Ch. 4, 6 & 7.9
- Bott & Tu, *Differential Forms in Algebraic Topology*
- Frankel, *The Geometry of Physics*, Ch. 13–14 & Ch. 22

---

### F2.5 示性类与指标定理
- **分层**：`[分支拓展]` | **前置依赖**：`F1.7`, `F2.2`, `F2.3`, `F2.4` | **解锁下游**：`F2.6`, `F5.5`, `QCD4.7`, `TH1.2`, `TH1.3`, `TH2.5`, `TH3.4`, `TH5.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- Chern-Weil 理论：$\operatorname{Ad}$-不变对称多项式 $P(F)$ 给出闭微分形式，且其 de Rham 上同调类与联络选取无关（拓扑不变量）
- 核心示性类：Chern 类 $c(E) = \det(1 + \frac{iF}{2\pi})$ 与 Chern 特征 $\operatorname{ch}(E) = \operatorname{Tr}\exp(\frac{iF}{2\pi})$、Pontryagin 类 $p(TM)$、Euler 类 $e(TM)$（广义 Gauss-Bonnet 定理）与 Dirac 亏格 $\hat{A}(TM)$
- Chern-Simons 次级示性形式 $Q_{2n-1}(A, F)$（满足 $d Q_{2n-1} = \operatorname{Tr} F^n$）、跨越公式（Transgression）与 Stora-Zumino 下降方程（Descent equations）对微扰反常的系统编码
- Atiyah-Singer 指标定理：$\operatorname{ind}(i\not{D}) = n_+ - n_- = \int_M [\operatorname{ch}(E) \wedge \hat{A}(TM)]_{\text{top}}$，联系手征反常、瞬子背景下的费米子零模（'t Hooft 零模计数）与 Hirzebruch 符号差定理
- 带边界流形的 Atiyah-Patodi-Singer (APS) $\eta$-不变量、全局反常（Witten $SU(2)$ 反常）与反常流入（Anomaly Inflow）几何图像

#### 硬核自检判据
- **L2 判据**：看到 $D$ 维手征规范/引力理论的 $(D+2)$-形式反常多项式 $I_{D+2} = [\operatorname{ch}(F) \wedge \hat{A}(R)]_{D+2}$ 时，能一眼识别纯规范反常、混合规范-引力反常与纯引力反常项，并解释为何 4 维没有纯引力微扰反常而 $4k+2$ 维（如 2 维、6 维、10 维）存在。
- **L3 判据**：合上书验证 3 维非阿贝尔 Chern-Simons 形式 $\omega_3 = \operatorname{Tr}(A \wedge dA + \frac{2}{3} A \wedge A \wedge A)$ 满足 $d\omega_3 = \operatorname{Tr}(F \wedge F)$，计算大规范变换下其积分的拓扑跳变并导出级数 $k \in \mathbb{Z}$ 量子化条件；利用 4 维指标定理 $n_+ - n_- = -\frac{1}{8\pi^2} \int \operatorname{Tr}(F \wedge F)$（反厄米约定）求得单瞬子背景下基本表示与伴随表示 Weyl 费米子的零模差。
- **L4 判据**：能熟练运用 Descent equations 由 $I_{D+2} = d I_{D+1}^0$ 与 $\delta I_{D+1}^0 = d I_D^1$ 构造一致反常（Consistent anomaly），分辨其与协变反常（Covariant anomaly）的 Bardeen-Zumino 多项式差，并检验 10 维 $\mathcal{N}=1$ 超引力/弦论中 Green-Schwarz 机制的反常多项式因式分解。

#### 常见“伪懂陷阱”
1. **认为“指标为零即没有零模”**：Atiyah-Singer 指标定理只给出正负手征零模数之差 $n_+ - n_-$；成对零模（$n_+ = n_- > 0$）虽不具拓扑稳定性（可被微扰抬升质量），但仍可能实际存在。
2. **混淆一致反常（Consistent anomaly）与协变反常（Covariant anomaly）**：前者满足 Wess-Zumino 一致性条件、是有效作用量对规范变换的变分，但非规范协变；后者规范协变但不可积分成泛函变分，在 4 维中两者系数相差因子 $1/3$，不可混用。
3. **误以为 Chern-Simons 作用量严格规范不变**：3 维 Chern-Simons 积分仅在小规范变换下不变（相差边界全微分），在大规范变换下会移动 $2\pi k \nu$（$\nu \in \pi_3(G) = \mathbb{Z}$），正是路径积分权重 $e^{i S_{\text{CS}}}$ 单值性强制了级数 $k$ 量子化。

#### 经典教材与综述锚点
- Nakahara, *Geometry, Topology and Physics*, Ch. 11–13
- Alvarez-Gaumé & Ginsparg, *The Structure of Gauge and Gravitational Anomalies*, Annals of Physics 161 (1985)
- Weinberg, *The Quantum Theory of Fields*, Vol. 2, Ch. 22–23
- Bilal, *Lectures on Anomalies*

---

### F2.6 复流形、Kähler 几何与 Calabi-Yau 基础
- **分层**：`[分支拓展]` | **前置依赖**：`F2.1`, `F2.2`, `F2.4`, `F2.5` | **解锁下游**：`TH2.2`, `TH2.4`, `TH3.4`, `TH3.5`, `TH5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 几乎复结构 $J$（$J^2 = -\mathbb{I}$）、Nijenhuis 挠率张量 $N_J = 0$（Newlander-Nirenberg 定理）与复流形的全纯转移函数
- 复微分形式的 $(p,q)$ 分解、Dolbeault 算子 $d = \partial + \bar{\partial}$、Dolbeault 上同调 $H_{\bar{\partial}}^{p,q}(M)$、Hodge 数 $h^{p,q}$ 与 Hodge 菱形（Hodge diamond）对称性
- Hermitian 度规、Kähler 2-形式 $J = i g_{i\bar{j}} dz^i \wedge d\bar{z}^{\bar{j}}$、Kähler 闭合条件 $dJ = 0$ 与局域 Kähler 势 $g_{i\bar{j}} = \partial_i \partial_{\bar{j}} K(z, \bar{z})$
- Kähler 几何的联络简并（仅纯全纯 $\Gamma^i_{jk}$ 与纯反全纯 $\Gamma^{\bar{i}}_{\bar{j}\bar{k}}$ 非零）、Ricci 形式 $\mathcal{R} = -i \partial\bar{\partial}\ln\det g$ 与第一陈类 $c_1(M) = [\mathcal{R}/2\pi]$
- Calabi-Yau $n$-重（$c_1(M) = 0$、Yau 定理与 Ricci 平坦度规、$SU(n)$ 和乐群与协变常数旋量）、CY$_3$ 的复结构模（$h^{2,1}$）与 Kähler 模（$h^{1,1}$）及其在弦紧化与 4 维 $\mathcal{N}=1$ 超对称中的几何接口

#### 硬核自检判据
- **L2 判据**：给定一个 Calabi-Yau 三重（CY$_3$，如 $\mathbb{C}P^4$ 中的五次超曲面 Quintic）的 Hodge 菱形（$h^{1,1}=1, h^{2,1}=101$），能立即读出 Euler 数 $\chi = 2(h^{1,1} - h^{2,1})$、无质量手征模场个数以及镜面对称（Mirror Symmetry）交换 $h^{1,1} \leftrightarrow h^{2,1}$ 的物理含义。
- **L3 判据**：合上书证明 Kähler 流形上所有混合型克氏符（如 $\Gamma^i_{j\bar{k}}$）严格为零，并导出 Ricci 张量的简洁公式 $R_{i\bar{j}} = -\partial_i \partial_{\bar{j}} \ln\det(g_{k\bar{l}})$；写出复射影空间 $\mathbb{C}P^n$ 的 Fubini-Study Kähler 势 $K = \ln(1 + \sum_i |z^i|^2)$，并验证其满足 Kähler-Einstein 方程 $R_{i\bar{j}} = (n+1) g_{i\bar{j}}$。
- **L4 判据**：能将 4 维 $\mathcal{N}=1$ 手征超场非线性 $\sigma$-模型的目标空间严格刻画为 Kähler 流形（动能项度规为 $g_{i\bar{j}} = \partial_i\partial_{\bar{j}} K$），并从 10 维弦论紧化保持 4 维 $\mathcal{N}=1$ 超对称的条件（$\nabla_m \eta = 0$）推导出内部 6 维流形必须具有 $SU(3)$ 和乐群（从而为 Calabi-Yau 三重）。

#### 常见“伪懂陷阱”
1. **误以为偶维流形必有复结构，或复流形必是 Kähler 流形**：$S^4$ 连几乎复结构都不存在；Hopf 曲面 $S^1 \times S^3$ 是紧致复流形，但因 $b_2 = 0$ 不存在闭合的非退化 Kähler 2-形式，故非 Kähler 流形。
2. **把局域 Kähler 势 $K(z, \bar{z})$ 误当成全局标量函数**：紧致 Kähler 流形上不存在全局光滑 Kähler 势（否则 $J = i\partial\bar{\partial} K$ 恰当，导致体积积分 $\int J^n = 0$ 矛盾）；不同坐标片间相差 Kähler 变换 $K \to K + f(z) + \bar{f}(\bar{z})$，在超引力中正好与超势 $W$ 的全纯线丛变换耦合。
3. **误以为 Calabi-Yau 紧化依赖已知显式度规**：Yau 定理证明了 $c_1(M)=0$ 的 Kähler 流形上 Ricci 平坦度规的存在唯一性，但紧致非平凡 CY$_3$ 至今无闭合初等解析度规；弦论唯象的大多数拓扑与全纯信息（如代数量 $|\chi|/2$、Yukawa 耦合的相交数结构）并不需要显式度规。

#### 经典教材与综述锚点
- Nakahara, *Geometry, Topology and Physics*, Ch. 8
- Candelas, *Lectures on Complex Manifolds* (Trieste Lectures)
- Becker, Becker & Schwarz, *String Theory and M-Theory*, Ch. 9

---

### F2.7 李群、李代数与超代数表示论进阶
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F1.8`, `F2.1` | **解锁下游**：`F5.2`, `F5.3`, `EW3.1`, `EW3.3`, `EW3.6`, `TH1.4`, `TH2.1`, `TH2.2`, `TH3.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 紧致半单李代数的 Cartan-Weyl 标准基、Cartan 子代数、根系（Roots）、单根（Simple roots）、Cartan 矩阵与 Dynkin 图全分类（$A_n, B_n, C_n, D_n$ 与例外代数 $G_2, F_4, E_6, E_7, E_8$）
- 最高权表示（Highest weight representations）、Dynkin 标号、Weyl 群、张量积分解与正则/特殊子代数分支规则（Branching rules，如 $E_6 \supset SO(10) \supset SU(5) \supset G_{\text{SM}}$）
- 任意时空维度 $D$ 的 Clifford 代数 $\{\Gamma^\mu, \Gamma^\nu\} = 2\eta^{\mu\nu}$：Dirac、Weyl、Majorana 与 Majorana-Weyl 旋量的存在条件（模 8 周期性）、电荷共轭矩阵 $C$ 与旋量双线性型的对称性/共轭性质
- Poincaré 群的 Wigner 诱导表示分类：有质量小群 $SO(D-1)$ 与无质量小群 $ISO(D-2)$（紧致螺旋度部分 $SO(D-2)$）及 Pauli-Lubanski 赝矢量
- Coleman-Mandula 禁止定理、Haag-Łopuszański-Sohnius 定理与 $\mathcal{N}$-扩展超对称代数 $\{Q_\alpha^I, \bar{Q}_{\dot{\beta} J}\} = 2\sigma^\mu_{\alpha\dot{\beta}} P_\mu \delta^I_J$、中心荷（Central charges）$Z^{IJ}$ 与 BPS 态界限

#### 硬核自检判据
- **L2 判据**：能直接读懂大统一与弦论文献中的群分支规则（如 $SO(10)$ 手征旋量 $\mathbf{16} \to \mathbf{10} \oplus \bar{\mathbf{5}} \oplus \mathbf{1}$ 于 $SU(5)$ 下），并能迅速判断 $D = 4, 6, 10, 11$ 维洛伦兹时空分别容许哪些极小旋量表示（如 $D=10$ 容许 16 实分量的 Majorana-Weyl 旋量，$D=11$ 容许 32 实分量的 Majorana 旋量）。
- **L3 判据**：合上书写出 $SU(3)$ 与 $SO(5) \cong Sp(4)$ 的根系与 Cartan 矩阵，并用最高权及下降算符手绘 $SU(3)$ 的 $\mathbf{8}$ 与 $\mathbf{10}$ 权图；对任意偶数维 $D = 2k$ 通过直积构造 $2^k \times 2^k$ 维 $\Gamma$ 矩阵并验证 $\Sigma^{\mu\nu} = \frac{i}{4}[\Gamma^\mu, \Gamma^\nu]$ 闭合为 $\mathfrak{so}(1, D-1)$ 代数；由 4 维 $\mathcal{N}=1$ 超对称代数构造无质量手征多重态（螺旋度 $(0, 1/2)$）与矢量多重态（螺旋度 $(1/2, 1)$），并证明任意非零能量超多重态内玻色与费米自由度严格相等。
- **L4 判据**：能在高维超对称杨-米尔斯与超引力理论中熟练推导多旋量 Fierz 恒等式（如 10 维 SYM 超对称不变性所依赖的 $\Gamma_\mu \psi_1 (\bar{\psi}_2 \Gamma^\mu \psi_3) + \text{cyc.} = 0$），并构建带中心荷的 $\mathcal{N}=2, 4$ 扩展超对称短/长 BPS 多重态及其 $R$-对称性表示分解。

#### 常见“伪懂陷阱”
1. **混淆实（Real）、赝实（Pseudoreal）与复（Complex）表示**：例如 $SU(2)$ 基本表示 $\mathbf{2}$ 与 $SU(3)$ 的 $\mathbf{3}$ 维数相近，但 $\mathbf{2}$ 是赝实表示（存在不变反对称张量 $\epsilon_{\alpha\beta}$、无 4 维微扰三角反常），而 $\mathbf{3}$ 及 $SO(10)$ 的 $\mathbf{16}$ 是复表示（支持手征费米子谱而不自动允许裸质量项）。
2. **把 4 维旋量常识机械外推到高维**：在 $D=4$ 洛伦兹时空中，Weyl 与 Majorana 旋量不可同时施加（Majorana 条件将左手与右手 Weyl 旋量互为共轭）；而在 $D = 2 \pmod 8$ 洛伦兹时空（如 $D=2, 10$）中，电荷共轭保持手征性不变，从而允许极小的 Majorana-Weyl 旋量。
3. **误读 Coleman-Mandula 定理的结论**：该定理并非断言时空对称性与内禀对称性绝对不能非平凡结合，而是建立在“纯李代数（对易子）+ 存在质量隙 + 非平凡解析 $S$-矩阵”前提之上；引入反对易子（分级李代数即超对称）或取消质量隙（共形对称性）均合法绕开该定理。

#### 经典教材与综述锚点
- Georgi, *Lie Algebras in Particle Physics*
- Weinberg, *The Quantum Theory of Fields*, Vol. 1, Ch. 2 & Vol. 3, Ch. 24–25
- Freedman & Van Proeyen, *Supergravity*, Ch. 2–3 (任意维 Clifford 代数与旋量圣经)
- Slansky, *Group Theory for Unified Model Building*, Physics Reports 79 (1981)
