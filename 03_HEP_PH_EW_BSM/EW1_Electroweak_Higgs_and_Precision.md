---
module: "EW1"
domain: "03_HEP_PH_EW_BSM"
title: 电弱规范理论、希格斯物理与精密检验
node_count: 7
core_count: 4
branch_count: 2
interface_count: 1
tags:
  - hep-ph
  - electroweak
  - higgs
  - ewpo
  - precision
---

# EW1 · 电弱规范理论、希格斯物理与精密检验（Electroweak, Higgs & Precision）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构建标准模型电弱部门（Electroweak Sector）的完整理论与精密唯象骨架：从 $SU(2)_L \times U(1)_Y$ 手征规范结构与自发对称性破缺出发，向下贯穿 LHC 希格斯精密测量、$Z$-pole 与 $m_W$ 辐射修正，以及高能电弱 Sudakov 对数、轻子反常磁矩与顶夸克唯象接口。此处若对规范固定、重整化方案（On-Shell vs $\overline{\text{MS}}$）或 Custodial 对称性破缺来源存在“伪懂”，会在后续 SMEFT 拟合与 BSM 模型构建中产生系统性误判。

---

## 模块内部依赖图

```mermaid
flowchart LR
    EW1_1["EW1.1 GWS 电弱规范理论与手征结构"]
    EW1_2["EW1.2 自发对称性破缺与 Higgs 机制"]
    EW1_3["EW1.3 Higgs 物理与对撞机精密测量"]
    EW1_4["EW1.4 电弱精密观测量与辐射修正"]
    EW1_5["EW1.5 规范玻色子散射与高能电弱辐射"]
    EW1_6["EW1.6 轻子精密磁矩与低能电弱检验"]
    EW1_7["EW1.7 顶夸克与重电弱粒子唯象接口"]

    EW1_1 --> EW1_2
    EW1_1 --> EW1_4
    EW1_2 --> EW1_3
    EW1_2 --> EW1_4
    EW1_2 --> EW1_5
    EW1_3 --> EW1_5
    EW1_3 --> EW1_7
    EW1_4 --> EW1_6
    EW1_4 --> EW1_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **EW1.1** | Glashow-Weinberg-Salam 电弱规范理论与手征结构 | `[核心必通]` | `F1.1`, `F1.3`, `F1.7`, `F5.5`, `EW6.3`, `EW6.4`, `TH7.4` | `EW1.2`, `EW1.4`, `EW2.1`, `EW2.5`, `EW3.4`, `EW3.6` | 待测 | L3 |
| **EW1.2** | 自发对称性破缺与 Higgs 机制 | `[核心必通]` | `F1.3`, `F1.4`, `EW1.1` | `EW1.3`, `EW1.4`, `EW1.5`, `EW2.1`, `EW2.6`, `EW3.1`, `EW3.2`, `EW3.3`, `EW5.5` | 待测 | L3 |
| **EW1.3** | Higgs 物理与对撞机精密测量 | `[核心必通]` | `QCD1.4`, `QCD2.2`, `EW1.2`, `EW6.1`, `EW6.2`, `EW6.6` | `EW1.5`, `EW1.7`, `EW3.2`, `EW3.3`, `EW3.7`, `EW3.8`, `EW5.5` | 待测 | L3 |
| **EW1.4** | 电弱精密观测量与辐射修正 | `[核心必通]` | `F1.4`, `EW1.1`, `EW1.2`, `EW6.2` | `QCD6.7`, `EW1.6`, `EW1.7`, `EW3.1`, `EW3.3`, `EW3.7` | 待测 | L3 |
| **EW1.5** | 规范玻色子散射、电弱重求和与高能电弱辐射 | `[分支拓展]` | `QCD1.3`, `QCD1.6`, `QCD3.5`, `EW1.2`, `EW1.3` | `EW3.3`, `EW3.7`, `EW4.4` | 待测 | L2 |
| **EW1.6** | 轻子精密磁矩与低能电弱检验 | `[分支拓展]` | `F1.2`, `F1.4`, `QCD3.2`, `QCD8.3`, `EW1.4`, `EW6.4` | `EW2.7`, `EW3.2`, `EW3.5`, `EW4.4` | 待测 | L2 |
| **EW1.7** | 顶夸克与重电弱粒子唯象接口 | `[跨界接口]` | `F1.6`, `QCD1.4`, `QCD3.3`, `EW1.3`, `EW1.4` | `QCD6.5`, `EW2.2`, `EW3.1`, `EW3.2`, `EW3.8` | 待测 | L2 |

---

## 节点详细档案

### EW1.1 Glashow-Weinberg-Salam 电弱规范理论与手征结构
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F1.3`, `F1.7`, `F5.5`, `EW6.3`, `EW6.4`, `TH7.4` | **解锁下游**：`EW1.2`, `EW1.4`, `EW2.1`, `EW2.5`, `EW3.4`, `EW3.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- $SU(2)_L \times U(1)_Y$ 手征规范群与费米子量子数赋值（$Q_L, u_R, d_R, L_L, e_R$），Gell-Mann-Nishijima 关系 $Q = T_3 + Y$（注意 $Y$ 与 $Y/2$ 两种约定）
- 规范玻色子质量本征态旋转（Weinberg 角 $\theta_W$）：$W_\mu^\pm, Z_\mu, A_\mu$ 及带电流（$V-A$）与中性流（$g_V^f, g_A^f$）耦合结构
- 规范反常抵消条件：$[SU(3)_c]^2 U(1)_Y$、$[SU(2)_L]^2 U(1)_Y$、$[U(1)_Y]^3$、混合引力反常 $[\text{grav}]^2 U(1)_Y$ 及 Witten $SU(2)_L$ 全局反常（偶数个左手二重态）
- 希格斯势的全局 $SO(4) \cong SU(2)_L \times SU(2)_R \to SU(2)_V$ 破缺与 Custodial 对称性，解释树图 $\rho \equiv \frac{m_W^2}{m_Z^2 \cos^2\theta_W} = 1$ 及 $g' \neq 0$、$y_t \neq y_b$ 对 Custodial 对称性的显式破缺
- 电弱手征结构下的偶然对称性（Accidental Symmetries）：重子数 $B$、轻子数 $L_e, L_\mu, L_\tau$ 及 $B+L$ 的电弱瞬子/斯法勒龙（Sphaleron）反常破缺

#### 硬核自检判据
- **L2 判据**：能直接写出任意标准模型费米子的中性流耦合 $g_V^f = T_3^f - 2 Q_f s_W^2$ 与 $g_A^f = T_3^f$，并说明为何单代标准模型中若缺失顶夸克或任意一个色态就会破坏理论幺正性。
- **L3 判据**：合上教材独立验算单代标准模型的全部 5 类规范/混合引力反常（含 Witten 全局反常），证明在给定 $SU(3)_c \times SU(2)_L$ 表示下超荷赋值几乎唯一（直至整体归一化与右手微中子）；将希格斯二重态写成双二重态矩阵 $\Sigma = (\tilde{\Phi}, \Phi)$，显式展示 $SU(2)_L \times SU(2)_R$ 对称性及 $g'$ 与 Yukawa 劈裂如何破缺 Custodial 对称性。
- **L4 判据**：能分析扩展标量表示（如三重态 $\Delta$、二重态 2HDM）或手征新费米子家族对 $\rho$ 参数与规范反常的约束，并在含手征规范耦合的多圈计算中判别反常抵消与 $\gamma_5$ 方案的相互影响。

#### 常见“伪懂陷阱”
1. **认为电荷量子化完全是 $SU(2)_L \times U(1)_Y$ 规范反常的必然推论**：若不引入引力反常 $[\text{grav}]^2 U(1)_Y$ 或额外的 $B-L$ / GUT 约束，仅靠三项规范反常仍存在带自由连续参数的解（等价于给超荷叠加任意比例的 $B-L$）。
2. **把 Custodial 对称性误认为规范对称性或标准模型的精确对称性**：$SU(2)_V$ 仅是希格斯势与 $SU(2)_L$ 规范动能项在 $g' \to 0$、$y_u = y_d$ 极限下的近似整体对称性，它在单圈即被 $g'$ 与 $m_t^2 - m_b^2$ 破缺。

#### 经典教材与综述锚点
- Schwartz, *Quantum Field Theory and the Standard Model*, Ch. 29–30
- Peskin & Schroeder, *An Introduction to Quantum Field Theory*, Ch. 20
- Donoghue, Golowich & Holstein, *Dynamics of the Standard Model*, Ch. II

---

### EW1.2 自发对称性破缺与 Higgs 机制
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F1.4`, `EW1.1` | **解锁下游**：`EW1.3`, `EW1.4`, `EW1.5`, `EW2.1`, `EW2.6`, `EW3.1`, `EW3.2`, `EW3.3`, `EW5.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Brout-Englert-Higgs 机制：线性实现（SM Higgs 二重态）vs 非线性实现（EWChL / Callan-Coleman-Wess-Zumino 陪集构造）
- $R_\xi$ 规范固定函数 $F^a = \partial^\mu V_\mu^a - \xi_V m_V G^a$：消去规范-Goldstone 交叉项、鬼场质量项 $m_c^2 = \xi_V m_V^2$、Feynman 规范（$\xi=1$）、Landau 规范（$\xi=0$）与幺正规范（$\xi \to \infty$）的权衡
- Goldstone 玻色子等价定理（Equivalence Theorem）：高能极限 $E \gg m_W$ 下纵向规范玻色子振幅与对应 Goldstone 玻色子振幅的关系及辐射修正因子 $C_{\text{mod}}$
- 微扰幺正性边界（Lee-Quigg-Thacker 界）：$W_L^+ W_L^- \to W_L^+ W_L^-$ 的 $J=0$ 分波振幅 $|a_0| \le 1/2$ 导出 $m_h \lesssim 700\text{–}800\text{ GeV}$ 与无希格斯模型的强耦合标度 $\Lambda \sim 4\pi v/\sqrt{2} \approx 1.2\text{ TeV}$
- 有效势（Coleman-Weinberg 势）与标准模型电弱真空稳定性（Metastability）：两圈/三圈 RGE 跑动中 $\lambda(\mu)$ 在 $\mu \sim 10^{10}\text{–}10^{11}\text{ GeV}$ 变负对 $m_t, \alpha_s, m_h$ 的极端敏感性

#### 硬核自检判据
- **L2 判据**：能说明为何幺正规范适合树图快速估算却在圈图计算中极易引发表面不可重整的高能幂次发散，以及为何电弱真空在现行 $(m_h, m_t)$ 中心值下处于亚稳态（Metastable）而非绝对不稳定。
- **L3 判据**：从头写出 $SU(2)_L \times U(1)_Y$ 的 $R_\xi$ 规范固定拉氏量与鬼场拉氏量，导出 $W^\pm, Z, G^\pm, G^0$ 传播子并验证在树图 $f\bar{f} \to W^+W^-$ 中 $\xi$ 依赖精确抵消；独立计算 $W_L^+ W_L^- \to W_L^+ W_L^-$ 树图振幅，显式见证 $E^4$ 项由规范自耦合抵消、$E^2$ 项由希格斯交换抵消，并用等价定理复核高能极限下的常数值。
- **L4 判据**：能分析 Coleman-Weinberg 有效势的规范依赖性（Nielsen 恒等式），区分规范不变的物理观测量（如势能极值处的能量密度、隧穿反弹作用量 $S_E$）与规范依赖的场值 $\phi_{\text{min}}$。

#### 常见“伪懂陷阱”
1. **把“规范对称性自发破缺”字面理解为 Elitzur 定理的反例**：局域规范对称性是描述冗余而非真实物理对称性，按 Elitzur 定理不能严格自发破缺；物理上成立的是固定规范后的微扰描述与规范不变复合算符（Fröhlich-Morchio-Strocchi 机制）的谱对应。
2. **直接把等价定理用于任意 $s$ 或忽略非领头 $m_W/E$ 修正与重整化因子**：在单圈及以上，等价定理中 $W_L$ 与 $G$ 之间存在有限重整化因子（依赖重整化方案），直接令 $M(W_L) = M(G)$ 会丢掉关键的有限电弱修正。
3. **误以为 $\lambda(\mu) = 0$ 所在的标度就是真空衰变标度或新物理必然出现的硬阈值**：决定真空寿命的是四维欧氏反弹解（Bounce）对应的瞬子标度与隧穿率 $\Gamma/V \propto e^{-S_E}$，当隧穿时间远超宇宙年龄时标准模型在普朗克标度以下仍完全自洽。

#### 经典教材与综述锚点
- Schwartz, *Quantum Field Theory and the Standard Model*, Ch. 28–29
- Peskin & Schroeder, *An Introduction to Quantum Field Theory*, Ch. 20–21
- Djouadi, *The Anatomy of Electro-Weak Symmetry Breaking, Tome I: The Higgs Boson in the Standard Model*

---

### EW1.3 Higgs 物理与对撞机精密测量
- **分层**：`[核心必通]` | **前置依赖**：`QCD1.4`, `QCD2.2`, `EW1.2`, `EW6.1`, `EW6.2`, `EW6.6` | **解锁下游**：`EW1.5`, `EW1.7`, `EW3.2`, `EW3.3`, `EW3.7`, `EW3.8`, `EW5.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- LHC 四大主产生道与微扰精度格局：胶子融合（$gg \to H$，重顶夸克 EFT 到 $\text{N}^3\text{LO}$ QCD + NLO EW）、矢量玻色子融合（VBF，前向双喷注与中央快度间隙）、伴随产生（$VH$）与顶夸克伴随产生（$t\bar{t}H, tH$）
- 希格斯衰变分支比全貌（$m_h \approx 125.2\text{ GeV}$）：$b\bar{b}$、$WW^*$、$gg$、$\tau^+\tau^-$、$c\bar{c}$、$ZZ^*$、$\gamma\gamma$、$Z\gamma$、$\mu^+\mu^-$；圈诱导过程 $H \to gg, \gamma\gamma$ 中的 $W$-圈与 $t$-圈相消干涉（Low-Energy Theorem / LET）
- 耦合参数化演进：信号强度 $\mu$ $\to$ $\kappa$-框架（局限：破坏规范不变性且无法刻画运动学分布畸变） $\to$ 简化模板截面（STXS, Simplified Template Cross Sections）与微分分布拟合
- 希格斯总宽度测量困境与离壳方法（Off-shell method）：利用 $gg \to H^* \to ZZ$ 在 $m_{ZZ} > 2m_Z$ 区的箱图干涉提取 $\Gamma_H$ 及其模型假设（假设在壳/离壳耦合与形因子不变）
- 双希格斯产生（$gg \to HH$）与三线性自耦合 $\lambda_3$：三角图与箱图的破坏性干涉（$\kappa_\lambda \approx 2.45$ 处截面极小）、$b\bar{b}\gamma\gamma / b\bar{b}\tau^+\tau^- / b\bar{b}b\bar{b}$ 道及单希格斯电弱圈图的间接 $\kappa_\lambda$ 约束

#### 硬核自检判据
- **L2 判据**：能解释为什么 $m_h = 125\text{ GeV}$ 刚好落在“几乎所有衰变道都可观”的黄金窗口，并说出 $\kappa$-框架为何在高 $p_T^H$ 区间与 VBF 微分分布上失效。
- **L3 判据**：合上书用重顶夸克低能定理（从 QCD $\beta$ 函数与 QED $\beta$ 函数对 $m_t, m_W$ 阈值的导数）独立导出 $H \to gg$ 有效拉氏量 $\frac{\alpha_s}{12\pi v} H G_{\mu\nu}^a G^{a\mu\nu}$ 及 $H \to \gamma\gamma$ 的渐近振幅，并验证为何 $W$-圈系数（$-7$）与顶夸克圈（$+4/3 \times N_c Q_t^2 = +16/9$）符号相反；估算 $gg \to H$ 相比 $b\bar{b} \to H$ 在 LHC 截面差两个量级的原因。
- **L4 判据**：能在具体唯象研究中处理 $gg \to H + \text{jet}$ 高 $p_T$ 区间的顶夸克质量有限效应（HEFT 失效、解析分辨重轻夸克干涉）、$gg \to HH$ 顶质量重整化方案误差（$m_t^{\text{OS}}$ vs $m_t^{\overline{\text{MS}}}$），或将 STXS 观测量映射到 SMEFT 威尔逊系数。

#### 常见“伪懂陷阱”
1. **认为在无限大顶夸克质量极限（$m_t \to \infty$）下希格斯-胶子耦合会退耦归零**：由于 $y_t \propto m_t/v$ 随质量线性增长，抵消了圈积分的 $1/m_t$ 压低，重手征费米子不满足 Appelquist-Carazzone 退耦定理；因此早年 LHC 排除了微扰第四代手征夸克。
2. **把离壳法测得的 $\Gamma_H$ 当作完全模型无关的总宽度直接测量**：离壳法依赖 $\mu_{\text{on-shell}} \propto g_i^2 g_f^2 / \Gamma_H$ 与 $\mu_{\text{off-shell}} \propto g_i^2 g_f^2$ 的比值，一旦存在高维算符或动量依赖的新粒子圈，离壳振幅就会与在壳耦合解耦。
3. **忽略 $gg \to H$ 在 $p_T^H \gtrsim 2m_t$ 时无限顶质量近似（HEFT）的崩溃**：在 boosted Higgs 区域，顶夸克圈被解析分辨，截面比 HEFT 预测大幅下降，直接用点顶点算高 $p_T$ 分布会严重高估信号。

#### 经典教材与综述锚点
- Djouadi, *The Anatomy of Electro-Weak Symmetry Breaking, Tome I*
- LHC Higgs Cross Section Working Group, *Handbook of LHC Higgs Cross Sections* (Vol. 1–4)
- Dawson, *Introduction to Electroweak Symmetry Breaking* (TASI Lectures)

---

### EW1.4 电弱精密观测量与辐射修正
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `EW1.1`, `EW1.2`, `EW6.2` | **解锁下游**：`QCD6.7`, `EW1.6`, `EW1.7`, `EW3.1`, `EW3.3`, `EW3.7`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 电弱输入参数方案选择：$(\alpha(0), G_F, m_Z)$ 方案 vs $(m_W, m_Z, G_F)$ 方案，以及 $\Delta\alpha_{\text{had}}^{(5)}(m_Z^2)$ 对低能强子真空极化的色散依赖
- $Z$-pole 精密观测量体系（LEP/SLD 遗产）：$\Gamma_Z$、$\sigma_{\text{had}}^0$、$R_\ell, R_b, R_c$、前后不对称性 $A_{FB}^{0,f}$、左右不对称性 $A_{LR}$ 与有效弱混合角 $\sin^2\theta_{\text{eff}}^{\ell}$
- $W$ 玻色子质量关系与 Sirlin 参数 $\Delta r$：$m_W^2 \left(1 - \frac{m_W^2}{m_Z^2}\right) = \frac{\pi \alpha}{\sqrt{2} G_F (1 - \Delta r)}$，分解为 $\Delta\alpha$、$-\frac{c_W^2}{s_W^2}\Delta\rho$ 与非普适剩余项 $\Delta r_{\text{rem}}$
- 辐射修正对重粒子的不同敏感性：$\Delta\rho \simeq \frac{3 G_F m_t^2}{8\sqrt{2}\pi^2}$（顶夸克二次敏感，源于 Custodial 破缺）vs 希格斯质量对数屏蔽（Veltman Screening Theorem：$\propto \ln(m_h/m_Z)$）
- Peskin-Takeuchi Oblique 参数（$S, T, U$）与 Barbieri-Pomarol-Rattazzi-Strumia 扩展（$\hat{S}, \hat{T}, W, Y$）：真空极化张量展开、适用前提（普适新物理、新物理标度 $M_{\text{NP}} \gg m_Z$）及在 $(S, T)$ 平面上的椭圆拟合约束
- 非普适修正案例：$Z \to b\bar{b}$ 顶夸克-Goldstone 顶点修正（$\delta_b$）与 LHC/FCC-ee 精密检验前景

#### 硬核自检判据
- **L2 判据**：能一眼区分哪些电弱观测量对 $T$（Custodial 破缺）最敏感、哪些对 $S$（弱同位旋守恒手征破缺）最敏感，并解释为何 LEP 能在顶夸克与希格斯被发现前就分别较准确地预言 $m_t$（二次敏感）和较粗略地限定 $m_h$（对数敏感）。
- **L3 判据**：在单圈水平上用 DimReg 独立计算顶-底夸克圈对 $W, Z$ 自能的贡献，导出 $\Delta\rho = \frac{3 G_F}{8\sqrt{2}\pi^2}(m_t^2 + m_b^2 - \frac{2 m_t^2 m_b^2}{m_t^2 - m_b^2}\ln\frac{m_t^2}{m_b^2})$ 及 $m_b \to 0$ 极限；写出 $S, T, U$ 用规范玻色子真空极化函数 $\Pi_{XY}(q^2)$ 表示的定义，并验算一对简并重手征费米子二重态贡献 $\Delta S = \frac{N_c}{6\pi}, \Delta T = 0$。
- **L4 判据**：掌握电弱单圈/两圈重整化的 On-Shell 方案（Denner / Sirlin 约定）与复杂质量方案（Complex-Mass Scheme, CMS，用于不稳定粒子 $W, Z, t$ 共振区保持规范不变性），并能把 $(S, T, W, Y)$ 精确映射到 Warsaw 基 SMEFT 算符（$\mathcal{O}_{HWB}, \mathcal{O}_{HD}, \mathcal{O}_{2W}, \mathcal{O}_{2B}$）。

#### 常见“伪懂陷阱”
1. **混淆 $\overline{\text{MS}}$ 弱混合角 $\hat{s}^2(m_Z)$、在壳 $\sin^2\theta_W^{\text{OS}} \equiv 1 - m_W^2/m_Z^2$ 与有效角 $\sin^2\theta_{\text{eff}}^\ell$**：三者在单圈即相差 $\mathcal{O}(10^{-2}\text{–}10^{-3})$（远超 LEP $10^{-4}$ 实验精度），跨文献直接混用数值会导致巨大虚假偏离。
2. **把 Oblique $(S, T, U)$ 拟合套用到存在直接费米子耦合的新物理（如 $Z'$、Leptoquark 或味非普适耦合）**：$S, T, U$ 假设新物理仅通过规范玻色子传播子修正进入观测量，一旦存在顶点修正或四费米子接触项，必须退回完整的 SMEFT 拟合。
3. **在共振峰附近朴素替换传播子分母 $q^2 - M_V^2 \to q^2 - M_V^2 + i M_V \Gamma_V$**：这种固定宽度处方（Fixed-width）会破坏电弱 Ward 恒等式，导致高能散射中规范抵消失效，必须采用 Complex-Mass Scheme 或 Pole Scheme。

#### 经典教材与综述锚点
- Peskin & Takeuchi, *Estimation of Oblique Electroweak Corrections*, Phys. Rev. D 46 (1992) 381
- Denner, *Techniques for the Calculation of Electroweak Radiative Corrections at the One-Loop Level and Results for W-physics at LEP200*
- Denner & Dittmaier, *Electroweak Radiative Corrections for Collider Physics*, Physics Reports 864 (2020)
- PDG Review: *Electroweak Model and Constraints on New Physics*

---

### EW1.5 规范玻色子散射、电弱重求和与高能电弱辐射
- **分层**：`[分支拓展]` | **前置依赖**：`QCD1.3`, `QCD1.6`, `QCD3.5`, `EW1.2`, `EW1.3` | **解锁下游**：`EW3.3`, `EW3.7`, `EW4.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 矢量玻色子散射（VBS, $V_L V_L \to V_L V_L$）作为电弱对称性破缺机制的直接探针：同号 $W^\pm W^\pm jj$（低 QCD 本底黄金道）、$WZjj$、$ZZjj$，极化态分离（LL vs LT vs TT）及其参考系依赖性
- 电弱 Sudakov 大对数（EW Sudakov Logarithms）：在 $\sqrt{\hat{s}} \gg m_W$ 区域，单圈虚修正产生形如 $-\frac{\alpha}{4\pi s_W^2} C_{\text{ew}} \ln^2(\hat{s}/m_W^2)$ 的巨大负修正（在 $\text{TeV}$ 尾端可达 $-10\%$ 至 $-40\%$）
- 为何电弱 Sudakov 对数在“完全包容（Inclusive）”强子对撞机截面中仍不抵消：初态质子带有确定的弱同位旋（$u, d$ 态而非 $SU(2)_L$ 单态平均），导致电弱版 Bloch-Nordsieck 定理破缺
- Denner-Pozzorini 算法与 SCET 框架下的高能电弱重求和（破缺标度 $\mu \sim m_W$ 匹配 + 高标度 $\mu \sim Q$ 到 $m_W$ 的电弱 RGE 演化）
- 多 TeV 对撞机（FCC-hh、Muon Collider）中的有效矢量玻色子近似（EVA）与完整电弱 PDF（含 $W_T, W_L, Z_T, Z_L, \gamma, h$ 及极化依赖的电弱 DGLAP 分裂函数）

#### 硬核自检判据
- **L2 判据**：能解释为什么在 LHC 高 $p_T$（如 $p_T^Z > 1\text{ TeV}$ 或高 $m_{t\bar{t}}$）尾端，NLO 电弱修正不再是 $\mathcal{O}(\alpha/\pi) \sim 1\%$ 而往往与 NLO/NNLO QCD 修正同量级甚至压倒后者，并且为何它是负的。
- **L3 判据**：用 Denner-Pozzorini 公式估算高能 $q\bar{q} \to W^+W^-$ 或 $q\bar{q} \to Z + j$ 在 $\sqrt{\hat{s}} = 2\text{ TeV}$ 时的领头电弱双对数（DL）与次领头单对数（SL）修正大小；推导极化电弱有效矢量玻色子近似中横向极化 $f_{V_T}(x) \sim \ln(Q^2/m_V^2)$ 与纵向极化 $f_{V_L}(x) \sim \mathcal{O}(1)$（无共线对数增强）的标度行为差异。
- **L4 判据**：能在 SCET 破缺规范理论框架中处理电弱匹配、$W/Z/\gamma$ 混合反常维度矩阵，或在极化 VBS 模拟中正确使用双极点近似（Double-Pole Approximation, DPA）定义规范不变的极化截面。

#### 常见“伪懂陷阱”
1. **认为“只做 QCD 的 NNLO 足够精确，EW 修正永远是 $1\%$ 级别的小量”**：在 TeV 级高动量转移尾端（正好是 SMEFT 与 BSM 搜寻最敏感的区域），电弱 Sudakov 修正轻易达到 $-15\%$ 到 $-30\%$，不计入它就会把标准模型电弱效应误判为新物理负偏离。
2. **以为把所有末态实发射 $W/Z$ 都加进来就能像 QED/QCD 一样完全抵消电弱双对数**：即使末态完全包容，由于强子对撞机初态夸克（或 $\mu^+\mu^-$ 对撞机初态）处于固定的弱同位旋本征态，初态虚拟 $W$ 交换与实发射的色/同位旋因子不抵消，残留非零的 Bloch-Nordsieck 破坏双对数。
3. **不说明参考系就谈“纵向极化 $W_L$ 份额”**：有质量自旋-1 粒子的纵向极化矢量 $\varepsilon_L^\mu$ 不是洛伦兹不变量，实验室系、双玻色子质心系与部分子质心系下的 $W_L$ 分数定义截然不同。

#### 经典教材与综述锚点
- Denner & Pozzorini, *One-Loop Leading Logarithms in Electroweak Radiative Corrections*, Eur. Phys. J. C 18 (2001) & 21 (2001)
- Denner & Dittmaier, *Electroweak Radiative Corrections for Collider Physics*, Physics Reports 864 (2020)
- Chiu, Golf, Kelley & Manohar, *Electroweak Sudakov Corrections using Effective Field Theory*
- Chen, Han & Ruiz (及 Ruiz et al.), *Electroweak Parton Distribution Functions* 相关综述与讲义

---

### EW1.6 轻子精密磁矩与低能电弱检验
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `F1.4`, `QCD3.2`, `QCD8.3`, `EW1.4`, `EW6.4` | **解锁下游**：`EW2.7`, `EW3.2`, `EW3.5`, `EW4.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 轻子反常磁矩 $a_\ell = (g_\ell - 2)/2$ 作为手征翻转（Chirality-flipping）维度-5 偶极算符探针：对新物理质量的典型敏感标度 $\Delta a_\ell \propto m_\ell^2 / \Lambda^2$（解释为何 $a_\mu$ 比 $a_e$ 增强 $(m_\mu/m_e)^2 \approx 4.3 \times 10^4$ 倍，以及手征增强机制如 $m_f/m_\mu$）
- 标准模型 $a_\mu^{\text{SM}}$ 的四大贡献板块：
  1. QED（至 5 圈 $\mathcal{O}(\alpha^5)$，Schwinger 项 $\alpha/(2\pi)$ 起步）
  2. 电弱修正（1 圈 $W/Z/H$ 与 2 圈大对数及费米子三角反常抵消）
  3. 强子真空极化（HVP, Hadronic Vacuum Polarization）：数据驱动色散积分（$\sigma(e^+e^- \to \text{hadrons})$，含 CMD-3 vs BaBar/KLOE 张力）vs 格点 QCD 第一性原理计算（BMW 等合作组，含窗观测量 Window observables 交叉核对）
  4. 强子光-光散射（HLbL, Hadronic Light-by-Light）：色散方法（$\pi^0/\eta/\eta'$ 极点、双介子态、短距离约束）与格点 QCD 计算
- 电子反常磁矩 $a_e$ 与精细结构常数 $\alpha$ 的原子干涉独立测定（Cs vs Rb 张力）
- 低能宇称破坏与弱荷精密测量：原子宇称破坏（APV, $^{133}\text{Cs}$）、极化电子散射（SLAC E158、Qweak、MOLLER、P2）测量 $\sin^2\theta_W(Q^2)$ 的低能跑动曲线及对轻 $Z'$ / 暗光子的约束

#### 硬核自检判据
- **L2 判据**：能完整拆解 $a_\mu^{\text{SM}}$ 各项的数量级与主导不确定度来源，说清当前 $(g-2)_\mu$ 张力的核心瓶颈已从“有无新物理”转向“数据驱动 HVP 与格点 QCD HVP 之间的内部张力”及其对 $\Delta\alpha_{\text{had}}^{(5)}(m_Z^2)$ 和全局电弱拟合的连锁冲击。
- **L3 判据**：独立推导 QED 单圈 Schwinger 项 $a_\ell = \frac{\alpha}{2\pi}$ 以及一般标量/矢量新粒子单圈对 $a_\ell$ 的贡献（重点看清手征翻转来源：外线 $m_\ell$ 翻转 vs 圈内重费米子 $m_F$ 翻转）；推导 HVP 的光学定理与色散核函数 $K(s)$ 在低能 $s \to 4m_\pi^2$ 处 $1/s^2$ 权重增强的物理原因。
- **L4 判据**：能分析 HVP 变化 $\Delta a_\mu^{\text{HVP}}$ 与电弱精密观测量中 $\Delta\alpha_{\text{had}}^{(5)}(m_Z^2)$ 的相关性（不同 $\sqrt{s}$ 能区权重差异：HVP 偏重 $\rho$ 共振低能区，而 $\Delta\alpha_{\text{had}}$ 对高能区权重更高），并能结合 $a_\mu$、$h\to\mu^+\mu^-$ 与 $\mu \to e\gamma$ 构建统一的轻子偶极矩新物理分析。

#### 常见“伪懂陷阱”
1. **认为“拉高 HVP 解决 $(g-2)_\mu$ 张力就必然会破坏全局电弱拟合（$m_W$ 等）”**：两者虽同源于 $\sigma(e^+e^- \to \text{hadrons})$，但积分核权重不同；若 HVP 增量主要集中在低能 $\sqrt{s} \lesssim 1\text{ GeV}$ 区域，其对 $\Delta\alpha_{\text{had}}^{(5)}(m_Z^2)$ 的影响相对温和，仅在更高能区修改才会强烈拉低电弱拟合质量。
2. **忽略 $a_\mu$ 与 $\Delta m_\mu$ 的手征关联（无手征保护的新物理导致精细调节）**：任何通过圈内大质量 $m_F$ 实现手征增强 $\Delta a_\mu \propto m_\mu m_F / M^2$ 的模型，同时会产生辐射质量修正 $\delta m_\mu \propto m_F \ln(M/\mu)$，必须检验是否存在与 $h \to \mu^+\mu^-$ 耦合的剧烈偏离。

#### 经典教材与综述锚点
- Jegerlehner, *The Anomalous Magnetic Moment of the Muon* (Springer Tracts in Modern Physics)
- Muon $g-2$ Theory Initiative White Paper (Aoyama et al., Physics Reports 887, 2020 及后续更新)
- Erler & Su, *The Weak Neutral Current*, Prog. Part. Nucl. Phys. 71 (2013)

---

### EW1.7 顶夸克与重电弱粒子唯象接口
- **分层**：`[跨界接口]` | **前置依赖**：`F1.6`, `QCD1.4`, `QCD3.3`, `EW1.3`, `EW1.4` | **解锁下游**：`QCD6.5`, `EW2.2`, `EW3.1`, `EW3.2`, `EW3.8`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 顶夸克作为唯一具有 $\mathcal{O}(1)$ Yukawa 耦合（$y_t \approx 1$）且在强子化前即弱衰变（$\Gamma_t \approx 1.33\text{ GeV} \gg \Lambda_{\text{QCD}}$）的夸克：自旋信息直接传递到末态轻子角分布
- 顶夸克质量的物理定义与转换接口：极点质量 $m_t^{\text{pole}}$（受 $\mathcal{O}(\Lambda_{\text{QCD}})$ IR Renormalon 歧义困扰）、短距离质量（$\overline{\text{MS}}$、MSR、$1S$、PS 质量）与实验直接重建的“蒙特卡洛质量 $m_t^{\text{MC}}$”之间的标定与系统误差语义
- LHC 顶夸克产生与电弱耦合探针：强产生 $t\bar{t}$、单顶产生（$t$-channel, $s$-channel, $tW$，直接测 $|V_{tb}|$ 与 $Wtb$ 顶角结构）、伴随产生 $t\bar{t}Z, t\bar{t}\gamma, t\bar{t}W, t\bar{t}H$ 与四顶产生 $t\bar{t}t\bar{t}$
- 顶夸克自旋关联（Spin Correlations）与量子纠缠检验、$W$ 玻色子螺旋度分数（$F_0 \approx 0.69, F_L \approx 0.31, F_R \approx 0$）对 $Wtb$ 偶极耦合的约束
- 重电弱规范玻色子三线性/四线性反常耦合（aTGC / aQGC）与高能量单玻色子/双玻色子（$WW, WZ, ZZ, W\gamma$）唯象：与 SMEFT 算符（$\mathcal{O}_W, \mathcal{O}_{HWB}, \mathcal{O}_{HW}, \mathcal{O}_{HB}$）的精确字典及树图幺正性截断问题

#### 硬核自检判据
- **L2 判据**：面对文献中给出的 $m_t = 172.5 \pm 0.5\text{ GeV}$，能立刻追问这是 $m_t^{\text{MC}}$、$m_t^{\text{pole}}$ 还是 $m_t^{\overline{\text{MS}}}$，并说明在代入电弱真空稳定性或 $\Delta\rho$ 计算时如何处理不同质量方案的转换误差；能解释为何在 $t \to b W^+$ 中纵向 $W$ 占比约 $70\%$（$\approx m_t^2/(m_t^2 + 2m_W^2)$）。
- **L3 判据**：独立推导 $t \to b W^+$ 的树图衰变宽度及 $W$ 玻色子的三个螺旋度分数 $F_0, F_L, F_R$（在 $m_b \to 0$ 极限下）；写出 $\Gamma_t \gg \Lambda_{\text{QCD}}$ 导致的自旋分析本领（Spin analyzing power，带电轻子 $\alpha_\ell = 1$）；写出 LEP/LHC 常用的 Hagiwara-Peccei-Zeppenfeld-Hikasa (HPZH) aTGC 参数（$\Delta g_1^Z, \Delta\kappa_\gamma, \lambda_\gamma$）与维数-6 SMEFT 算符的线性关系。
- **L4 判据**：能评估离壳顶夸克有限宽度效应（$pp \to W^+ b W^- \bar{b}$ 中单共振/非共振图与双共振 $t\bar{t}$ 的干涉，尤其在 $m_{t\bar{t}}$ 阈值与高能尾端），并在多通道顶夸克+双玻色子联合拟合中正确处理 QCD 标度误差与 SMEFT 线性/二次项截断误差。

#### 常见“伪懂陷阱”
1. **把实验直接拟合的 $m_t^{\text{MC}}$ 直接等同于高阶微扰计算的 $m_t^{\text{pole}}$**：$m_t^{\text{MC}}$ 受部分子簇射截断、色重联（Color Reconnection）与强子化调参影响，与短距离 MSR 质量（$R \sim 1\text{ GeV}$）更接近，而与极点质量之间存在 $\mathcal{O}(0.5\text{ GeV})$ 的理论标定不确定度。
2. **用无规范不变性的旧式 aTGC 形状因子（Form-factor damping）做高能 LHC 限制**：强行乘以 $(1 + \hat{s}/\Lambda_{\text{FF}}^2)^{-n}$ 既破坏规范不变性又使限制高度依赖人为截断参数；现代规范做法是在 SMEFT 中监控 $E < \Lambda$ 有效区间（Clipping）或评估二次项贡献。

#### 经典教材与综述锚点
- Bernreuther, *Top Quark Physics at the LHC*, J. Phys. G 35 (2008)
- Hoang, *What is the Top Quark Mass?*, Annu. Rev. Nucl. Part. Sci. 70 (2020)
- Hagiwara, Peccei, Zeppenfeld & Hikasa, *Probing the Weak Boson Sector in $e^+e^- \to W^+W^-$*, Nucl. Phys. B 282 (1987)
- PDG Review: *Top Quark*
