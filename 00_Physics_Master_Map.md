---
domain: Modern Theoretical Physics (All 7 Domains Equal)
version: "4.0"
created: 2026-12-18
total_domains: 7
total_modules: 50
total_nodes: 340
calibrated_nodes: 0
tags:
  - physics
  - foundations
  - hep-ph
  - hep-th
  - cosmology
  - condensed-matter
  - quantum-physics
  - knowledge-map
  - moc
---

# 现代理论物理个人知识边界档案 · 总览图谱（Physics Master Map）

> [!info] 档案定位（v4.0 本-硕-博全链条贯通版）
> 本知识库旨在全面确立研究者从高阶本科核心（博士资格考 / Landau-Lifshitz 视角）到前沿研究的全链条知识边界，覆盖 **7 大平等领域、50 个专题模块、340 个节点**：公共数理与四大力学底座、强相互作用与核/强子物理、电弱/味/中微子/粒子运动学与 BSM、经典/形式场论/弦论与量子引力、经典天体/广义相对论与宇宙学、固体物理/凝聚态与量子多体、以及本科核心量子力学/原子分子激光/量子信息。

---

## 1. 能力标尺（L0–L4）与自主分层定义

### 1.1 五级能力阶梯（Mastery Scale）

| 等级 | 名称 | 核心判据（必须满足“可证伪”检验） | 典型科研行为对应 |
| :--- | :--- | :--- | :--- |
| **L0** | **未知盲区** | 未接触或仅听过名词，无法说出该主题解决什么物理问题及其上下游位置 | 读论文或做题遇到该词条时完全跳过或不知去哪查 |
| **L1** | **地图认知** | 知道基本概念、物理图像与在学科树中的位置，但公式与细节模糊 | 听学术报告能跟上大意，知道某课题依赖此工具 |
| **L2** | **论文可读** | 掌握核心定义、关键方程结构与适用条件，能看懂相关论文的技术主体并识别明显谬误 | 能精读 PRL/JHEP/PRB/PRX 方法部分并复核量纲与极限行为 |
| **L3** | **独立可算** | 能合上教材从第一性原理推导核心结论，或独立完成标准 Benchmark 计算/资格考级硬题 | 能独立复现经典教材/论文中的解析推导或数值曲线 |
| **L4** | **科研可改** | 深刻理解边界条件、近似失效区与隐藏陷阱，能在新课题中推广、修改或组合方法 | 能设计新观测量/模型、推进前沿计算或发现并修正现有方案局限 |
| **待测** | **未校准** | 初始默认状态，尚未经过自检判据核验或口试级拷问 | — |

### 1.2 领域内自主分层（Domain-Autonomous Tiering）

每个领域均以**该领域博士培养与科研标准**平等地独立标注分层：
- **`[核心必通]`**（176 节点）：该领域高阶本科至研究生阶段的核心底座与主干方法（建议目标 **L3**；跨领域了解可自定基线）。
- **`[分支拓展]`**（130 节点）：细分前沿方向与高阶专题（领域内建议目标 **L2**，若作为专攻子方向则冲刺 **L3–L4**）。
- **`[跨界接口]`**（34 节点）：与实验探针、探测器/天文数据、数值软件生态或 AI/ML 方法的输入输出接口（目标 **L2**，重在读懂误差语义与适用边界）。

---

## 2. 七大领域全局依赖图（Global Domain Dependency Graph）

```mermaid
flowchart TD
    D1["01 Foundations 数理、四大力学与场论底座 (F1-F10 · 68)"]
    D2["02 HEP-PH QCD 强相互作用与核/强子物理 (QCD1-QCD8 · 56)"]
    D3["03 HEP-PH EW/Flavor/BSM 电弱、粒子导论与新物理 (EW1-EW6 · 41)"]
    D4["04 HEP-TH Formal 经典/形式场论、弦论与量子引力 (TH1-TH7 · 47)"]
    D5["05 Gravity & Cosmology 经典天体、GR与宇宙学 (COS1-COS6 · 40)"]
    D6["06 Condensed Matter 固体物理、凝聚态与量子多体 (CM1-CM6 · 41)"]
    D7["07 Quantum Physics 量子力学、原子激光与量子信息 (QP1-QP7 · 47)"]

    D1 -->|"数理/分析力学/电磁光学/热统/计算/QFT"| D2
    D1 -->|"力学/电磁/统计推断/规范场论"| D3
    D1 -->|"变分/辛几何/几何拓扑/代数QFT"| D4
    D1 -->|"黎曼几何/流体力学/辐射转移底座"| D5
    D1 -->|"热统/固体统计/Wilson RG/计算"| D6
    D1 -->|"数理/光学/计算/高阶QM底座"| D7

    D2 <-->|"运动学/SMEFT/味物理/强CP/EW修正"| D3
    D2 <-->|"经典与多圈振幅/禁闭/大N/全息QCD"| D4
    D2 <-->|"致密星EOS/恒星核反应/QGP"| D5
    D2 <-->|"格点规范场量子模拟/AI喷注"| D7

    D3 <-->|"经典场对称性/SUSY/GUT/正性界"| D4
    D3 <-->|"暗物质/重子生成/相变引力波"| D5
    D3 <-->|"原子钟、EDM与激光精密探BSM"| D7

    D4 <-->|"黑洞微态/dS与平坦全息/引力波振幅"| D5
    D4 <-->|"SymTFT/广义对称性/对偶网/SYK"| D6
    D4 <-->|"全息纠缠/量子纠错/复杂性理论"| D7

    D6 <-->|"固体能带与拓扑量子计算/MIPT"| D7
    D6 <-->|"对称性破缺/流体力学/临界RG"| D1
```

---

## 3. 跨领域概念统一桥梁图（Cross-Domain Conceptual Bridges）

```mermaid
flowchart LR
    subgraph B1["桥梁 1 · 重整化群与有效场论 (RG & EFT)"]
        F3_5["F3.5 Wilson RG"] --- QCD3_1["QCD3.1 QCD EFTs"] --- EW3_7["EW3.7 SMEFT/HEFT"] --- CM3_1["CM3.1 临界RG"] --- TH4_4["TH4.4 引力EFT"] --- COS2_7["COS2.7 暴胀EFT"]
    end

    subgraph B2["桥梁 2 · 对称性、拓扑、SymTFT 与反常 (Symmetry & Anomaly)"]
        F2_5["F2.5 指标定理"] --- F5_3["F5.3 范畴论"] --- TH1_4["TH1.4 广义对称性"] --- TH5_1["TH5.1 SymTFT"] --- CM2_3["CM2.3 拓扑序/CS"] --- CM4_1["CM4.1 分形子"]
    end

    subgraph B3["桥梁 3 · 散射振幅、正几何与引力波 (Amplitudes & GW)"]
        F1_8["F1.8 旋量螺旋度"] --- QCD2_1["QCD2.1 色分解/BCFW"] --- TH4_1["TH4.1 双拷贝/BCJ"] --- TH5_6["TH5.6 正几何/CY"] --- COS4_2["COS4.2 EOB/WQFT"]
    end

    subgraph B4["桥梁 4 · 量子信息、混沌、非平衡与全息 (QI, Chaos & Holography)"]
        QP1_5["QP1.5 OTOC/混沌"] --- CM4_6["CM4.6 测量相变MIPT"] --- QP2_4["QP2.4 QEC/qLDPC"] --- TH3_7["TH3.7 全息纠缠/QES"] --- TH5_4["TH5.4 代数与广义熵"] --- TH6_4["TH6.4 复杂度"]
    end

    subgraph B5["桥梁 5 · 量子基础、光学激光与精密探针 (QM, AMO & Probes)"]
        QP6_4["QP6.4 角动量与Wigner-Eckart"] --- QP7_4["QP7.4 激光与光学腔"] --- QP3_4["QP3.4 BEC/BCS-BEC"] --- QP5_1["QP5.1 里德堡阵列"] --- EW4_5["EW4.5 量子传感器"] --- QP5_5["QP5.5 引力纠缠检验"]
    end

    subgraph B6["桥梁 6 · 极端致密物质、核天体与强场 (Extreme Matter & Astro)"]
        QCD8_2["QCD8.2 核力与同位旋"] --- COS6_2["COS6.2 恒星核合成"] --- QCD7_3["QCD7.3 色超导"] --- QCD7_4["QCD7.4 致密星EOS"] --- COS4_5["COS4.5 中子星并合"] --- QP5_4["QP5.4 强场QED"]
    end

    subgraph B7["桥梁 7 · 数值计算、统计推断与 AI/ML 前沿 (Computation & AI)"]
        F10_4["F10.4 FFT与MCMC"] --- F4_6["F4.6 物理统计与ML"] --- F5_6["F5.6 可微与符号问题"] --- QCD6_6["QCD6.6 AI喷注"] --- EW5_6["EW5.6 异常检测"] --- CM5_6["CM5.6 AI材料与NQS"] --- QP4_7["QP4.7 QML边界"]
    end
```

---

## 4. 七大领域与 50 模块总控仪表盘（Master Dashboard）

> 说明：提供 Obsidian 双链与标准 Markdown 相对路径链接；所有 7 个领域完全平等。

### 领域 01 · 公共数学物理、四大力学与高阶理论底座（`01_Foundations/` · 10 模块 · 68 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **F1** | [[F1_Math_and_QFT_Foundations]] ([打开](01_Foundations/F1_Math_and_QFT_Foundations.md)) | `F1.1`–`F1.8` | 8 | 8 / 0 / 0 | 0 / 8 待测 | 色代数、复分析/特殊函数、BRST、DimReg/RGE、IRC、Renormalons、反常、旋量螺旋度 |
| **F2** | [[F2_Geometry_Topology_and_Symmetries]] ([打开](01_Foundations/F2_Geometry_Topology_and_Symmetries.md)) | `F2.1`–`F2.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | 微分流形、黎曼几何、纤维丛、同伦/上同调、示性类与指标定理、Kähler/CY、李群超代数 |
| **F3** | [[F3_Advanced_Core_Physics_Bridge]] ([打开](01_Foundations/F3_Advanced_Core_Physics_Bridge.md)) | `F3.1`–`F3.6` | 6 | 5 / 1 / 0 | 0 / 6 待测 | 辛几何/Noether、协变电动力/辐射、散射/Berry相位、路径积分、Wilson RG、热与非平衡场论 |
| **F4** | [[F4_Mathematical_Methods_and_Stochastic_Physics]] ([打开](01_Foundations/F4_Mathematical_Methods_and_Stochastic_Physics.md)) | `F4.1`–`F4.7` | 7 | 4 / 2 / 1 | 0 / 7 待测 | 渐近与奇异微扰、泛函谱论、非线性/孤子、随机过程/MSRJD、RMT、贝叶斯/ML、流体力学 |
| **F5** | [[F5_Symmetry_Algebraic_QFT_and_Lattice_Foundations]] ([打开](01_Foundations/F5_Symmetry_Algebraic_QFT_and_Lattice_Foundations.md)) | `F5.1`–`F5.6` | 6 | 1 / 4 / 1 | 0 / 6 待测 | 公理与代数QFT、Kac-Moody/量子群、范畴论与MTC、格点规范原理、BRST上同调、符号问题数值前沿 |
| **F6** | [[F6_Mathematical_Methods_for_Physics]] ([打开](01_Foundations/F6_Mathematical_Methods_for_Physics.md)) | `F6.1`–`F6.7` | 7 | 7 / 0 / 0 | 0 / 7 待测 | 线性代数谱论、矢量分析与曲线坐标、Sturm-Liouville、PDE分离变量、经典特殊函数、积分变换留数、经典变分法 |
| **F7** | [[F7_Analytical_and_Classical_Mechanics]] ([打开](01_Foundations/F7_Analytical_and_Classical_Mechanics.md)) | `F7.1`–`F7.7` | 7 | 6 / 1 / 0 | 0 / 7 待测 | Lagrange约束、中心力与Runge-Lenz、刚体与非惯性系、简正模、Hamilton与泊松括号、正则变换/HJ、连续介质过渡 |
| **F8** | [[F8_Classical_Electrodynamics_and_Optics]] ([打开](01_Foundations/F8_Classical_Electrodynamics_and_Optics.md)) | `F8.1`–`F8.7` | 7 | 6 / 1 / 0 | 0 / 7 待测 | 静电边值与多极、静磁与感应、介质Maxwell/KK、Fresnel与波导、衍射与傅里叶光学、狭义相对论协变、辐射散射 |
| **F9** | [[F9_Thermodynamics_and_Statistical_Mechanics]] ([打开](01_Foundations/F9_Thermodynamics_and_Statistical_Mechanics.md)) | `F9.1`–`F9.7` | 7 | 6 / 1 / 0 | 0 / 7 待测 | 热力学势与凸性、相平衡与临界点、三大系综与等价性、非理想气体团簇展开、量子统计、Ising与平均场、Boltzmann输运 |
| **F10** | [[F10_Computational_Physics_and_Data_Analysis]] ([打开](01_Foundations/F10_Computational_Physics_and_Data_Analysis.md)) | `F10.1`–`F10.6` | 6 | 4 / 0 / 2 | 0 / 6 待测 | 浮点精度与数值微积分、数值线代、ODE/PDE辛算法、FFT与MCMC、误差分析与$\chi^2$检验、科学计算工程 |

### 领域 02 · 强相互作用、核物理与 QCD（`02_HEP_PH_QCD/` · 8 模块 · 56 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **QCD1** | [[QCD1_Perturbative_QCD_and_Collider]] ([打开](02_HEP_PH_QCD/QCD1_Perturbative_QCD_and_Collider.md)) | `QCD1.1`–`QCD1.9` | 9 | 6 / 3 / 0 | 0 / 9 待测 | $e^+e^-$、DIS/OPE、DGLAP/PDF、共线因子化、喷注子结构、重求和、TMD、小$x$、簇射 |
| **QCD2** | [[QCD2_MultiLoop_and_Amplitudes]] ([打开](02_HEP_PH_QCD/QCD2_MultiLoop_and_Amplitudes.md)) | `QCD2.1`–`QCD2.7` | 7 | 4 / 3 / 0 | 0 / 7 待测 | 色分解/BCFW、单圈幺正性、NLO减除、IBP/SecDec、微分方程、NNLO/N$^3$LO、理论误差 |
| **QCD3** | [[QCD3_QCD_Effective_Field_Theories]] ([打开](02_HEP_PH_QCD/QCD3_QCD_Effective_Field_Theories.md)) | `QCD3.1`–`QCD3.7` | 7 | 4 / 2 / 1 | 0 / 7 待测 | EFT范式、ChPT、HQET、NRQCD/pNRQCD、SCET基础与重求和、LEFT/SMEFT接口 |
| **QCD4** | [[QCD4_NonPerturbative_Hadron_and_3D]] ([打开](02_HEP_PH_QCD/QCD4_NonPerturbative_Hadron_and_3D.md)) | `QCD4.1`–`QCD4.7` | 7 | 0 / 4 / 3 | 0 / 7 待测 | 形状因子/LCDA、TMD/GPD、奇特态、求和规则、DSE/FRG、格点/LaMET、QGP与重离子 |
| **QCD5** | [[QCD5_Pheno_and_Computational_Tools]] ([打开](02_HEP_PH_QCD/QCD5_Pheno_and_Computational_Tools.md)) | `QCD5.1`–`QCD5.6` | 6 | 5 / 1 / 0 | 0 / 6 待测 | FeynCalc/FORM、Kira/AMFlow、MG5/POWHEG/Pythia、Matching/Merging、Rivet/FastJet、工程 |
| **QCD6** | [[QCD6_QCD_Frontiers_EEC_NLP_and_Future_Colliders]] ([打开](02_HEP_PH_QCD/QCD6_QCD_Frontiers_EEC_NLP_and_Future_Colliders.md)) | `QCD6.1`–`QCD6.7` | 7 | 0 / 6 / 1 | 0 / 7 待测 | EEC与光射线OPE、NLP次领头幂次、PanScales NLL簇射、DPS、重味死锥、AI喷注、未来对撞机QCD |
| **QCD7** | [[QCD7_Nuclear_QCD_and_Dense_Matter]] ([打开](02_HEP_PH_QCD/QCD7_Nuclear_QCD_and_Dense_Matter.md)) | `QCD7.1`–`QCD7.7` | 7 | 0 / 5 / 2 | 0 / 7 待测 | nPDF核修正、核力手征EFT、色超导CFL、致密星EOS、CME/CVE手征输运、QGP热化吸引子、UPC超周边碰撞 |
| **QCD8** | [[QCD8_Nuclear_and_Introductory_Hadron_Physics]] ([打开](02_HEP_PH_QCD/QCD8_Nuclear_and_Introductory_Hadron_Physics.md)) | `QCD8.1`–`QCD8.6` | 6 | 3 / 2 / 1 | 0 / 6 待测 | 液滴与壳层模型、核力与同位旋/氘核、$\alpha/\beta/\gamma$衰变、核反应与Gamow峰、静态夸克模型、核物理实验探针 |

### 领域 03 · 标准模型电弱、味物理、粒子导论与 BSM（`03_HEP_PH_EW_BSM/` · 6 模块 · 41 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **EW1** | [[EW1_Electroweak_Higgs_and_Precision]] ([打开](03_HEP_PH_EW_BSM/EW1_Electroweak_Higgs_and_Precision.md)) | `EW1.1`–`EW1.7` | 7 | 4 / 2 / 1 | 0 / 7 待测 | GWS电弱、Higgs机制与测量、EWPO/$S,T,U$、VBS与EW Sudakov、$(g-2)_\mu$、顶夸克接口 |
| **EW2** | [[EW2_Flavor_CP_and_Neutrinos]] ([打开](03_HEP_PH_EW_BSM/EW2_Flavor_CP_and_Neutrinos.md)) | `EW2.1`–`EW2.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | CKM、FCNC/GIM与介子混合、CP破坏与EDM、稀有$B/K$衰变、PMNS振荡、Seesaw、cLFV |
| **EW3** | [[EW3_BSM_Models_and_Pheno]] ([打开](03_HEP_PH_EW_BSM/EW3_BSM_Models_and_Pheno.md)) | `EW3.1`–`EW3.8` | 8 | 3 / 4 / 1 | 0 / 8 待测 | 层级问题、MSSM、复合希格斯/额外维、QCD轴子、暗区传送门/LLP、GUT、SMEFT全局拟合、搜寻统计 |
| **EW4** | [[EW4_Precision_Frontiers_Neutrino_and_Intensity]] ([打开](03_HEP_PH_EW_BSM/EW4_Precision_Frontiers_Neutrino_and_Intensity.md)) | `EW4.1`–`EW4.7` | 7 | 0 / 5 / 2 | 0 / 7 待测 | NSI/HNL、超新星与高能中微子、核/原子EDM链、Mu2e与$(g-2)_\mu$张力、量子传感器寻BSM、前向设施、味反常解析 |
| **EW5** | [[EW5_BSM_Frontiers_Cosmological_Naturalness_and_UV]] ([打开](03_HEP_PH_EW_BSM/EW5_BSM_Frontiers_Cosmological_Naturalness_and_UV.md)) | `EW5.1`–`EW5.6` | 6 | 0 / 5 / 1 | 0 / 6 待测 | 宇宙学自然性/Twin Higgs、暗QCD/Hidden Valley、广义对称性BSM、自动化CDE匹配、扩展希格斯相变、异常检测 |
| **EW6** | [[EW6_Intro_Particle_Kinematics_and_Detectors]] ([打开](03_HEP_PH_EW_BSM/EW6_Intro_Particle_Kinematics_and_Detectors.md)) | `EW6.1`–`EW6.6` | 6 | 4 / 1 / 1 | 0 / 6 待测 | 自然单位与Dalitz运动学、截面/费米黄金定则、$C/P/T$与$V-A$、树图QED计算、粒子穿过物质、加速器与探测器原理 |

### 领域 04 · 经典与形式场论、弦论与量子引力（`04_HEP_TH_Formal/` · 7 模块 · 47 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **TH1** | [[TH1_NonPerturbative_QFT_and_Symmetries]] ([打开](04_HEP_TH_Formal/TH1_NonPerturbative_QFT_and_Symmetries.md)) | `TH1.1`–`TH1.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | 孤子/磁单极/瞬子、大$N$/矩阵模型、't Hooft反常、广义对称性、禁闭、Resurgence、TQFT/CS |
| **TH2** | [[TH2_CFT_SUSY_and_Integrability]] ([打开](04_HEP_TH_Formal/TH2_CFT_SUSY_and_Integrability.md)) | `TH2.1`–`TH2.7` | 7 | 3 / 4 / 0 | 0 / 7 待测 | 任意维CFT、2D Virasoro、共形自举、$\mathcal{N}=1$ SUSY、Seiberg/SW对偶、可积性、正性界 |
| **TH3** | [[TH3_String_Theory_and_Holography]] ([打开](04_HEP_TH_Formal/TH3_String_Theory_and_Holography.md)) | `TH3.1`–`TH3.7` | 7 | 4 / 3 / 0 | 0 / 7 待测 | 玻色弦、超弦与GSO、D-膜/对偶/M理论、AdS/CFT字典、全息QCD、紧化/沼泽地、全息纠缠/QES |
| **TH4** | [[TH4_Modern_Amplitudes_and_Quantum_Gravity]] ([打开](04_HEP_TH_Formal/TH4_Modern_Amplitudes_and_Quantum_Gravity.md)) | `TH4.1`–`TH4.6` | 6 | 2 / 2 / 2 | 0 / 6 待测 | 双拷贝/BCJ/KLT、正格拉斯曼/Amplituhedron、BMS/天球全息、引力EFT、PM引力波振幅、JT/SYK |
| **TH5** | [[TH5_SymTFT_Defects_and_Algebraic_QFT_Frontiers]] ([打开](04_HEP_TH_Formal/TH5_SymTFT_Defects_and_Algebraic_QFT_Frontiers.md)) | `TH5.1`–`TH5.7` | 7 | 1 / 6 / 0 | 0 / 7 待测 | SymTFT夹心构造、BCFT/缺陷CFT、$c/F/a$-定理、Crossed Product与广义熵、超对称局域化、CY/Surfaceology、对偶网 |
| **TH6** | [[TH6_Holography_deSitter_and_Quantum_Gravity_Frontiers]] ([打开](04_HEP_TH_Formal/TH6_Holography_deSitter_and_Quantum_Gravity_Frontiers.md)) | `TH6.1`–`TH6.7` | 7 | 1 / 6 / 0 | 0 / 7 待测 | dS量子引力、Celestial/Carrollian全息、副本虫洞与因子化、全息复杂度、弦场论/矩阵理论、QNEC/QFC、Fuzzball/弦星 |
| **TH7** | [[TH7_Classical_Field_Theory_and_Symmetry_Intro]] ([打开](04_HEP_TH_Formal/TH7_Classical_Field_Theory_and_Symmetry_Intro.md)) | `TH7.1`–`TH7.6` | 6 | 5 / 1 / 0 | 0 / 6 待测 | 经典KG/Dirac/Proca场、场论Noether与Belinfante张量、规范与AB效应、经典SSB/涡旋、正则量子化桥梁、低维玩具模型 |

### 领域 05 · 经典天体物理、广义相对论与宇宙学（`05_Gravity_Cosmology/` · 6 模块 · 40 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **COS1** | [[COS1_General_Relativity_and_Black_Holes]] ([打开](05_Gravity_Cosmology/COS1_General_Relativity_and_Black_Holes.md)) | `COS1.1`–`COS1.7` | 7 | 4 / 3 / 0 | 0 / 7 待测 | 爱因斯坦方程、经典黑洞解/Penrose图、引力波/PN、弯曲时空QFT/Hawking辐射、奇点/ADM、QNM、修正引力 |
| **COS2** | [[COS2_Standard_Cosmology_and_Inflation]] ([打开](05_Gravity_Cosmology/COS2_Standard_Cosmology_and_Inflation.md)) | `COS2.1`–`COS2.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | FLRW/Friedmann、热历史/BBN、暴胀慢滚、线性微扰/Mukhanov-Sasaki、CMB、LSS/EFTofLSS、非高斯/对撞机 |
| **COS3** | [[COS3_Particle_Cosmology_DM_and_GW]] ([打开](05_Gravity_Cosmology/COS3_Particle_Cosmology_DM_and_GW.md)) | `COS3.1`–`COS3.6` | 6 | 4 / 1 / 1 | 0 / 6 待测 | WIMP/非热暗物质、轴子/波动DM、多信使探测、重子/轻子生成、一阶相变引力波、PBH/中子星接口 |
| **COS4** | [[COS4_GW_Astrophysics_Compact_Objects_and_NR]] ([打开](05_Gravity_Cosmology/COS4_GW_Astrophysics_Compact_Objects_and_NR.md)) | `COS4.1`–`COS4.7` | 7 | 2 / 3 / 2 | 0 / 7 待测 | 数值相对论、EOB/世界线EFT、EMRI自引力、黑洞超辐射、中子星并合与千新星、EHT阴影光子环、GR强场检验 |
| **COS5** | [[COS5_Dark_Energy_Tensions_and_Observational_Frontiers]] ([打开](05_Gravity_Cosmology/COS5_Dark_Energy_Tensions_and_Observational_Frontiers.md)) | `COS5.1`–`COS5.6` | 6 | 1 / 4 / 1 | 0 / 6 待测 | 宇宙学常数与暗能量、$H_0/S_8$张力、21cm宇宙学、弱透镜巡天、宇宙学自举、反弹宇宙与真空衰变 |
| **COS6** | [[COS6_Classical_Astrophysics_Stars_and_Galaxies]] ([打开](05_Gravity_Cosmology/COS6_Classical_Astrophysics_Stars_and_Galaxies.md)) | `COS6.1`–`COS6.7` | 7 | 4 / 2 / 1 | 0 / 7 待测 | 恒星结构与维里负热容、核合成与Chandrasekhar极限、辐射转移与同步/IC、吸积盘、星系动力学、宇宙线、天文观测接口 |

### 领域 06 · 固体物理、凝聚态与量子多体物理（`06_Condensed_Matter/` · 6 模块 · 41 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **CM1** | [[CM1_Band_Symmetry_and_ManyBody]] ([打开](06_Condensed_Matter/CM1_Band_Symmetry_and_ManyBody.md)) | `CM1.1`–`CM1.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | 能带与对称性、元激发/Kubo、费米液体/格林函数、BCS/非常规超导、量子磁性/Hubbard/Kondo、玻色化、安德森局域化 |
| **CM2** | [[CM2_Topological_Phases_and_Quantum_Matter]] ([打开](06_Condensed_Matter/CM2_Topological_Phases_and_Quantum_Matter.md)) | `CM2.1`–`CM2.7` | 7 | 4 / 3 / 0 | 0 / 7 待测 | Berry几何/IQHE、拓扑绝缘体/Weyl/Majorana、FQHE/拓扑序、量子自旋液体、SPT/LSM、莫尔平带、量子临界/奇异金属 |
| **CM3** | [[CM3_NonEquilibrium_and_Computational_CMT]] ([打开](06_Condensed_Matter/CM3_NonEquilibrium_and_Computational_CMT.md)) | `CM3.1`–`CM3.7` | 7 | 3 / 2 / 2 | 0 / 7 待测 | 临界现象RG/BKT、ETH/MBL/量子疤痕、Floquet与非平衡、软物质/活性流体、张量网络DMRG、DFT/DMFT/QMC、谱学接口 |
| **CM4** | [[CM4_Unconventional_Quantum_Matter_and_Frontiers]] ([打开](06_Condensed_Matter/CM4_Unconventional_Quantum_Matter_and_Frontiers.md)) | `CM4.1`–`CM4.7` | 7 | 0 / 7 / 0 | 0 / 7 待测 | 分形子Fractons、非厄米拓扑与NHSE、交变磁体/斯格明子、镍基/笼目/PDW超导、量子几何与FQAH、MIPT电路、耗散相变 |
| **CM5** | [[CM5_Quantum_Transport_Spintronics_and_Soft_Complex]] ([打开](06_Condensed_Matter/CM5_Quantum_Transport_Spintronics_and_Soft_Complex.md)) | `CM5.1`–`CM5.6` | 6 | 1 / 3 / 2 | 0 / 6 待测 | 约瑟夫森结/Andreev反射、非线性光电流与BCD、电子流体力学、自旋玻璃RSB、生物统计与TUR、AI材料与NQS |
| **CM6** | [[CM6_Undergraduate_Solid_State_Physics]] ([打开](06_Condensed_Matter/CM6_Undergraduate_Solid_State_Physics.md)) | `CM6.1`–`CM6.7` | 7 | 6 / 1 / 0 | 0 / 7 待测 | 倒易点阵与Bragg衍射、声子与Debye模型、Drude-Sommerfeld自由电子气、Kronig-Penney与能隙、半导体p-n结、固磁与极化激元、晶体缺陷 |

### 领域 07 · 量子力学、原子分子激光与量子信息（`07_Quantum_Physics/` · 7 模块 · 47 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **QP1** | [[QP1_Quantum_Foundations_and_Open_Systems]] ([打开](07_Quantum_Physics/QP1_Quantum_Foundations_and_Open_Systems.md)) | `QP1.1`–`QP1.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | 混合态/POVM/CPTP、纠缠与Bell定理、Lindblad开放系统、退相干与测量、量子混沌/OTOC、量子热力学、相对论QI |
| **QP2** | [[QP2_Quantum_Information_and_Computation]] ([打开](07_Quantum_Physics/QP2_Quantum_Information_and_Computation.md)) | `QP2.1`–`QP2.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | 线路/Clifford/BQP、Shor/Grover/QSVT、量子香农信息论、纠错码/表面码、量子模拟、QKD、量子计量/QFI |
| **QP3** | [[QP3_Quantum_Optics_and_AMO]] ([打开](07_Quantum_Physics/QP3_Quantum_Optics_and_AMO.md)) | `QP3.1`–`QP3.6` | 6 | 4 / 1 / 1 | 0 / 6 待测 | 量子光场/压缩态/HOM、腔与电路QED、激光冷却/光镊里德堡、超冷原子BEC/BCS-BEC、光力学、物理比特与新物理精密测 |
| **QP4** | [[QP4_Fault_Tolerance_Architecture_and_Quantum_Complexity]] ([打开](07_Quantum_Physics/QP4_Fault_Tolerance_Architecture_and_Quantum_Complexity.md)) | `QP4.1`–`QP4.7` | 7 | 1 / 5 / 1 | 0 / 7 待测 | qLDPC与好量子码、GKP/猫态玻色子码、拓扑非阿贝尔量子计算、QMA与qPCP/NLTS、解码与错误缓解、经典阴影、QML边界 |
| **QP5** | [[QP5_Quantum_ManyBody_AMO_and_Fundamental_Tests]] ([打开](07_Quantum_Physics/QP5_Quantum_ManyBody_AMO_and_Fundamental_Tests.md)) | `QP5.1`–`QP5.6` | 6 | 0 / 4 / 2 | 0 / 6 待测 | 里德堡阵列与逻辑门、偶极超固体与合成规范场、波导QED超辐射、强场阿秒与强场QED、宏观叠加与BMV检验、光钟网络 |
| **QP6** | [[QP6_Undergraduate_Quantum_Mechanics_Core]] ([打开](07_Quantum_Physics/QP6_Undergraduate_Quantum_Mechanics_Core.md)) | `QP6.1`–`QP6.7` | 7 | 7 / 0 / 0 | 0 / 7 待测 | Dirac符号与三绘景、1D精确解与WKB、氢原子$SO(4)$与精细结构、角动量与Wigner-Eckart、定态微扰与变分、含时微扰与绝热、全同粒子与散射 |
| **QP7** | [[QP7_Atomic_Molecular_and_Laser_Fundamentals]] ([打开](07_Quantum_Physics/QP7_Atomic_Molecular_and_Laser_Fundamentals.md)) | `QP7.1`–`QP7.7` | 7 | 4 / 2 / 1 | 0 / 7 待测 | 多电子原子HF/Hund、反常Zeeman与精密光谱、分子BO近似与FC原理、激光速率方程与ABCD腔、非线性光学$\chi^{(2)}/\chi^{(3)}$、EIT/Ramsey、光学实验接口 |

### 全库汇总

| 汇总入口 | 领域数 | 模块数 | 总节点数 | 分层分布（核心/分支/接口） | 校准进度 |
| :--- | :---: | :---: | :---: | :---: | :---: |
| [[99_Calibration_Log]] ([打开](99_Calibration_Log.md)) | **7** | **50** | **340** | **176 / 130 / 34** | **0 / 340 待测** |

---

## 5. 使用与长期迭代建议

1. **从高阶本科底座自底向上查漏**：若对某一前沿节点感到公式或物理图像“飘在空中”，沿节点 `前置依赖` 向下回溯至 `F6`–`F10`、`QP6`–`QP7`、`CM6`、`COS6`、`TH7`、`EW6`、`QCD8`，用博士资格考/Landau 级判据检查最底层概念（如 Legendre 退化约束、系综不等价、辐射反作用因果性、Wigner-Eckart 等）是否真正扎实。
2. **善用语义编号发起口试校准**：在对话中直接指定任意节点 ID（例如 `F6.3`、`F9.5`、`QCD8.2`、`EW6.1`、`TH7.2`、`COS6.1`、`CM6.3`、`QP6.4`、`QP7.4`）即可启动口试级压力测试，并将定级、阻塞缺口与伪懂陷阱回写进对应模块与 [[99_Calibration_Log]]。
3. **跨领域迁移善用“七大概念桥梁”**：当切入陌生领域时，先从第 3 节桥梁图找到你在已知领域掌握的对应结构，用同一套底层数学与物理语言实现快速迁移。
