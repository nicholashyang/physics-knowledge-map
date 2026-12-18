---
module: "QCD6"
domain: "02_HEP_PH_QCD"
title: QCD 唯象前沿、NLP 重求和与未来对撞机
node_count: 7
core_count: 0
branch_count: 6
interface_count: 1
tags:
  - hep-ph
  - qcd
  - eec
  - nlp
  - parton-shower
  - machine-learning
  - future-colliders
---

# QCD6 · QCD 唯象前沿、NLP 重求和与未来对撞机（QCD Frontiers: EEC, NLP & Future Colliders）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块聚焦当代微扰与对撞机 QCD 最活跃的理论与唯象前沿：包括从共形场论光射线算符生长出的能量-能量关联子（EEC/E3C）、超越传统 Eikonal 近似的次领头幂次（NLP）因子化与端点发散重整、达到 NLL/NNLL 精度乃至振幅级量子干涉的现代部分子簇射、多部分子相互作用（DPS）、重味死锥与碎裂前沿、物理偏置与可微机器学习接口，以及面向 EIC、FCC/CEPC 与 Muon Collider 的下一代 QCD 物理议程。

---

## 模块内部依赖图

```mermaid
flowchart LR
    QCD6_1["QCD6.1 能量-能量关联子与光射线 OPE"]
    QCD6_2["QCD6.2 次领头幂次 NLP 因子化与重求和"]
    QCD6_3["QCD6.3 超越领头对数的部分子簇射"]
    QCD6_4["QCD6.4 双部分子散射 DPS 与多部分子关联"]
    QCD6_5["QCD6.5 重味喷注、死锥效应与碎裂前沿"]
    QCD6_6["QCD6.6 AI 与机器学习在喷注与 QCD 中的应用"]
    QCD6_7["QCD6.7 未来对撞机 QCD 物理"]

    QCD6_1 --> QCD6_5
    QCD6_1 --> QCD6_7
    QCD6_2 --> QCD6_3
    QCD6_3 --> QCD6_6
    QCD6_4 --> QCD6_7
    QCD6_5 --> QCD6_6
    QCD6_5 --> QCD6_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **QCD6.1** | 能量-能量关联子与光射线算符唯象（EEC / E3C） | `[分支拓展]` | `QCD1.1`, `QCD1.5`, `QCD1.6`, `QCD3.6`, `TH2.1` | `QCD6.5`, `QCD6.7` | 待测 | L2 |
| **QCD6.2** | 次领头幂次（NLP）因子化与重求和前沿 | `[分支拓展]` | `QCD1.6`, `QCD3.1`, `QCD3.5`, `QCD3.6` | `QCD6.3` | 待测 | L2 |
| **QCD6.3** | 超越领头对数的部分子簇射（PanScales / 振幅簇射） | `[分支拓展]` | `QCD1.5`, `QCD1.6`, `QCD1.9`, `QCD2.1`, `QCD6.2` | `QCD6.6` | 待测 | L2 |
| **QCD6.4** | 双部分子散射（DPS）与多部分子关联 | `[分支拓展]` | `F10.4`, `QCD1.3`, `QCD1.4`, `QCD1.7` | `QCD6.7` | 待测 | L2 |
| **QCD6.5** | 重味喷注、死锥效应与重夸克碎裂前沿 | `[分支拓展]` | `F10.5`, `F10.6`, `QCD1.5`, `QCD1.6`, `QCD3.3`, `QCD3.6`, `QCD6.1`, `EW1.7` | `QCD6.6`, `QCD6.7` | 待测 | L2 |
| **QCD6.6** | AI 与机器学习在喷注物理与 QCD 中的前沿应用 | `[跨界接口]` | `QCD1.5`, `QCD1.9`, `QCD5.3`, `QCD5.5`, `QCD6.3`, `QCD6.5` | `EW3.8` | 待测 | L2 |
| **QCD6.7** | 未来对撞机 QCD 物理（EIC / FCC / CEPC / Muon Collider） | `[分支拓展]` | `QCD1.4`, `QCD1.8`, `QCD2.7`, `QCD4.2`, `QCD6.1`, `QCD6.4`, `QCD6.5`, `EW1.4`, `EW6.6` | — | 待测 | L2 |

---

## 节点详细档案

### QCD6.1 能量-能量关联子与光射线算符唯象（EEC / E3C）
- **分层**：`[分支拓展]` | **前置依赖**：`QCD1.1`, `QCD1.5`, `QCD1.6`, `QCD3.6`, `TH2.1` | **解锁下游**：`QCD6.5`, `QCD6.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 能量-能量关联子定义（Basham-Brown-Ellis-Love）：两点关联 $\text{EEC}(\chi) = \sum_{i,j} \int d\sigma \frac{E_i E_j}{Q^2} \delta(\cos\chi - \hat{n}_i \cdot \hat{n}_j)$ 及强子对撞机喷注内横向动量加权变体（$\Delta R_{ij}$ 分布与三点/多点关联 E3C、Projected ENCs）
- 光射线算符（Light-ray / ANEC 算符 $\mathcal{E}(\hat{n}) = \int_0^\infty dt\,\lim_{r\to\infty} r^2 n_i T^{0i}(t, r\hat{n})$）与共线光射线算符乘积展开（Light-ray OPE）：共线极限 $\chi \to 0$ 下分布受 twist-2 自旋 $J=3$ 算符反常维度 $\gamma(3)$ 控制，呈反常标度幂律 $\chi^{-1 + \gamma(3)}$
- 自由部分子微扰区（$\chi \gg \Lambda_{\text{QCD}}/p_{T,\text{jet}}$）向自由强子非微扰区（$\chi \ll \Lambda_{\text{QCD}}/p_{T,\text{jet}}$，相空间主导的均匀关联 $\frac{d\Sigma}{d\ln\chi} \propto \chi^2$）过渡的**强子化相变标度峰结构**
- 高精度 $\alpha_s(m_Z)$ 提取（利用 E3C/EEC 比率显著抵消非微扰与 PDF 误差，以及 $e^+e^-$ 背靠背极限 $\chi \to \pi$ 的 TMD 重求和）与高能顶夸克质量 $m_t$ 精密测定（在 $p_{T,\text{jet}} \gg m_t$ 区通过 $\Delta R \sim m_t / p_T$ 特征尺度提取短距离质量）

#### 硬核自检判据
- **L2 判据**：能读懂 LHC 喷注内 EEC/E3C 测量论文中的对数坐标图，明确指出“自由强子区（线性增长）—强子化峰值过渡区—微扰 DGLAP/光射线标度区”三段物理机制，并解释为什么能量线性权重天然满足 IRC 安全性并大幅压低软胶子/UE 污染。
- **L3 判据**：从 $1\to 2$ 共线劈裂函数 $P_{ji}(z)$ 出发，手推喷注内领头阶共线 EEC 表达式，并验证其在 $z \to 0$ 积分下给出 $J=3$ 的 Mellin 矩（即 $\gamma(3)$ 反常维度，而非 PDF 演化中的 $J=2$ 动量求和规则）；推导背靠背极限 $\chi \to \pi$ 下的单圈软-共线双对数行为。
- **L4 判据**：能把 Light-ray OPE 推广到带重味质量修正或高阶共线扇区（包含带自旋关联的 $\cos(2\phi)$ 方位角调制度提取），或构建用于提取 $\alpha_s$ / $m_t$ 的重求和 + 非微扰形状函数联合拟合方案。

#### 常见“伪懂陷阱”
1. **将 EEC 与传统 Event Shape（如 Thrust）的红外敏感性等同**：因为 EEC 仅由能量线性加权粒子对夹角定义且对强子多重数不敏感，它比传统喷注质量在共线和背靠背区域具有更干净的算符结构与更可控的幂次修正，但注意 $\chi \to \pi$ 仍需引入非微扰 Collins-Soper 核修正。
2. **误把“自由强子区”当成“微扰部分子禁闭失效的唯一区域”**：实际上在 $\chi \sim \Lambda_{\text{QCD}}/p_T$ 的过渡峰值区同样受重微扰与非微扰耦合控制；此外在强子对撞机中如果使用 $\text{EEC}$ 对单一 $p_T$ 区间直接做 $\alpha_s$ 拟合而不通过多点比率（E3C/EEC），会受到夸克/胶子喷注组分比例与标度依赖的强烈污染。

#### 经典教材与综述锚点
- Basham, Brown, Ellis, Love, *Energy Correlations in Electron-Positron Annihilation* (Phys. Rev. Lett. 41 / Phys. Rev. D)
- Hofman & Maldacena, *Conformal collider physics: Energy and charge correlations* (JHEP)
- Dixon, Moult, Zhu, *Collinear Limit of the Energy-Energy Correlator* (Phys. Rev. D)
- Kravchuk & Simmons-Duffin, *Light-ray operators in conformal field theory* (JHEP)

---

### QCD6.2 次领头幂次（NLP）因子化与重求和前沿
- **分层**：`[分支拓展]` | **前置依赖**：`QCD1.6`, `QCD3.1`, `QCD3.5`, `QCD3.6` | **解锁下游**：`QCD6.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 幂次展开层次与唯象动机：阈值重求和中的 $(1-z)^0 \ln^{2n-1}(1-z)$、Drell-Yan/Higgs 横动量分布中的 $\mathcal{O}(q_T^2/Q^2)$ 次领头大对数，以及 $e^+e^-$ Event Shapes 中的 $\mathcal{O}(\tau^0 \ln^k \tau)$ 修正
- 超越 Eikonal 近似：Low-Burnett-Kroll-Del Duca (LBKD) 软定理、非 Eikonal 次领头软胶子流，以及**软夸克发射（Soft Quark Emission）**机制（在幂次计数中由 $\lambda^1$ 量级共线-软夸克转换主导，如 $q\bar{q}\to H$ 与胶子融合中的夸克发射次领头对数）
- SCET 次领头功率算符体系：次领头拉氏量 $\mathcal{L}_{\xi q}^{(1)}, \mathcal{L}_{\xi\xi}^{(1)}$、$N$-喷注多场算符基及跨能标重整化群方程
- **端点发散（Endpoint Divergences）危机与重构（Refactorization）方案**：NLP 卷积积分 $\int_0^1 \frac{dx}{x}$ 在端点 $x\to 0$ 处产生无法直接用标准 $\overline{\text{MS}}$ 减除吸收的发散；通过引入裸重构减除函数与软-共线重分界（如 $h\to\gamma\gamma$ 轻夸克圈振幅与 Thrust NLP）恢复系统重求和

#### 硬核自检判据
- **L2 判据**：能讲清“次领头对数（NLL at LP）”与“次领头幂次（NLP）”的根本区别（前者是同一幂次展开系数中的对数层级，后者是运动学小参数 $\lambda$ 更高一阶的新力学算符集合），并解释为什么软夸克发射可以在阈值为 $\mathcal{O}(1-z)$ 时产生与软胶子次领头项同阶的双对数。
- **L3 判据**：在 Drell-Yan 过程 $q\bar{q}\to \gamma^* g$ 或 $e^+e^-$ Thrust 中显式展开实发射矩阵元到 $\mathcal{O}((1-z)^0)$（或 $\mathcal{O}(\tau^0)$），用 Method of Regions 拆解硬区、共线区与软区（含 soft-quark 区域），观察单个区域积分在卷积分数 $x\to 0$ 处出现新的端点奇点并验证全截面加和的相消机制。
- **L4 判据**：掌握 SCET 中解决端点发散的 Refactorization 算法（构造连接共线与软函数端点的减除项），并能对阈值 Drell-Yan 或 $gg\to H$ 在 NLP 下建立领头对数（LL-NLP）重求和公式。

#### 常见“伪懂陷阱”
1. **认为“把 LP 劈裂函数补上高阶 $(1-z)$ 项就能搞定 NLP 重求和”**：NLP 的对数结构不仅来自 DGLAP 劈裂函数的非奇异多项式部分，还根本性地来自跨共线-软边界的新算符（尤其是软夸克跃迁与非局域时序乘积），后者在 LP 下完全不存在。
2. **在遇到卷积端点发散时直接套用固定阶 $\overline{\text{MS}}$ RGE**：若先对每个 Bare 函数单独重整化再做卷积会丢失相互抵消的无穷大或破坏标度无关性；必须先在裸级别完成端点重构减除后再进行重整化群跑动。

#### 经典教材与综述锚点
- Low, *Bremsstrahlung of Very Low-Energy Quanta in Elementary Particle Collisions* (Phys. Rev.); Burnett & Kroll (PRL); Del Duca (Nucl. Phys. B)
- Beneke, Garny, Szafron, Wang, *Anomalous dimension of subleading-power $N$-jet operators* (JHEP)
- Liu & Neubert, *Factorization at Subleading Power and Endpoint-Divergent Convolutions in $h\to\gamma\gamma$ Decay* (JHEP)
- Moult, Stewart, Vita, Zhu, *First Subleading Power Resummation for Event Shapes* (JHEP)

---

### QCD6.3 超越领头对数的部分子簇射（PanScales / 振幅簇射）
- **分层**：`[分支拓展]` | **前置依赖**：`QCD1.5`, `QCD1.6`, `QCD1.9`, `QCD2.1`, `QCD6.2` | **解锁下游**：`QCD6.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 传统偶极簇射（Dipole Showers）的对数精度缺陷：局部反冲（Local recoil）与演化变量（$p_T$ vs 虚度 vs 角度）耦合，导致在双发射强排序区产生错误的 NLL 反冲关联与不均匀 Lund 平面覆盖
- **PanScales NLL / NNLL 部分子簇射范式**（PanLocal / PanGlobal）：反冲分布映射设计原则（保持已存在辐射的运动学与颜色相干性不被后续更软发射破坏）、对全类全局与非全局观测量的 NLL 精确性（Dasgupta-Dreyer-Hamilton-Monni-Salam 准则）及向 NNLL 簇射（精确到 $\mathcal{O}(\alpha_s^2)$ 劈裂核与双软极限）的推进
- **超越领头色（Subleading-$N_c$）簇射**：突破大 $N_c$ 平面偶极近似，通过 NLO 色修正权重重加权（Segment / Colour-matrix / NLO-weighted 方法）或色空间密度矩阵演化处理 $1/N_c^2$ 项（尤其对非全局对数 NGLs 与三喷注色干涉至关重要）
- **自旋关联簇射与振幅级量子干涉簇射**：利用 Collins-Knowles 算法在簇射树中精确传播螺旋度密度矩阵，以及直接演化多部分子量子振幅而非经典概率的密度矩阵/振幅级簇射框架（处理虚软 Coulomb/Glauber 相位与超前向关联）

#### 硬核自检判据
- **L2 判据**：能清晰阐明为什么传统 $p_T$-排序偶极簇射（如标准 Pythia/Dire 默认设置）在 NLL 阶对诸如 Thrust 或喷注质量等观测量会失效，而角排序或满足 PanScales 条件的局部/全局反冲方案能够恢复精确 NLL 行为。
- **L3 判据**：在强排序（Strongly-ordered）双发射极限 $k_{T1} \gg k_{T2}$ 下，手算局部反冲与全局反冲映射对第一个发射体动量 $(\eta_1, \phi_1, k_{T1})$ 产生的反冲漂移 $\Delta k_1 / k_1$，验证其是否破坏对独立发射概率的因子化并诱发伪 NLL 项；写出两步辐射的 Collins-Knowles 自旋关联矩阵传递规则。
- **L4 判据**：能为具体 MC 簇射设计对数精度数值测试套件（Micro-tests in $\alpha_s \to 0$ asymptotic limit），检验不同反冲模式、$1/N_c$ 方案与 NNLL 劈裂核在 Lund 平面边缘与软大角区域是否满足解析重求和预言。

#### 常见“伪懂陷阱”
1. **误以为“把 NLO 矩阵元合并（ME+PS）多合几条腿就自动让部分子簇射达到 NLL 精度”**：固定阶矩阵元合并只修正硬发射区有限个硬腿；而所有无穷多条软-共线发射构成的 Sudakov 因子和对数塔（Tower of logs）依然完全受簇射本身的反冲映射与演化变量支配，若簇射反冲有缺陷，NLL 依然错误。
2. **忽略非微扰强子化调参对 NLL 缺陷的“掩盖效应”**：传统簇射的 NLL 理论误差常被强子化参数 Tune 在有限 $\sqrt{s}$ 数据上吸收掩盖，但在外推到高能区或改变观测量时会出现隐蔽的系统偏差。

#### 经典教材与综述锚点
- Dasgupta, Dreyer, Hamilton, Monni, Salam, *Parton showers beyond leading logarithmic accuracy* (Phys. Rev. Lett.)
- Dasgupta, Dreyer, Hamilton, Monni, Salam, Soyez, *Parton Showers Beyond Leading Logarithms* (Phys. Rev. Lett. / PanScales)
- Nagy & Soper, *A parton shower based on factorization of the quantum density matrix* (JHEP)
- Collins, *Spin correlations in Monte Carlo event generators* (Nucl. Phys. B); Knowles (Nucl. Phys. B)

---

### QCD6.4 双部分子散射（DPS）与多部分子关联
- **分层**：`[分支拓展]` | **前置依赖**：`F10.4`, `QCD1.3`, `QCD1.4`, `QCD1.7` | **解锁下游**：`QCD6.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 因子化假设与有效截面模型：$\sigma_{\text{DPS}}^{AB} = \frac{m}{2} \frac{\sigma_{\text{SPS}}^A \sigma_{\text{SPS}}^B}{\sigma_{\text{eff}}}$（全同通道对称因子 $m=1$，异通道 $m=2$），以及 $\sigma_{\text{eff}} \approx 10\text{–}15\text{ mb}$ 由横向撞击参数空间 $\mathbf{b}$ 内双部分子分布函数（dPDFs）积分重叠给出的物理几何意义
- **双部分子分布函数（dPDFs）动力学**：横空间坐标 $\mathbf{b}$ 与标度演化；DGLAP 方程中的齐次独立演化项与**非齐次 $1\to 2$ 微扰劈裂项**；Gaunt-Stirling 求和规则（动量守恒与价夸克数守恒约束）；色关联（非单态色通道受 Sudakov 压低）与自旋/味关联 dPDF
- **SPS 与 DPS 的严格分离与双计消去**（Diehl-Gaunt-Schönwald 框架）：辨析 `2v2`（真正非微扰双散射对）、`1v2` 与 `1v1`（由单个母部分子经微扰分裂产生两对硬散射的贡献，其短距离行为 $\mathbf{b}\to 0$ 与高阶圈图 SPS 重叠），通过引入截断标度 $\nu$ 实现无双计合并
- LHC 实验黄金探针与唯象：同号 $W^\pm W^\pm jj$（SPS 本底需 $\mathcal{O}(\alpha_s^2 \alpha_W^2)$ 且受电弱 VBS 分离）、四喷注方位角关联（$\Delta \phi$, $\Delta S$）、双 $J/\psi$ / $\Upsilon$（对胶子-胶子横向关联极端敏感）与 $W+2\text{ jets}$

#### 硬核自检判据
- **L2 判据**：能看懂 dPDF 论文中的 `1v1` / `1v2` / `2v2` 分类图，解释为什么同号 $W^\pm W^\pm$ 过程在 LHC 上是探测夸克扇区 DPS 的干净探针，而四喷注截面同时包含巨大 SPS 本底且面临强标度不确定性。
- **L3 判据**：利用泊松独立散射模型和质子横向轮廓函数 $T(\mathbf{b})$，推导 $\sigma_{\text{eff}}^{-1} = \int d^2\mathbf{b}\, [T(\mathbf{b})]^2$，并用高斯分布（半径 $R_p$）估算其数值量级；写出包含 $1\to 2$ 非齐次劈裂项的 dPDF 演化方程结构并验证 Gaunt-Stirling 动量求和规则。
- **L4 判据**：能在具体 LHC 过程（如双夸克偶素或同号 $WW$）中构建含色关联 Sudakov 压低和 $\mathbf{b}$-空间 $1\to 2$ 劈裂匹配（无双计减除）的完整 DPS 理论预言，并辨析部分子簇射多部分子相互作用（MPI）模型与场论 dPDF 的对应与差异。

#### 常见“伪懂陷阱”
1. **认为 $\sigma_{\text{eff}}$ 是一个与过程、能量和部分子味无关的普适常数**：实测显示双 $J/\psi$ / 喷注等胶子主导过程的 $\sigma_{\text{eff}}$ 往往显著小于 $W+\text{jet}$ 等夸克参与过程，因为质子内胶子与价夸克的横向空间分布半径不同，且不同过程受微扰 $1\to 2$ 劈裂与演化混合的比例不同。
2. **忽视色关联 dPDF 在高能标下的 Sudakov 抑制**：虽然多部分子在横向平面内可处于非色单态关联（如色八重态对），但交换软胶子的反常维度导致色非单态 dPDF 在硬标度 $\mu \gg \Lambda_{\text{QCD}}$ 演化下被 Sudakov 因子强烈压低。

#### 经典教材与综述锚点
- Diehl, Ostermeier, Schäfer, *Elements of a theory for multiparton interactions in QCD* (JHEP)
- Gaunt & Stirling, *Double Parton Distributions Incorporating Perturbative QCD Evolution and Momentum and Quark Number Sum Rules* (JHEP)
- Diehl, Gaunt, Schönwald, *Double hard scattering without double counting* (JHEP)
- Bartalini & Gaunt (eds.), *Multiple Parton Interactions at the LHC* (World Scientific)

---

### QCD6.5 重味喷注、死锥效应与重夸克碎裂前沿
- **分层**：`[分支拓展]` | **前置依赖**：`F10.5`, `F10.6`, `QCD1.5`, `QCD1.6`, `QCD3.3`, `QCD3.6`, `QCD6.1`, `EW1.7` | **解锁下游**：`QCD6.6`, `QCD6.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **死锥效应（Dead-Cone Effect）**：质量 $m_Q$ 对共线胶子辐射的角压低因子 $\frac{\theta^2}{\theta^2 + \theta_0^2}$（其中死锥特征角 $\theta_0 = m_Q / E_Q$）；利用迭代去聚类（Iterative Declustering）重建 Lund 喷注平面（Lund Jet Plane）在实验中消除强子化干扰并直接观测 $c$/$b$ 死锥的物理原理
- **带质量喷注的 SCET 因子化（$\text{SCET}_{\text{M}}$ / bHQET）**：处理多标度层级 $m_Q \ll m_J \ll p_T R$（带质量喷注函数）与 $m_Q \sim m_J$（Boosted top / $b$ 喷注阈值区引入 Boosted HQET 匹配重求和）
- **重夸克微扰碎裂函数（Perturbative FF）与 FONLL 匹配**：Mele-Nason 微扰初始条件提取 $\ln(p_T/m_Q)$ 并用 DGLAP 演化至高 $p_T$，与固定阶（FO）NLO/NNLO 精确质量依赖计算及非微扰 $B/D$ 碎裂（Kartvelishvili / Bowler 参数化）结合
- 重味喷注现代子结构与标记物理：胶子劈裂（$g \to b\bar{b}$ / $c\bar{c}$）与单硬重夸克喷注在子结构（如 Soft Drop、次级顶点多重数、重味 EEC 在 $\Delta R \sim m_Q/p_T$ 处的压低/峰移）上的根本拓扑差异

#### 硬核自检判据
- **L2 判据**：能看懂 Lund Jet Plane 上的死锥分布比值图 $R(\theta)$，解释为何直接测量普通粒子角分布无法看到干净的死锥而必须通过重味强子 $D^0/B$ 反向追踪领头分支辐射角，以及为何 $g \to b\bar{b}$ 喷注不具有传统单夸克死锥特征。
- **L3 判据**：从带质量夸克传播子出发，推导准共线极限下 $Q \to Q g$ 的辐射振幅平方，精确导出死锥因子 $\frac{\theta^2}{\theta^2 + (m_Q/E_Q)^2}$；导出 Mele-Nason 单圈重夸克微扰碎裂函数 $D_Q^Q(z, \mu_0)$ 并解释其中 $\ln(\mu_0/m_Q)$ 项的吸收机制。
- **L4 判据**：能构建含夸克质量依赖的喷注子结构观测量（如带质量 Soft Drop / Heavy-flavor EEC）在 $\text{SCET}_{\text{M}}$ 下的 NLL' 解析重求和公式，并与重味喷注强子化标度效应做系统分离。

#### 常见“伪懂陷阱”
1. **认为“死锥意味着质量越大，喷注内辐射角一定越小、喷注越窄”**：恰恰相反，死锥抑制了**极小角度 $\theta < m_Q/E_Q$** 的共线辐射，相对提高了大角度（但非软）发射的权重，同时使得重味强子带走了母夸克更大比例的纵向动量（硬碎裂谱）。
2. **在高 $p_T$ 重味产生中混用固定味数方案（FFNS）与变味数方案（VFNS）**：当 $p_T \gg m_Q$ 时纯 FFNS 含有未重求和的 $\ln^k(p_T/m_Q)$ 大对数导致精度恶化，必须通过 FONLL 或 GM-VFNS 平滑过渡。

#### 经典教材与综述锚点
- Dokshitzer, Khoze, Troyan, *On specific QCD properties of heavy quark fragmentation ('dead cone')* (J. Phys. G)
- Mele & Nason, *The Fragmentation function for heavy quarks in QCD* (Nucl. Phys. B)
- Cacciari, Greco, Nason, *The $p_T$ spectrum in heavy-flavour hadroproduction* (FONLL, JHEP)
- Fleming, Hoang, Mantry, Stewart, *Jets from Massive Unstable Particles: Top-Mass Determination* (Phys. Rev. D)
- ALICE Collaboration, *Direct observation of the dead-cone effect in quantum chromodynamics* (Nature)

---

### QCD6.6 AI 与机器学习在喷注物理与 QCD 中的前沿应用
- **分层**：`[跨界接口]` | **前置依赖**：`QCD1.5`, `QCD1.9`, `QCD5.3`, `QCD5.5`, `QCD6.3`, `QCD6.5` | **解锁下游**：`EW3.8`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 喷注表示与架构演进：Jet Images（CNN）$\to$ 序列（RNN）$\to$ 置换不变粒子云（DeepSets / ParticleNet 动态图卷积）$\to$ 物理偏置注意力架构（Particle Transformer / ParT，直接向注意力矩阵注入 Lorentz 不变两体运动学变量 $\Delta R, k_T, z, m^2$）
- **物理对称性与 IRC 安全性嵌入**：Energy Flow Polynomials (EFPs) 线性多图基、**IRC-Safe 网络**（Energy Flow Networks 能量线性加权且角响应仅依赖方向矢量）、洛伦兹等变网络（LorentzNet / PELICAN 等严格保持 $SO^+(1,3)$ 等变/不变性）
- 无监督异常检测与无分箱展开：基于弱监督（CWoLa）、密度估计（Normalizing Flows / Diffusion）的喷注异常搜索；**无分箱多维展开（OmniFold）**利用迭代重加权实现高维探测器效应去卷积
- **理论计算与模拟中的 AI 接口**：神经重要性采样（Normalizing Flows 加速多腿相空间积分与多圈扇区积分）、可微部分子簇射与可微强子化调参（Differentiable MC）、以及神经网络拟合（如 NNPDF 风格）中的正则化、外推稳定性与过拟合校验

#### 硬核自检判据
- **L2 判据**：能从架构上立刻判断一个喷注分类器是否严格 IRC-safe、是否满足置换不变性与洛伦兹不变性；能读懂 ParT/ParticleNet/LorentzNet 与 OmniFold 论文的训练协议、数据泄露防范（如质量去关联 Decorrelation 对共振搜索的重要性）与系统误差评估框架。
- **L3 判据**：用 PyTorch/Weaver 或 EnergyFlow 库复现一个标准 Quark/Gluon 或 Top-tagging Benchmark（如对比简单 3-特征 BDT、EFPs 线性模型、EFN 与 ParticleNet/ParT 的 ROC 曲线与后台抑制率），并人工注入极软粒子/共线劈裂验证模型输出是否出现非物理跳变（IRC 稳定性压测）。
- **L4 判据**：能针对强子化/簇射模型依赖性（如 Pythia vs Herwig 跨生成器泛化漂移）设计特征消融、领域对抗或质量解耦损失函数，或构建结合物理解析先验的可微代理模型用于高精度全局拟合与事件生成加速。

#### 常见“伪懂陷阱”
1. **盲信未经质量去关联（Mass Decorrelation）的喷注标记器**：强分类器极易偷偷学会“仅凭喷注质量 $m_J$ 区分信号与 QCD 本底”，结果在真实滑窗拟合（Bump hunt）中直接把光滑 QCD 本底塑造成假信号峰（Sculpting）。
2. **忽视 MC 生成器偏差造成的“伪高分类性能”**：如果分类器过度依赖特定簇射/强子化模型的微观假象（例如极软带电粒子分布、特定强子衰变分支比），其在真实 LHC 数据上不仅性能骤降，而且会带来难以量化的隐藏系统误差。

#### 经典教材与综述锚点
- Larkoski, Moult, Nachman, *Jet Substructure at the Large Hadron Collider: A Review of Recent Advances in Theory and Machine Learning* (Physics Reports)
- Komiske, Metodiev, Thaler, *Energy Flow Networks: Deep Sets for Particle Jets* (JHEP)
- Qu & Gouskos, *ParticleNet: Jet Tagging via Particle Clouds* (Phys. Rev. D); Qu, Li, Qian, *Particle Transformer for Jet Tagging* (ICML)
- Andreassen, Komiske, Metodiev, Nachman, Thaler, *OmniFold: A Method to Simultaneously Unfold All Observables* (Phys. Rev. Lett.)

---

### QCD6.7 未来对撞机 QCD 物理（EIC / FCC / CEPC / Muon Collider）
- **分层**：`[分支拓展]` | **前置依赖**：`QCD1.4`, `QCD1.8`, `QCD2.7`, `QCD4.2`, `QCD6.1`, `QCD6.4`, `QCD6.5`, `EW1.4`, `EW6.6` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **电子-离子对撞机（EIC / EicC）**：极化 $ep$ 与重核 $eA$ 碰撞，高精度提取三维核子成像（TMD、GPD 与轨道角动量分解）、重核内胶子饱和临界标度 $Q_{s,A}^2(x)$ 确认、强子化在冷核介质中的时空尺度演化及高精度喷注-轻子关联测量
- **未来 $e^+e^-$ Higgs / Tera-$Z$ 工厂（FCC-ee / CEPC）**：利用极高统计量 $Z$-pole 强子事例（$\sim 10^{12}$ 事例）将 $\alpha_s(m_Z)$ 精度推向 $\sim 0.1\%$ 量级（协同 $\Gamma_Z, R_\ell$, Event Shapes 与 EEC）；无强子初态污染的高纯度胶子喷注（$H \to gg$）与奇异/重味强子化精密检验
- **能量前沿强子对撞机（FCC-hh, $\sqrt{s}=100\text{ TeV}$）**：极小 $x$（低至 $10^{-6}$）演化、高 $p_T$ 区部分子光度与 PDF 约束、$m_t$ 阈值近旁精密扫描及超高多重数堆积（Pileup $\sim 1000$）下的喷注重构挑战；极端能标 $p_T \gg m_W$ 下的**电弱部分子分布函数（EW PDFs）与电弱喷注簇射（EW Sudakov + 共线 $W/Z/H$ 辐射）**
- **高能 $\mu^+\mu^-$ 对撞机（Muon Collider）**：在 TeV 级中心质心能量下从对撞湮灭向矢量玻色子融合（VBF）主导体制转变、超高能量下 EW-QCD 混合部分子演化与束流诱导本底（BIB）环境下的喷注重建物理

#### 硬核自检判据
- **L2 判据**：能概括 EIC/EicC、FCC-ee/CEPC、FCC-hh 与 Muon Collider 各自最不可替代的 QCD 核心科学目标，并解释为什么在 $\sqrt{s} \sim 10\text{–}100\text{ TeV}$ 对撞机中电弱规范玻色子与顶夸克必须像胶子和轻夸克一样纳入部分子演化体系（EW PDFs）。
- **L3 判据**：估算 EIC 运动学覆盖区间 $(x, Q^2)$ 内的核饱和标度 $Q_{s,A}^2$ 跨度；推导高能轻子对撞机上等效 $W$ 玻色子近似（Effective $W$ Approximation）与完整 EW DGLAP 演化的核心差异（例如非零质量阈值与非单态弱同位旋不匹配导致 Bloch-Nordsieck 破坏）；评估 FCC-ee 上提取 $\alpha_s$ 时微扰理论（N$^3$LO+N$^3$LL）与非微扰强子化误差的瓶颈。
- **L4 判据**：能为未来对撞机设计针对特定物理目标的全新基准观测量或理论计算路线图（如评估 $\text{N}^3\text{LO}$ QCD + NLO EW 对 Tera-$Z$ 强子宽度或 FCC-hh 超高 $p_T$ 喷注谱的理论系统误差预算）。

#### 常见“伪懂陷阱”
1. **将高能 Muon Collider 或 FCC-hh 中的 $W/Z$ 仅当作固定阶散射外线**：当特征标度 $Q \gg m_W$ 时，$\alpha_W \ln^2(Q^2/m_W^2) \sim \mathcal{O}(1)$，固定阶计算崩溃，必须像 QCD 共线劈裂一样进行 EW DGLAP 演化并考虑由于初态带弱同位旋荷造成的 EW Bloch-Nordsieck 破坏（残余未抵消双对数）。
2. **认为 Tera-$Z$ 工厂上 $\alpha_s$ 精度提升全靠统计量**：$10^{12}$ $Z$ 玻色子使统计误差几乎归零，但 Event Shapes 路线提取 $\alpha_s$ 仍受制于强子化非微扰幂次修正模型（如 Thrust 拟合争议），必须协同 $R_\ell$、$\Gamma_{\text{had}}$、EEC 比率等多类理论结构完全正交的观测量才能真正实现 $\sim 0.1\%$ 精度突破。

#### 经典教材与综述锚点
- Abdul Khalek et al., *Science Requirements and Detector Concepts for the Electron-Ion Collider: EIC Yellow Report* (Nucl. Phys. A)
- Anderle et al., *Electron-ion collider in China* (Front. Phys.)
- Abada et al. (FCC Collaboration), *FCC Physics Opportunities* (Eur. Phys. J. C); CEPC Physics Study Group, *CEPC Conceptual Design Report: Vol. 2 - Physics & Detector*
- Mangano et al., *Physics at a 100 TeV pp collider: Standard Model processes* (CERN Yellow Report)
