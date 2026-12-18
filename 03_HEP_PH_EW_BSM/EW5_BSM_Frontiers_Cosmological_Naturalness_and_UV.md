---
module: "EW5"
domain: "03_HEP_PH_EW_BSM"
title: BSM 前沿、宇宙学自然性与紫外匹配
node_count: 6
core_count: 0
branch_count: 5
interface_count: 1
tags:
  - hep-ph
  - bsm
  - cosmological-naturalness
  - hidden-valley
  - generalized-symmetries
  - eft-matching
  - electroweak-phase-transition
  - anomaly-detection
---

# EW5 · BSM 前沿、宇宙学自然性与紫外匹配（BSM Frontiers, Cosmological Naturalness & UV）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块涵盖超越传统弱标度超对称与朴素复合希格斯之外的现代 BSM 理论与唯象前沿：包括以宇宙学动力演化替代对称性抵消的后自然性机制、产生奇异喷注拓扑的暗 QCD 与隐谷强动力学、利用高阶形式/非可逆广义对称性与沼泽地准则重塑高能标模型构建、基于泛函方法（CDE）的自动化单圈紫外匹配与两圈 SMEFT 重整化、扩展希格斯部门与电弱一阶相变动力学，以及面向高维相空间的机器学习与弱监督异常检测搜寻框架。

---

## 模块内部依赖图

```mermaid
flowchart LR
    EW5_1["EW5.1 宇宙学自然性新范式"]
    EW5_2["EW5.2 暗 QCD、隐谷与奇异强子信号"]
    EW5_3["EW5.3 广义对称性与高能标 BSM 视角"]
    EW5_4["EW5.4 紫外匹配与自动化 EFT 工具链"]
    EW5_5["EW5.5 扩展希格斯与电弱真空动力学"]
    EW5_6["EW5.6 对撞机异常检测与无模型搜寻"]

    EW5_1 --> EW5_2
    EW5_1 --> EW5_5
    EW5_3 --> EW5_4
    EW5_4 --> EW5_5
    EW5_4 --> EW5_6
    EW5_2 --> EW5_6
    EW5_5 --> EW5_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **EW5.1** | 宇宙学自然性新范式（Relaxion、N-Naturalness、自组织局域化 SOL、中性自然性 Twin Higgs 与镜像世界） | `[分支拓展]` | `EW3.1`, `EW3.3`, `EW3.4`, `EW4.5`, `COS2.3`, `COS3.2` | `EW5.2`, `EW5.5` | 待测 | L2 |
| **EW5.2** | 暗 QCD、隐谷（Hidden Valley）与奇异强子信号（Dark Showers、Semi-Visible Jets、Emerging Jets、SUEPs） | `[分支拓展]` | `QCD1.5`, `QCD1.9`, `QCD5.3`, `EW3.5`, `EW4.6`, `EW5.1` | `EW5.6` | 待测 | L2 |
| **EW5.3** | 高能标与广义对称性视角下的 BSM（高阶形式对称性保护小质量/轴子机制、非可逆对称性与味层级、Swampland 约束） | `[分支拓展]` | `EW3.4`, `EW3.6`, `TH1.3`, `TH1.4`, `TH3.6` | `EW5.4` | 待测 | L2 |
| **EW5.4** | 紫外完备匹配与单圈自动化 EFT 工具链（函数匹配 CDE、Matchete/Matchmakereft、SMEFT 两圈 RGE 前沿） | `[分支拓展]` | `F1.4`, `QCD3.1`, `QCD3.7`, `QCD5.1`, `EW3.7`, `EW4.3`, `EW4.7`, `EW5.3` | `EW5.5`, `EW5.6` | 待测 | L2 |
| **EW5.5** | 扩展希格斯部门与电弱真空动力学（2HDM/复单态/三态模型、强一阶电弱相变与双希格斯三线性耦合联动） | `[分支拓展]` | `F3.6`, `F4.6`, `F9.6`, `F10.5`, `EW1.2`, `EW1.3`, `EW3.1`, `EW5.1`, `EW5.4`, `COS3.4`, `COS3.5` | `EW5.6` | 待测 | L2 |
| **EW5.6** | 对撞机异常检测与模型无关新物理搜寻（弱监督 CWoLa、共振异常检测、自动化全通道扫描与系统误差鲁棒性） | `[跨界接口]` | `QCD1.5`, `QCD5.5`, `EW3.8`, `EW4.6`, `EW5.2`, `EW5.4`, `EW5.5` | — | 待测 | L2 |

---

## 节点详细档案

### EW5.1 宇宙学自然性新范式（Relaxion、N-Naturalness、自组织局域化 SOL、中性自然性 Twin Higgs 与镜像世界）
- **分层**：`[分支拓展]` | **前置依赖**：`EW3.1`, `EW3.3`, `EW3.4`, `EW4.5`, `COS2.3`, `COS3.2` | **解锁下游**：`EW5.2`, `EW5.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 宇宙学弛豫机制（Cosmological Relaxation / Relaxion）：暴胀期慢滚的轴子样场 $\phi$ 扫描希格斯质量参数 $\mu^2(\phi) = -\Lambda^2 + g\Lambda\phi$，一旦希格斯触发电弱破缺（$v(\phi) > 0$），与轻夸克或隐规范扇区耦合的周期势垒 $\Lambda_b^4(H) \cos(\phi/f)$ 随 $v$ 增长并将场动态卡住（经典阻尼或粒子产生摩擦）；核心技术难点——高截断下非紧致“时钟机制（Clockwork）”构造超普朗克场程、避免过小 $\theta_{\text{QCD}}$ 偏移及与桌面/希格斯混合搜寻的唯象关联
- $N$-自然性（N-Naturalness）：引入 $N \sim 10^{16}$ 个与标准模型近似副本的隐扇区（$m_{H,i}^2$ 均匀分布于 $[-\Lambda_H^2, \Lambda_H^2]$），由一个特定耦合的 Reheaton 场通过能量分配偏好（只对质量最小的正或最小负 $\mu_H^2$ 扇区高效再加热，$\Gamma_i \propto 1/m_i^4$ 或特定标度）挑选出轻电弱标度扇区；宇宙学约束 $\Delta N_{\text{eff}}$ 要求高效率压低其余 $N-1$ 个扇区的遗迹能量密度
- 自组织局域化（Self-Organized Localization, SOL）与自组织临界性（SOC）：利用量子宇宙学随机暴胀（Stochastic Inflation，Fokker-Planck 稳态分布）或引力/热力学吸引子，使得视界体积加权概率峰天然落在标准模型希格斯电弱势或亚稳真空（接近两圈电弱真空临界边界 $\lambda \approx 0$）附近
- 中性自然性（Neutral Naturalness）：如何在无 LHC 色荷顶伙伴（Colored top partners）的前提下在单圈取消顶夸克二次敏感性：
  - 镜像孪生希格斯（Mirror Twin Higgs）：离散 $\mathbb{Z}_2$ 对称性将希格斯嵌入近似 $SU(4)$ 全局对称性的赝 Goldstone 玻色子，顶伙伴是带“镜像 QCD 色荷”而对 SM QCD 中性的孪生顶夸克 $t'$（$m_{t'} \sim f \approx 3\text{–}5 v$）
  - 折叠超对称（Folded SUSY）与夸克精简孪生模型（Fraternal Twin Higgs，仅保留第三代孪生费米子以缓解暗物质/$\Delta N_{\text{eff}}$ 张力）
  - 孪生宇宙的独有特征：希格斯普遍信号强度压低 $\cos^2(v/f)$、隐形希格斯衰变至孪生胶子/费米子的长寿命位移顶点（Hidden Valley 接口）、以及孪生重子/原子暗物质或非对称再加热解决 $\Delta N_{\text{eff}}$

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚为什么传统的对称性自然性（SUSY/复合希格斯）在 LHC 几乎必定要求 TeV 级带色新粒子，而中性自然性与宇宙学自然性分别通过什么物理思路绕开这一推论；能说出 Relaxion 的物理停驻反馈机制（Higgs VEV $\to$ 周期势垒）和 Twin Higgs 的核心代价（通用希格斯耦合稀释与隐扇区能量密度 $\Delta N_{\text{eff}}$ 问题）。
- **L3 判据**：推导最小 Mirror Twin Higgs 势在 $SU(4)$ 破缺与 $\mathbb{Z}_2$ 微扰破缺下的赝 Goldstone 物理希格斯质量 $m_h^2$ 与精细调节因子 $\Delta \sim f^2 / (2 v^2)$，并验证在对称极限下（$y_t = y_t'$）单圈顶夸克二次项精确化为整体 $SU(4)$ 不变量 $|H_A|^2 + |H_B|^2$ 而不再贡献 $m_h^2$；写出 Relaxion 势与暴胀慢滚停驻条件（势能斜率匹配 $g \Lambda^3 \sim \Lambda_b^4 / f$、量子涨落小于经典滚落 $\Delta\phi_q < \Delta\phi_{\text{cl}}$ 以及 $\Lambda_b$ 不被热效应/高能量密度破坏），并估计常规 Relaxion 无需 Clockwork 时的截断上限。
- **L4 判据**：能批判性评估各种宇宙学自然性方案的“测量难题（Measure Problem）”与模型紫外完备代价（如 $N$-Naturalness 需要避免重整化跑动和扇区混合破坏 Reheaton 偏好，SOL 需面对永恒暴胀体积极端测度依赖）；能对比 Fraternal Twin Higgs 与经典 SUSY 在 HL-LHC 希格斯耦合精度（$1\text{–}2\%$）和长期位移顶点搜寻下的各自终极覆盖能力。

#### 常见“伪懂陷阱”
1. **认为“Twin Higgs 完全没有新粒子，所以不受对撞机与宇宙学限制”**：相反，孪生希格斯将精细调节转移到了精密希格斯耦合压低（$\kappa_V^2 = 1 - v^2/f^2$）和极长寿命的孪生胶球衰变（$h \to g'g' \to \text{displaced vertices}$）上；此外，对称 $\mathbb{Z}_2$ 版本会预言大量轻孪生中微子和孪生光子导致 $\Delta N_{\text{eff}} \approx 5.7$，被 CMB 严格排除，迫使模型必须引入不对称再加热或显式 $\mathbb{Z}_2$ 硬破缺（Fraternal TH）。
2. **以为 Relaxion 用的是普通 QCD 轴子势就能解决 $\Lambda \sim 10^8\text{ GeV}$ 层级问题**：若直接采用 QCD 瞬子势作为停驻势垒，由于 QCD 强 CP 相位 $\bar{\theta}$ 被锁在停驻点而非极小值，$\bar{\theta}$ 会达到 $\mathcal{O}(1)$ 从而被中子 EDM 瞬间杀灭；解决此问题需要额外的对称性（如暴胀后衰减斜率）、双轴子或非 QCD 暗禁闭群的隐势垒。
3. **混淆“自然性理论预言小 $\mu_H^2$”与“微调模型构造参数本身仍需隐性调节”**：例如在部分 Relaxion 或 $N$-Naturalness 构想中，虽然表面消除了对 $\mu_H^2$ 的二次敏感微调，但往往需要引入极小的无量纲斜率耦合（$g \sim 10^{-30}$）或超普朗克衰变常数 $f \gg M_{\text{Pl}}$，若无 Clockwork 或对称性保护，容易重新引发“技术自然性转移”争议。

#### 经典教材与综述锚点
- Craig, *Naturalness: Past, Present, and Future*, Eur. Phys. J. C 83 (2023)
- Graham, Kaplan & Rajendran, *Cosmological Relaxation of the Electroweak Scale*, Phys. Rev. Lett. 115 (2015)
- Arkani-Hamed, Cohen, D'Agnolo, Hook, Kim & Pinner, *Solving the Hierarchy Problem at Reheating with a Large Number of Degrees of Freedom*, Phys. Rev. Lett. 117 (2016)
- Chacko, Goh & Harnik, *The Twin Higgs: Natural Electroweak Breaking from Mirror Symmetry*, Phys. Rev. Lett. 96 (2006)

---

### EW5.2 暗 QCD、隐谷（Hidden Valley）与奇异强子信号（Dark Showers、Semi-Visible Jets、Emerging Jets、SUEPs）
- **分层**：`[分支拓展]` | **前置依赖**：`QCD1.5`, `QCD1.9`, `QCD5.3`, `EW3.5`, `EW4.6`, `EW5.1` | **解锁下游**：`EW5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 隐谷（Hidden Valley）范式结构：弱耦合/重传送门（如重双荷媒介子 $X_q$、重 $Z'$ 或希格斯传送门）连接标准模型与非阿贝尔暗禁闭群 $SU(N_d)$（暗胶子、暗夸克）；低禁闭标度 $\Lambda_d \ll M_{\text{med}}$ 产生大量暗强子（暗 $\pi_d$、暗 $\rho_d$ 等）多重数与非标准衰变寿命
- 暗部分子簇射（Dark Showers）与强子化理论建模：暗耦合常数 $\alpha_d(\mu)$ 跑动、非共形与近似共形/强耦合区的不同碎裂图像；Pythia HiddenValley 模块的物理参数与局限性（弦碎裂参数、$r_{\text{inv}}$ 不可见分数、暗强子自旋/质量谱及手征微扰暗介子衰变宽度对媒介子结构与质量比的敏感度）
- 四大典型对撞机奇异强子拓扑与搜寻策略：
  - **半可见喷注（Semi-Visible Jets, SVJ）**：部分暗强子稳定不可见、部分瞬发衰变回 SM 夸克，导致喷注内部穿插巨大横向缺失动量 $\vec{p}_T^{\,\text{miss}}$ 且与喷注方向高度共线（颠覆传统 BSM 搜索中假设 $\vec{p}_T^{\,\text{miss}}$ 与硬喷注背靠背的切割条件）
  - **涌现喷注（Emerging Jets, EJ）**：暗介子具有 $c\tau \sim \text{mm}\text{–}\text{m}$ 长寿命，在强子量能器或径迹探测器不同半径处逐一衰变，呈现“从交互点出发径迹近乎为空、随着半径增大径迹数逐步涌现”的多位移顶点簇射特征
  - **软非喷注能量沉积（SUEPs, Soft Unclustered Energy Patterns）**：当暗扇区处于强耦合近共形区（大 't Hooft 耦合 $\lambda_d \gg 1$）时，AdS/CFT 图像预言不发生硬共线喷注劈裂，而是产生全空间球对称各向同性分布的超高多重数（$N \sim \mathcal{O}(100)$）超软径迹（$p_T \sim \text{几百 MeV}$），在标准触发器（Trigger）中几乎完全隐身
  - **轻子喷注（Lepton-Jets）与即时暗介子共振**

#### 硬核自检判据
- **L2 判据**：面对 Hidden Valley 产生的四种特征末态（SVJ、EJ、SUEP、Lepton-Jet），能迅速说出每一种对应的物理参数区间（$\Lambda_d$ 大小、$c\tau_{\pi_d}$ 量级、$\lambda_d$ 强耦合 vs 弱耦合、$r_{\text{inv}}$ 分数），并解释为什么标准 SUSY/WIMP 的 $\Delta\phi(\text{jet}, \vec{p}_T^{\,\text{miss}}) > 0.4$ 反 QCD 假缺失动量切口会直接把半可见喷注信号彻底切光。
- **L3 判据**：推导一个暗夸克通过质量为 $M_{Z'}$ 的重轴矢量/矢量媒介子衰变至 SM 轻夸克的手征压低暗介子寿命公式 $\Gamma(\pi_d \to q\bar{q}) \propto \frac{N_c}{8\pi} \frac{f_{\pi_d}^2 m_{\pi_d} m_q^2}{M_{Z'}^4} \sqrt{1 - 4m_q^2/m_{\pi_d}^2}$，并解释为何暗 $\pi_d$ 优先衰变为运动学允许的最重 SM 费米子（$b\bar{b}$ 或 $c\bar{c}$）而暗 $\rho_d$ 可动力学混合至光子从而产生无手征压低的瞬发轻子/强子衰变；分析为什么 SUEP 必须依靠关联产生（如 $gg \to H \to \text{SUEP}$ 伴随高 $p_T$ ISR 喷注或 VBF 标记，或专用 scouting/parking 径迹触发器）才能在 LHC 上被记录。
- **L4 判据**：能定量评估暗簇射微扰截断与非微扰暗强子化模型（如 $p_{T,\min}$ 截断、暗部分子劈裂核对 $\Lambda_d$ 的敏感性、$G$-宇称/手征对称性破缺决定暗 $\pi$ 衰变选择定则）中的系统理论误差，并设计对撞机与统计触发策略（利用径迹环带、Jet substructure 如 $N$-subjettiness 与能量相关函数 ECF、以及弱监督学习分离 QCD 多喷注本底）。

#### 常见“伪懂陷阱”
1. **认为“暗强子喷注内部与普通 QCD 喷注完全不可区分，只是带个缺失动量”**：由于 $\Lambda_d \neq \Lambda_{\text{QCD}}$ 及暗强子衰变级联多出一层质量阈值，半可见喷注往往具有明显更宽的喷注质量、更高的径迹多重数、反常的带电-中性能量比以及独特的轴向与局部子结构（可通过 Lund Jet Plane 有效识别）。
2. **用单参数 $r_{\text{inv}}$ 任意扫描隐谷唯象界限却忽略了暗强子谱的自洽理论约束**：$r_{\text{inv}}$ 并非独立的自由旋钮，它由暗群 $N_c^d$、暗夸克味数 $N_f^d$、暗夸克质量等级以及暗重子/稳定暗 $\pi_d$ 之间的对称性（如暗同位旋或重子数守恒）严格决定。
3. **忽略触发器瓶颈（Trigger Blindness）对 SUEP 与低 $m_d$ 隐谷搜寻的致命影响**：在常规 Monte Carlo 研究中如果不模拟 L1/HLT 硬件触发阈值（如要求单个硬喷注 $p_T > 400\text{ GeV}$ 或 $H_T > 1000\text{ GeV}$），理论计算得到的信号效率在真实实验中可能因完全无法通过触发器而归零。

#### 经典教材与综述锚点
- Strassler & Zurek, *Echoes of a hidden valley at hadron colliders*, Phys. Lett. B 651 (2007)
- Albouy et al. (Dark Showers Community White Paper), *Theory, phenomenology, and experimental avenues for dark showers: a Snowmass 2021 report*, Eur. Phys. J. C 82 (2022)
- Knapen, Pagan Griso, Papucci & Robinson, *Triggering Soft Bombs at the LHC*, JHEP 08 (2017) (SUEPs)
- Schwaller, Stolarski & Weiler, *Emerging Jets*, JHEP 05 (2015)

---

### EW5.3 高能标与广义对称性视角下的 BSM（高阶形式对称性保护小质量/轴子机制、非可逆对称性与味层级、Swampland 约束）
- **分层**：`[分支拓展]` | **前置依赖**：`EW3.4`, `EW3.6`, `TH1.3`, `TH1.4`, `TH3.6` | **解锁下游**：`EW5.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 广义整体对称性（Generalized Global Symmetries）对唯象有效场论的重构视角：
  - $p$-形式对称性（$p$-form symmetries）及其在标准模型中的存在性：例如无带电物质时麦克斯韦理论的 $U(1)_e^{(1)} \times U(1)_m^{(1)}$ 1-形式对称性，以及标准模型本身的全局对称性结构 $U(1)_{B-L}$、$\mathbb{Z}_6$ 中心/高阶形式结构与标准模型精确全局群 $SU(3)\times SU(2)\times U(1)/\Gamma$（$\Gamma \in \{1, \mathbb{Z}_2, \mathbb{Z}_3, \mathbb{Z}_6\}$ 对单极子谱与暗物质荷的影响）
  - 轴子质保问题（Axion Quality Problem）的广义对称性重构：高维弦理论或高维规范场论中的高阶形式对称性（如 1-form 对称性将 4 维 QCD 轴子看作 5 维规范场 $A_5$ 的 Wilson 线，或由 2-form Kalb-Ramond 场 $B_{\mu\nu}$ 与 3-form 规范场对偶赋予质量/保护），将传统上易受普朗克高维算符破坏的 $U(1)_{\text{PQ}}$ 转化为受高阶规范局域性指数保护的“高质量轴子（High-quality Axion）”
- 非可逆对称性（Non-invertible Symmetries）在粒子物理中的前沿应用：
  - 由 ABJ 反常（如 $\pi^0 \to \gamma\gamma$ 或轴子-胶子/光子耦合、无质量 QED 轴矢对称性）重构出的有理数角度余弦拓扑缺陷算符 $\mathcal{D}_{p/N}$：虽然通常观念认为 ABJ 反常“彻底破坏”了对称性，实际在包含规范群时它演变为非可逆融合代数对称性
  - 利用非可逆选择定则（Selection rules）与离散非群融合作机制自然生成标准模型费米子质量层级（Froggatt-Nielsen 机制推广与辐射指数压低：零级禁戒、由圈图/非可逆融合产生指数级小 Yukawa 耦合）、小中微子质量与质子稳定性保护
- 量子引力沼泽地计划（Swampland Program）对 BSM 唯象的硬边界约束：
  - 无精确整体对称性准则（No Global Symmetries）与轴子质量问题
  - 弱引力猜想（WGC, Weak Gravity Conjecture，包括电/磁 WGC 与轴子 WGC：$f_a S_{\text{inst}} \lesssim M_{\text{Pl}}$）对亚普朗克与超普朗克轴子衰变常数、暗光子动力学混合以及自然暴胀（Natural Inflation）的限制
  - 距离猜想（Swampland Distance Conjecture）与反德西特距离猜想（AdS Distance Conjecture）对宇宙学常数、中微子狄拉克质量标度与大额外维（Dark Dimension 场景，$R \sim \mu\text{m}$ 级单大额外维连接宇宙学常数与引力检验）的协同预言

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚为什么“无量子引力整体对称性”会直接危机传统 4 维全局 $U(1)_{\text{PQ}}$ QCD 轴子模型（即普朗克压低算符偏移 $\bar{\theta}$ 的轴子质量难题），以及为什么把轴子嵌入 5 维规范场 $A_5$（高维规范对称性在低能等效为近似 1-form / 0-form 位移对称性）能指数压低这种破坏；能说明为什么带 ABJ 反常的经典对称性在非可逆框架下依然可以导出精确的选律或保护自然性。
- **L3 判据**：显式构造 5 维圆周紧化 $S^1$（半径 $R$）上阿贝尔规范场 $A_M$ 的有效 4 维轴子拉氏量（$\theta(x) = \oint A_5 dx^5$），导出其规范不变的周期势必须依赖包裹紧化圆的带电重粒子（质量 $M$）产生非微扰效应 $\Delta V \propto e^{-2\pi M R}$，从而理解指数级质量保护来源；写出标准模型规范群全局结构 $G_{\text{SM}} = (SU(3)_c \times SU(2)_L \times U(1)_Y)/\Gamma$ 中当 $\Gamma = \mathbb{Z}_6$ vs $\Gamma = 1$ 时各自允许的 1-形式磁/电对称性以及最小分数荷单极子/暗物质表示；结合轴子弱引力猜想与量子引力截断 $M_{\text{Pl}}$ 分析高能标 QCD 轴子面临的理论张力。
- **L4 判据**：能使用非可逆对称性算符（如通过 Half-space gauging 构造的 Choi-Cordova-Hsin-Lam-Shao 缺陷算符）推导简单玩具模型或手征规范模型中的费米子质量矩阵纹理（Textures）或保护中微子质量算符的维度选择规则；能评估 Dark Dimension（基于 AdS 距离猜想与实验短程引力限制）如何将暗物质候选题（Kaluza-Klein 引力子）与原初黑洞、微米尺度第五力检验联系起来。

#### 常见“伪懂陷阱”
1. **将“高阶形式对称性保护轴子”误解为它在所有能量下都是绝对精确的整体对称性**：根据量子引力无整体对称性猜想，没有任何整体 $p$-form 对称性是绝对精确的；其保护力来自紫外完备中物理重粒子或膜（如 5D 带电粒子质量 $M \gg 1/R$）导致的**指数级压低**破缺，而非“绝对零破缺”。
2. **以为标准模型中的“非可逆对称性”意味着强子物理或 LHC 散射里出现了全新的未知力**：非可逆对称性只是重新组织和揭示了已知局域场论（如带 ABJ 反常的 QED/QCD、或特定离散味对称模型）原本隐藏的代数约束与缺陷选择定则；它首先是一个更犀利的理论分析工具和紫外模型构建指南，而非必然引入新粒子。
3. **直接拿未严格证明的沼泽地猜想（如强 dS 猜想）当作实验数据的绝对否决依据**：Swampland 界限中如“无全局对称性”与“WGC”有极强的黑洞热力学和 AdS/CFT 证据支持，而另一些延伸猜想（如特定系数版本的 dS 猜想）仍在活跃争论中；在唯象工作中应清楚区分“硬约束（如 $f_a \lesssim M_{\text{Pl}}$）”与“探索性启发边界”。

#### 经典教材与综述锚点
- Reece, *TASI Lectures: (No) Global Symmetries to Axion Physics*, PoS TASI2022 (2023)
- Brennan & Hong, *Introduction to Generalized Global Symmetries in QFT and Particle Physics* (Lecture Notes / Snowmass 风格综述)
- Palti, *The Swampland: Introduction and Review*, Fortsch. Phys. 67 (2019)
- Cordova, Dumitrescu, Intriligator & Shao, *Snowmass White Paper: Generalized Symmetries in Quantum Field Theory and Beyond*

---

### EW5.4 紫外匹配与自动化 EFT 工具链（函数匹配 CDE、Matchete/Matchmakereft、SMEFT 两圈 RGE 前沿）
- **分层**：`[分支拓展]` | **前置依赖**：`F1.4`, `QCD3.1`, `QCD3.7`, `QCD5.1`, `EW3.7`, `EW4.3`, `EW4.7`, `EW5.3` | **解锁下游**：`EW5.5`, `EW5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 泛函匹配方法（Functional Matching）与协变导数展开（Covariant Derivative Expansion, CDE）：
  - 直接从紫外路径积分积分掉重场 $\Phi_H$ 导出单圈有效作用量 $\Gamma_{\text{eff}}^{\text{1-loop}}[\phi_L] = \frac{i}{2} \text{STr} \ln \left( -\frac{\delta^2 S}{\delta \Phi^2}\Big|_{\Phi_H = \Phi_H^{\text{cl}}[\phi_L]} \right)$
  - 区域展开法（Method of Regions）：如何在动量积分内通过仅保留硬动量区域（Hard region，$k \sim M_H \gg m_L$）自动剥离低能 EFT 圈图贡献而只提取紫外匹配系数，避免计算全理论红外大对数与重复匹配
  - 轻-重混合圈图（Heavy-light mixed loops）：为何仅把重场二阶变分块展开会漏掉重-轻混合传播子圈图，以及通过引入背景场块对角化（Schur 补 / 泛函超行列式展开）精确捕获所有重-轻混合圈图
- 自动化单圈紫外匹配工具链对比与工程实操：
  - **Matchete**（基于纯泛函 CDE + 区域展开，自动完成轻重场规范协变求迹与在壳算符约化至 Warsaw 基）
  - **Matchmakereft**（基于 Feynman 图自动生成、QFT 计算与 1-loop Green's 基到物理基投影，支持任意模型输入）
  - **CoDEx / STrEAM**（聚焦普适单圈有效作用量超迹表计算）
  - 与 RGE 跑动（**Wilson / DsixTools**）及实验统计库（**SMEFiT / flavio / smelli / Fitmaker**）的标准化 WCXF（Wilson Coefficient Exchange Format）数据闭环
- 超越单圈的匹配与重整化前沿：
  - 在壳（On-shell）基 vs 格林（Green's）基的精准转化：消逝算符（Evanescent Operators）在 DimReg 下 $d=4-2\epsilon$ 与 4 维 Fierz/Schouten 恒等式不等价所引起的有限单圈移位，以及 $\gamma_5$（HVBM vs NDR/Larin）方案在手征紫外匹配中的有限反常补偿
  - SMEFT 两圈 RGE 与两圈紫外匹配前沿：当主过程在树图被压低或单圈才首次产生时（如 $H \to \gamma\gamma$、EDM、$b \to s\ell\ell$ 中的部分算符混入、或高维 8 阶匹配混合），两圈跑动反常维度矩阵的必要性及与在壳散射振幅/广义幺正性提取 RGE 方法的交叉应用

#### 硬核自检判据
- **L2 判据**：能用一句话讲清“泛函匹配（CDE + 区域展开）”相对于传统“逐个画全理论 Feynman 图再减掉 EFT 环图”的核心优势（自动保持规范协变性、无需逐道计算大量低能极点并与物理基匹配分离）；能准确说出在单圈匹配流程中先匹配到 Green's 基再约化到 Warsaw 基的逻辑必然性，以及 Evanescent 算符为什么绝对不能在单圈或两圈匹配中直接当作零扔掉。
- **L3 判据**：从实标量场重态 $\Phi_H$（质量 $M$）与轻希格斯场 $H$ 的四次耦合 $-\frac{\lambda}{2} |H|^2 \Phi_H^2$ 出发，使用单圈泛函公式 $\frac{i}{2}\text{Tr}\ln(\partial^2 + M^2 + U(x))$ 与协变导数展开（或动量空间硬区域展开）独立算出 $\mathcal{O}_H = \frac{1}{2}(\partial_\mu |H|^2)^2$ 和 $\mathcal{O}_6 = |H|^6$ 的单圈匹配系数，并与手工 Feynman 图减除结果逐因子核对（检验 $1/16\pi^2$ 及对称因子）；演示用 $d$ 维中的四费米子算符 $O_A$ 与 4 维 Fierz 变形 $O_B$ 之间的差异 $E = O_A - O_B$ 如何在单圈圈图中产生有限的 $1/\epsilon \times \epsilon = \mathcal{O}(1)$ 物理贡献。
- **L4 判据**：能独立使用 Matchete 或 Matchmakereft 完成一个非平凡的多粒子 BSM 模型（如矢量轻夸克紫外完备、双希格斯二重态或含矢量类夸克 VLQ）的单圈完整匹配至 Warsaw 基，通过 WCXF 接口导入 Wilson/flavio 对全局电弱精密测量（EWPO）、希格斯信号强度与味观测量联合设限，并手动抽检核对工具输出中的重-轻混合圈图及 Evanescent 有限修正。

#### 常见“伪懂陷阱”
1. **在手工或自动化紫外匹配中直接在全理论与 EFT 里先使用 4 维 Fierz / Schouten 恒等式约化算符再做单圈积分**：在维数正规化 $d = 4 - 2\epsilon$ 中，4 维恒等式仅在 $d=4$ 严格成立；若提前抹掉消逝算符 $E$，它在单圈发散 $1/\epsilon$ 处乘以 $\mathcal{O}(\epsilon)$ 系数会产生有限偏置，导致匹配系数和两圈 RGE 出错。
2. **忘记在重-轻场混合圈图存在时“树图 EOM 替代不等于单圈场重定义”**：在单圈匹配 Green's 基中产生的冗余算符如果通过简单代入低能经典 EOM 消去，虽然只差 $\mathcal{O}(1/\Lambda^4)$ 的维数-8 项或高阶圈项，但若紫外和低能树图耦合本身就混合，不区分“离壳 Green's 基匹配”与“在壳 Warsaw 基场重定义”极易丢失交叉项或引入规范依赖。
3. **盲目信任自动化工具输出而不校验 $\gamma_5$ 方案一致性与大对数区域分割**：当紫外粒子质量跨度极大（如 $M_1 \gg M_2 \gg v$）时，一步直接把 $M_1$ 和 $M_2$ 在单一标度同时积分掉会留下面临巨大 $\ln(M_1/M_2)$ 的未重求和误差，正确做法是分步序贯匹配（Sequential Matching：先在 $\mu=M_1$ 匹配到中间 EFT，RGE 跑动到 $\mu=M_2$ 后再第二次匹配至 SMEFT）。

#### 经典教材与综述锚点
- Henning, Lu & Murayama, *How to use the Standard Model effective field theory*, JHEP 01 (2016) (CDE 泛函匹配经典教程)
- Fuentes-Martín, König, Pagès, Thomsen & Wilsch, *A proof of concept for matchete: an automated tool for matching effective theories*, Eur. Phys. J. C 83 (2023)
- Carmona, Lazopoulos, Olgoso & Santiago, *Matchmakereft: automated tree-level and one-loop matching*, SciPost Phys. 12 (2022)
- Cohen, Lu & Zhang, *Functional Prescription for EFT Matching*, JHEP 02 (2021)

---

### EW5.5 扩展希格斯部门与电弱真空动力学（2HDM/复单态/三态模型、强一阶电弱相变与双希格斯三线性耦合联动）
- **分层**：`[分支拓展]` | **前置依赖**：`F3.6`, `F4.6`, `F9.6`, `F10.5`, `EW1.2`, `EW1.3`, `EW3.1`, `EW5.1`, `EW5.4`, `COS3.4`, `COS3.5` | **解锁下游**：`EW5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 最小与典型扩展希格斯部门的模型地理：
  - **两希格斯二重态模型（2HDM）**：一般耦合与避免树图 FCNC 的 Glashow-Weinberg-Paschos 条件（$\mathbb{Z}_2$ 对称性下的 Type I, II, X/Lepton-specific, Y/Flipped）；混合角 $\alpha, \beta$ 与 Alignment 极限（$\cos(\beta - \alpha) \to 0$ 使 $h_{125}$ 完美复现 SM 耦合）；CP 破坏势与重态质量简并/Custodial 对称性保护 $T$ 参数
  - **实/复标量单态扩展（RxSM / CxSM）与三重态（Georgi-Machacek 模型，保留树图 $\rho=1$）**：单态模型对 $h(125)$ 耦合的普适重整压低、伴生第二标量共振 $S$ 搜寻、以及复单态中伴生的自然赝 Goldstone 暗物质（pNGB DM，具有树图散射截面的动量压低从而自然逃脱直接探测限制）
- 有限温电弱有效势与相变动力学：
  - Daisy（Ring diagram）重求和与高温展开：为何仅用一圈 Coleman-Weinberg + 有限温一圈势 $V_T(\phi, T)$ 在 $T \gg m$ 时会因红外零模发散失效（必须做 Parwani 或 Arnold-Espinosa 戴西环重求和引入热质量 $m^2(T) = m^2 + c T^2$）
  - 现代高精微扰方法：三维高能约化有效场论（3D EFT / Dimensional Reduction via DRalgo）：在高温下将重非零松原模（Matsubara modes）和电弱时间零模 $A_0$ 积分掉，用 3D 纯标量-磁规范有效理论与非微扰 3D 格点相变模拟结果直接比对，解决传统 4D 微扰有效势存在的规范依赖性（Nielsen 恒等式争议）与两圈级收敛精度问题
- 强一阶电弱相变（SFOEWPT, $v_c / T_c \gtrsim 1$）、电弱重子生成（EWBG）与对撞机联合检验：
  - 为什么标准模型在 $m_h = 125\text{ GeV}$ 下只是平滑过渡（Crossover），要实现强一阶相变必须借助新标量自由度（热势垒增强或树图多步相变势垒）
  - 核心联动预言：为了支撑强一阶电弱相变，希格斯三线性自耦合偏离标准模型的幅度 $\kappa_\lambda = \lambda_{hhh} / \lambda_{hhh}^{\text{SM}}$ 通常显著偏离 $1$（典型增强 $\sim 20\%\text{–}100\%$）；HL-LHC 与未来对撞机双希格斯（$HH \to b\bar{b}\gamma\gamma, b\bar{b}\tau\tau, b\bar{b}b\bar{b}$）测量、电弱精测（$m_W, S, T$）、重力波探测器（LISA/TianQin/Taiji 毫秒–赫兹随机重力波背景）及 EDM 的“多信使闭环检验”
- 电弱真空稳定性与亚稳态隧穿（False Vacuum Decay）：结合最新顶夸克质量 $m_t$ 与 $\alpha_s$ 重新评估 SM 纯紫外亚稳性，以及扩展标量耦合对降低或挽救高能标势能翻转的影响；相变气泡成核率 $\Gamma/V \propto e^{-S_3/T}$ 与过冷（Supercooling）动力学

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚为什么标准模型无法实现一阶电弱相变（$m_h \approx 125\text{ GeV}$ 对应的 $\lambda \approx 0.13$ 过大，在高温展开势中产生的三次项 $E T \phi^3$ 太弱不足以支撑 $v_c / T_c \ge 1$），并能清晰对比 2HDM、单态扩展（带 $\mathbb{Z}_2$ 树图势垒 vs 无 $\mathbb{Z}_2$）在产生强一阶相变时的各自物理机制（热环贡献 vs 树图多步势垒）以及它们与 HL-LHC 双希格斯三线性耦合 $\kappa_\lambda$ 测量的直接关联。
- **L3 判据**：在 $\overline{\text{MS}}$ 方案下写出单圈零温 Coleman-Weinberg 有效势，推导高温极限（$T \gg m$）下玻色子与费米子热积分函数 $J_B(y^2), J_F(y^2)$ 的展开项，显式说明为何**只有玻色子**贡献非解析的立方项 $-\frac{T}{12\pi} m^3(\phi)$（来自 Matsubara 零模 $n=0$），并展示这如何定义出 $v_c / T_c \sim 2 E / \lambda$；写出 2HDM 在一般基底与 Higgs 基底下避免 FCNC 的条件及 Alignment 极限条件 $\cos(\beta - \alpha) \to 0$。
- **L4 判据**：能说明传统 4D 单圈有效势的规范参数 $\xi$ 依赖性起源（相变温度 $T_c$ 虽满足 Nielsen 恒等式理论上规范无关，但常规微扰截断在直接对 $V_{\text{eff}}(\phi, T)$ 求极小值时破坏了 $\hbar$ 阶展开一致性），并能利用 3D 高温维度约化方法（如 DRalgo）把一个 2HDM 或实单态模型约化为 3D 有效理论以可靠估算相变强度 $\alpha_{\text{GW}}$、相变逆时间 $\beta/H_*$ 及对应的 LISA 引力波信噪比。

#### 常见“伪懂陷阱”
1. **认为“只要看到单圈有效势在 $T_c$ 出现两个简并极小值且满足 $v_c/T_c > 1$，相变就一定会真实发生”**：若势垒过高或存在过冷（Supercooling），相变速率可能一直无法超过宇宙膨胀率 $H^4$（即满足成核条件 $S_3(T_n)/T_n \approx 140$ 失败），宇宙将一直被困在对称性未破缺的假真空中陷入永恒暴胀；另一方面若成核太弱，甚至需检查由 $T=0$ 到高温的多步相变路径。
2. **用单圈甚至无 Daisy 重求和的 4D 有效势直接定量计算强一阶相变的引力波谱并视为高精度结果**：在热等离子体红外端，4D 微扰论以 $g^2 T / m \sim \mathcal{O}(1)$ 展开极易失效，且不同 Daisy 处方（Parwani vs Arnold-Espinosa）对引力波峰值振幅的预测可以差出一到两个数量级！严格定量研究高度依赖两圈 3D 维度约化或非微扰格点输入。
3. **在 2HDM 中把“Alignment 极限”误认为“退耦极限（Decoupling limit $M_{H,A,H^\pm} \gg v$）”**：虽然重态质量趋于无穷会自动导至 Alignment，但存在“无退耦 Alignment（Alignment without decoupling）”——即某些重标量质量依然维持在 $200\text{–}500\text{ GeV}$ 轻弱标度区间、却因势能参数特定关系（如 $\lambda_i$ 组合）精确保持 $\cos(\beta-\alpha) \approx 0$，此类区域只能靠直接共振搜寻与双希格斯测量而非仅仅精测 $h_{125}$ 单态信号强度来排除。

#### 经典教材与综述锚点
- Branco, Ferreira, Lavoura, Rebelo, Sher & Silva, *Theory and phenomenology of two-Higgs-doublet models*, Physics Reports 516 (2012)
- Quiros, *Finite temperature field theory and phase transitions* (ICTP Summer School Lectures)
- Caprini et al., *Detecting gravitational waves from cosmological phase transitions with LISA: an update*, JCAP 03 (2020)
- Ekstedt, Fonseca, Niemi & Schicho, *DRalgo: A package for effective field theory approach for thermal phase transitions*, Comput. Phys. Commun. 288 (2023)

---

### EW5.6 对撞机异常检测与模型无关新物理搜寻（弱监督 CWoLa、共振异常检测、自动化全通道扫描与系统误差鲁棒性）
- **分层**：`[跨界接口]` | **前置依赖**：`QCD1.5`, `QCD5.5`, `EW3.8`, `EW4.6`, `EW5.2`, `EW5.4`, `EW5.5` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 传统模型驱动（Model-dependent）搜寻的覆蓋盲区与模型无关异常检测（Anomaly Detection, AD）范式转变：不预设具体新物理拉氏量，在海量多维高能末态特征空间中直接从真实实验数据识别局部超出或分布异常
- 两大主流异常检测机器学习范式：
  - **无监督密度/重构异常检测（Unsupervised AD）**：自编码器（Autoencoders / VAE）、标准化流（Normalizing Flows），通过学习本底流形在低重构概率或低似然区识别离群信号；局限性与非不变性陷阱（比如对相空间坐标参数化与质量标度的非物理依赖）
  - **弱监督（Weakly Supervised）共振异常检测（CWoLa —— Classification Without Labels 及衍生框架 CATHODE / ANODE / SALAD / CURTAINS）**：依据 Neyman-Pearson 引理，当在已知不变质量（如双喷注质量 $m_{JJ}$）划分的信号窗口（Signal Region, SR）与边带（Sideband, SB）内，仅依靠“两个混合样本拥有不同信号比例、且条件特征分布 $p(\mathbf{x}|b, m_{JJ})$ 跨窗口平滑插值”的前提，直接训练二分类器即可在极限下收敛至最优的“真实信号 vs 真实本底似然比”
- 实验落地的关键瓶颈与系统误差鲁棒性：
  - **质量雕刻（Mass Sculpting）难题**：如果分类特征 $\mathbf{x}$ 与共振变量 $m_{JJ}$ 强相关，直接切分分类器打分会在纯本底样本的 $m_{JJ}$ 谱上凭空“雕刻”出假共振峰，彻底摧毁后续的侧带凹凸搜寻（Bump Hunt）；必须引入去相关（Decorrelation）策略（如对抗网络 Adversary、距离相关性 DisCo、Planar Flow 转换或基于条件生成模型的伪本底合成 CATHODE）
  - 本底插值精度、低信号注入测试（Signal Injection Tests）、多重假设检验下的全局试验因子（Look-Elsewhere Effect 在高维特征与多质量窗扫描下的扩张），以及 LHC Olympics / Dark Machines 数据挑战赛的基准比较体系
- 全自动全通道扫描（General Searches，如 ATLAS/CMS MUSiC 生态）：系统扫描数百个按轻子/光子/喷注/$b$-喷注/MET 分类的拓扑分布尾部，结合统计试验因子量化“全探测器相空间内是否存在尚未建模的宏观异常”

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚为什么弱监督 CWoLa 方法能“完全不用蒙特卡洛信号模拟就能找到未知信号”（把含有微小信号成分的信号窗作为样本 1、纯或极低信号边带作为样本 2 训练分类器，理论上其输出单调等价于真实信号-本底似然比）；同时能准确指出应用这些异常检测方法时最危险的实验坑（分类特征与扫描质量变量的关联导致“质量雕刻”产生假峰）。
- **L3 判据**：从贝叶斯定理出发严格证明 CWoLa 引理（若两混杂样本 $M_1, M_2$ 仅在信号比例 $f_1 \neq f_2$ 上有差异而各自信号条件概率密度 $p_S(\mathbf{x})$ 和本底条件概率密度 $p_B(\mathbf{x})$ 相同，则区分 $M_1$ 与 $M_2$ 的最优分类器 $\frac{p_{M_1}(\mathbf{x})}{p_{M_2}(\mathbf{x})}$ 是真实似然比 $\frac{p_S(\mathbf{x})}{p_B(\mathbf{x})}$ 的严格单调递增函数）；说明当条件独立性失效（即 $p_B(\mathbf{x}|m \in \text{SR}) \neq p_B(\mathbf{x}|m \in \text{SB})$）时，为何传统纯 CWoLa 会直接把本底本身的运动学演化误当成异常信号，以及 CATHODE 如何通过基于 Sideband 条件标准化流重采样 $p_B(\mathbf{x}|m \in \text{SR})$ 消除这一偏差。
- **L4 判据**：能针对具体复杂信号拓扑（如半可见喷注 SVJ、非共振连续谱超出或低统计量多轻子末态），诊断无监督自编码器“不对称复杂性盲区”（即结构更简单的单峰信号反而比复杂 QCD 喷注更容易被重建，导致低重构误差而非高误差，彻底反转异常判别方向）与有监督/弱监督方法的统计功效权衡，并在完整的统计分析流程中（含 Look-Elsewhere 修正和无质量雕刻校准检验）评估显著度上限。

#### 常见“伪懂陷阱”
1. **认为“无监督自编码器是彻底万能且对所有复杂新物理自动免疫偏见的”**：实际上自编码器高度依赖于特征表示的尺度选择，且存在众所周知的“复杂度反转谬误”——如果本底 QCD 喷注在像素/子结构层面极其复杂（高熵/多分支），而信号（如高能紧致单光子或简单两体共振）在拓扑上更简单光滑，AE 对新物理的重构误差反而比本底更小，导致筛选方向完全相反！
2. **训练弱监督 CWoLa 时忽略边带与信号窗之间本底特征的轻微运动学相关性**：即使只引入诸如 $p_T$ 或喷注半径 $\Delta R$ 等看似无害的特征，因为它们与 $m_{JJ}$ 隐式相关，分类器会迅速学会利用这种相关去完美区分 SR 与 SB 中的本底差异（直接导致假阳性与局部高显著度假共振峰）；在实际实验中必须把特征相关性压缩至百分比乃至千分比以下并通过合成数据（如 CATHODE/CURTAINS）逐箱校验。
3. **忽视模型无关异常检测在统计发现能力上的“无免费午餐”代价（No Free Lunch）**：当特征空间维度膨胀或进行全局无预设扫描时，有效试验因子（Trials factor）急剧增大，同时模型无关分类器面临本底拟合自由度增加的问题；对于已有明确理论预期的信号拓扑，高度模型无关的搜寻在达到同等发现灵敏度所需的积分亮度上必定明显劣于针对性优化的模型驱动搜索，两者的定位应是“拓荒覆盖盲区”而非替代精确搜索。

#### 经典教材与综述锚点
- Kasieczka et al., *The LHC Olympics 2020: a community challenge for anomaly detection in high energy physics*, Rept. Prog. Phys. 84 (2021)
- Metodiev, Nachman & Thaler, *Classification without labels: Learning from mixed samples in high energy physics*, JHEP 10 (2017) (CWoLa 奠基文献)
- Hallin, Isaacson, Kasieczka, Krause, Nachman, Quadfasel, Schlaffer, Shih & Sommerhalder, *Classifying anomalies through outer density estimation (CATHODE)*, Phys. Rev. D 106 (2022)
- Karagiorgi, Kasieczka, Kravitz, Nachman & Shih, *Machine learning in the search for new fundamental physics*, Nature Rev. Phys. 4 (2022)
