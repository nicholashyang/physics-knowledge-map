---
module: "EW4"
domain: "03_HEP_PH_EW_BSM"
title: 精密前沿、中微子与强度前沿
node_count: 7
core_count: 0
branch_count: 5
interface_count: 2
tags:
  - hep-ph
  - neutrinos
  - edm
  - muon-g-2
  - quantum-sensors
  - intensity-frontier
  - flavor-anomalies
---

# EW4 · 精密前沿、中微子与强度前沿（Precision Frontiers, Neutrino & Intensity）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块聚焦高能对撞能量前沿之外的精密测量与强度前沿（Intensity & Precision Frontiers）：从非标准中微子相互作用（NSI）、无菌中微子/重中性轻子与天体中微子集体味演化，到强子/原子电偶极矩（EDM）、缪子反常磁矩与轻子味破坏、桌面量子传感器探针、前向对撞机/束流倾倒设施，以及味反常的色散非局域理论解析。此处若在多标度 EFT 跑动匹配、非微扰强子矩阵元不确定度或高密度中微子多体动力学中存在“伪懂”，极易把实验统计涨落或强子系统误差误判为 BSM 信号。

---

## 模块内部依赖图

```mermaid
flowchart LR
    EW4_1["EW4.1 NSI、无菌中微子与重中性轻子"]
    EW4_2["EW4.2 天体与宇宙学中微子物理"]
    EW4_3["EW4.3 强子与原子 EDM 精密探针"]
    EW4_4["EW4.4 缪子物理与带电轻子前沿"]
    EW4_5["EW4.5 量子传感器与桌面实验探寻 BSM"]
    EW4_6["EW4.6 前向物理与束流倾倒设施"]
    EW4_7["EW4.7 味反常与轻子味普适性前沿"]

    EW4_1 --> EW4_2
    EW4_1 --> EW4_6
    EW4_3 --> EW4_5
    EW4_4 --> EW4_6
    EW4_4 --> EW4_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **EW4.1** | 非标准中微子相互作用（NSI）、无菌中微子与重中性轻子（HNL、短基线异常、CE$\nu$NS 与 DUNE/JUNO/Hyper-K 前沿） | `[分支拓展]` | `QCD8.3`, `EW2.5`, `EW2.6`, `EW3.5`, `EW3.7` | `EW4.2`, `EW4.6` | 待测 | L2 |
| **EW4.2** | 天体与宇宙学中微子物理（超新星集体快速味转换、太阳/大气中微子、IceCube 超高能中微子与 C$\nu$B） | `[分支拓展]` | `EW2.5`, `EW4.1`, `COS2.2`, `COS3.3` | — | 待测 | L2 |
| **EW4.3** | 强子与原子电偶极矩（EDM）精密探针（中子/电子/抗磁原子 EDM 的 EFT 跑动链条与核 Schiff 矩） | `[分支拓展]` | `QCD3.2`, `QCD3.7`, `QCD8.3`, `EW2.3`, `EW3.4`, `EW3.7`, `EW6.3` | `EW4.5`, `EW5.4` | 待测 | L2 |
| **EW4.4** | 缪子物理与带电轻子前沿（Mu2e/COMET $\mu\to e$ 转换、缪子对撞机潜力、$(g-2)_\mu$ 格点 vs $e^+e^-$ HVP 张力解析） | `[分支拓展]` | `QCD4.4`, `QCD4.6`, `EW1.5`, `EW1.6`, `EW2.7` | `EW4.6`, `EW4.7` | 待测 | L2 |
| **EW4.5** | 量子传感器与桌面实验探寻 BSM（核钟 $^{229}\text{Th}$ 测常数变化、第五力检验、磁力计/腔体寻超轻暗物质与轴子） | `[跨界接口]` | `F8.4`, `EW3.4`, `EW4.3`, `COS3.2`, `QP2.7`, `QP3.3`, `QP3.6`, `QP7.2` | `EW5.1` | 待测 | L2 |
| **EW4.6** | 强子对撞机前向物理与束流倾倒设施（FASER/FPF、SHiP/NA62/Belle II 暗区与 LLP 互补性） | `[跨界接口]` | `QCD1.3`, `QCD1.8`, `EW3.5`, `EW3.8`, `EW4.1`, `EW4.4`, `EW6.5`, `EW6.6` | `EW5.2`, `EW5.6` | 待测 | L2 |
| **EW4.7** | 味反常与轻子味普适性前沿理论解析（$R_{D^{(*)}}$、$b\to s\ell\ell$ 非局域色散分析、轻夸克 Leptoquark 与 $Z'$ 全局检验） | `[分支拓展]` | `QCD3.3`, `QCD3.7`, `QCD4.1`, `QCD4.4`, `EW2.4`, `EW3.7`, `EW4.4` | `EW5.4` | 待测 | L2 |

---

## 节点详细档案

### EW4.1 非标准中微子相互作用（NSI）、无菌中微子与重中性轻子（HNL、短基线异常、CE$\nu$NS 与 DUNE/JUNO/Hyper-K 前沿）
- **分层**：`[分支拓展]` | **前置依赖**：`QCD8.3`, `EW2.5`, `EW2.6`, `EW3.5`, `EW3.7` | **解锁下游**：`EW4.2`, `EW4.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 中性流与带电流非标准中微子相互作用（NC-NSI 与 CC-NSI）：低能四费米子有效拉氏量参数化 $\varepsilon_{\alpha\beta}^{f P}$、生产/探测端 NSI 与传播物质势 NSI 的哈密顿量修正；LMA-Dark 简并（Generalized Mass Ordering Degeneracy：$\theta_{12} \leftrightarrow \pi/2 - \theta_{12}$ 与 $\Delta m_{31}^2 \leftrightarrow -\Delta m_{31}^2$ 同时伴随大 $\varepsilon_{ee} \sim \mathcal{O}(1)$ 转换）
- 相干弹性中微子-原子核散射（CE$\nu$NS，COHERENT / CONUS）：低动量转移 $q R_A \lesssim 1$ 下的相干增强（截面正比于弱荷平方 $Q_W^2 \approx N^2$）、核形状因子（Helm / Klein-Nystrand）与中子皮厚度不确定度、利用 CE$\nu$NS 打破振荡实验中的 LMA-Dark 简并及检验轻媒介子（$Z'$、暗光子）
- eV 级无菌中微子（Sterile Neutrinos）与短基线异常：LSND、MiniBooNE、反应堆反中微子异常（RAA）与镓异常（BEST）的统计张力；$3+1$ 混合下外观实验（Appearance $\nu_\mu \to \nu_e$）与消失实验（Disappearance $\nu_e \to \nu_e, \nu_\mu \to \nu_\mu$，如 IceCube / MINOS+ / Daya Bay / PROSPECT）之间著名的 $\sin^2 2\theta_{\mu e} \le \frac{1}{4}\sin^2 2\theta_{ee}\sin^2 2\theta_{\mu\mu}$ 内部矛盾
- $\text{MeV}$–$\text{GeV}$ 标度重中性轻子（Heavy Neutral Leptons, HNL）：作为低标度 Seesaw 与暗区传送门（Neutrino Portal）的混合参数 $|U_{\alpha N}|^2$ 唯象，介子轻子衰变（$\pi, K, D, B \to \ell N$）中的螺旋度压低解除效应、质谱重构与位移顶点搜寻，以及大爆炸核合成（BBN）与超新星能量损失对小 $|U_{\alpha N}|^2$ 的宇宙学边界
- 下一代中微子实验互补性：DUNE（长基线 LArTPC 测 $\delta_{\text{CP}}$、质量序及 $\nu_\tau$ 外观/NSI）、Hyper-Kamiokande（大体积水切伦科夫高统计 $\delta_{\text{CP}}$ 与质子衰变）、JUNO（中基线反应堆精密测定 $\Delta m_{21}^2, \theta_{12}$ 与无需物质效应干扰的质量序干涉峰）

#### 硬核自检判据
- **L2 判据**：能清晰区分中性流传播 NSI 与带电流源/探测端 NSI 在振荡概率中的物理体现，解释为何 CE$\nu$NS 实验能有效打破长基线中微子振荡的 LMA-Dark 简并，并能准确概括为何“$3+1$ 轻无菌中微子模型同时拟合外观与消失实验”在全局统计上遭遇严重破产。
- **L3 判据**：从 SMEFT 维数-6（以及允许轻暗媒介子的 $\nu$SMEFT）算符出发，分析为何无规范破缺的普通 SMEFT 会将带电轻子味破坏（cLFV）与中微子 NSI 强耦合（除非存在暗标量或特定树图抵消，如带电单态/双二重态等）；手推包含物质 NSI 矩阵 $\varepsilon_{\alpha\beta}$ 的三味有效哈密顿量，并证明质量序反转 $\Delta m_{31}^2 \to -\Delta m_{31}^2$ 配合特定 $\varepsilon$ 替换和 $\theta_{12} \to \pi/2 - \theta_{12}$、$\delta_{\text{CP}} \to \pi - \delta_{\text{CP}}$ 在真空+物质振荡中的精确简并变换；估算 MeV–GeV HNL 的主要两体与三体衰变宽度与固有衰变长度 $c\tau_N$。
- **L4 判据**：能评估标准模型单圈弱电辐射修正、核响应截面建模（如 Ar/O 靶核的 MEC/2p2h、FSI 末态相互作用与中微子能量重建偏倚）对 DUNE/HK 提取 $\delta_{\text{CP}}$ 与限制 NSI 的系统误差影响，并在全局统计拟合框架中联合振荡、散射（CHARM/NuTeV/COHERENT）与 LHC 单喷注/双轻子界限。

#### 常见“伪懂陷阱”
1. **将所有低能 NSI 参数 $\varepsilon_{\alpha\beta}$ 当作互相独立的自由唯象参数**：由于 $SU(2)_L$ 规范不变性，绝大多数产生大中微子 NSI 的重紫外媒介子（$M_{\text{UV}} \gg v$）会同步诱导受严格限制的带电轻子 FCNC 或四轻子算符；要获得 $\mathcal{O}(0.1\text{–}1)$ 的大 NSI 而不触犯 cLFV 边界，通常需要低于电弱标度的轻媒介子（如 $M_{Z'} \sim 10\text{ MeV}\text{–}\text{GeV}$）或精密的对称性抵消构造。
2. **忽略短基线实验（如 MiniBooNE）中电子类事例的多重本底解释与 $3+1$ 全球张力**：仅凭 $\nu_\mu \to \nu_e$ 超出便断言存在 eV 级无菌中微子，却无视单独 $\nu_\mu$ 消失与 $\nu_e$ 消失实验对 $|U_{\mu 4}|^2 |U_{e 4}|^2$ 的乘积上限已远低于外观异常所需混合角；同时误以为无菌中微子是轻中性轻子的唯一可能，忽略了辐射光子产生或暗扇区衰变等非振荡解释。
3. **认为在 CE$\nu$NS 中中微子散射截面“永远精确无核物理误差”**：虽然弱荷矢量耦合受核同位旋保护且在 $q \to 0$ 时精确，但有限动量转移下的中子密度分布均方根半径 $R_n$（中子皮）在 $1\text{–}3\%$ 精度水平上直接进入 Helm 形状因子，成为未来精测 $\sin^2\theta_W$ 与 NSI 的关键理论系统误差源。

#### 经典教材与综述锚点
- Giunti & Kim, *Fundamentals of Neutrino Physics and Astrophysics*
- Farzan & Tórtola, *Neutrino oscillations and Non-Standard Interactions*, Front. Phys. 6 (2018)
- Abdullahi et al., *The present and future status of heavy neutral leptons*, J. Phys. G 50 (2023)
- Dasgupta & Kopp, *Sterile Neutrinos*, Physics Reports 928 (2021)

---

### EW4.2 天体与宇宙学中微子物理（超新星集体快速味转换、太阳/大气中微子、IceCube 超高能中微子与 C$\nu$B）
- **分层**：`[分支拓展]` | **前置依赖**：`EW2.5`, `EW4.1`, `COS2.2`, `COS3.3` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 超新星（CCSN）内部致密中微子气体与集体味演化（Collective Flavor Evolution）：中微子-中微子前向散射非线性自相互作用哈密顿量 $H_{\nu\nu} \propto \sqrt{2} G_F \int d\mathbf{q}\, (1 - \hat{\mathbf{p}}\cdot\hat{\mathbf{q}}) (\rho_{\mathbf{q}} - \bar{\rho}_{\mathbf{q}})$
- 慢转换（Slow flavor conversions，与 $\omega = \Delta m^2/(2E)$ 相关）与快速味转换（Fast Flavor Conversions, FFC）：由电子轻子数角分布交叉（ELN Crossing，即 $\nu_e$ 与 $\bar{\nu}_e$ 在某些传播方向流占优符号翻转）驱动、增长率正比于 $\mu \sim \sqrt{2} G_F n_\nu \gg \omega$ 的纳秒/厘米级味不稳定性；色散关系稳定性分析与多角度非线性碰撞/量子动力学方程（QKE）耦合
- 太阳与大气中微子的精密前沿：Borexino 对太阳 CNO 循环中微子的实测与太阳金属丰度问题（High-Z vs Low-Z）；大气中微子振荡层析（Oscillograms）与地球核心密度/成分测量（IceCube Upgrade / KM3NeT-ORCA）
- 超高能（TeV–PeV–EeV）天体物理中微子（IceCube / KM3NeT）：$\text{PeV}$ 天体物理扩散流、Glashow 共振（$\bar{\nu}_e + e^- \to W^-$ 于 $E_\nu \approx 6.3\text{ PeV}$）、味三角形（Flavor Triangle $(f_e : f_\mu : f_\tau)_\oplus$）反演源区加速机制（$\pi$-衰变 $1:2:0 \to 1:1:1$ vs 中子衰变/阻尼缪子）及量子退相干、洛伦兹破缺与暗物质-中微子散射检验
- 宇宙背景中微子（C$\nu$B）：$T_\nu \approx 1.95\text{ K}$ 的非相对论遗迹中微子能谱、宇宙学结构形成对中微子绝对质量和 $\sum m_\nu$ 与 $N_{\text{eff}}$ 的限制、引力成团效应，以及 PTOLEMY 氚 $\beta$ 衰变端区俘获实验探测方案与量子力学局域化/能量分辨率物理挑战

#### 硬核自检判据
- **L2 判据**：能讲清超新星核心中微子为何不能只用普通的 MSW 绝热近似处理，准确说出 ELN 交叉（ELN crossing）触发快速味转换的必要条件与特征时空尺度（cm / ns vs km）；能写出 $E_\nu \approx m_W^2 / (2 m_e) \approx 6.3\text{ PeV}$ 的 Glashow 共振条件，并说明味三角形测量如何区分天体源区物理与传播 BSM 效应。
- **L3 判据**：从平均场极化矢量（Bloch/Flavor Isospin 矢量）形式写出两味中微子自相互作用运动方程，分析双极不稳定性（Bipolar instability）或用线性稳定性分析（$f(\mathbf{v}, t, \mathbf{r}) \sim e^{-i(\Omega t - \mathbf{K}\cdot\mathbf{r})}$）导出快速味转换的本征频散关系，说明为什么速度相关的 $(1 - \mathbf{v}_{\mathbf{p}}\cdot\mathbf{v}_{\mathbf{q}})$ 因子是角分布不稳定性与各向同性对称性破缺的关键；推导宇宙学 C$\nu$B 退耦后由于正负电子湮灭导致的温度比 $T_\nu / T_\gamma = (4/11)^{1/3}$ 及自由流尺度对物质功率谱的压低。
- **L4 判据**：能分析超新星流体力学模拟中弱碰撞（$\beta$ 过程吸收/发射）与快速味转换共存时的量子动力学方程（QKE）耦合机制及其对中微子加热复活激波（Neutrino-driven explosion）与 $r$-过程核合成质子-中子比 $Y_e$ 的反馈；能评估 PTOLEMY 方案中固体基质零点运动（Heisenberg 不确定性拓宽）对区分 C$\nu$B 俘获峰与氚 $\beta$ 衰变连续谱端点的定量限制。

#### 常见“伪懂陷阱”
1. **将超新星快速味转换（FFC）误认为由质量平方差 $\Delta m^2$ 驱动或只发生在激波外围的低密度区**：FFC 本质上是真空质量项 $\omega \to 0$ 极限下的集体自相互作用不稳定性，其发生不直接依赖 $\Delta m^2$（仅需要微小扰动种子），增长率由中微子数密度 $\mu \sim \sqrt{2} G_F n_\nu$ 决定，因而可直接发生在核心中微子球（Neutrinosphere）附近并改写流体动力学热力学条件。
2. **以为 IceCube 测到的高能中微子味比在地球上“一定精确等于 $1:1:1$”**：即便源区为标准 $\pi$ 衰变 $1:2:0$，非零的 $\theta_{23} \neq \pi/4$、$\theta_{13} \neq 0$ 与 $\delta_{\text{CP}}$ 会使地球处味比偏离纯民主混合；且一旦计入高能处缪子同步辐射能量损失（Muon-damped source，$0:1:0$）或中子衰变源（$1:0:0$），味三角形允许区域各不相同。
3. **误以为宇宙学 CMB+BAO 对 $\sum m_\nu$ 的严格限制与实验室 $\beta$ 衰变/无中微子双贝塔衰变限制相互矛盾时可直接否定宇宙学**：宇宙学中微子质量测量高度依赖早期暗能量、暗能量状态方程 $w(z)$、大尺度结构非线性建模以及与光学深度 $\tau_{\text{reio}}$ 的简并；此外非标准中微子衰变或与暗物质/暗能量耦合可显著放松甚至改写“标准 $\Lambda$CDM $\sum m_\nu$ 上限”。

#### 经典教材与综述锚点
- Tamborra & Shalgar, *New Developments in Flavor Evolution of a Dense Neutrino Gas*, Annu. Rev. Nucl. Part. Sci. 71 (2021)
- Giunti & Kim, *Fundamentals of Neutrino Physics and Astrophysics*, Ch. 15–17
- Ackermann et al., *High-energy and ultra-high-energy neutrinos: A Snowmass white paper*, JHEAp 36 (2022)
- Raffelt, *Stars as Laboratories for Fundamental Physics*

---

### EW4.3 强子与原子电偶极矩（EDM）精密探针（中子/电子/抗磁原子 EDM 的 EFT 跑动链条与核 Schiff 矩）
- **分层**：`[分支拓展]` | **前置依赖**：`QCD3.2`, `QCD3.7`, `QCD8.3`, `EW2.3`, `EW3.4`, `EW3.7`, `EW6.3` | **解锁下游**：`EW4.5`, `EW5.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 永久电偶极矩（EDM）$H_{\text{EDM}} = -d\, \mathbf{S}/S \cdot \mathbf{E}$ 的分立对称性本质：同时破坏宇称 $P$ 与时间反演 $T$（在 CPT 守恒下等价于 CP 破坏）；为何标准模型 CKM 相位诱导的电子 EDM（$d_e^{\text{CKM}} \sim 10^{-35}\text{–}10^{-38}\ e\cdot\text{cm}$）与中子 EDM（$d_n^{\text{CKM}} \sim 10^{-31}\text{–}10^{-32}\ e\cdot\text{cm}$）极其微弱，从而成为几乎“零标准模型本底”的新物理探针
- 从紫外 BSM 到低能实验的多标度 EFT 跑动与匹配完整链条：
  - 紫外标度 $\Lambda$ $\xrightarrow{\text{SMEFT RGE}}$ 电弱标度 $m_W$：涵盖四费米子半轻子/纯夸克 CPV 算符、轻子/夸克电偶极矩（EDM）与色电偶极矩（cEDM）、三胶子 Weinberg 算符 $G\tilde{G}G$ 以及希格斯 CPV 算符（Barr-Zee 两圈图对 $d_e$ 和 $d_q$ 的主导贡献）
  - $m_W$ 匹配至 LEFT 并通过 QCD/QED RGE 跑动至 $\mu \sim 1\text{–}2\text{ GeV}$：算符混合（如 Weinberg 算符向 cEDM 的混合、四夸克 CPV 算符与夸克 EDM 的交叉混合）
- 非微扰强子物理与核物理映射：
  - 强子层：手征微扰理论（ChPT）、QCD 求和规则与格点 QCD 将 $\bar{\theta}$、$d_q$、$\tilde{d}_q$ 和 Weinberg 算符映射为核子 EDM $d_n, d_p$ 与 CP 奇异 $\pi NN$ 耦合 $\bar{g}_{\pi NN}^{(0,1,2)}$
  - 核/原子/分子层：Schiff 屏蔽定理（点状带电核在静态外电场下内部平均电场为零导致的 EDM 屏蔽）及其有限核体积/磁性破缺，产生抗磁原子（$^{199}\text{Hg}, ^{129}\text{Xe}, ^{225}\text{Ra}$）中的核 Schiff 矩 $S_A$；顺磁原子/分子（$\text{HfF}^+, \text{ThO}, \text{YbF}$）中依赖相对论增强因子的有效内电场 $\mathcal{E}_{\text{eff}} \sim 10\text{–}100\text{ GV/cm}$ 与分子轨道结构对 $d_e$ 和标量-赝标量电子-核子耦合 $C_S$ 的极大放大
- 多系统互补性与全球拟合：结合顺磁分子（探 $d_e, C_S$）、中子 EDM（探 $d_q, \tilde{d}_q, \bar{\theta}, w$）与抗磁原子（探 $\bar{g}_{\pi NN}, \tilde{d}_q, C_T, C_P$）解开高维 CP 破坏参数空间盲方向

#### 硬核自检判据
- **L2 判据**：能讲清为什么在测量分子/原子 EDM 时并非真的对单个中性原子直接测量宏观电偶极矩，而是依靠极性分子内巨大的有效电场 $\mathcal{E}_{\text{eff}}$ 或强相对论 $Z^3$ 增强效应；能定性说明为何三胶子 Weinberg 算符与夸克色电偶极矩都对中子 EDM 和抗磁原子 Schiff 矩有核心贡献，以及为何需要多种核/原子体系共同限定 CPV 空间。
- **L3 判据**：推导 Schiff 屏蔽定理在一维/三维非相对论静电哈密顿量下的严格成立条件，并指出是哪两项修正（有限核尺寸导致的电偶极-电荷分布不重合与核磁矩/相对论效应）破坏了屏蔽从而定义出 Schiff 矩 $S_A$；利用手征微扰理论写出 $\bar{\theta}$ 项旋转进夸克质量后如何通过 $\pi$ 介子圈图（对数增强项 $\ln(m_\pi/\Lambda_\chi)$）贡献中子 EDM $d_n(\bar{\theta})$；在重物理耦合下估算出两圈 Barr-Zee 图对 $d_e$ 压低与直接单圈图相比何以在手征压低模型中反而占主导。
- **L4 判据**：能完整追踪一个具体紫外 CPV 模型（如复二希格斯二重态 CPV-2HDM 或带复相位的轻夸克模型）通过 SMEFT $\to$ LEFT 跑动、Barr-Zee 匹配、以及手征/核矩阵元误差传递至实验可观测量 $(d_e, C_S, d_n, d_{\text{Hg}})$ 的定量误差预算，并评估核结构理论误差（如 $^{199}\text{Hg}$ Schiff 矩矩阵元数倍不确定度）对紫外参数排除界的影响。

#### 常见“伪懂陷阱”
1. **认为“只做实验高精度测出单一系统（如仅 $\text{HfF}^+$ 或仅中子）的更紧上限就能孤立锁定某个 CPV 参数”**：在一般 EFT 框架下，实验观测量往往是十余个低能算符的线性组合；单单测 $d_e$ 上限事实上约束的是 $d_e$ 与半轻子标量-赝标量耦合 $C_S$ 的线性组合（因此 $\text{HfF}^+$ 与 $\text{ThO}$ 的斜率差异本身就能分离 $d_e$ 与 $C_S$），而中子/汞 EDM 则存在 $\bar{\theta}$、cEDM 与四夸克算符间的强烈抵消盲区。
2. **忽略抗磁原子核物理与 QCD 强子矩阵元的巨大理论不确定度**：例如目前用不同核多体方法计算 $^{199}\text{Hg}$ 由 $\bar{g}_{\pi NN}^{(1)}$ 诱导的 Schiff 矩仍存在接近一个数量级的不确定性甚至符号争议；做 BSM 排除边界时若只取中心值而忽略核矩阵元误差带，会严重高估探测能标。
3. **认为标准模型 CKM 贡献对 EDM 完全“绝无可能”通过长程强子物理变大**：虽然短程算符在 $d_e^{\text{CKM}}$ 中极小，但在强子与核子层面，长程双介子/重子共振中间态贡献会将 $d_n^{\text{CKM}}$ 抬升到 $\sim 10^{-32}\ e\cdot\text{cm}$（虽仍远小于当前灵敏度 $\sim 10^{-26}\ e\cdot\text{cm}$），而对于核分子系统中的高阶超精细/核极化效应需要仔细区分真 $T$-奇信号与普通极化效应。

#### 经典教材与综述锚点
- Engel, Ramsey-Musolf & van Kolck, *Electric dipole moments of nucleons, nuclei, and atoms: The Standard Model and beyond*, Prog. Part. Nucl. Phys. 71 (2013)
- Pospelov & Ritz, *Electric dipole moments as probes of new physics*, Annals Phys. 318 (2005)
- Chupp, Fierlinger, Ramsey-Musolf & Singh, *Electric dipole moments of atoms, molecules, nuclei, and particles*, Rev. Mod. Phys. 91 (2019)
- Alarcon et al., *Electric dipole moments and the search for new physics* (Snowmass White Paper)

---

### EW4.4 缪子物理与带电轻子前沿（Mu2e/COMET $\mu\to e$ 转换、缪子对撞机潜力、$(g-2)_\mu$ 格点 vs $e^+e^-$ HVP 张力解析）
- **分层**：`[分支拓展]` | **前置依赖**：`QCD4.4`, `QCD4.6`, `EW1.5`, `EW1.6`, `EW2.7` | **解锁下游**：`EW4.6`, `EW4.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 缪子反常磁矩 $a_\mu = (g-2)_\mu / 2$ 核心理论张力全解析：
  - 实验侧精度推进（BNL E821 + Fermilab Run-1/2/3 世界平均达到 $\sim 0.19\text{ ppm}$ 级别）与 QED（5 圈）/EW（2 圈）精确贡献
  - 强子真空极化（HVP, $a_\mu^{\text{HVP, LO}}$）的两条计算路线之争：数据驱动色散关系法（利用 $e^+e^- \to \text{hadrons}$ 截面的 R-ratio，包含 BaBar、KLOE 以及引发重大争议的 CMD-3 最新 $\pi^+\pi^-$ 测量）vs 从头算格点 QCD（BMW 2020/2024 等多家格点合作组在“窗函数 Window observables” $a_\mu^{\text{SD}}, a_\mu^{\text{W}}, a_\mu^{\text{LD}}$ 上的交叉比对与一致趋势）
  - 强子光-光散射（HLbL）：色散关系（$\pi^0/\eta/\eta'$ 极点、双介子态、短程夸克环约束）与格点 QCD 的协同收敛
  - HVP 增高对电弱精密拟合 $\Delta\alpha_{\text{had}}^{(5)}(M_Z^2)$ 的连带制约（不同能量窗对 $a_\mu$ 与 $\Delta\alpha_{\text{had}}$ 的权重差异）
- 原子核库仑场中的无辐射缪子-电子转换（$\mu^- N \to e^- N$，Mu2e 与 COMET）：探测单次事件灵敏度达 $\sim 10^{-17}$ 量级；与 $\mu \to e \gamma$、$\mu \to 3e$（MEG II / Mu3e）的互补性——不仅敏感于偶极算符（与 $\mu \to e\gamma$ 有确定比例关系），还能直接探测非光子企鹅与四费米子接触项（标量/矢量夸克流），且利用不同靶核（Al vs Au/Ti）的 $Z$ 依赖性和同位旋响应可反演底层的 BSM 算符手征结构与味结构
- 缪子对撞机（Muon Collider，质心能量 $\sqrt{s} = 3\text{–}10+\text{ TeV}$）物理潜力与技术物理基础：
  - 为何高能缪子对撞机既是“精确希格斯工厂”（$s$-道及高统计 VBF 产生双希格斯、测量三线性耦合 $\lambda_{hhh}$）又是“等效数十 TeV 质子对撞机的发现机器”（全部能量由基本点粒子携带，高能处电弱矢量玻色子融合 VBF 截面随 $\ln^2(s/m_W^2)$ 超过 $s$-道湮灭）
  - 高能电弱部部分子分布函数（EW PDFs / 有效 $W/Z/\gamma$ 近似）与辐射返还、束流诱发本底（BIB：缪子飞行衰变产生高能电子及同步辐射与中子簇射）对探测器时序与角度屏蔽的设计制约

#### 硬核自检判据
- **L2 判据**：能用数学权重核解释为什么 $a_\mu^{\text{HVP}}$ 被低能 $\pi^+\pi^-$（$\rho$ 共振区 $\lesssim 1\text{ GeV}$）主导，而 $\Delta\alpha_{\text{had}}^{(5)}(M_Z^2)$ 对中高能区更敏感，从而理解为何调整低能 HVP 并不必然破坏电弱全局拟合对 $m_W$ 和 $\sin^2\theta_{\text{eff}}$ 的预测；能讲出 Mu2e/COMET 相比 $\mu\to e\gamma$ 额外的独立算符灵敏度所在，并解释为何 $\sqrt{s}=10\text{ TeV}$ 的缪子对撞机被视为有效“电弱玻色子对撞机”。
- **L3 判据**：写出 HVP 领头阶色散积分公式 $a_\mu^{\text{HVP, LO}} = \frac{1}{4\pi^3} \int_{m_{\pi^0}^2}^\infty ds\, K(s)\, \sigma_{e^+e^- \to \text{hadrons}}^{(0)}(s)$，推导核函数 $K(s)$ 在 $s \gg m_\mu^2$ 时的渐近行为 $K(s) \sim \frac{m_\mu^2}{3s}$；利用核形状因子与偶极算符主导近似，推导 $\text{BR}(\mu^- N \to e^- N) / \text{BR}(\mu \to e \gamma) \approx \alpha_{\text{em}} \times \mathcal{O}(1)$（约 $1/200$–$1/400$，依赖原子核 $Z$ 的重叠积分 $D_N$）；对比 $10\text{ TeV}$ 缪子对撞机中 $s$-道 $\mu^+\mu^- \to f\bar{f}$ 截面（$\propto 1/s$）与 VBF 过程 $\mu^+\mu^- \to \nu\bar{\nu} h h$ 截面随 $\sqrt{s}$ 的增长标度。
- **L4 判据**：能分析格点 QCD 中等距离窗（Intermediate window $a_\mu^{\text{W}}$，如 $t \in [0.4, 1.0]\text{ fm}$）如何消除了短距离离散化误差与长距离噪声/有限体积误差，进而清晰诊断格点 QCD 与 KLOE/BaBar $e^+e^-$ 数据之间产生 $> 3\sigma$ 张力的具体能量区间；能分析在 $\sqrt{s} \ge 10\text{ TeV}$ 的电弱对撞中为何必须使用重求和的电弱部分子分布函数（EW PDF）以及电弱辐射 Sudakov 对数对高能端能谱的压低。

#### 常见“伪懂陷阱”
1. **认为“$(g-2)_\mu$ 理论与实验之间存在稳固的 $5\sigma$ 新物理发现”**：随着 BMW 及多个独立格点合作组在 HVP 尤其是中程窗 $a_\mu^{\text{W}}$ 上的一致高值结果，以及 CMD-3 测出明显更高的 $\pi^+\pi^-$ 截面，目前的主要矛盾已转化为**标准模型内部色散法旧数据（BaBar vs KLOE）与 CMD-3 / 格点 QCD 之间的系统张力**，若不先解决 HVP 张力便断言 BSM 发现是不严谨的。
2. **以为 $\mu^- N \to e^- N$ 仅仅是对 $\mu \to e\gamma$ 同一物理量的另一种测法**：若 BSM 模型只在树图或无光子盒图产生 $e\bar{\mu}q\bar{q}$ 四费米子算符而偶极算符极小，$\mu \to e\gamma$ 可能完全看不见信号，但 $\mu \to e$ 转换仍可产生显著分支比；反过来若偶极主导，两者比值被 QED 精细结构常数锁定，Mu2e/COMET 约 $10^{-17}$ 的灵敏度等价于把 $\mu \to e\gamma$ 推至 $\sim 10^{-15}$ 量级。
3. **将缪子对撞机简单类比为“大号 LEP 环形 $e^+e^-$ 对撞机”**：在数 TeV 量级，正负电子对撞因同步辐射功率限制（$\propto E^4 / m^4$）必须采用直线对撞机且受严重束流辐射（Beamstrahlung）拖尾影响，而缪子环形对撞机几乎无同步辐射，但面临缪子 $2.2\,\mu\text{s}$ 固有寿命导致的束流冷却（6D Ionization Cooling）挑战与探测器内的持续衰变本底（BIB）。

#### 经典教材与综述锚点
- Aoyama et al. (Muon $g-2$ Theory Initiative), *The anomalous magnetic moment of the muon in the Standard Model*, Physics Reports 887 (2020)
- Calibbi & Signorelli, *Charged lepton flavour violation: An experimental and theoretical introduction*, Riv. Nuovo Cim. 41 (2018)
- Accettura et al. (International Muon Collider Collaboration), *Towards a muon collider*, Eur. Phys. J. C 83 (2023)
- Jegerlehner, *The Anomalous Magnetic Moment of the Muon*

---

### EW4.5 量子传感器与桌面实验探寻 BSM（核钟 $^{229}\text{Th}$ 测常数变化、第五力检验、磁力计/腔体寻超轻暗物质与轴子）
- **分层**：`[跨界接口]` | **前置依赖**：`F8.4`, `EW3.4`, `EW4.3`, `COS3.2`, `QP2.7`, `QP3.3`, `QP3.6`, `QP7.2` | **解锁下游**：`EW5.1`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 桌面级精密实验与高能物理的理论翻译字典：将原子/分子/核跃迁频移、加速度计相移或自旋进动信号精确映射至标准模型基本常数（精细结构常数 $\alpha$、电子-质子质量比 $\mu = m_e/m_p$、夸克质量 $m_q/\Lambda_{\text{QCD}}$）的时空变化或 BSM 轻玻色子耦合（标量膨胀子/模场 Dilaton、赝标量轴子/ALP、暗光子）
- $^{229}\text{Th}$ 核钟（Nuclear Clock）的突破性灵敏度：$\approx 8.4\text{ eV}$（$\sim 148\text{ nm}$ VUV 激光可驱动）极低能核同质异能激发态；由于原子核内强相互作用能与库仑排斥能的巨大（MeV 级）近乎抵消，该跃迁频率对精细结构常数 $\alpha$ 与轻夸克质量变化的无量纲灵敏度增强因子 $K_\alpha \sim 10^4$（比传统光学原子钟高约 $4\text{–}5$ 个数量级）
- 亚毫米–宏观尺度第五力（Fifth Force）与等效原理（EP）精密检验：屏蔽（Chameleon/Symmetron）与无屏蔽（Yukawa 势 $V(r) = -\frac{G m_1 m_2}{r}(1 + \alpha_{\text{5th}} e^{-r/\lambda})$）标量媒介子搜寻；扭秤（Eöt-Wash）、光镊/悬浮微球、中子干涉仪及空间/地面原子干涉仪（MAGIS-100 / AION）对短程力与重力波/超轻暗物质的干涉响应
- 超轻暗物质（ULDM, $10^{-22}\text{ eV} \lesssim m_\phi \lesssim 1\text{ eV}$）与 QCD 轴子的量子传感阵列：
  - 标量 ULDM 引起的原子钟频比周期性振荡（相干时间 $\tau_{\text{coh}} \sim 10^6 / m_\phi$）与光腔伸缩效应
  - 轴子/ALP 核自旋风耦合（CASPEr NMR 核磁共振与共磁力计 Comagnetometer）及电子自旋耦合
  - 微波谐振腔（Haloscope，如 ADMX/HAYSTAC）与超导量子比特单光子非破坏计数（克服标准量子极限 SQL）、宽带集总参数 LC 电路（ABRACADABRA / DMRadio）以及介电叠层（MADMAX）对 $m_a$ 宽质量窗的覆盖策略

#### 硬核自检判据
- **L2 判据**：能用一句话讲清为什么 $^{229}\text{Th}$ 核钟能比最好的原子光钟对 $\Delta\alpha/\alpha$ 敏感上万倍（MeV 尺度内库仑与核结合能差落在 eV 级窗口）；能对应不同超轻暗物质耦合算符（电磁 $a F\tilde{F}$、费米子轴矢流 $\partial_\mu a \bar{\psi}\gamma^\mu\gamma_5\psi$、标量膨胀子 $\phi F_{\mu\nu}^2$）选出恰当的桌面实验传感器（Haloscope、磁力计、原子钟/干涉仪）。
- **L3 判据**：在非相对论极限下推导轴子梯度耦合 $\mathcal{L} \supset \frac{C_f}{2 f_a} (\partial_\mu a)\bar{\psi}\gamma^\mu\gamma_5\psi$ 化简为有效自旋-速度耦合哈密顿量 $H_{\text{eff}} \propto \frac{C_f}{f_a} (\nabla a) \cdot \boldsymbol{\sigma}$（轴子风，等同于随时间振荡的赝磁场 $\mathbf{B}_{\text{eff}}$）；估算相干暗物质波包质量 $m_a$ 对应的相干时间 $\tau_c \approx \frac{2\pi}{m_a v^2}$ 与品质因数 $Q_{\text{DM}} \sim 10^6$，并推导当测量时间 $T_{\text{int}} > \tau_c$ 与 $T_{\text{int}} < \tau_c$ 时信号信噪比（SNR）随积分时间由 $T_{\text{int}}^{1/2}$ 变为 $T_{\text{int}}^{1/4}$ 的标度转变。
- **L4 判据**：能计算超出标准量子极限（SQL）的量子测量技术（如压缩态 Squeezing、单光子量子非破坏探测 QND 比特读出）在轴子腔体 Haloscope 扫描速率（Scan rate $\propto Q_L \dots$）上的定量加速倍数；能结合星体冷却限制（红巨星/超新星/白矮星）、五力扭秤边界与实验本底（如振动噪声、自旋弛豫 $T_2$、热光子占据数 $n_{\text{th}}$）评估桌面实验在参数空间上的真实发现前沿。

#### 常见“伪懂陷阱”
1. **认为“量子传感器因为能测到极微小能量偏移，所以无条件比对撞机更强”**：桌面实验依赖暗物质在地球上的局域经典相干场密度（$\rho_{\text{DM}} \approx 0.3\text{ GeV/cm}^3$）或者媒介子的长程宏观相干力，一旦暗物质不构成主成分或媒介子质量 $m \gtrsim \text{keV}$（力程小于原子尺度），桌面量子探测几乎完全丧失优势；二者在质量-耦合平面上是彻底互补而非替代。
2. **忽略核能级计算中对 $^{229}\text{Th}$ 灵敏度因子 $K_\alpha$ 的理论不确定性与屏蔽效应**：若忽略核同质异能态电四极矩和电荷半径改变 $\Delta\langle r^2\rangle$ 的测量与核模型不确定性，就无法把测得的频率比振荡精确折算成 $\alpha$ 或 $m_q/\Lambda_{\text{QCD}}$ 的真实限制；同时，电子壳层极化或晶体固态基质中的环境移动必须与真正的 BSM 常数变化剥离。
3. **在超轻暗物质扫描中误把单次积分信噪比当作一直按 $t^{1/2}$ 增长**：由于银晕暗物质存在 $\Delta v / v \sim 10^{-3}$ 的速度弥散，其经典场相位在 $\tau_c \sim 10^6 / f$ 后退相干；超出相干时间后的非相干功率叠加仅使幅度灵敏度随 $t^{-1/4}$ 改善，这是所有长基线轴子与标量暗物质搜寻灵敏度估算的核心约束。

#### 经典教材与综述锚点
- Safronova, Budker, DeMille, Kimball, Derevianko & Clark, *Search for new physics with atoms and molecules*, Rev. Mod. Phys. 90 (2018)
- Irastorza & Redondo, *New experimental approaches in the search for axion-like particles*, Prog. Part. Nucl. Phys. 102 (2018)
- Antypas et al., *New Horizons: Scalar and Vector Ultralight Dark Matter* (Snowmass White Paper)
- Peik, Schumm, Safronova, Pálffy, Weitenberg & Thirolf, *Nuclear clocks for testing fundamental physics*, Quantum Sci. Technol. 6 (2021)

---

### EW4.6 强子对撞机前向物理与束流倾倒设施（FASER/FPF、SHiP/NA62/Belle II 暗区与 LLP 互补性）
- **分层**：`[跨界接口]` | **前置依赖**：`QCD1.3`, `QCD1.8`, `EW3.5`, `EW3.8`, `EW4.1`, `EW4.4`, `EW6.5`, `EW6.6` | **解锁下游**：`EW5.2`, `EW5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- LHC 前向物理生态（FASER / FASER$\nu$ / SND@LHC 与升级提案 FPF —— Forward Physics Facility）：距离 ATLAS 交互点约 $480\text{–}620\text{ m}$ 处的极小角前向区（$|\eta| \gtrsim 7$）；为何轻质弱耦合长寿命粒子（LLP：暗光子 $A'$、暗希格斯 $S$、ALP、HNL）在质子对撞前向区域通过 $\pi^0/\eta/K/B$ 介子衰变、质子轫致辐射或 Drell-Yan 过程产生极高通量与强 Lorentz 准直（$p_T \sim \Lambda_{\text{QCD}}$ 或 $m_X$，从而 $\theta \sim m_X / E$ 极小），并凭借极厚的岩石/混凝土屏蔽消除强子本底
- 前向高能中微子物理（FASER$\nu$ / FPF）：首测 LHC 产生的 $\text{TeV}$ 级 $\nu_e, \nu_\mu, \nu_\tau$ 截面，实现中微子能区在加速器（$\lesssim 300\text{ GeV}$）与 IceCube（$> 10\text{ TeV}$）之间的关键填补；通过前向强子产额同时限制极小 $x$（$x \sim 10^{-7}$）胶子分布、胶子饱和与内禀粲夸克（Intrinsic Charm）及改善宇宙线广延大气簇射（EAS）的“缪子谜团”强子模型
- 束流倾倒与高强度固定靶设施（SHiP at CERN SPS $400\text{ GeV}$, NA62, SeaQuest/DarkQuest, LDMX）：束流倾倒产生巨大 $N_{\text{PoT}} \sim 10^{20}$ 质子打靶通量，在短衰变体积前用强磁铁（Active Muon Shield）偏转缪子本底，探测 MeV–GeV 质量窗口内极小耦合的暗区粒子与弹性/非弹性轻暗物质散射（LDM）
- $e^+e^-$ 高亮度强流前沿（Belle II）与前向/固定靶互补矩阵：缺失质量/单光子搜寻（$e^+e^- \to \gamma + \text{invisible}$）对不可见衰变暗光子及暗物质粒子的独特覆盖；以及在 $(\text{mass}, \text{coupling})$ 平面上形成“主探测器（ATLAS/CMS/LHCb）高质心能量高 $p_T$ 区” $\leftrightarrow$ “FPF/FASER 极前向低 $p_T$ 长衰变距区” $\leftrightarrow$ “SHiP/NA62 高通量低能量重介子区” $\leftrightarrow$ “Belle II 洁净 $e^+e^-$ 初态与不可见道”的四象限互补覆盖

#### 硬核自检判据
- **L2 判据**：能用运动学简图说明为什么质心系总截面以大 $p_T$ 见长的 ATLAS/CMS 反而会错过绝大多数轻介子衰变产生的 $\text{MeV}$–$\text{GeV}$ 长寿命粒子，而截面积仅数平方分米级的 FASER 却能截获可观事例；能对比 LHC 反应点产生高能重衰变产物时，前向实验室与 CERN SPS 固定靶 SHiP 在质量覆盖上限（$m_B$ vs $m_D$）与流强方面的优劣。
- **L3 判据**：写出一个位于距对撞点 $L$ 处、长度为 $\Delta L$ 的圆柱形前向探测器接受度内，寿命为 $\tau_0$、能量为 $E_X$ 的 LLP 衰变概率公式 $P_{\text{dec}} = e^{-L/(\gamma\beta c \tau_0)} \left(1 - e^{-\Delta L / (\gamma\beta c \tau_0)}\right)$，推导耦合常数极大值（Upper ceiling：粒子在到达探测器前已全部衰变）与极小值（Lower floor：粒子穿过探测器不衰变）的标度律；分析前向 $\pi^0/\eta$ 产生模型（EPOS-LHC, Sibyll, QGSJET）与重味前向碎裂（FONLL / $k_T$-factorization）对 FPF 中微子通量和 LLP 产额预测的主要不确定性来源。
- **L4 判据**：能使用 FORESEE 或完整前向模拟管线，把一个给定的暗区理论模型（如暗光子动力学混合或暗希格斯混合）在给定前向/固定靶几何构型、动量阈值和粒子鉴别效率下，推导出完整的 95% CL 排除等高线，并系统对比它与主探测器、天体物理（SN1987A）及 BBN 约束的衔接缝隙。

#### 常见“伪懂陷阱”
1. **将前向强子对撞机的 LLP 产额计算直接套用中心区（$|\eta| < 2.5$）的标准固定阶微扰 QCD 矩阵元**：前向区 $p_T \lesssim \text{几 GeV}$ 而快度极大，传统微扰 pQCD 胶子 PDF 在 $x \sim 10^{-7}$ 处误差极大且存在大 $\ln(1/x)$ 项；因此轻介子前向通量必须依靠非微扰强子产生模型调优，重味（$D, B$）通量需包含小 $x$ 重求和与内禀重夸克评估，绝非单一因子化精度问题。
2. **忽略“顶界（Ceiling）”效应或误以为长寿命实验越灵敏就覆盖越大的耦合**：如果耦合变大导致固有衰变长度 $\gamma c\tau \ll L$，粒子在抵达前向探测器或穿透束流倾倒屏蔽层之前就早已衰变殆尽，因此所有屏蔽型 LLP 实验排除区在质量-耦合平面上都是一个封闭的“岛/楔形区”，高耦合区必须依赖非屏蔽主探测器（如 LHCb、Belle II 瞬发衰变）来封闭。
3. **低估束流倾倒与前向实验的“不可约中微子与高能缪子穿透本底”**：几百米岩石能挡住强子和电子，但高能 $\mu$ 穿透和大气/对撞机高能中微子在探测器体积内发生深非弹性散射（DIS）产生多径迹中性流/带电流事例，会直接模拟 LLP 衰变顶点，必须依赖高精度上游否决层（Veto）与事件拓扑/时间飞行鉴别。

#### 经典教材与综述锚点
- Beacham et al., *Physics Beyond Colliders at CERN: Beyond the Standard Model Working Group Report*, J. Phys. G 47 (2020)
- Feng et al., *The Forward Physics Facility at the High-Luminosity LHC*, J. Phys. G 50 (2023)
- Agrawal et al., *Feebly-interacting particles: FIPs 2020 workshop report*, Eur. Phys. J. C 81 (2021)
- SHiP Collaboration, *A facility to Search for Hidden Particles (SHiP) at the CERN SPS* (Technical Proposal & Physics Reports)

---

### EW4.7 味反常与轻子味普适性前沿理论解析（$R_{D^{(*)}}$、$b\to s\ell\ell$ 非局域色散分析、轻夸克 Leptoquark 与 $Z'$ 全局检验）
- **分层**：`[分支拓展]` | **前置依赖**：`QCD3.3`, `QCD3.7`, `QCD4.1`, `QCD4.4`, `EW2.4`, `EW3.7`, `EW4.4` | **解锁下游**：`EW5.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 树图级带电流味反常 $R_{D^{(*)}} = \frac{\text{BR}(B \to D^{(*)} \tau \nu)}{\text{BR}(B \to D^{(*)} \ell \nu)}$（及 $R_{J/\psi}, \Lambda_b \to \Lambda_c \tau\nu$）：HFLAV 世界平均与标准模型格点 QCD/HQET（BGL 形状因子参数化 + $\mathcal{O}(\Lambda_{\text{QCD}}/m_c)$ 修正）预言之间的持久偏离；极化观测量（$F_L^{D^*}, P_\tau(D^*)$）与运动学 $q^2$ 谱对区分标量（$H^\pm$）、矢量（$W'$）与张量/轻夸克算符的诊断能力；$B_c \to \tau\nu$ 寿命极限（$< 10\text{–}30\%$）对纯赝标量算符 $C_{S_L} - C_{S_R}$ 模型的强势否决
- 圈图级中性流味反常 $b \to s \ell^+ \ell^-$ 的严谨现代重审：LHCb 最新测量恢复 $R_K, R_{K^*}$ 与标准模型轻子味普适性（LFU $\approx 1$）相容后，分支比（$B \to K\mu\mu, B_s \to \phi\mu\mu$）及角观测量（$P_5'$）仍存在系统性的低于 SM 预言趋势——核心理论战场：**局域形状因子（Local Form Factors）与非局域粲夸克圈贡献（Non-local Charm Loops $c\bar{c}$）的剥离**
- 非局域色散分析与解析延拓方法（Khodjamirian, Gubernari-van Dyk-Virto 等）：将高 $q^2$ 类时域和低于阈值 $q^2 < 0$ 处通过算符乘积展开（OPE + LCSR 光锥求和规则）可计算的非局域矩阵元 $\mathcal{H}_\lambda(q^2)$，利用解析性（$z$-展开）与 $J/\psi, \psi(2S)$ 极点色散关系严格外推至低 $q^2 \in [1, 6]\text{ GeV}^2$ 物理窗，定量区分“真实 BSM Wilson 系数位移 $\Delta C_9$”与“被低估的非微扰强子 $c\bar{c}$ 效应”
- 单重与联合解释味反常的紫外模型前沿：
  - 标量轻夸克（$S_1, R_2$）与矢量轻夸克（$U_1 \sim (\mathbf{3}, \mathbf{1}, 2/3)$，可嵌入 Pati-Salam $SU(4) \times SU(2)_L \times SU(2)_R$ 或非普适规范群 PS$^3$）：为何 $U_1$ 天然同时诱导 $(V-A)\times(V-A)$ 树图 $R_{D^{(*)}}$ 与 $b\to s\ell\ell$（及规避质子衰变与过度 $\Delta F=2$ 介子混合）
  - 重规范玻色子 $Z'$（如 $L_\mu - L_\tau$ 规范模型、Flavor-non-universal $Z'$）及其严苛的外部约束网络：$B_s - \bar{B}_s$ 混合（$\Delta M_s$）、$\nu_\mu N$ 散射（Neutrino Trident）、$B \to K^{(*)}\nu\bar{\nu}$（Belle II 最新测量的严格制约）、以及 LHC 高质量 $pp \to \tau^+\tau^- / \mu^+\mu^-$ 和单喷注+单轻子（$pp \to \tau\nu / b \bar{b} \to \tau\tau$）交叉检验

#### 硬核自检判据
- **L2 判据**：能用明确物理原因解释为什么 $R_K, R_{K^*}$ 回到 $\approx 1$ 并未自动终结 $b \to s\ell\ell$ 的“$\Delta C_9$ 张力”，同时为什么现在无法仅凭 $P_5'$ 或 $\text{BR}(B \to K\mu\mu)$ 的偏差就下结论发现新物理（因为 $c\bar{c}$ 非局域贡献也以近似普适的矢量流位移形式进入有效 $C_9^{\text{eff}}(q^2)$）；能对比 $U_1$ 矢量轻夸克、$S_1/R_2$ 标量轻夸克与 $Z'$ 在处理 $R_{D^{(*)}}$ 和 $B \to K\nu\bar{\nu}$ 上的关键差异。
- **L3 判据**：写出 $b \to c \tau \bar{\nu}$ 完整维数-6 有效哈密顿量（$V_L, V_R, S_L, S_R, T$），利用运动方程和伪标量矩阵元比例关系证明为什么 $B_c^- \to \tau^-\bar{\nu}$ 对 $(C_{S_L} - C_{S_R})$ 存在手征增强（正比于 $m_{B_c}^2 / (m_b + m_c) m_\tau$），从而排除纯带电希格斯解释 $R_{D^{(*)}}$；写出 $b \to s\ell^+\ell^-$ 振幅中局域短程算符 $C_9, C_{10}$ 与四夸克算符 $O_{1,2}^c$ 引起的非局域张量关联函数 $\mathcal{T}_{\mu\nu}(q)$ 的结构，并解释为什么纯矢量型的非局域贡献无法改变 LFU 比值 $R_K$ 却能模拟轻子味普适的 $\Delta C_9^U$。
- **L4 判据**：能诊断一个在低能下拟合 $R_{D^{(*)}}$ 的轻夸克或 $W'/H^\pm$ 模型在紫外完备与对称性闭合下所面对的“四大连环杀手”（$B_s$ 混合、$b \to s\nu\bar{\nu}$、$\tau \to \mu\gamma / Z\to\tau\tau$ 圈图跑动修正、以及 LHC $pp \to \tau^+\tau^- / \tau\nu$ 高 $p_T$ 尾部），并使用 SMEFT 跑动工具展示 RGE 混合如何使在低能拟合树图级 $\tau$ 味算符时必然触发强烈的 $Z\to \tau\tau$ 与 $W\to \tau\nu$ LFU 偏离（Feruglio-Paradisi-Pattori 效应）。

#### 常见“伪懂陷阱”
1. **认为“$b \to s\ell\ell$ 中 $c\bar{c}$ 环图效应只集中在 $J/\psi, \psi(2S)$ 窄共振窗口附近，离开共振窗就能直接忽略”**：在低 $q^2 \in [1, 6]\text{ GeV}^2$，非局域 $c\bar{c}$ 连续谱与高阶强子中间态（包括超越因子化的软胶子交换）可通过色散拖尾产生与 $C_9$ 同相位的 $q^2$-相关偏移，且其绝对振幅在 $B \to K^*$ 中可能远大于早年纯微扰 QCD 因子化估计。
2. **用只引入单一树图算符的“低能裸模型”去解释 $R_{D^{(*)}}$ 却忽略 $SU(2)_L$ 与单圈 RGE 的必然伴随效应**：在电弱对称性未破缺的 SMEFT 中，左手的 $( \bar{c}_L \gamma_\mu b_L )(\bar{\tau}_L \gamma^\mu \nu_{\tau L})$ 算符 $\mathcal{O}_{lq}^{(3)}$ 必然通过 $SU(2)_L$ 关联伴生中性的 $b \to s \nu\bar{\nu}$ 与 $b \bar{b} \to \tau^+\tau^-$，同时单圈顶夸克/规范玻色子 RGE 会立刻诱导 $\tau$ 轻子味普适性破坏（$Z\to \tau\tau$）与 $\tau \to \mu\ell\ell$，使单纯提高耦合极易撞上 LEP 与 LHC 墙。
3. **忽视 $B \to D^{(*)}$ 形状因子参数化（CLN vs BGL）及格点 QCD 输入对 $R_{D^*}$ SM 预言值的影响**：不同时期的格点 QCD（FNAL/MILC, HPQCD, JLQCD）高 $q^2$ 约束结合重夸克展开斜率条件会使 SM 预言在 $0.245$ 至 $0.260$ 之间微调，误用过时的 CLN 强约束会人为高估甚至扭曲新物理算符拟合的显著度。

#### 经典教材与综述锚点
- Buras, *Gauge Theory of Weak Decays*, Ch. 9–14
- London & Matias, *$B$ Flavour Anomalies: 2021 Theoretical Status Report*, Annu. Rev. Nucl. Part. Sci. 72 (2022)
- Gubernari, van Dyk & Virto, *Non-local matrix elements in $B_{(s)} \to \{K^{(*)}, \phi\} \ell^+\ell^-$*, JHEP 02 (2021)
- Capdevila, Crivellin & Matias, *Review of semileptonic $B$ anomalies*, Eur. Phys. J. ST 232 (2023)
