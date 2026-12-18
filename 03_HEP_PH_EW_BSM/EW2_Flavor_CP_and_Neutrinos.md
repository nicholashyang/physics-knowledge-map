---
module: "EW2"
domain: "03_HEP_PH_EW_BSM"
title: 味物理、CP 破坏与中微子物理
node_count: 7
core_count: 5
branch_count: 2
interface_count: 0
tags:
  - hep-ph
  - flavor
  - cp-violation
  - neutrinos
  - ckm
  - pmns
---

# EW2 · 味物理、CP 破坏与中微子物理（Flavor, CP Violation & Neutrinos）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

味物理与中微子物理承载着标准模型中最密集的自由参数（夸克/轻子质量层级、CKM 与 PMNS 混合角及 CP 相位），同时也是对远超对撞机直接能量上限（$10\text{–}10^5\text{ TeV}$）的新物理最敏锐的间接探针。本模块涵盖夸克味混合、FCNC 有效哈密顿量、CP 破坏机制、稀有 $B/K$ 衰变，以及中微子振荡、质量起源（Seesaw）与带电轻子味破坏。

---

## 模块内部依赖图

```mermaid
flowchart LR
    EW2_1["EW2.1 夸克混合、CKM 矩阵与幺正三角形"]
    EW2_2["EW2.2 FCNC、GIM 机制与介子混合"]
    EW2_3["EW2.3 CP 破坏分类与强弱相位机制"]
    EW2_4["EW2.4 稀有 B/K 衰变与轻子味普适性"]
    EW2_5["EW2.5 中微子振荡与 PMNS 矩阵"]
    EW2_6["EW2.6 中微子质量起源与 Seesaw 机制"]
    EW2_7["EW2.7 带电轻子味破坏与味对称性模型"]

    EW2_1 --> EW2_2
    EW2_1 --> EW2_3
    EW2_1 --> EW2_4
    EW2_1 --> EW2_7
    EW2_2 --> EW2_3
    EW2_2 --> EW2_4
    EW2_2 --> EW2_7
    EW2_3 --> EW2_4
    EW2_3 --> EW2_5
    EW2_4 --> EW2_7
    EW2_5 --> EW2_6
    EW2_5 --> EW2_7
    EW2_6 --> EW2_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **EW2.1** | 夸克混合、CKM 矩阵与幺正三角形 | `[核心必通]` | `EW1.1`, `EW1.2`, `EW6.3` | `QCD3.3`, `QCD3.7`, `EW2.2`, `EW2.3`, `EW2.4`, `EW2.7` | 待测 | L3 |
| **EW2.2** | 味变中性流（FCNC）、GIM 机制与介子混合 | `[核心必通]` | `F1.4`, `QCD3.1`, `QCD3.7`, `EW1.7`, `EW2.1` | `EW2.3`, `EW2.4`, `EW2.7`, `EW3.2`, `EW3.7` | 待测 | L3 |
| **EW2.3** | CP 破坏分类与强/弱相位机制 | `[核心必通]` | `F1.7`, `QCD3.2`, `EW2.1`, `EW2.2`, `EW6.3` | `EW2.4`, `EW2.5`, `EW3.4`, `EW4.3` | 待测 | L3 |
| **EW2.4** | 稀有 $B$/$K$ 衰变与轻子味普适性 | `[分支拓展]` | `QCD3.3`, `QCD3.7`, `EW2.1`, `EW2.2`, `EW2.3` | `EW2.7`, `EW3.5`, `EW3.7`, `EW4.7` | 待测 | L2 |
| **EW2.5** | 中微子振荡与 PMNS 矩阵 | `[核心必通]` | `QCD8.3`, `EW1.1`, `EW2.3` | `EW2.6`, `EW2.7`, `EW3.5`, `EW4.1`, `EW4.2`, `COS5.4` | 待测 | L3 |
| **EW2.6** | 中微子质量起源与 Seesaw 机制 | `[核心必通]` | `QCD3.1`, `EW1.2`, `EW2.5` | `EW2.7`, `EW3.5`, `EW3.6`, `EW3.7`, `EW4.1`, `COS5.4` | 待测 | L3 |
| **EW2.7** | 带电轻子味破坏（cLFV）与味对称性模型 | `[分支拓展]` | `QCD3.7`, `EW1.6`, `EW2.1`, `EW2.2`, `EW2.4`, `EW2.5`, `EW2.6` | `EW3.2`, `EW3.3`, `EW4.4` | 待测 | L2 |

---

## 节点详细档案

### EW2.1 夸克混合、CKM 矩阵与幺正三角形
- **分层**：`[核心必通]` | **前置依赖**：`EW1.1`, `EW1.2`, `EW6.3` | **解锁下游**：`QCD3.3`, `QCD3.7`, `EW2.2`, `EW2.3`, `EW2.4`, `EW2.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Yukawa 矩阵的双幺正对角化（$M_u = U_{uL} M_u^{\text{diag}} U_{uR}^\dagger$）与 CKM 矩阵起源 $V_{\text{CKM}} = U_{uL}^\dagger U_{dL}$；右手夸克旋转在标准模型内不可观测的原因
- 自由度计数：$N_g$ 代夸克下有 $\frac{1}{2}N_g(N_g - 1)$ 个混合角与 $\frac{1}{2}(N_g - 1)(N_g - 2)$ 个物理 CP 相位（Kobayashi-Maskawa 预言 $N_g \ge 3$）
- 标准 Chau-Keung 参数化与 Wolfenstein 幂次展开（$\lambda \approx 0.225, A, \bar{\rho}, \bar{\eta}$ 到 $\mathcal{O}(\lambda^5)$ 及精确幺正性修正）
- 基底/重相不变的 CP 破坏量：Jarlskog 不变量 $J = \text{Im}(V_{ij} V_{kl} V_{il}^* V_{kj}^*)$ 与 $\det[M_u M_u^\dagger, M_d M_d^\dagger]$ 的关系
- 六个幺正三角形（重点是 $B_d$ 三角形 $V_{ud} V_{ub}^* + V_{cd} V_{cb}^* + V_{td} V_{tb}^* = 0$，内角 $\alpha, \beta, \gamma$ 或 $\phi_2, \phi_1, \phi_3$），全局 CKM 拟合（CKMfitter / UTfit）与半轻子衰变中包容性 vs 排他性 $|V_{cb}|, |V_{ub}|$ 提取张力

#### 硬核自检判据
- **L2 判据**：能立刻读懂 $(\bar{\rho}, \bar{\eta})$ 平面上各条彩色约束带（$|V_{ub}/V_{cb}|$ 圆弧、$\Delta M_d/\Delta M_s$ 圆弧、$\sin 2\beta$ 射线、$\gamma$ 射线、$\epsilon_K$ 双曲线）的几何来源，并区分树图主导的“参考三角形”与圈图主导的约束。
- **L3 判据**：合上教材完成 $N_g$ 代夸克 CKM 相位重定义计数（记得整体重子数相位不可消去任何矩阵元相位）；证明全部 6 个幺正三角形面积相等且等于 $|J|/2$；推导 $\bar{\rho} = \rho(1 - \lambda^2/2), \bar{\eta} = \eta(1 - \lambda^2/2)$ 在 $\mathcal{O}(\lambda^5)$ 下的精确定义。
- **L4 判据**：能剖析 $|V_{cb}|$ 在包容性（HQE + OPE 矩分析，依赖 $m_b^{\text{kin}}/m_b^{1S}$ 方案）与排他性（$B \to D^{(*)}\ell\nu$ 的 BGL vs CLN 形状因子参数化与格点 QCD 输入）之间的系统张力来源，以及它如何传导到 $\epsilon_K$ 和 $K \to \pi\nu\bar{\nu}$ 的标准模型预言中。

#### 常见“伪懂陷阱”
1. **认为“CKM 矩阵某个元（如 $V_{ub}$ 或 $V_{td}$）带有复相位就代表 CP 破坏”**：单个矩阵元相位可通过夸克场重相变换任意改变；真正可观测的 CP 破坏必须依赖至少四个矩阵元的重相不变组合（如 $J$ 或幺正三角形内角），且任意两代同电荷夸克简并时 CP 破坏立即归零。
2. **把 Wolfenstein $\mathcal{O}(\lambda^3)$ 近似直接套用于精密 $B_s$ 混合（$\beta_s$）或 $K \to \pi\nu\bar{\nu}$ 计算**：在 $\mathcal{O}(\lambda^3)$ 截断下 $V_{ts}$ 是实数（$\beta_s = 0$），必须保留到 $\mathcal{O}(\lambda^5)$ 才能正确捕捉 $\beta_s = \arg(-V_{ts}V_{tb}^*/V_{cs}V_{cb}^*) \approx \lambda^2 \eta \approx 0.018$。

#### 经典教材与综述锚点
- Branco, Lavoura & Silva, *CP Violation*, Ch. 13–15
- Buras, *Gauge Theory of Weak Decays*, Ch. 2 & 8
- PDG Review: *CKM Quark-Mixing Matrix*

---

### EW2.2 味变中性流（FCNC）、GIM 机制与介子混合
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `QCD3.1`, `QCD3.7`, `EW1.7`, `EW2.1` | **解锁下游**：`EW2.3`, `EW2.4`, `EW2.7`, `EW3.2`, `EW3.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 树图级 FCNC 禁止机理：中性规范玻色子（$Z, \gamma, g$）与单个希格斯二重态的味对角性（Glashow-Weinberg 条件）
- GIM（Glashow-Iliopoulos-Maiani）机制：幺正性 $\sum_i V_{iq}^* V_{iq'} = 0$ 消去圈图中的质量无关项；软 GIM 压低（$K$ 介子中 $m_c^2/m_W^2$）vs 硬 GIM 破缺（$B$ 介子中由 $x_t = m_t^2/m_W^2 \sim 4.6$ 主导）
- 中性介子混合（$P^0 - \bar{P}^0$，$P = K, D, B_d, B_s$）的二能级有效哈密顿量 $\mathbf{M} - \frac{i}{2}\mathbf{\Gamma}$：质量差 $\Delta M$、宽度差 $\Delta\Gamma$ 与参数 $x = \Delta M/\Gamma, y = \Delta\Gamma/(2\Gamma)$
- $\Delta F = 2$ 有效哈密顿量与箱图计算：Inami-Lim 函数 $S_0(x_i, x_j)$、QCD 短距离修正因子（$\eta_B, \eta_{1,2,3}$）、RG 不变袋参数 $\hat{B}_P$ 与衰变常数 $f_P$（格点 QCD 输入）
- 四大介子体系的物理对比：$K^0-\bar{K}^0$（长短距离并存，CP 敏感度极高）、$B_{d,s}^0-\bar{B}_{d,s}^0$（短距离顶夸克箱图高度干净）、$D^0-\bar{D}^0$（下型夸克内部循环，严重受长距离非微扰物理主导，但仍对新物理给出极强上限）

#### 硬核自检判据
- **L2 判据**：能立刻说明为什么 $B_s$ 混合频率 $\Delta M_s \approx 17.8\text{ ps}^{-1}$ 远大于 $\Delta M_d \approx 0.51\text{ ps}^{-1}$（$|V_{ts}/V_{td}|^2$ 主导），以及为什么比值 $\Delta M_d / \Delta M_s$ 能大幅抵消格点误差（仅留 $SU(3)$ 破缺参数 $\xi = f_{B_s}\sqrt{\hat{B}_{B_s}}/(f_{B_d}\sqrt{\hat{B}_{B_d}})$）。
- **L3 判据**：合上书用 $R_\xi$ 规范（或 Feynman 规范计入 $W^\pm$ 与 $G^\pm$ 全部四类箱图）计算 $\Delta B = 2$ 顶夸克箱图，导出 Inami-Lim 函数 $S_0(x_t) = \frac{4x_t - 11x_t^2 + x_t^3}{4(1-x_t)^2} - \frac{3x_t^3 \ln x_t}{2(1-x_t)^3}$，并说明为何忽略 Goldstone 玻色子 $G^\pm$ 会丢失 $x_t \propto m_t^2/m_W^2$ 领头项；求解 $2\times 2$ 混合矩阵本征态 $|P_{L,H}\rangle = p|P^0\rangle \pm q|\bar{P}^0\rangle$ 并导出时间演化公式。
- **L4 判据**：能写出超出标准模型的完整 8 算符 $\Delta F = 2$ 算符基（$Q_1^{\text{VLL}}, Q_1^{\text{LR}}, Q_2^{\text{LR}}, Q_1^{\text{SLL}}, Q_2^{\text{SLL}}$ 及手征镜像），解释为何左手-右手混合算符 $Q_2^{\text{LR}}$ 在 $K-\bar{K}$ 混合中因手征增强因子 $(m_K/(m_s+m_d))^2$ 与大 RGE 跑动给出高达 $\Lambda \sim 10^5\text{ TeV}$ 的新物理标度限制（Flavor Problem）。

#### 常见“伪懂陷阱”
1. **在 Feynman 规范算顶夸克箱图时只画双 $W$ 图而漏掉 Goldstone $G^\pm$ 图**：$G^\pm$ 与顶夸克耦合正比于 $m_t/m_W$，高 $m_t$ 极限下双 $G^\pm$ 箱图与 $W$-$G$ 混合图才是主导贡献；只算双 $W$ 图不仅数值全错且破坏规范不变性。
2. **用朴素真空插入近似（VIA, $B_P = 1$）替代重整化标度匹配的袋参数**：单个算符矩阵元依赖 $\mu$ 与重整化方案（NDR vs HV），只有与短距离 Wilson 系数 $C(\mu)$ 在同一方案和标度下相乘（或转化为 RG 不变 $\hat{B}_P$）才具有物理意义。

#### 经典教材与综述锚点
- Buras, *Gauge Theory of Weak Decays*, Ch. 6–8
- Donoghue, Golowich & Holstein, *Dynamics of the Standard Model*, Ch. IX
- Inami & Lim, *Effects of Superheavy Quarks and Leptons in Low-Energy Weak Processes*, Prog. Theor. Phys. 65 (1981)

---

### EW2.3 CP 破坏分类与强/弱相位机制
- **分层**：`[核心必通]` | **前置依赖**：`F1.7`, `QCD3.2`, `EW2.1`, `EW2.2`, `EW6.3` | **解锁下游**：`EW2.4`, `EW2.5`, `EW3.4`, `EW4.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 弱相位（Weak phase，CP 变换下反号，来自拉氏量复耦合）与强相位（Strong phase，CP 变换下不变，来自末态强散射/光学定理圈图割线虚部）的严格区分
- CP 破坏三大分类与物理观测量：
  1. 衰变中直接 CP 破坏（Direct CPV）：$| \bar{A}_{\bar{f}} / A_f | \neq 1$，需至少两条振幅同时具有不同的弱相位与强相位（$\Delta\phi_W \neq 0, \Delta\delta_S \neq 0$）
  2. 混合中间接 CP 破坏（CPV in Mixing）：$|q/p| \neq 1$，如半轻子不对称性 $a_{\text{sl}}^q$
  3. 混合与衰变干涉 CP 破坏（CPV in Interference）：$\text{Im}(\lambda_f) \neq 0$，其中 $\lambda_f = \frac{q}{p}\frac{\bar{A}_f}{A_f}$
- 黄金道 $B_d \to J/\psi K_S$（测 $\sin 2\beta$）与 $B_s \to J/\psi \phi$（测 $-2\beta_s$）：为何单弱相位主导使强子矩阵元几乎完全抵消，以及次领头企鹅污染（Penguin pollution）的控制
- 树图级干净测 $\gamma$ 的方法：GLW、ADS、BPGGSZ（Dalitz 图）利用 $B^\pm \to D K^\pm$ 干涉
- $K$ 介子系统中的间接 CP 破坏 $\epsilon_K$ 与直接 CP 破坏 $\epsilon'_K/\epsilon_K$（QCD 企鹅与电弱企鹅的剧烈相消及格点 QCD/手征展开现状）
- 味守恒 CP 破坏探针：中子、电子与原子/分子电偶极矩（nEDM, eEDM, Hg/HfF$^+$），为何标准模型 CKM 预言极小（$d_e^{\text{SM}} \lesssim 10^{-38}\,e\cdot\text{cm}$、$d_n^{\text{SM}} \sim 10^{-32}\,e\cdot\text{cm}$）从而成为 BSM 新 CP 相位（及 $\bar{\theta}$）的零本底窗口

#### 硬核自检判据
- **L2 判据**：看到任意衰变过程（如 $B^\pm \to K^\pm \pi^0$ vs $B^0 \to J/\psi K_S$ vs $e$-EDM），能立刻判断属于哪类 CP 破坏、是否需要非零强相位、以及理论误差主要卡在强子矩阵元还是微扰计算。
- **L3 判据**：从双振幅干涉 $A_f = |A_1| e^{i(\delta_1 + \phi_1)} + |A_2| e^{i(\delta_2 + \phi_2)}$ 独立推导直接 CP 不对称性 $A_{\text{CP}} \propto \sin(\delta_1 - \delta_2)\sin(\phi_1 - \phi_2)$；推导中性 $B$ 介子时间依赖不对称性 $A_f(t) = S_f \sin(\Delta M t) - C_f \cos(\Delta M t)$（在 $\Delta\Gamma = 0, |q/p| = 1$ 近似下），并验证 $B_d \to J/\psi K_S$ 中 $S_{J/\psi K_S} = \sin 2\beta$ 的符号（计入 $K_S$ 混合相位与 CP 本征值 $\eta_{J/\psi K_S} = -1$）。
- **L4 判据**：能分析 Weinberg 三胶子算符、夸克电偶极/色电偶极算符（EDM / cEDM）在低能下的 QCD 跑动混合以及通过 QCD 求和规则/手征微扰理论/格点映射到 $d_n$ 的系统误差预算。

#### 常见“伪懂陷阱”
1. **漏掉 $B_d \to J/\psi K_S$ 中 $K^0-\bar{K}^0$ 混合的额外弱相位**：如果不计入 $K_S \approx \frac{1}{\sqrt{2}}(p_K |K^0\rangle + q_K |\bar{K}^0\rangle)$ 中的 $(q/p)_K \approx \frac{V_{cs}^* V_{cd}}{V_{cs} V_{cd}^*}$，就会在计算 $\lambda_{J/\psi K_S}$ 时丢失对 $V_{cd}, V_{cs}$ 的相消，导致结果不满足重相不变性！
2. **混淆“CKM 无法产生大 EDM”与“标准模型禁止 EDM”**：CKM 相位因必须经过三代夸克（至少 3 圈/4 圈）才产生味对角偶极矩而被极度压低，但 QCD $\bar{\theta}$ 项在树图/手征单圈即可给出 $d_n \sim 10^{-16}\bar{\theta}\,e\cdot\text{cm}$。

#### 经典教材与综述锚点
- Branco, Lavoura & Silva, *CP Violation*, Ch. 6–10 & 22–28
- Bigi & Sanda, *CP Violation* (Cambridge Monographs)
- Pospelov & Ritz, *Electric Dipole Moments as Probes of New Physics*, Ann. Phys. 318 (2005)
- Buras, *Gauge Theory of Weak Decays*, Ch. 8–10

---

### EW2.4 稀有 $B$/$K$ 衰变与轻子味普适性
- **分层**：`[分支拓展]` | **前置依赖**：`QCD3.3`, `QCD3.7`, `EW2.1`, `EW2.2`, `EW2.3` | **解锁下游**：`EW2.7`, `EW3.5`, `EW3.7`, `EW4.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- $b \to s \ell^+\ell^-$ 与 $b \to s\gamma$ 弱有效理论（WET / LEFT）哈密顿量：电磁偶极算符 $\mathcal{O}_7$、色偶极 $\mathcal{O}_8$、半轻子算符 $\mathcal{O}_9$（矢量轻子流）与 $\mathcal{O}_{10}$（轴矢轻子流）、手征翻转算符 $\mathcal{O}_{7', 9', 10'}$ 及标量/赝标量算符 $\mathcal{O}_{S, P}$
- $B \to K^{(*)}\ell^+\ell^-$ 与 $B_s \to \phi \ell^+\ell^-$ 精密角分布分析：优化观测量 $P'_5$（领头形状因子抵消）、$B_s \to \mu^+\mu^-$ 螺旋度压低纯轻子衰变（仅敏感于 $C_{10}, C_S, C_P$，理论极其干净）
- 轻子味普适性（LFU）检验：
  - 圈图 FCNC 比值 $R_K, R_{K^*}$（LHCb 更新后回归标准模型一致，强力约束 $C_9^{\mu} - C_9^e$）
  - 树图带电流比值 $R(D), R(D^*)$（$b \to c\tau\nu$ vs $b \to c\ell\nu$，对带电希格斯与 Leptoquark 敏感）
- $b \to s\ell\ell$ 全局拟合的核心理论难题：非局域粲夸克圈（Charm-loop, $\mathcal{O}_{1,2}$ 通过光子耦合到 $\ell^+\ell^-$）在低 $q^2$ 区（$1\text{–}6\text{ GeV}^2$）难以与短距离新物理 $\Delta C_9^{\text{univ}}$ 区分，需借助解析性/色散边界（$z$-展开）与 $q^2$ 依赖性鉴别
- 黄金稀有 $K$ 衰变：$K^+ \to \pi^+ \nu\bar{\nu}$（NA62）与 $K_L \to \pi^0 \nu\bar{\nu}$（KOTO，纯直接 CP 破坏），短距离主导且形状因子可由 $K_{\ell 3}$ 同位旋精确测定；$B \to K^{(*)}\nu\bar{\nu}$（Belle II，无粲圈困扰）

#### 硬核自检判据
- **L2 判据**：能画清 $b \to s\ell\ell$ 各类观测量（$B_s \to \mu\mu$、$R_{K^{(*)}}$、$P'_5$、$B \to X_s\gamma$）对 $(C_7, C_9, C_{10}, C_S, C_P)$ 的互补敏感方向，并解释为何如今 $R_K \approx 1$ 并未自动排除所有 $C_9^{\text{univ}}$ 新物理（但使轻子普适新物理与长距离粲圈效应高度简并）。
- **L3 判据**：推导 $B_s \to \mu^+\mu^-$ 衰变宽度的螺旋度压低因子 $m_\mu^2/m_{B_s}^2$（及标量算符 $C_S, C_P$ 如何打破螺旋度压低导致增强因子 $m_{B_s}^2 / (m_\mu (m_b + m_s))$）；写清在 $B \to K^* \mu^+\mu^-$ 低 $q^2$ 区中 $C_7$ 与 $C_9$ 干涉导致前后不对称性零点 $q_0^2$ 的位置公式 $q_0^2 \approx -2 m_b m_B \frac{\text{Re}(C_7^{\text{eff}})}{\text{Re}(C_9^{\text{eff}}(q_0^2))}$。
- **L4 判据**：能用 QCD Factorization（QCDF）与光锥求和规则（LCSR）区分局域形状因子误差与非局域粲圈 $\mathcal{H}_\lambda(q^2)$ 贡献，或分析同时解释 $R(D^{(*)})$ 的单态矢量 Leptoquark $U_1$ 模型在 $B_c \to \tau\nu$、高 $p_T$ 双轻子尾端与 $b \to s\nu\bar{\nu}$ 中的交叉约束。

#### 常见“伪懂陷阱”
1. **认为 $R_K, R_{K^*}$ 完全不含任何强子/QED 理论不确定度**：尽管 QCD 形状因子在 $\mu/e$ 比值中高度抵消，但末态软/共线光子辐射（FSR）因 $\ln(m_B/m_e) \gg \ln(m_B/m_\mu)$ 会引入数个百分比的 QED 修正，必须由 PHOTOS 精确模拟并在实验重建中严格校准。
2. **把 $B \to K^* \mu^+\mu^-$ 全局拟合中 $\Delta C_9 \approx -1$ 的拉偏直接当成确凿新物理**：由于 $\mathcal{O}_{1,2}$ 产生的非局域 $c\bar{c}$ 圈恰好以类似矢量流 $C_9^{\text{eff}}(q^2)$ 的洛伦兹结构进入振幅，在排除长距离强子效应之前无法仅靠轻子普适的 $b \to s\ell\ell$ 偏离宣称发现新物理。

#### 经典教材与综述锚点
- Buras, *Gauge Theory of Weak Decays*, Ch. 9 & 14–16
- Buchalla, Buras & Lautenbacher, *Weak Decays Beyond Leading Logarithms*, Rev. Mod. Phys. 68 (1996)
- Altmannshofer & Stangl, *New Physics in Rare B Decays* (近年全局拟合综述体系)
- Cirigliano et al., *Kaon Decays in the Standard Model*, Rev. Mod. Phys. 84 (2012)

---

### EW2.5 中微子振荡与 PMNS 矩阵
- **分层**：`[核心必通]` | **前置依赖**：`QCD8.3`, `EW1.1`, `EW2.3` | **解锁下游**：`EW2.6`, `EW2.7`, `EW3.5`, `EW4.1`, `EW4.2`, `COS5.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 味本征态与质量本征态的失配：PMNS 矩阵 $U_{\text{PMNS}}$（3 个混合角 $\theta_{12}, \theta_{23}, \theta_{13}$、1 个 Dirac CP 相位 $\delta_{\text{CP}}$，以及 Majorana 中微子特有的 2 个 Majorana 相位 $\alpha_{21}, \alpha_{31}$）
- 真空中微子振荡概率 $P(\nu_\alpha \to \nu_\beta)$：标准平面波推导的隐含漏洞与波包（Wave-packet）退相干长度、能量-动量不确定度条件
- 物质效应（MSW, Mikheyev-Smirnov-Wolfenstein 效应）：$\nu_e$ 与背景电子的带电流前向散射势 $V_{\text{CC}} = \sqrt{2} G_F N_e$（对 $\bar{\nu}_e$ 反号），共振条件、绝热近似（Adiabaticity parameter $\gamma$）与太阳中微子“大混合角（LMA）”解
- 三味振荡核心参数格局与未解之谜：$\Delta m_{21}^2 > 0$（由太阳 MSW 确定）、$|\Delta m_{31}^2|$、质量排序（NO vs IO）、$\theta_{23}$ 象限（Octant）问题与 $\delta_{\text{CP}}$ 测量
- 实验探针分工接口：反应堆（Daya Bay, KamLAND, JUNO 测 $\theta_{13}, \theta_{12}, \Delta m_{21}^2$ 与真空排序干涉）、长基线加速器（T2K, NOvA, DUNE, Hyper-K 利用物质效应与 $\nu/\bar{\nu}$ 对比测 $\delta_{\text{CP}}$ 与排序）、大气与太阳实验（Super-K, IceCube, SNO, Borexino）

#### 硬核自检判据
- **L2 判据**：能立刻说明为什么 Majorana 相位 $\alpha_{21}, \alpha_{31}$ 在所有轻子数守恒的中微子振荡实验中完全不可观测；能解释为何太阳中微子高能端（$^8\text{B}$）的存活概率约为 $\sin^2\theta_{12} \approx 0.3$ 而非真空平均的 $1 - \frac{1}{2}\sin^2 2\theta_{12} \approx 0.57$。
- **L3 判据**：合上书独立推导三味真空振荡一般公式（拆分为 CP 偶项 $\sin^2(\Delta m_{ij}^2 L / 4E)$ 与 CP 奇项 $J_{\text{lep}} \sin(\dots)$），验证在 CPT 不变下存活概率 $P(\nu_\alpha \to \nu_\alpha) = P(\bar{\nu}_\alpha \to \bar{\nu}_\alpha)$ 不含 CP 破坏；推导两味恒定密度物质中的有效混合角 $\sin^2 2\theta_m$ 与共振密度条件 $\sqrt{2} G_F N_e = \frac{\Delta m^2}{2E}\cos 2\theta$，并解释为何太阳核心绝热演化让 $\nu_e$ 直接几乎以纯 $\nu_2$ 态离开太阳。
- **L4 判据**：能用微扰展开（如 $\alpha = \Delta m_{21}^2/\Delta m_{31}^2$ 与 $\sin\theta_{13}$ 展开的 Cervera/Freund 公式）分析长基线实验中的参数简并（$\delta_{\text{CP}}$-排序-象限八重简并）以及非标准相互作用（NSI）对物质势与全局拟合的干扰。

#### 常见“伪懂陷阱”
1. **用“等动量”或“等能量”的粗略平面波假设以为中微子振荡必须满足严格等能/等动量**：实际产生与探测过程的量子力学局域化同时导致能量与动量均存在展宽，两种朴素假设之所以巧合地给出相同的 $\Delta m^2 L/(2E)$ 相位，是因为在相对论极限下相位差只依赖洛伦兹不变的 $\Delta m^2$，严格表述必须基于波包或量子场论外线传播子。
2. **把长基线 $\nu_\mu \to \nu_e$ 与 $\bar{\nu}_\mu \to \bar{\nu}_e$ 的不对称性直接等同于纯 $\delta_{\text{CP}}$ 破坏**：由于地球物质不含正电子，物质势本身就破坏了 CP 对称性（Fake CP asymmetry），在 DUNE 这类超长基线（1300 km）中必须同时解耦物质效应与本征 $\delta_{\text{CP}}$。

#### 经典教材与综述锚点
- Giunti & Kim, *Fundamentals of Neutrino Physics and Astrophysics*, Ch. 7–10
- Akhmedov, *Neutrino Physics* (ICTP / Trieste Lectures)
- PDG Review: *Neutrino Masses, Mixing, and Oscillations*

---

### EW2.6 中微子质量起源与 Seesaw 机制
- **分层**：`[核心必通]` | **前置依赖**：`QCD3.1`, `EW1.2`, `EW2.5` | **解锁下游**：`EW2.7`, `EW3.5`, `EW3.6`, `EW3.7`, `EW4.1`, `COS5.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Dirac 质量项（$\bar{\nu}_L m_D \nu_R$，轻子数 $L$ 守恒，需极端微小的 $y_\nu \sim 10^{-12}$）vs Majorana 质量项（$\frac{1}{2} \overline{\nu_L^c} m_M \nu_L$，破坏轻子数 $\Delta L = 2$）
- 唯一的 SMEFT 维数-5 算符——Weinberg 算符：$\mathcal{L}_5 = \frac{c_{ij}}{\Lambda} (\overline{L_i^c} \tilde{\Phi}^*)(\tilde{\Phi}^\dagger L_j) + \text{h.c.}$，给出 $m_\nu \sim v^2/\Lambda$（当 $c \sim 1, m_\nu \sim 0.05\text{ eV}$ 时指向 $\Lambda \sim 10^{14}\text{–}10^{15}\text{ GeV}$）
- Weinberg 算符的三大树图紫外完备化（Seesaw 机制）：
  - **Type-I**：重右手 Majorana 单态中微子 $N_R \sim (1, 1, 0)$，$m_\nu = - m_D M_R^{-1} m_D^T$
  - **Type-II**：重标量 $SU(2)_L$ 三重态 $\Delta \sim (1, 3, +1)$，诱导小 VEV $v_\Delta \sim \mu v^2 / M_\Delta^2$
  - **Type-III**：重费米子 $SU(2)_L$ 三重态 $\Sigma \sim (1, 3, 0)$（带电/中性成分可在对撞机规范产生）
- 低标度与辐射中微子质量模型：Inverse Seesaw / Linear Seesaw（轻子数近似守恒，TeV 标度可有大混合）、Zee / Scotogenic 单圈辐射模型（与暗物质关联）
- Majorana 性质的决定性探针：无中微子双贝塔衰变（$0\nu\beta\beta$），半衰期 $T_{1/2}^{-1} = G_{0\nu} |M_{0\nu}|^2 |m_{\beta\beta}|^2 / m_e^2$，有效质量 $m_{\beta\beta} = |\sum_i U_{ei}^2 m_i|$ 在 NO vs IO 下的“漏斗区（Funnel region）”与核矩阵元（NME）误差瓶颈；绝对质量探针（KATRIN 端谱 $m_\beta$ 与宇宙学 $\sum m_\nu$ 限制）
- 与宇宙重子不对称的桥梁：热轻子生成（Thermal Leptogenesis，重 $N_1$ 的 CP 破坏衰变 + 电弱 Sphaleron 转化为重子数）与 Davidson-Ibarra 下界

#### 硬核自检判据
- **L2 判据**：能立刻写出三种树图 Seesaw 的新增粒子量子数、质量公式标度行为与各自最典型的对撞机/低能检验窗口（如 Type-II 的双电荷希格斯 $H^{\pm\pm} \to \ell^\pm \ell^\pm$，Type-I 的重中性轻子 HNL 混合）；能读懂 $m_{\beta\beta}$ 对最轻中微子质量 $m_{\text{min}}$ 的“虾钳图”。
- **L3 判据**：合上教材完成 $2 \times 2$ 一般 Dirac-Majorana 质量矩阵（含 $m_L=0, m_D, M_R$）的 Takagi/分块对角化，导出轻/重本征值与轻-重混合角 $\theta \sim m_D / M_R$；利用 Casas-Ibarra 参数化 $y_\nu = \frac{i}{v} U_{\text{PMNS}} \sqrt{m_\nu^{\text{diag}}} R \sqrt{M_R^{\text{diag}}}$ 说明为何仅测轻中微子谱无法唯一确定 $y_\nu$；证明在 $0\nu\beta\beta$ 中为何 Majorana 相位可以在正常排序（NO）下使 $m_{\beta\beta}$ 发生精确相消，而在倒序（IO）下存在严格下界 $m_{\beta\beta} \gtrsim 15\text{ meV}$。
- **L4 判据**：能分析 $0\nu\beta\beta$ 的多机制贡献（轻中微子交换 vs 重粒子短距离维数-9 算符）及手征有效场论中发现的领头阶短距离接触项（Cirigliano et al. 效应），或在 Leptogenesis 中处理味效应（Flavored Leptogenesis）与共振轻子生成。

#### 常见“伪懂陷阱”
1. **认为“Seesaw 机制要求重中微子质量一定在 $10^{14}\text{ GeV}$ 且永远不可检验”**：仅当 $y_\nu \sim \mathcal{O}(1)$ 时才对应 $10^{14}\text{ GeV}$；在标准 Type-I 中若 $y_\nu \sim 10^{-6}$（与电子 Yukawa 同量级）则 $M_R \sim \text{GeV–TeV}$，而在 Inverse Seesaw 中由于小轻子数破缺参数 $\mu_S$ 的保护，$y_\nu$ 可以很大同时 $M_R \sim \text{TeV}$ 且在 LHC/cLFV 强可测。
2. **以为若 $0\nu\beta\beta$ 被观测到，就一定说明质量起源是轻 Majorana 中微子交换**：按 Schechter-Valle（黑箱）定理，$0\nu\beta\beta$ 的观测确实逻辑上保证中微子具有非零 Majorana 质量项（至少在四圈诱导），但主导衰变速率的机制完全可能是短距离重粒子（如左右对称模型的 $W_R$ 或 R-宇称破缺超对称）。

#### 经典教材与综述锚点
- Giunti & Kim, *Fundamentals of Neutrino Physics and Astrophysics*, Ch. 6 & 14
- Mohapatra & Pal, *Massive Neutrinos in Physics and Astrophysics*
- Dolinski, Poon & Rodejohann, *Neutrinoless Double-Beta Decay: Status and Prospects*, Annu. Rev. Nucl. Part. Sci. 69 (2019)
- Davidson, Nardi & Nir, *Leptogenesis*, Physics Reports 466 (2008)

---

### EW2.7 带电轻子味破坏（cLFV）与味对称性模型
- **分层**：`[分支拓展]` | **前置依赖**：`QCD3.7`, `EW1.6`, `EW2.1`, `EW2.2`, `EW2.4`, `EW2.5`, `EW2.6` | **解锁下游**：`EW3.2`, `EW3.3`, `EW4.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 为什么 cLFV 是最干净的 BSM 探针之一：在仅加入轻中微子质量的标准模型中，由于极致的轻子 GIM 压低，$\text{BR}(\mu \to e\gamma) \propto (\Delta m_\nu^2 / m_W^2)^2 \lesssim 10^{-54}$，任何实验观测都将是无可辩驳的新物理
- 核心低能 cLFV 黄金渠道与互补性：
  - $\mu \to e\gamma$（MEG II，纯偶极算符探针）
  - $\mu \to 3e$（Mu3e，同时敏感偶极与四轻子接触算符，偶极主导时 $\frac{\text{BR}(\mu\to 3e)}{\text{BR}(\mu\to e\gamma)} \approx \frac{\alpha}{3\pi}(\ln\frac{m_\mu^2}{m_e^2} - \frac{11}{4}) \approx 6 \times 10^{-3}$）
  - 原子核中 $\mu \to e$ 相干转换（Mu2e, COMET，敏感偶极与夸克-轻子标量/矢量接触算符，改变靶核 $Z$ 可鉴别算符结构）
  - $\tau$ 轻子 cLFV（$\tau \to \mu\gamma, \tau \to 3\mu$，Belle II）与希格斯味破坏衰变 $h \to \tau\mu$
- 味问题（New Physics Flavor Problem）与最小味破坏（MFV, Minimal Flavor Violation）：要求新物理的味破缺仅由标准模型 Yukawa 矩阵 $Y_u, Y_d$（作为 $SU(3)_Q \times SU(3)_u \times SU(3)_d$ 的 Spurions）提供，从而自然压低 TeV 标度新物理的 FCNC 贡献；轻子部门 MLFV 的推广与 Seesaw 歧义
- 解释费米子质量与混合层级的味对称性模型：Froggatt-Nielsen 机制（水平 $U(1)_{\text{FN}}$ 与 Flavon 场幂次 $\epsilon = \langle\phi\rangle/M$ 解释夸克质量与 CKM 层级）、离散非阿贝尔味对称性（如 $A_4, S_4$ 用于中微子大混合角与 Tri-Bimaximal 基准的偏离）

#### 硬核自检判据
- **L2 判据**：能清晰比较 $\mu \to e\gamma$、$\mu \to 3e$ 与 $\mu N \to e N$ 分别探测 SMEFT/LEFT 中的哪些算符组合，并说出为何如果偶极算符主导，三者存在近似固定的分支比关系，而一旦四费米子算符主导则 $\mu \to 3e$ 和 $\mu \to e$ 转换可远超偶极预期。
- **L3 判据**：在偶极算符主导近似下，通过虚光子劈裂估算 $\text{BR}(\mu \to 3e)/\text{BR}(\mu \to e\gamma) \approx 6\times 10^{-3}$；在 MFV 框架下对 $Y_u, Y_d$ 赋予 $U(3)^3$ 变换规则，写出领头阶 $\Delta F = 2$ 与 $b \to s\gamma$ 有效算符的 Spurion 组合，并验证为何 $y_t \approx 1$ 使得顶夸克相关味跃迁在 MFV 下被选中。
- **L4 判据**：能在具体紫外模型（如带软破缺 Slepton 质量矩阵的 MSSM、TeV 标度 Type-I/II/III Seesaw 或复合希格斯部分复合模型）中利用 RGE 跑动与单圈匹配联合计算 cLFV 率与 $(g-2)_\mu$、eEDM 的关联边界。

#### 常见“伪懂陷阱”
1. **认为“既然中微子已经振荡破坏了轻子味，标准模型里的 $\mu \to e\gamma$ 应该很容易测到”**：中微子质量相对 $m_W$ 极小，GIM 机制使圈振幅被 $\sum_i U_{\mu i}^* U_{ei} (m_{\nu_i}^2 / m_W^2) \sim 10^{-25}$ 压低，平方后衰变率落到 $10^{-54}$ 量级，实验上完全不可见；任何可测 cLFV 必然源于重粒子在电弱/TeV 标度上的直接味混合。
2. **把 MFV 误当成具体的紫外动力学理论**：MFV 是一种有效的对称性组织原则（EFT Spurion 展开），它本身不解释为何标准模型 Yukawa 矩阵具有巨大的质量层级，而只是设定了一个能将 TeV 新物理从味物理红线中解救出来的基准假设。

#### 经典教材与综述锚点
- Calibbi & Signorelli, *Charged Lepton Flavour Violation: An Experimental and Theoretical Introduction*, Riv. Nuovo Cim. 41 (2018)
- D'Ambrosio, Giudice, Isidori & Strumia, *Minimal Flavour Violation: An Effective Field Theory Approach*, Nucl. Phys. B 645 (2002)
- Froggatt & Nielsen, *Hierarchy of Quark Masses, Cabibbo Angles and CP Violation*, Nucl. Phys. B 147 (1979)
- Altarelli & Feruglio, *Discrete Flavor Symmetries and Models of Neutrino Mixing*, Rev. Mod. Phys. 82 (2010)
