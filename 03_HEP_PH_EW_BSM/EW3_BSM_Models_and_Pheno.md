---
module: "EW3"
domain: "03_HEP_PH_EW_BSM"
title: 超出标准模型的新物理与唯象搜寻
node_count: 8
core_count: 3
branch_count: 4
interface_count: 1
tags:
  - hep-ph
  - bsm
  - susy
  - axion
  - smeft
  - collider-pheno
---

# EW3 · 超出标准模型的新物理与唯象搜寻（BSM Models & Phenomenology）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块系统梳理超出标准模型（BSM）的核心物理动机、代表性紫外理论范式、自底向上有效场论（SMEFT/HEFT）以及对撞机/精密实验的搜寻与统计检验生态。重点在于区分“形式上的重整化发散”与“真实的物理标度敏感性（自然性）”，并建立从紫外模型到有效算符、再到 Recasting 统计限制的端到端唯象闭环。

---

## 模块内部依赖图

```mermaid
flowchart LR
    EW3_1["EW3.1 规范层级问题与自然性判据"]
    EW3_2["EW3.2 弱标度超对称唯象"]
    EW3_3["EW3.3 复合希格斯、小希格斯与额外维"]
    EW3_4["EW3.4 强 CP 问题、QCD 轴子与 ALP"]
    EW3_5["EW3.5 暗区传送门与长寿命粒子"]
    EW3_6["EW3.6 大统一理论 GUT 与质子衰变"]
    EW3_7["EW3.7 SMEFT/HEFT 全局拟合与重整化"]
    EW3_8["EW3.8 BSM 唯象搜寻与统计极限工具"]

    EW3_1 --> EW3_2
    EW3_1 --> EW3_3
    EW3_1 --> EW3_6
    EW3_1 --> EW3_7
    EW3_2 --> EW3_6
    EW3_2 --> EW3_8
    EW3_3 --> EW3_7
    EW3_3 --> EW3_8
    EW3_4 --> EW3_5
    EW3_4 --> EW3_6
    EW3_5 --> EW3_8
    EW3_6 --> EW3_7
    EW3_7 --> EW3_8
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **EW3.1** | 规范层级问题（Hierarchy Problem）与自然性判据 | `[核心必通]` | `F1.4`, `F2.7`, `QCD3.1`, `EW1.2`, `EW1.4`, `EW1.7` | `EW3.2`, `EW3.3`, `EW3.6`, `EW3.7`, `EW5.1`, `EW5.5` | 待测 | L3 |
| **EW3.2** | 弱标度超对称唯象 | `[分支拓展]` | `EW1.2`, `EW1.3`, `EW1.6`, `EW1.7`, `EW2.2`, `EW2.7`, `EW3.1` | `EW3.6`, `EW3.8` | 待测 | L2 |
| **EW3.3** | 复合希格斯、小希格斯与额外维模型 | `[分支拓展]` | `F2.7`, `QCD3.2`, `EW1.2`, `EW1.3`, `EW1.4`, `EW1.5`, `EW2.7`, `EW3.1` | `EW3.7`, `EW3.8`, `EW5.1` | 待测 | L2 |
| **EW3.4** | 强 CP 问题、QCD 轴子与类轴子粒子 | `[核心必通]` | `F1.7`, `QCD3.2`, `EW1.1`, `EW2.3` | `EW3.5`, `EW3.6`, `EW4.3`, `EW4.5`, `EW5.1`, `EW5.3`, `COS4.4`, `QP5.6` | 待测 | L3 |
| **EW3.5** | 暗区传送门与长寿命粒子 | `[分支拓展]` | `EW1.6`, `EW2.4`, `EW2.5`, `EW2.6`, `EW3.4` | `EW3.8`, `EW4.1`, `EW4.6`, `EW5.2` | 待测 | L2 |
| **EW3.6** | 大统一理论（GUT）与质子衰变 | `[分支拓展]` | `F1.1`, `F1.4`, `F2.4`, `F2.7`, `EW1.1`, `EW2.6`, `EW3.1`, `EW3.2`, `EW3.4` | `EW3.7`, `EW5.3` | 待测 | L2 |
| **EW3.7** | SMEFT / HEFT 系统化全局拟合与重整化 | `[核心必通]` | `F3.6`, `QCD3.1`, `QCD3.7`, `EW1.3`, `EW1.4`, `EW1.5`, `EW2.2`, `EW2.4`, `EW2.6`, `EW3.1`, `EW3.3`, `EW3.6` | `QCD5.1`, `EW3.8`, `EW4.1`, `EW4.3`, `EW4.7`, `EW5.4` | 待测 | L3 |
| **EW3.8** | BSM 唯象搜寻方法与统计极限工具 | `[跨界接口]` | `QCD5.3`, `QCD5.5`, `QCD6.6`, `EW1.3`, `EW1.7`, `EW3.2`, `EW3.3`, `EW3.5`, `EW3.7`, `EW6.6` | `EW4.6`, `EW5.6` | 待测 | L2 |

---

## 节点详细档案

### EW3.1 规范层级问题（Hierarchy Problem）与自然性判据
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `F2.7`, `QCD3.1`, `EW1.2`, `EW1.4`, `EW1.7` | **解锁下游**：`EW3.2`, `EW3.3`, `EW3.6`, `EW3.7`, `EW5.1`, `EW5.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 't Hooft 技术自然性（Technical Naturalness）：一个小参数在趋于零时若恢复更高的对称性（如电子质量与手征对称性、规范玻色子质量与规范对称性），则其辐射修正仅成比例于自身（对数敏感）
- 标量场质量二次敏感性的真实物理语义：并非 DimReg 与硬截断（Cutoff）之争，而是在存在任何重紫外阈值粒子（如 GUT 标度 $M_{\text{GUT}}$、重 Seesaw $M_R$、普朗克标度 $M_{\text{Pl}}$）与希格斯耦合时，有限阈值匹配修正 $\delta m_H^2 \sim \frac{\lambda_{\text{UV}}}{16\pi^2} M_{\text{UV}}^2 \ln(M_{\text{UV}}/\mu)$ 无法通过重整化方案消除
- 精细调节定量度量：Barbieri-Giudice 敏感度 $\Delta_{\text{BG}} = \max_i \left| \frac{\partial \ln m_Z^2}{\partial \ln a_i} \right|$ 及其局限性（依赖先验与紫外参数化）
- 传统对称性解法的共同逻辑（对称性保护希格斯质量）：超对称（费米-玻色抵消）、复合/小希格斯（Goldstone 位移对称性）、低标度量子引力/翘曲额外维（拉低截断标度）
- LHC 零发现后的“后自然性（Post-Naturalness）”范式反思：中性自然性（Neutral Naturalness，如 Twin Higgs 的色单态顶伙伴）、宇宙学动力学选择（Relaxion、Nnaturalness）与人择/景观（Landscape）视角的权衡

#### 硬核自检判据
- **L2 判据**：能用一句话击破“用维数正规化就没有二次发散，所以层级问题不存在”的常见谬论；能对比电子质量 $m_e \ll M_{\text{Pl}}$、质子质量 $m_p \ll M_{\text{Pl}}$（Dimensional Transmutation）与希格斯质量 $m_h \ll M_{\text{Pl}}$ 三者在自然性上的本质差异。
- **L3 判据**：在 DimReg + $\overline{\text{MS}}$ 方案下，手算一个与希格斯有耦合 $\lambda_{HS} |H|^2 S^2$ 的重实标量场 $S$（质量 $M_S \gg v$）或重费米子对希格斯质量参数的有限单圈匹配阈值修正，显式展示即使完全没有 $\Lambda^2$ 截断，物理重质量 $M_S^2$ 仍直接拖曳 $\delta m_H^2 \propto M_S^2/(16\pi^2)$；推导标准模型单圈希格斯质量二次发散系数（Veltman 条件 $6\lambda + \frac{9}{4}g^2 + \frac{3}{4}g'^2 - 6 y_t^2$）并解释为何顶夸克贡献主导自然性。
- **L4 判据**：能评估不同紫外模型（如 MSSM、Twin Higgs、Composite Higgs）中“小层级问题（Little Hierarchy Problem）”的精细调节代价，以及高标度 Type-I Seesaw 中微子质量 $M_R \gtrsim 10^7\text{ GeV}$ 本身如何构成一个可计算的、无需诉诸量子引力的具体层级问题。

#### 常见“伪懂陷阱”
1. **以为“层级问题只是硬截断正规化的人造产物，换用 DimReg 就消失了”**：DimReg 只抹掉了无标度的 $\Lambda^2$ 极点，但一旦理论在更高能标存在任意物理重粒子（例如 Seesaw 重中微子、GUT 规范玻色子或量子引力微黑洞阈值），$\overline{\text{MS}}$ 匹配中立刻出现正比于 $M_{\text{heavy}}^2$ 的有限大修正。
2. **把“小层级问题（$v \sim 246\text{ GeV}$ vs 几 TeV 限制）”与“大层级问题（$v$ vs $M_{\text{Pl}}$）”混为一谈**：前者是百倍级别的温和调节（$\sim 1\%$），后者跨越 16 个数量级（$10^{-34}$），两者在模型构建中需要区分对待。

#### 经典教材与综述锚点
- Giudice, *Naturally Speaking: The Naturalness Criterion and Physics at the LHC*
- Craig, *Naturalness: Past, Present, and Future* (Eur. Phys. J. C 83, 2023)
- Schwartz, *Quantum Field Theory and the Standard Model*, Ch. 29 (Naturalness 讨论)

---

### EW3.2 弱标度超对称唯象
- **分层**：`[分支拓展]` | **前置依赖**：`EW1.2`, `EW1.3`, `EW1.6`, `EW1.7`, `EW2.2`, `EW2.7`, `EW3.1` | **解锁下游**：`EW3.6`, `EW3.8`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 最小超对称标准模型（MSSM）场谱与超势：$W = y_u \bar{u} Q H_u - y_d \bar{d} Q H_d - y_e \bar{e} L H_d + \mu H_u H_d$（为何需要两个希格斯二重态 $H_u, H_d$：超势全纯性与规范反常抵消）
- R-宇称 $P_R = (-1)^{3(B-L)+2s}$：禁止重子/轻子数破缺的快速质子衰变算符，并使最轻超对称粒子（LSP，典型为中性微子 $\tilde{\chi}_1^0$）稳定成为 WIMP 暗物质候选者
- 软超对称破缺（Soft SUSY Breaking）与中介机制：引力中介（mSUGRA / CMSSM）、规范中介（GMSB，自然缓解 SUSY 味问题）、反常中介（AMSB），以及由大顶 Yukawa 驱动的辐射电弱对称性破缺（REWSB）
- MSSM 希格斯质量公式的严苛约束：树图严格受限于 $m_h^{\text{tree}} \le m_Z |\cos 2\beta|$，要达到 $125\text{ GeV}$ 必须依赖巨大的顶-停夸克（Stop）辐射修正（$m_{\tilde{t}} \gtrsim \text{few TeV}$ 或最大混合 $X_t \approx \sqrt{6} M_S$），及其与 NMSSM（引入单态 $S$）的对比
- LHC 对撞机搜寻格局：胶微子 $\tilde{g}$ 与轻代超夸克（$\gtrsim 2\text{ TeV}$）、停夸克 $\tilde{t}$ 与底超夸克（$\gtrsim 1\text{ TeV}$）、电弱微子 $\tilde{\chi}^\pm, \tilde{\chi}^0$（压缩谱 Compressed spectrum、长寿命消失径迹 Disappearing tracks、Higgsino/Wino/Bino 暗物质热遗迹）

#### 硬核自检判据
- **L2 判据**：能清晰解释为什么 MSSM 要求两个相反超荷的希格斯二重态、为什么 $m_h = 125\text{ GeV}$ 对最小超对称构成了沉重压力，以及“$\mu$-问题”和“SUSY 味/CP 问题”的物理含义。
- **L3 判据**：从 MSSM 标量势的 $D$-项与 $F$-项独立推导树图希格斯质量上限 $m_h^{\text{tree}} \le m_Z |\cos 2\beta|$ 及电弱破缺最小化条件 $\frac{1}{2} m_Z^2 = \frac{m_{H_d}^2 - m_{H_u}^2 \tan^2\beta}{\tan^2\beta - 1} - |\mu|^2$；写出中性微子 $4\times 4$ 质量矩阵（$\tilde{B}, \tilde{W}^0, \tilde{H}_d^0, \tilde{H}_u^0$）并在解耦极限下识别纯 Bino/Wino/Higgsino 谱结构。
- **L4 判据**：能用 EFT 匹配（高能 MSSM 匹配到低能 SM/2HDM 再做 RGE 跑动）精确计算重停夸克区间的 $m_h$（解决固定阶两圈计算中大对数 $\ln(M_S/m_t)$ 失效问题），并能辨别压缩谱或 RPV（R-宇称破缺）超对称如何逃逸标准“多喷注 + 大缺失横能量（MET）”搜寻。

#### 常见“伪懂陷阱”
1. **认为“LHC 没看到 2 TeV 以下的胶微子就证明弱标度超对称已经死了”**：LHC 的简化模型（Simplified Models）排除线高度依赖特定分支比与质量劈裂假设；在自然超对称（Natural SUSY，仅要求轻 Higgsino/停夸克而胶微子与前两代超夸克很重）、压缩谱或 RPV 情形下，轻超对称粒子仍存在广阔存活空间。
2. **混淆软破缺项与硬破缺项，以为任意给超对称粒子加质量项都能维持二次发散抵消**：只有满足 Girardello-Grisaru 分类的软破缺项（标量质量、规范微子质量、全纯三线性 $A$-项等）才不重新引入二次紫外敏感性。

#### 经典教材与综述锚点
- Martin, *A Supersymmetry Primer*
- Baer & Tata, *Weak Scale Supersymmetry: From Superfields to Scattering Events*
- Terning, *Modern Supersymmetry: Dynamics and Duality*

---

### EW3.3 复合希格斯、小希格斯与额外维模型
- **分层**：`[分支拓展]` | **前置依赖**：`F2.7`, `QCD3.2`, `EW1.2`, `EW1.3`, `EW1.4`, `EW1.5`, `EW2.7`, `EW3.1` | **解锁下游**：`EW3.7`, `EW3.8`, `EW5.1`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 从无希格斯 Technicolor（被 $S$ 参数与味改变中性流及 $125\text{ GeV}$ 轻希格斯否定）到赝 Nambu-Goldstone 复合希格斯（pNGB Composite Higgs）：全局对称性自发破缺 $G \to H$，最小 Custodial 保护模型 MCHM：$SO(5) \to SO(4)$，破缺标度 $f$ 与真空失配角 $\xi \equiv v^2 / f^2 = \sin^2(\langle h\rangle/f)$
- 部分复合性（Partial Compositeness）：基本费米子与强耦合区复合算符线性混合 $\lambda \bar{\psi} \mathcal{O}_F$，同时自然生成费米子质量层级（顶夸克高度复合，轻夸克近乎基本）并大幅压低轻夸克味物理（RS-GIM 机制）
- 复合希格斯的对撞机与精密印记：希格斯耦合普适修正（$\kappa_V = \sqrt{1 - \xi}$）、纵向 $V_L V_L$ 散射部分未幺正化（能量增长被自旋-1 共振态 $\rho$ 截断）、色三重态矢量类顶伙伴（Top partners $T, B, X_{5/3}$）对自然性的核心作用
- 小希格斯（Little Higgs）与集体对称性破缺（Collective Symmetry Breaking）：至少两个耦合同时打开才破缺位移对称性，将二次发散推迟到两圈（$f \sim \text{TeV}, \Lambda \sim 4\pi f \sim 10\text{ TeV}$）与 T-宇称
- 额外维视角与 AdS/CFT 全息对偶：
  - ADD 大额外维（$M_{\text{Pl}}^2 \sim M_*^{2+n} R^n$，KK 引力子准连续谱与缺失能量）
  - Randall-Sundrum (RS1) 翘曲额外维（$ds^2 = e^{-2k|y|}\eta_{\mu\nu}dx^\mu dx^\nu - dy^2$，红外膜标度自然指数压低，Gauge-Higgs Unification 与全息 4D 复合希格斯的精确对应）

#### 硬核自检判据
- **L2 判据**：能清晰区分 Technicolor 与 pNGB 复合希格斯（为何后者自然给出轻于共振标度 $m_\rho \sim g_* f$ 的 $125\text{ GeV}$ 希格斯且在 $\xi \to 0$ 极限平滑退耦回标准模型），并说出 RS 翘曲额外维中 UV 膜、IR 膜与 4D 强耦合共形场论的对偶字典。
- **L3 判据**：在 $SO(5)/SO(4)$ CCWZ 陪集非线性西格玛模型中导出希格斯动能项与规范玻色子质量项 $\frac{g^2 f^2}{4}\sin^2\frac{h}{f} W_\mu^+ W^{-\mu}$，由此严格推出希格斯-矢量玻色子耦合修正 $\kappa_V = \sqrt{1-\xi}$ 及 $h^2 V^2$ 耦合修正 $\kappa_{2V} = 1 - 2\xi$；从 RS1 度规导出 4D 有效普朗克质量与红外膜场质量红移因子 $e^{-\pi k r_c}$。
- **L4 判据**：能用 SILH（Strongly-Interacting Light Higgs）幂次计数系统归类复合希格斯对 $S, T$ 参数、$Z \to b_L \bar{b}_L$（$P_{LR}$ 宇称保护机制）与希格斯耦合的修正，并结合 LHC 对矢量类顶伙伴 $X_{5/3}$ 与重 $\rho$ 共振的搜寻评估 $\xi$ 的综合上界与精细调节度。

#### 常见“伪懂陷阱”
1. **认为“复合希格斯模型的希格斯物理一定只能用 HEFT 而不能用 SMEFT 描述”**：当 $\xi = v^2/f^2 \ll 1$ 时（实际上当前 LHC 希格斯耦合与 EWPO 已强制要求 $\xi \lesssim 0.05\text{–}0.1$），$SO(5)/SO(4)$ 复合希格斯低能展开按 $\xi$ 级数收敛良好，完全可以由 SMEFT（如 SILH 幂次计数）系统刻画。
2. **误以为额外维 RS1 模型自动彻底解决了所有味问题**：即使费米子波函数沿额外维局域化（RS-GIM）大幅压低了轻夸克 FCNC，手征增强的 $K^0-\bar{K}^0$ 左-右算符 $Q_2^{\text{LR}}$（特别是 $\epsilon_K$）与中子/电子 EDM 仍将 KK 胶子质量推高到 $M_{\text{KK}} \gtrsim 10\text{–}20\text{ TeV}$（除非引入额外味对称性）。

#### 经典教材与综述锚点
- Panico & Wulzer, *The Composite Nambu-Goldstone Higgs*, Lecture Notes in Physics 913 (Springer)
- Giudice, Grojean, Pomarol & Rattazzi, *The Strongly-Interacting Light Higgs*, JHEP 06 (2007)
- Csáki, *TASI Lectures on Extra Dimensions and Branes*
- Schmaltz & Tucker-Smith, *Little Higgs Review*, Annu. Rev. Nucl. Part. Sci. 55 (2005)

---

### EW3.4 强 CP 问题、QCD 轴子与类轴子粒子
- **分层**：`[核心必通]` | **前置依赖**：`F1.7`, `QCD3.2`, `EW1.1`, `EW2.3` | **解锁下游**：`EW3.5`, `EW3.6`, `EW4.3`, `EW4.5`, `EW5.1`, `EW5.3`, `COS4.4`, `QP5.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 强 CP 问题的精准陈述：手征旋转不变组合 $\bar{\theta} = \theta_{\text{QCD}} + \arg\det(Y_u Y_d)$ 受中子电偶极矩（$|d_n| < 1.8 \times 10^{-26}\,e\cdot\text{cm}$）约束至 $|\bar{\theta}| \lesssim 10^{-10}$，尽管 CKM 弱 CP 相位为 $\mathcal{O}(1)$；为何 $m_u = 0$ 解已被格点 QCD 排除
- Peccei-Quinn（PQ）机制：引入在经典层守恒、量子层具有 QCD 反常的全局 $U(1)_{\text{PQ}}$ 对称性，自发破缺标度 $f_a$ 产生赝 Goldstone 玻色子——QCD 轴子 $a(x)$；由 Vafa-Witten 定理保证 QCD 瞬子势在 $\bar{\theta}_{\text{eff}} = \bar{\theta} + \langle a \rangle / f_a = 0$ 处取全局极小
- 轴子低能手征拉氏量与质量关系：$m_a f_a \approx \frac{\sqrt{m_u m_d}}{m_u + m_d} m_\pi f_\pi \approx (75.5\text{ MeV})^2$（严格 $m_a \propto 1/f_a$ 关系）
- 两大基准不可见轴子模型：KSVZ（引入带色重类矢量夸克，树图无轻子耦合）vs DFSZ（引入双希格斯二重态，树图耦合夸克与轻子），以及电磁与色反常系数比 $E/N$ 决定光子耦合 $g_{a\gamma\gamma} = \frac{\alpha}{2\pi f_a}\left(\frac{E}{N} - 1.92(4)\right)$
- 轴子质量问题（PQ Quality Problem）：普朗克压低的高维显式破缺算符 $\Phi^d / M_{\text{Pl}}^{d-4}$ 极易破坏 $|\bar{\theta}| < 10^{-10}$（通常需保护至 $d \gtrsim 10$）
- 轴子与一般类轴子粒子（ALP，$m_a$ 与 $f_a$ 解耦）的探测全景：微波腔 Haloscope（ADMX 等，探测暗物质轴子）、Helioscope（CAST, IAXO，探测太阳轴子）、光源穿墙（LSW）、天体冷却限制（红巨星、水平分支星、白矮星与 SN1987A）及对撞机/味衰变（$B \to K a, K \to \pi a$）

#### 硬核自检判据
- **L2 判据**：能一眼看懂经典的 $(m_a, |g_{a\gamma\gamma}|)$ 排除图上的黄色 QCD 轴子带（KSVZ/DFSZ 线）与空白 ALP 参数空间，并说出为何“经典微扰标准模型中 $\bar{\theta}$ 的 RG 跑动极小（从 7 圈起步），因此强 CP 问题与标量层级问题的性质不同（非二次发散而是初始条件/紫外输入问题）”。
- **L3 判据**：合上书用两味手征微扰理论（ChPT）将轴子-胶子项 $\frac{a}{f_a}\frac{\alpha_s}{8\pi} G\tilde{G}$ 通过夸克手征旋转 $q \to e^{i\gamma_5 Q_a a / (2f_a)} q$（选定 $Q_a = M_q^{-1}/\text{Tr}(M_q^{-1})$ 消除 $a-\pi^0$ 动力学混合）移入夸克质量矩阵，独立导出 $m_a^2 f_a^2 = \frac{m_u m_d}{(m_u+m_d)^2} m_\pi^2 f_\pi^2$ 与低能模型无关光子耦合系数 $- \frac{2}{3}\frac{4 m_d + m_u}{m_u + m_d} \approx -1.92$；估算 PQ Quality Problem 下对维数-$d$ 普朗克压低算符的要求。
- **L4 判据**：能分析 PQ 破缺发生在暴胀前（Pre-inflationary，初始失准角 $\theta_i$ 自由、需满足等曲率扰动限制）与暴胀后（Post-inflationary，宇宙弦与畴壁演化、Domain Wall Number $N_{\text{DW}} = 1$ 约束）对轴子暗物质丰度的截然不同预言，以及光疏（Photophobic）或重质量 QCD 轴子扩展。

#### 常见“伪懂陷阱”
1. **认为 PQ 机制让 $a \to 0$ 是“精确零 CP 破坏”**：在存在标准模型 CKM 相位的情况下，弱相互作用通过高阶圈图诱导微小的有限势能偏移 $\bar{\theta}_{\text{ind}} \sim 10^{-18}$；它虽远小于实验上限，但并非严格为零。
2. **在 KSVZ 模型中误以为轴子不与光子或核子耦合**：即使树图没有带电轻子或轻夸克 PQ 荷，轴子与胶子的耦合通过低能手征混合（$a-\pi^0-\eta$ 混合）必然诱导出模型无关的 $g_{a\gamma\gamma} \propto -1.92$ 及轴子-核子耦合 $g_{aNN}$。

#### 经典教材与综述锚点
- Di Luzio, Giannotti, Nardi & Visinelli, *The Landscape of QCD Axion Models*, Physics Reports 870 (2020)
- Peccei, *The Strong CP Problem and Axions*, Lecture Notes in Physics 741 (2008)
- Sikivie, *Invisible Axion Search Methods*, Rev. Mod. Phys. 93 (2021)
- Hook, *TASI Lectures on the Strong CP Problem and Axions*

---

### EW3.5 暗区传送门与长寿命粒子
- **分层**：`[分支拓展]` | **前置依赖**：`EW1.6`, `EW2.4`, `EW2.5`, `EW2.6`, `EW3.4` | **解锁下游**：`EW3.8`, `EW4.1`, `EW4.6`, `EW5.2`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 暗区（Dark / Hidden Sector）范式：弱耦合低质量（$\text{MeV–GeV}$）新物理与标准模型的连接遵循标准模型规范不变的最低维传送门算符（Portals）：
  1. **矢量传送门（Vector Portal / 暗光子 $A'$）**：动力学混合 $-\frac{\epsilon}{2} F_{\mu\nu} F'^{\mu\nu}$ 及 Stueckelberg / 暗希格斯质量机制
  2. **标量传送门（Higgs Portal）**：$(\mu_S S + \lambda_{HS} S^2) H^\dagger H$，诱导标量混合角 $\sin\theta$ 与 $h \to \text{inv.}$ / $h \to SS$ 奇异衰变
  3. **中微子传送门（Neutrino Portal / 重中性轻子 HNL）**：$y_N \bar{L} \tilde{H} N_R$，与低标度 Seesaw 无缝衔接
  4. **轴子/赝标量传送门（Axion Portal）**：维数-5 衍生耦合 $\frac{\partial_\mu a}{f_a} \bar{f}\gamma^\mu\gamma_5 f$ 与 $a F\tilde{F}$
- 毫荷粒子（Millicharged Particles, mCP）：无质量暗光子与超荷动力学混合产生的微小有效电荷 $Q_{\text{eff}} = \epsilon e'$，及对撞机专用探针（milliQan）与天体/宇宙学限制
- 长寿命粒子（LLPs, Long-Lived Particles）的物理起源：微小耦合、重中介体压低（如三体衰变）或压缩质量谱导致宏观衰变长度 $c\tau\beta\gamma \sim \text{mm} \text{–} 100\text{ m}$
- 多平台探测矩阵：LHC 主探测器特殊重建（位移顶点 Displaced Vertices、位移喷注、消失径迹、延迟光子）、前向/远端专用探测器（FASER、SND@LHC、MATHUSLA、CODEX-b）、高流强束流倾倒（Beam Dump：NA62, SHiP, LDMX）与 $B$ 工厂（Belle II 暗区搜寻）

#### 硬核自检判据
- **L2 判据**：面对四大传送门（Vector / Scalar / Neutrino / Axion），能立即写出各自拉氏量算符、质量维数、与可见粒子的主导耦合结构（如暗光子耦合到电磁流、暗希格斯耦合正比于费米子质量），以及为何束流倾倒实验在 $(\epsilon, m_{A'})$ 平面上形成特征性的“倾斜楔形排除区”（上边界太快衰变被屏蔽吸收，下边界太弱难以产生或飞出探测器）。
- **L3 判据**：通过非正交场变换（Shift + 旋转）对含动力学混合 $-\frac{\epsilon}{2} B_{\mu\nu} F'^{\mu\nu}$ 的标准模型超荷与暗 $U(1)_D$ 拉氏量进行精确对角化（计入 $m_{A'} \neq 0$ 与 $Z$ 质量混合），证明在 $m_{A'} \ll m_Z$ 时暗光子主要以 $\epsilon \cos\theta_W e J_{\text{em}}^\mu$ 耦合，并求出 $A' \to e^+e^-$ 宽度与衰变长度 $c\tau$；估算 $B \to K S$ 稀有衰变中通过顶-$W$ 企鹅圈诱导的标量传送门分支比。
- **L4 判据**：能处理强耦合隐藏谷（Hidden Valley / Dark QCD）中的半可见喷注（Semi-Visible Jets）与涌现喷注（Emerging Jets）的簇射模拟与触发设计，或将束流倾倒实验的几何接收度、介子产生谱不确定度与对撞机不可见希格斯衰变限制做联合全局映射。

#### 常见“伪懂陷阱”
1. **认为无质量暗光子与有质量暗光子的动力学混合行为一样**：当 $A'$ 严格无质量时，总可以通过正交旋转把耦合完全移到暗物质一侧，可见标准模型粒子完全不与 $A'$ 耦合，只有暗区带电粒子获得毫电荷（Millicharge）；一旦 $m_{A'} \neq 0$，质量基固定了暗光子方向，可见粒子才真正与 $A'$ 耦合。
2. **忽略标准 LHC 触发（Trigger）对长寿命粒子的盲区**：常规 LHC 触发依赖指向主碰撞顶点的即时径迹与高 $p_T$ 轻子/喷注，衰变长度超过数厘米的 LLP 若不借助专属位移触发、量能器时间触发或前向探测器（如 FASER），会直接被在线筛选丢弃。

#### 经典教材与综述锚点
- Beacham et al., *Physics Beyond Colliders at CERN: Beyond the Standard Model Working Group Report*, J. Phys. G 47 (2020)
- Alimena et al., *Searching for Long-Lived Particles beyond the Standard Model at the Large Hadron Collider*, J. Phys. G 47 (2020)
- Lanfranchi, Pospelov & Schuster, *The Search for Feebly Interacting Particles*, Annu. Rev. Nucl. Part. Sci. 71 (2021)
- Holdom, *Two $U(1)$'s and Epsilon Charge Shifts*, Phys. Lett. B 166 (1986)

---

### EW3.6 大统一理论（GUT）与质子衰变
- **分层**：`[分支拓展]` | **前置依赖**：`F1.1`, `F1.4`, `F2.4`, `F2.7`, `EW1.1`, `EW2.6`, `EW3.1`, `EW3.2`, `EW3.4` | **解锁下游**：`EW3.7`, `EW5.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 规范群嵌入与电荷量子化的天然解释：
  - **Georgi-Glashow $SU(5)$**：单代标准模型费米子整齐装入 $\mathbf{\bar{5}} \oplus \mathbf{10}$；规范玻色子 $\mathbf{24}$ 包含重轻夸克规范玻色子 $X, Y \sim (3, 2, -5/6)$；规范反常 $A(\mathbf{\bar{5}}) + A(\mathbf{10}) = -1 + 1 = 0$
  - **$SO(10)$ 大统一**：单代全部 15 个 Weyl 费米子加上右手微中子 $\nu_R$ 统一装入单一不可约旋量表示 $\mathbf{16}$（自动无规范反常、自然包含 $U(1)_{B-L}$ 与 Type-I/II Seesaw），破缺链 $SO(10) \to \text{Pati-Salam } SU(4)_c \times SU(2)_L \times SU(2)_R$ 或 $SU(5) \times U(1)$
- 规范耦合统一与 Weinberg 角预言：GUT 归一化 $g_1 = \sqrt{\frac{5}{3}} g'$ 给出树图 $\sin^2\theta_W(M_{\text{GUT}}) = 3/8$；单圈/两圈 RGE 跑动对比（非超对称最小 $SU(5)$ 无法精确汇交且 $M_{\text{GUT}}$ 偏低，MSSM 精妙汇交于 $M_{\text{GUT}} \approx 2 \times 10^{16}\text{ GeV}$ 及阈值修正角色）
- 质子衰变（重子数破坏 $\Delta B = 1$）：
  - 维数-6 规范玻色子 $X, Y$ 介导：$p \to e^+ \pi^0$，$\tau_p \propto M_X^4 / (\alpha_{\text{GUT}}^2 m_p^5)$（Super-Kamiokande 限制 $\tau > 2.4 \times 10^{34}\text{ yr}$ 已排除最小非超对称 $SU(5)$，Hyper-Kamiokande 将推进至 $10^{35}\text{ yr}$）
  - 维数-5 彩色希格斯三重态 $H_C$ 介导（超对称 GUT 特有）：$p \to K^+ \bar{\nu}$，强烈约束最小 SUSY $SU(5)$
- 双态-三态劈裂问题（Doublet-Triplet Splitting）：为何 $\mathbf{5}_H$ 中的电弱希格斯二重态质量为 $v$ 而其彩色伙伴 $H_C$ 必须重于 $10^{16}\text{ GeV}$
- 费米子质量统一关系（如最小 $SU(5)$ 的 $m_b = m_\tau$ 与前两代失配及 Georgi-Jarlskog $\mathbf{45}_H$ 修正）与 GUT 磁单极子问题

#### 硬核自检判据
- **L2 判据**：能清晰说出 $SU(5)$ 与 $SO(10)$ 各自的优缺点（$SO(10)$ 统一单代含 $\nu_R$ 与 Seesaw，但希格斯破缺部门复杂），以及为何质子衰变主道在非超对称 GUT 中往往是 $p \to e^+\pi^0$ 而在超对称 GUT 中常由 $p \to K^+\bar{\nu}$ 主导。
- **L3 判据**：验证 $\mathbf{\bar{5}} = d_R^c \oplus L_L$ 与 $\mathbf{10} = Q_L \oplus u_R^c \oplus e_R^c$ 在 $SU(3)_c \times SU(2)_L \times U(1)_Y$ 下的量子数分解，利用 $\text{Tr}(T_3^2) = \text{Tr}(Y_{\text{GUT}}^2)$ 导出 $g_1 = \sqrt{5/3} g'$ 及树图 $\sin^2\theta_W = 3/8$；用单圈 RGE 联立方程估算标准模型与 MSSM 下 $\alpha_1, \alpha_2, \alpha_3$ 的汇交点与低能 $\sin^2\theta_W(m_Z)$ 预言；从 $d=6$ 算符估算 $M_X \sim 10^{16}\text{ GeV}$ 对应的质子寿命量级。
- **L4 判据**：能计算两圈 RGE 与 GUT 标度阈值修正对耦合统一的影响，并利用有效算符 RGE 跑动与格点 QCD 强子矩阵元（$\langle \pi^0 | (ud)_R u_L | p \rangle$）精确评估特定 $SO(10)$ 破缺链（含中间 Pati-Salam 标度）的质子寿命与轻子生成兼容性。

#### 常见“伪懂陷阱”
1. **认为“非超对称大统一已经被实验彻底证伪”**：被最小单步破缺 $SU(5)$ 排除的只是最简版本；一旦在非超对称 $SO(10)$ 中存在中间破缺标度（如 $M_{\text{PS}} \sim 10^{11}\text{–}10^{13}\text{ GeV}$）或在 $SU(5)$ 中加入额外轻标量/费米子碎片，非超对称 GUT 依然可以实现规范统一并满足质子寿命限制。
2. **忘记计算 $\sin^2\theta_W$ 统一时 $U(1)_Y$ 的规范归一化因子 $\sqrt{5/3}$**：直接画 $g_3, g_2, g'$ 的跑动曲线根本不会在 $M_{\text{GUT}}$ 交汇，必须将超荷生成元按统一群内嵌归一到与 $SU(3)_c, SU(2)_L$ 相同的 Dynkin 指标。

#### 经典教材与综述锚点
- Langacker, *Grand Unified Theories and Proton Decay*, Physics Reports 72 (1981)
- Georgi, *Lie Algebras in Particle Physics* (含 $SU(5)$ 与 $SO(10)$ 经典章节)
- Slansky, *Group Theory for Unified Model Building*, Physics Reports 79 (1981)
- PDG Review: *Grand Unified Theories*

---

### EW3.7 SMEFT / HEFT 系统化全局拟合与重整化
- **分层**：`[核心必通]` | **前置依赖**：`F3.6`, `QCD3.1`, `QCD3.7`, `EW1.3`, `EW1.4`, `EW1.5`, `EW2.2`, `EW2.4`, `EW2.6`, `EW3.1`, `EW3.3`, `EW3.6` | **解锁下游**：`QCD5.1`, `EW3.8`, `EW4.1`, `EW4.3`, `EW4.7`, `EW5.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 标准模型有效场论（SMEFT）基础：以线性 $SU(2)_L$ 希格斯二重态 $H$ 构建按质量维数展开的拉氏量 $\mathcal{L}_{\text{SMEFT}} = \mathcal{L}_{\text{SM}} + \frac{c^{(5)}}{\Lambda}\mathcal{O}^{(5)} + \sum_i \frac{c_i^{(6)}}{\Lambda^2}\mathcal{O}_i^{(6)} + \dots$
- Warsaw 基（Grzadkowski et al.）无冗余维数-6 算符分类（8 类算符：$X^3, H^6, H^4 D^2, \psi^2 H^3, X^2 H^2, \psi^2 X H, \psi^2 H^2 D, \psi^4$；单代 59 个重子数守恒算符，三代 2499 个实参数）与 Hilbert Series 计维方法；与 SILH 基、HISZ 基的关系
- SMEFT 一圈完整反常维度矩阵（Jenkins-Manohar-Trott, JMT）与跨标度 RGE 混合：为何高能标仅开启某单个算符（如顶夸克四费米子算符）在电弱标度会通过顶 Yukawa/QCD 跑动混合进 $S, T$、$H \to \gamma\gamma$ 或味物理观测量
- 紫外匹配系统化：树图匹配字典（de Blas et al.）、泛函方法（Covariant Derivative Expansion / CDE、单圈自动化工具 Matchete / Matchmakereft）与从 SMEFT 到低能弱有效理论（LEFT / WET）在电弱标度 $\mu \sim m_W$ 的匹配
- SMEFT vs HEFT（Higgs Effective Field Theory，非线性实现）：物理判别核心在于标量流形（Scalar manifold）几何在 $H = 0$（电弱对称恢复点）是否光滑解析；何时必须用 HEFT（存在未退耦重粒子，其质量完全来自电弱破缺 VEV，如第四代手征费米子或 $\xi \sim \mathcal{O}(1)$ 强复合态）
- 多部门全局拟合策略（LHC 希格斯 + 双玻色子 + 顶夸克 + LEP EWPO + 味物理）：线性截断 $\mathcal{O}(1/\Lambda^2)$ vs 含平方项 $\mathcal{O}(1/\Lambda^4)$ 的一致性评估、维数-8 算符误差、盲方向（Flat directions）与味假设（$U(3)^5$ vs MFV vs $U(2)^5$ 顶专项）

#### 硬核自检判据
- **L2 判据**：拿到一个具体维数-6 算符（如 $\mathcal{O}_{HWB} = H^\dagger \tau^I H W_{\mu\nu}^I B^{\mu\nu}$ 或 $\mathcal{O}_{uG}$），能立刻说出它修正哪些物理过程、是否产生随能量增长的 $E^2/\Lambda^2$ 振幅增强、以及在一般弱耦合紫外理论中它是树图产生还是圈图产生（Tree/Loop classification）。
- **L3 判据**：利用运动方程（EOM）与分部积分（IBP）演示如何把冗余算符（如 $(D_\mu W^{\mu\nu})^I (H^\dagger i \overleftrightarrow{D}_\nu^I H)$）约化到 Warsaw 基，并注意在圈级匹配中必须先在 Green's 基保留冗余算符再做场重定义；推导 $\mathcal{O}_{HD}, \mathcal{O}_{HWB}$ 与 Oblique 参数 $T, S$ 的精确系数关系；推导一个重标量单态或重矢量玻色子 $Z'$ 积分掉后的树图维数-6 匹配系数。
- **L4 判据**：能用自动化工具链（如 Matchete + Wilson + SMEFiT/Fitmaker）完成从具体紫外 BSM 模型到单圈 SMEFT 匹配、RGE 跑动到 $m_Z / m_b$、再到多实验数据联合似然拟合的完整流程，并定量检验 EFT 有效截断条件（$E_{\max} < \Lambda$）与维数-8 干扰。

#### 常见“伪懂陷阱”
1. **在 SMEFT 拟合中随意加入 $|A_{\text{dim-6}}|^2 \sim \mathcal{O}(1/\Lambda^4)$ 平方项却断言结果完备**：在 $\mathcal{O}(1/\Lambda^4)$ 阶，维数-8 算符与标准模型振幅的干涉 $2\text{Re}(A_{\text{SM}}^* A_{\text{dim-8}})$ 与维数-6 平方项同阶；保留平方项仅在强耦合紫外（$c_6 \gg g_{\text{SM}}^2$）或标准模型螺旋度压低道有物理合理性，必须把线性与二次拟合差异作为理论截断误差。
2. **混淆“用 EOM 约化算符”与“高阶微扰下场重定义”**：树图水平直接代入经典 EOM 成立，但到了单圈（或维数-8 阶），精确消去冗余算符必须做非线性场重定义，这会产生额外的双算符插入或接触项，直接套线性 EOM 会遗漏 $\mathcal{O}(1/\Lambda^4)$ 项。
3. **误以为 HEFT 只是把 SMEFT 换成了极坐标写法的等价理论**：虽然任何 SMEFT 都可写成 HEFT 的特例，但反之不成立；当标量场空间在 $H=0$ 处存在奇点（非退耦新物理）时，SMEFT 展开完全发散，只能使用 HEFT（且此时 $h^n$ 多希格斯耦合不再受线性关联约束）。

#### 经典教材与综述锚点
- Brivio & Trott, *The Standard Model as an Effective Field Theory*, Physics Reports 793 (2019)
- Grzadkowski, Iskrzyński, Misiak & Rosiek, *Dimension-Six Terms in the Standard Model Lagrangian*, JHEP 10 (2010) (Warsaw Basis)
- Jenkins, Manohar & Trott, *Renormalization Group Evolution of the Standard Model Dimension Six Operators I–III*, JHEP (2013–2014)
- Cohen, Craig, Lu & Sutherland, *Is SMEFT Enough?*, JHEP 03 (2021)

---

### EW3.8 BSM 唯象搜寻方法与统计极限工具
- **分层**：`[跨界接口]` | **前置依赖**：`QCD5.3`, `QCD5.5`, `QCD6.6`, `EW1.3`, `EW1.7`, `EW3.2`, `EW3.3`, `EW3.5`, `EW3.7`, `EW6.6` | **解锁下游**：`EW4.6`, `EW5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 频率学派假设检验核心框架：Profile Likelihood Ratio（剖面似然比）检验统计量 $q_\mu, \tilde{q}_\mu, q_0$，Nuisance Parameters（冗余/系统误差参数）的处理与 Wilks 定理渐近公式（Cowan-Cranmer-Gross-Vitells, CCGV）
- $\text{CL}_s$ 方法（$\text{CL}_s = \text{CL}_{s+b} / \text{CL}_b$）：为何高能物理实验用 $\text{CL}_s < 0.05$ 而不是纯 $p_{s+b} < 0.05$（防止本底向下涨落导致对毫无灵敏度的信号给出虚假排除），巴西带（Brazil Band：预期中位线及 $\pm 1\sigma, \pm 2\sigma$）的精确统计含义
- 显著度与全局效应：局部 $p$-值（Local significance $Z_0 = \sqrt{q_0}$）vs 全局 $p$-值（Look-Elsewhere Effect / Gross-Vitells 试验因子修正）
- BSM 理论重解释（Recasting）工具链生态：
  - 基于快速探测器模拟（Delphes）与事件级复现：CheckMATE、MadAnalysis 5、GAMBIT（ColliderBit）
  - 基于简化模型效率图与快速截面上限：SModelS
  - 基于官方公开完整似然函数与统计模型：pyhf（HistFactory JSON 似然）、Spey、Simplified Likelihoods（相关矩阵误差传播）
- 前沿模型无关搜寻：高能物理异常检测（Anomaly Detection，如弱监督 CWoLa、自编码器）与数据驱动本底估计（ABCD 方法、Sideband 拟合）的基本假设与失效边界

#### 硬核自检判据
- **L2 判据**：看懂任意 ATLAS/CMS 排除图中的观测线、预期中位线、绿/黄巴西带及“观测线比预期强 $2\sigma$”的统计解读；能分清“单信号区近似 $\text{CL}_s$”与“多箱联合相关似然（pyhf JSON）”在重解释多通道搜寻中的巨大精度差别。
- **L3 判据**：在给定计数实验（观测数 $n$、本底均值 $b$ 及系统误差 $\sigma_b$）下，手写泊松+高斯约束似然函数，推导 Asimov 数据集（$n = s + b$ 或 $n = b$）下的渐近发现显著度近似公式 $Z_A = \sqrt{2\left[(s+b)\ln\left(1+\frac{s}{b}\right)-s\right]}$（及含 $\sigma_b$ 推广），并解释为何朴素 $s/\sqrt{b}$ 在 $s \sim b$ 或小计数区严重失真；独立跑通一个完整 Recasting 闭环（UFO 模型 $\to$ MadGraph5+Pythia8 $\to$ MadAnalysis 5 / CheckMATE / pyhf 输出 95% CL 排除曲线）。
- **L4 判据**：能组合多个统计独立的 LHC 搜寻分析与精密观测量构造全局联合似然函数（避免重叠信号区重复计数），诊断 Asimov 渐近近似在极小本底计数区（$b \lesssim 1$）的失效并切换至 Toy Monte Carlo 采样。

#### 常见“伪懂陷阱”
1. **在极低本底（如 $b = 0.2$）的新物理搜寻中直接套用 $s/\sqrt{b}$ 或无界渐近公式**：当本底期望远小于 1 时，$s/\sqrt{b}$ 会给出荒谬的超高显著度，且 Wilks 定理渐近分布失效，必须使用精确泊松统计或 Toy MC 计算 $p$-值与 $\text{CL}_s$。
2. **把“多个信号区分别独立算 $s/\sqrt{b}$ 取最大”或“忽略箱间系统误差相关性直接相加 $\chi^2$”当作严格联合极限**：当分析存在几十个相关信号箱（如现代 SUSY/BSM 搜索）时，忽略相关性往往会让排除界偏松或偏紧数倍；正确做法是使用实验组发布的 pyhf 完整似然或协方差矩阵。
3. **把某单个质量点上出现的 $3\sigma$ 局部超出直接当成 $99.7\%$ 发现概率**：一方面 $p$-值是“假定纯本底时出现如此极端数据的概率”而非“本底假设为真的概率”（检察官谬误），另一方面扫过宽质量区间必须扣除 Look-Elsewhere Effect 的试验因子。

#### 经典教材与综述锚点
- Cowan, Cranmer, Gross & Vitells, *Asymptotic Formulae for Likelihood-Based Tests of New Physics*, Eur. Phys. J. C 71 (2011)
- Cowan, *Statistical Data Analysis* (Oxford University Press)
- Read, *Presentation of Search Results: The $\text{CL}_s$ Technique*, J. Phys. G 28 (2002)
- Kraml et al. (LHC Reinterpretation Forum), *Reinterpretation of LHC Results for New Physics: Status and Recommendations*, SciPost Phys. 12 (2022)
- PDG Review: *Statistics*
