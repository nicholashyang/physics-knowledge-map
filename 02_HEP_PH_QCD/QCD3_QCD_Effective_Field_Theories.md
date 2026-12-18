---
module: "QCD3"
domain: "02_HEP_PH_QCD"
title: QCD 有效场论体系
node_count: 7
core_count: 4
branch_count: 2
interface_count: 1
tags:
  - hep-ph
  - qcd
  - eft
  - scet
---

# QCD3 · QCD 有效场论体系（QCD Effective Field Theories）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

多能标问题是 QCD 唯象的核心难点：从 $\Lambda_{\text{QCD}}$、$m_\pi$、$m_c, m_b, m_t$ 到 $p_T, m_J, Q$。有效场论（EFT）通过“**能标分离 + 幂次计数 + 匹配与跑动**”，将原本纠缠的动力学和大对数分解为系统可控的积木。

---

## 模块内部依赖图

```mermaid
flowchart LR
    QCD3_1["QCD3.1 有效场论通用范式"]
    QCD3_2["QCD3.2 手征微扰理论 ChPT"]
    QCD3_3["QCD3.3 重夸克有效理论 HQET"]
    QCD3_4["QCD3.4 非相对论 QCD NRQCD"]
    QCD3_5["QCD3.5 软共线有效理论 SCET 基础"]
    QCD3_6["QCD3.6 SCET 因子化与重求和"]
    QCD3_7["QCD3.7 味物理与 SMEFT 接口"]

    QCD3_1 --> QCD3_2
    QCD3_1 --> QCD3_3
    QCD3_1 --> QCD3_4
    QCD3_1 --> QCD3_5
    QCD3_1 --> QCD3_7
    QCD3_3 --> QCD3_4
    QCD3_3 --> QCD3_7
    QCD3_5 --> QCD3_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **QCD3.1** | 有效场论通用范式 | `[核心必通]` | `F1.4`, `F1.6`, `F3.5` | `QCD3.2`, `QCD3.3`, `QCD3.4`, `QCD3.5`, `QCD3.7`, `QCD6.2`, `QCD7.2`, `EW2.2`, `EW2.6`, `EW3.1`, `EW3.7`, `EW5.4`, `TH2.7`, `TH4.4`, `COS1.7`, `COS2.6`, `COS2.7`, `COS3.3`, `COS4.2` | 待测 | L3 |
| **QCD3.2** | 手征微扰理论（ChPT） | `[核心必通]` | `F1.7`, `QCD3.1`, `QCD8.2`, `QCD8.5` | `QCD4.3`, `QCD4.4`, `QCD4.6`, `QCD7.2`, `EW1.6`, `EW2.3`, `EW3.3`, `EW3.4`, `EW4.3`, `COS3.2`, `COS3.3` | 待测 | L3 |
| **QCD3.3** | 重夸克有效理论（HQET） | `[核心必通]` | `QCD3.1`, `EW2.1` | `QCD3.4`, `QCD3.7`, `QCD4.1`, `QCD4.3`, `QCD4.4`, `QCD4.6`, `QCD6.5`, `EW1.7`, `EW2.4`, `EW4.7` | 待测 | L3 |
| **QCD3.4** | 非相对论 QCD（NRQCD / pNRQCD） | `[分支拓展]` | `QCD3.1`, `QCD3.3` | `QCD4.3` | 待测 | L2 |
| **QCD3.5** | 软共线有效理论（SCET）基础 | `[核心必通]` | `F1.3`, `QCD1.6`, `QCD3.1` | `QCD3.6`, `QCD4.6`, `QCD6.2`, `EW1.5` | 待测 | L3 |
| **QCD3.6** | SCET 因子化与重求和实战 | `[分支拓展]` | `QCD1.1`, `QCD1.5`, `QCD1.6`, `QCD1.7`, `QCD3.5` | `QCD4.1`, `QCD4.2`, `QCD6.1`, `QCD6.2`, `QCD6.5` | 待测 | L2 |
| **QCD3.7** | 味物理与 BSM 有效场论接口（LEFT / SMEFT） | `[跨界接口]` | `QCD3.1`, `QCD3.3`, `EW2.1` | `QCD5.1`, `EW2.2`, `EW2.4`, `EW2.7`, `EW3.7`, `EW4.3`, `EW4.7`, `EW5.4`, `COS3.3` | 待测 | L2 |

---

## 节点详细档案

### QCD3.1 有效场论通用范式
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `F1.6`, `F3.5` | **解锁下游**：`QCD3.2`, `QCD3.3`, `QCD3.4`, `QCD3.5`, `QCD3.7`, `QCD6.2`, `QCD7.2`, `EW2.2`, `EW2.6`, `EW3.1`, `EW3.7`, `EW5.4`, `TH2.7`, `TH4.4`, `COS1.7`, `COS2.6`, `COS2.7`, `COS3.3`, `COS4.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Top-down vs Bottom-up EFT、对称性与自由度选择
- Power Counting（幂次计数）：物理动量展开 $\delta \sim p/M$ 与算符维数整理
- 区域展开法（Method of Regions, Beneke-Smirnov）：在 DimReg 中拆解硬区（Hard）与软/共线区（Soft/Collinear），全理论红外发散自动转为 EFT 紫外发散的机制
- 匹配与跑动（Matching & RGE Running）：固定阶 Matching 抽取 Wilson 系数 $\to$ RGE 跑动重求和 $\ln(M/\mu)$
- 退耦定理（Appelquist-Carazzone）、运动方程（EOM）与场重定义消除冗余算符

#### 硬核自检判据
- **L2 判据**：能讲清为什么在 DimReg 下做匹配时，只要分别计算全理论与 EFT 在同一红外态上的振幅，EFT 里的“无标度圈图 = 0”机制就会让全理论的 $1/\epsilon_{\text{IR}}$ 自动转变成匹配系数里的有限对数，并使 EFT 自身产生新的 $1/\epsilon_{\text{UV}}$ 极点。
- **L3 判据**：用 Method of Regions 拆解一个简单单圈大质量顶点/Box 积分（含高标度 $M$ 与低标度 $m$），显式验证硬区 + 软区精确重构全理论积分到给定展开阶；演示如何利用 EOM 消去表面存在的冗余算符（但记得树图匹配后在圈图中 EOM 算符只在接触项起作用）。
- **L4 判据**：能构造新物理/QCD 多能标问题的完备无冗余算符基（借助 Hilbert series / Green's basis $\to$ Physical basis 约化），并实现两圈跨阈值匹配。

#### 常见“伪懂陷阱”
1. **在“先于积分做匹配”时用硬截断（Cutoff）代替 DimReg 导致幂次计数破坏**：用硬截断正规化时，重粒子圈会引入正比于 $\Lambda_{\text{cutoff}}^2$ 的假贡献，彻底打乱 EFT 幂次计数；DimReg 是保持清晰幂次计数的黄金标准。
2. **用 EOM 简化拉氏量后，忘记在壳外格林函数匹配（Off-shell matching）时 EOM 消失算符的接触项影响**：树图匹配或单圈计算前若直接用 EOM 扔掉算符，而后续仍采用离壳（off-shell）Green 函数做匹配，会遗漏高维接触项！

#### 经典教材与综述锚点
- Manohar, *Introduction to Effective Field Theories* (Les Houches Lectures)
- Georgi, *Effective Field Theory* (Annual Review)
- Beneke & Smirnov, *Asymptotic expansion of Feynman integrals near threshold*

---

### QCD3.2 手征微扰理论（ChPT）
- **分层**：`[核心必通]` | **前置依赖**：`F1.7`, `QCD3.1`, `QCD8.2`, `QCD8.5` | **解锁下游**：`QCD4.3`, `QCD4.4`, `QCD4.6`, `QCD7.2`, `EW1.6`, `EW2.3`, `EW3.3`, `EW3.4`, `EW4.3`, `COS3.2`, `COS3.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 轻夸克 QCD 手征对称性 $SU(N_f)_L \times SU(N_f)_R \to SU(N_f)_V$ 自发破缺与赝 Goldstone 玻色子（$\pi, K, \eta$）
- 非线性实现（CCWZ 构造：$U = \exp(i\Phi/F_0)$）、外流源（$v_\mu, a_\mu, s, p$）与手征协变导数
- Weinberg 幂次计数法则：$D = 2 + 2L + \sum_n (n-2) N_n$（圈图对应高动量压低）
- 领头阶 $\mathcal{O}(p^2)$ 拉氏量、Gell-Mann–Oakes–Renner (GMOR) 关系 $M_\pi^2 F_\pi^2 = -(m_u + m_d)\langle \bar{q}q \rangle$
- 次领头阶 $\mathcal{O}(p^4)$ Gasser-Leutwyler 低能常数（LECs $L_i$）、手征对数 $\sim M_\pi^2 \ln(M_\pi^2/\mu^2)$
- 重子 ChPT 困境（重子质量 $M_B \sim \Lambda_\chi$ 破坏纯导数展开）及 Heavy Baryon / EOMS 方案

#### 硬核自检判据
- **L2 判据**：能读懂含 $U(x)$ 矩阵的 ChPT 论文，解释为何 $\pi\pi$ 低能散射振幅随动量平方趋于零（Adler zero），以及为何圈图产生的紫外发散可被 $\mathcal{O}(p^4)$ 的 LECs $L_i$ 完全吸收。
- **L3 判据**：从 $\mathcal{O}(p^2)$ ChPT 拉氏量手推出 $\pi\pi \to \pi\pi$ 树图散射振幅（Weinberg 低能定理与 $s$-波散射长度）以及 GMOR 关系；计算单圈介子圈对 $F_\pi$ 或 $M_\pi^2$ 的手征对数修正结构。
- **L4 判据**：能把 ChPT 与电磁相互作用/共振态理论（Resonance Chiral Theory）或重味介子（Heavy Meson ChPT）结合，做强子形状因子或格点数据手征外推分析。

#### 常见“伪懂陷阱”
1. **认为“ChPT 只是关于 $M_\pi$ 的微扰展开，展开阶数越高越不受限制”**：ChPT 的真实展开参数是 $(p/\Lambda_\chi)^2$ 与 $(M_K/\Lambda_\chi)^2$（$\Lambda_\chi \approx 4\pi F_\pi \approx 1.2\text{ GeV}$）；在 $SU(3)$ ChPT 中 $M_K \approx 495\text{ MeV}$ 已不算很小，且在 $\rho(770)$ 共振态附近纯 ChPT 直接失效。
2. **忽略 DimReg 与重子质量的耦合问题**：在协变重子 ChPT 中若直接用常规 $\overline{\text{MS}}$，重子内线质量 $M_B$ 会在圈图中产生正比于 $M_B^2 / \Lambda_\chi^2 \sim \mathcal{O}(1)$ 的幂次计数破坏项，必须通过重粒子投影（HBChPT）或 Extended On-Mass-Shell (EOMS) 减除。

#### 经典教材与综述锚点
- Scherer & Schindler, *A Primer for Chiral Perturbation Theory*
- Gasser & Leutwyler (1984, 1985) (Annals Phys. & Nucl. Phys. B 原典)
- Weinberg, Vol. 2, Ch. 19

---

### QCD3.3 重夸克有效理论（HQET）
- **分层**：`[核心必通]` | **前置依赖**：`QCD3.1`, `EW2.1` | **解锁下游**：`QCD3.4`, `QCD3.7`, `QCD4.1`, `QCD4.3`, `QCD4.4`, `QCD4.6`, `QCD6.5`, `EW1.7`, `EW2.4`, `EW4.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 物理尺度分离：$\Lambda_{\text{QCD}} \ll m_Q$（如 $m_c, m_b$），重夸克速度 $v^\mu$（$v^2=1$）守恒与“棕色软泥（Brown muck）”图像
- 重夸克场分解：$h_v(x) = e^{i m_Q v\cdot x} P_+ Q(x)$（$P_+ = \frac{1+\not{v}}{2}$），树图积掉反夸克/小分量得到 HQET 拉氏量 $\mathcal{L}_{\text{HQET}} = \bar{h}_v (iv\cdot D) h_v + \frac{1}{2m_Q}\bar{h}_v (i D_\perp)^2 h_v + \frac{g_s}{4m_Q}\bar{h}_v \sigma_{\mu\nu}G^{\mu\nu} h_v + \dots$
- 重夸克自旋-味对称性（Spin-Flavor Symmetry, $SU(2N_h)$）：解释 $B^*-B$ 超精细劈裂 $\propto 1/m_b$ 压低
- 弱衰变形状因子简化：Isgur-Wise 函数 $\xi(v\cdot v')$ 与 Luke 定理（零反冲点 $v=v'$ 处 $\mathcal{O}(1/m_Q)$ 修正消失）
- 重强子（Heavy Quark Expansion, HQE）在包含衰变宽度与 $|V_{cb}|, |V_{ub}|$ 精密提取中的应用

#### 硬核自检判据
- **L2 判据**：能讲清为什么 $B \to D^* \ell \nu$ 在零反冲点（$w = v\cdot v' = 1$）提取 $|V_{cb}|$ 比 $B \to D \ell \nu$ 精度高得多（Luke 定理保护 vs 螺旋度压低），以及 HQET 为什么不能直接用来描述含两个重夸克的 $J/\psi$ 或 $\Upsilon$ 束缚态。
- **L3 判据**：从全 QCD 重夸克作用量用运动方程或路径积分积掉小分量 $H_v$，严格推导出 $\mathcal{O}(1/m_Q)$ 的动能项 $\mathcal{O}_{\text{kin}}$ 与色磁矩项 $\mathcal{O}_{\text{mag}}$；算出 HQET 重夸克自能单圈紫外发散并理解 Wilson 系数 $C_{\text{mag}}(\mu)$ 的跑动，验证 $C_{\text{kin}} = 1$（由重参数化不变性 RPI 保护）。
- **L4 判据**：能运用 HQE（OPE 在 $1/m_b$ 展开）处理包容半轻衰变 $B \to X_c \ell \nu$ 的 $\mu_\pi^2, \mu_G^2, \rho_D^3$ 矩提取，并结合短距离质量方案消除极点质量 Renormalon。

#### 常见“伪懂陷阱”
1. **认为“重夸克对称性只是重质量极限下的近似，因此 $1/m_Q$ 修正的系数也是普适的”**：动能项破坏味对称性但保持自旋对称性，而色磁矩项同时破坏自旋与味对称性且有非平庸的短距离反常维度（$C_{\text{mag}}(\mu) \neq 1$）。
2. **用 HQET 算重夸克偶素（$c\bar{c}, b\bar{b}$）**：在双夸克束缚态里，夸克与反夸克以相对速度 $v \sim \alpha_s \ll 1$ 运动，动能 $m_Q v^2$ 与势能 $\sim \alpha_s/r$ 同一量级，把动能项当微扰扔进 $1/m_Q$ 会出现不可抵消的库仑奇点（Pinch singularity），必须改用 NRQCD。

#### 经典教材与综述锚点
- Manohar & Wise, *Heavy Quark Physics*
- Neubert, *Heavy quark symmetry* (Physics Reports)

---

### QCD3.4 非相对论 QCD（NRQCD / pNRQCD）
- **分层**：`[分支拓展]` | **前置依赖**：`QCD3.1`, `QCD3.3` | **解锁下游**：`QCD4.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 多能标层次：$m_Q \gg m_Q v \text{ (Soft)} \gg m_Q v^2 \text{ (Ultrasoft)}$，展开参数为相对速度 $v$（$v_c^2 \approx 0.3, v_b^2 \approx 0.1$）
- Bodwin-Braaten-Lepage (BBL) NRQCD 因子化框架：重夸克偶素（$J/\psi, \Upsilon, B_c$）产生与衰变的短距离系数 $d\hat{\sigma}$ 与长距离矩阵元（LDMEs $\langle \mathcal{O}^H({}^{2S+1}L_J^{[1,8]}) \rangle$）
- 色八重态机制（Color-Octet Mechanism, COM）与解决 $P$-波衰变红外发散、高 $p_T$ 强子产生难题
- 势能非相对论 QCD（pNRQCD）：积掉 Soft 模式（$m_Q v$）得到色单态/八重态波函数与静态 QCD 势 $V_s(r) = -C_F \frac{\alpha_s}{r} + \dots$，以及 Ultrasoft 胶子的多极展开

#### 硬核自检判据
- **L2 判据**：能讲清为什么在早期单态模型（CSM）里计算 $\chi_{cJ} \to \text{light hadrons}$ 出现无法抵消的红外发散，而引入 NRQCD 色八重态 $^3S_1^{[8]}$ 后发散被吸收进相应的长距离矩阵元中；能区分 Soft 与 Ultrasoft 胶子的动量标度 $(mv, mv)$ vs $(mv^2, mv^2)$。
- **L3 判据**：用 NRQCD 速度标度规则（Velocity scaling rules）估计 $^3S_1^{[1]}$ 与 $^3S_1^{[8]}, ^1S_0^{[8]}, ^3P_J^{[8]}$ LDMEs 的相对 $v$ 幂次；从 $Q\bar{Q}$ 单圈门槛区阈值（Threshold）计算展示区域展开中 Hard, Soft, Potential, Ultrasoft 四个动量区域的分离。
- **L4 判据**：能在对撞机高 $p_T$ 夸克偶素产生中区分 NRQCD 短距离过程与碎裂函数（Fragmentation function）因子化，并评估 LDMEs 在强子产生与极化问题上的普适性张力。

#### 常见“伪懂陷阱”
1. **将 $v$-scaling 当成精确的等级制度而忽视实验上的微扰/运动学压低竞争**：某些高 $v$-幂次的八重态通道（如 $^1S_0^{[8]}$）在 $gg \to Q\bar{Q}$ 产生中具有远大于单态道的短距离硬截面（$p_T$ 行为更平缓，$1/p_T^4$ vs $1/p_T^8$），从而在唯象上反超领头 $v$ 项。
2. **忽略 Threshold 处 Coulomb 奇点的重求和**：靠近 $2m_Q$ 阈值时 $(\alpha_s/v)^n$ 全部是 $\mathcal{O}(1)$ 量级，必须通过 pNRQCD 解 Schrödinger 方程（格林函数）将其全阶重求和。

#### 经典教材与综述锚点
- Bodwin, Braaten, Lepage, *Rigorous QCD analysis of inclusive annihilation and production of heavy quarkonium* (PRD)
- Brambilla, Pineda, Soto, Vairo, *Effective Field Theories for Heavy Quarkonium* (RMP)

---

### QCD3.5 软共线有效理论（SCET）基础
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `QCD1.6`, `QCD3.1` | **解锁下游**：`QCD3.6`, `QCD4.6`, `QCD6.2`, `EW1.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 光锥坐标分解 $p^\mu = (n\cdot p, \bar{n}\cdot p, p_\perp) = (p^+, p^-, p_\perp)$ 与光锥标度幂次 $\lambda \ll 1$
- 动量模式识别（Method of Regions）：Hard $(1, 1, 1)$、$n$-Collinear $(\lambda^2, 1, \lambda)$、Soft $(\lambda, \lambda, \lambda)$、Ultrasoft $(\lambda^2, \lambda^2, \lambda^2)$
- $\text{SCET}_{\text{I}}$（包含 Ultrasoft，典型于 Thrust, DIS $x\to 1$, $B\to X_s\gamma$）vs $\text{SCET}_{\text{II}}$（Collinear 与 Soft 具有相同虚度 $\lambda^2 Q^2$，典型于 $q_T$ 分布与 TMD）
- 多极展开（Multipole Expansion）与标签形式（Label formalism: $\xi_{n,p}$）：共线场、软场、Collinear Wilson 线 $W_n$、Soft Wilson 线 $S_n$
- Decoupling 变换（Bauer-Pirjol-Stewart 场重定义）：在领头幂次（LP）拉氏量中完全解耦 Ultrasoft 胶子与 Collinear 夸克/胶子
- 重参数化不变性（Reparameterization Invariance, RPI-I/II/III）对算符与反常维度的约束

#### 硬核自检判据
- **L2 判据**：能立刻判断给定观测量属于 $\text{SCET}_{\text{I}}$ 还是 $\text{SCET}_{\text{II}}$（例如比较 Thrust $\tau$ 和 Drell-Yan $q_T$ 各自的软模虚度与共线模虚度的标度关系），并解释共线 Wilson 线 $W_n$ 和软 Wilson 线 $S_n$ 各自的规范变换性质。
- **L3 判据**：从全 QCD 夸克作用量出发，投影出大分量 $\xi_n = \frac{\not{n}\not{\bar{n}}}{4}\psi$ 并积掉小分量，独立推导 SCET 领头阶共线夸克作用量；执行 BPS 场重定义 $\xi_n^{(0)} \to Y_n^\dagger \xi_n$ 并验证在 $\mathcal{L}^{(0)}$ 中软胶子解耦，将所有软相互作用移入硬散射流算符中。
- **L4 判据**：能正确处理次领头幂次（Subleading power, NLP）SCET 算符与拉氏量 $\mathcal{L}^{(1)}, \mathcal{L}^{(2)}$（包含软夸克发射与共线-软耦合），并检验 RPI 不变性关系。

#### 常见“伪懂陷阱”
1. **在做 SCET 圈图积分时漏掉“Zero-bin Subtraction”（零区间减除）**：在 Label 形式中对共线大动量求和/积分时，如果包含 $p^- \to 0$ 区域就会和 Soft/Ultrasoft 模式发生双计数（Double counting），在 $\text{SCET}_{\text{II}}$ 中如果不做 Zero-bin 甚至会直接算错紫外极点！
2. **混淆“软发散已通过 BPS 变换从拉氏量中消除”与“物理截面上没有软辐射效应”**：软胶子只是不再与共线部分子发生动量交换级别的耦合，但它们全部聚集在硬流顶点的 Wilson 线 $Y_n$ 乘积上，并在测量函数（Measurement function）作用下形成关键的 Soft Function！

#### 经典教材与综述锚点
- Becher, Broggio, Ferroglia, *Introduction to Soft-Collinear Effective Theory* (Springer Lecture Notes)
- Bauer, Fleming, Pirjol, Stewart (SCET 奠基系列论文)
- Stewart, *Effective Field Theory II: SCET* (MIT OCW 讲义)

---

### QCD3.6 SCET 因子化与重求和实战
- **分层**：`[分支拓展]` | **前置依赖**：`QCD1.1`, `QCD1.5`, `QCD1.6`, `QCD1.7`, `QCD3.5` | **解锁下游**：`QCD4.1`, `QCD4.2`, `QCD6.1`, `QCD6.2`, `QCD6.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 典型 SCET 因子化定理结构：$\frac{d\sigma}{d\tau} = H(Q, \mu) \cdot [J_n \otimes J_{\bar{n}} \otimes S](\tau, \mu)$（或强子对撞机的 Beam Functions $B_i(x, \dots)$）
- 标准成分函数物理意义与单/两圈算符计算：Hard Function $H$、Jet Function $J$（含 Inclusive/Groomed）、Beam Function $B$（与 PDF 的 OPE 匹配 $B = \mathcal{I} \otimes f$）、Soft Function $S$
- RGE 重求和机制：各自选在自然能标 $\mu_H \sim Q$, $\mu_J \sim Q\sqrt{\tau}$, $\mu_S \sim Q\tau$ 计算，再通过 RGE 演化到公共标度 $\mu$ 自动生成 Sudakov 对数
- $\text{SCET}_{\text{II}}$ 中的快度重整化群（Rapidity RG / $\nu$-evolution，Chiu-Jain-Neill-Rothstein 方案）或 Collinear Anomaly（Becher-Neubert）处理快度发散与 $\ln(Q/q_T)$
- Profile Functions（轮廓函数）：平滑衔接重求和峰区、过渡区与固定阶尾部区，并维持规范/标度不变性

#### 硬核自检判据
- **L2 判据**：能读懂任意一篇用 SCET 做 NLL/NNLL/N$^3$LL 重求和的论文：一眼看穿各个函数（$H, B, J, S$）的自然能标、对数计数表（$\Gamma_{\text{cusp}}, \gamma_H, \gamma_J, \gamma_S$ 所需圈数）以及自洽性条件 $\gamma_H + 2\gamma_J + \gamma_S = 0$。
- **L3 判据**：手算 $e^+e^-$ Thrust 的单圈 Soft Function（含在 $\overline{\text{MS}}$ 下提取反常维度 $\gamma_S^{(0)}$ 和常数项），写出对应的 RGE 方程并在给定 $\Gamma_{\text{cusp}}, \gamma$ 阶数下解出显式重求和演化核 $U(\mu_S, \mu)$。
- **L4 判据**：能从零为新设计的喷注或对撞机观测量建立 SCET 因子化定理（或发现其为何不可因子化，如 Glauber 效应或 NGLs），推导其单圈成分函数并实现 NLL'/NNLL+NNLO 数值程序。

#### 常见“伪懂陷阱”
1. **在 $\text{SCET}_{\text{II}}$ 中尝试只用普通 $\mu$-RGE 重求和全部大对数**：在 $\text{SCET}_{\text{II}}$ 中，Jet/Beam 与 Soft 具有相同的虚度标度 $\mu \sim q_T$，单靠改变 $\mu$ 永远无法演化出关于能标比 $\ln(Q/q_T)$ 的快度对数，必须引入快度标度 $\nu$ 或 Collinear Anomaly 因子。
2. **忽略 Profile 函数转折点斜率对不确定度估计的干扰**：在尾部区域（$\tau \to 1/3$）如果不让 $\mu_J, \mu_S \to \mu_H$ 平滑汇合，重求和曲线和固定阶曲线在匹配时会产生人为的拐点或双计数偏差。

#### 经典教材与综述锚点
- Becher, Broggio, Ferroglia, *Introduction to Soft-Collinear Effective Theory*, Ch. 4–8
- Chiu, Jain, Neill, Rothstein, *A Formalism for the Systematic Treatment of Rapidity Logarithms in Quantum Field Theory*
- Becher & Neubert, *Drell-Yan production at small $q_T$, transverse parton distributions and the collinear anomaly*

---

### QCD3.7 味物理与 BSM 有效场论接口（LEFT / SMEFT）
- **分层**：`[跨界接口]` | **前置依赖**：`QCD3.1`, `QCD3.3`, `EW2.1` | **解锁下游**：`QCD5.1`, `EW2.2`, `EW2.4`, `EW2.7`, `EW3.7`, `EW4.3`, `EW4.7`, `EW5.4`, `COS3.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 弱有效理论（Weak Effective Theory / Low-Energy EFT, LEFT）：积掉 $W, Z, H, t$ 后的四费米子算符（$\Delta F = 1, 2$ 的 $Q_1, Q_2$、QCD 企鹅算符 $Q_{3\dots 6}$、磁偶极矩 $Q_{7\gamma}, Q_{8g}$）
- QCD 短距离修正与算符混合（Anomalous Dimension Matrix $\gamma_{ij}$）：从 $\mu \sim M_W$ 跑到 $\mu \sim m_b$（或 $1\text{ GeV}$）对 $K, B, D$ 介子衰变及混合的 $\mathcal{O}(1)$ 增强/压低效应
- 标准模型有效场论（SMEFT）：高维算符（如 6 维 $O_{HG}, O_G, O_{tG}, O_{qqqq}$）在 LHC 高能强子过程下的 QCD 辐射修正、与色偶极矩和 NLO 自动化接口（如 SMEFT@NLO）
- 消逝算符（Evanescent Operators）与 Fierz 重排在两圈 QCD 跑动中的处理

#### 硬核自检判据
- **L2 判据**：能读懂味物理综述中经典的四费米子弱衰变算符基及 Wilson 系数 $C_1(\mu), C_2(\mu)$ 的 QCD 跑动表；理解在 SMEFT 拟合中为何包含 NLO QCD 修正不仅改整体 $K$-factor，还会改变不同算符之间的干涉和分布形状。
- **L3 判据**：手算 $\Delta F = 1$ 流-流算符 $(Q_1, Q_2)$ 基底下的单圈 QCD 混合反常维度矩阵 $\gamma^{(0)}$，对角化至 $Q_\pm$ 本征算符并求得跑动表达式 $C_\pm(\mu_b)$。
- **L4 判据**：能在两圈水平下处理非物理 Evanescent operators 引起的方案变换，或在 MadGraph/UFO 框架中验证某 SMEFT 算符的 NLO QCD UV 抵消项与 $R_2$ 规则。

#### 常见“伪懂陷阱”
1. **将低能树图 Fierz 恒等式直接用在 $d=4-2\epsilon$ 维单圈计算中**：4 维 Fierz 恒等式在 $d$ 维不成立，直接替换会丢掉 Evanescent operators 的有限贡献，必须作为反常维度和有限矩阵元配对的一部分系统消除。
2. **在 SMEFT 唯象中忽略“高能截面增长破坏 EFT 有效性”（$\hat{s} > \Lambda^2$）**：即使计算了精美的 NLO QCD，如果不限制相空间或检查平方项 $|c_6/\Lambda^2|^2$ 与 8 维干涉项的量级对比，所得限制依然失去意义。

#### 经典教材与综述锚点
- Buras, *Gauge Theory of Weak Decays*
- Buchalla, Buras, Lautenbacher, *Weak decays beyond leading logarithms* (RMP)
- Brivio & Trott, *The Standard Model as an Effective Field Theory* (Physics Reports)
