---
domain: Modern Theoretical Physics (HEP + Cosmology + Condensed Matter + Quantum Physics)
anchor_specialty: hep-ph QCD
version: "2.0"
created: 2026-12-17
total_domains: 7
total_modules: 24
total_nodes: 167
calibrated_nodes: 0
tags:
  - physics
  - hep-ph
  - hep-th
  - cosmology
  - condensed-matter
  - quantum-physics
  - knowledge-map
  - moc
---

# 现代理论物理个人知识边界档案 · 总览图谱（Physics Master Map）

> [!info] 档案定位（v2.0 全面扩展版）
> 本知识库以 **`hep-ph QCD`** 为博士主攻锚点，向外扩展为覆盖 **7 大领域、24 个专题模块、167 个博士级节点** 的全领域对等深度个人知识档案：涵盖公共数理与高阶底座、微扰与非微扰 QCD、电弱/味/中微子与 BSM、形式高能理论与量子引力、广义相对论与宇宙学、凝聚态与量子多体、以及量子基础/量子信息/量子光学与 AMO。

---

## 1. 能力标尺（L0–L4）与自主分层定义

### 1.1 五级能力阶梯（Mastery Scale）

| 等级 | 名称 | 核心判据（必须满足“可证伪”检验） | 典型科研行为对应 |
| :--- | :--- | :--- | :--- |
| **L0** | **未知盲区** | 未接触或仅听过名词，无法说出该主题解决什么物理问题及其上下游位置 | 读论文遇到该词条时完全跳过或不知去哪查 |
| **L1** | **地图认知** | 知道基本概念、物理图像与在学科树中的位置，但公式与细节模糊 | 听学术报告能跟上大意，知道某课题依赖此工具 |
| **L2** | **论文可读** | 掌握核心定义、关键方程结构与适用条件，能看懂相关论文的技术主体并识别明显谬误 | 能精读 PRL/JHEP/PRB/PRX 方法部分并复核量纲与极限行为 |
| **L3** | **独立可算** | 能合上教材从第一性原理推导核心结论，或独立完成标准 Benchmark 计算/工具链跑通 | 能独立复现经典论文中的解析推导或数值曲线 |
| **L4** | **科研可改** | 深刻理解边界条件、近似失效区与隐藏陷阱，能在新课题中推广、修改或组合方法 | 能设计新观测量/模型、推进前沿计算或发现并修正现有方案局限 |
| **待测** | **未校准** | 初始默认状态，尚未经过自检判据核验或口试级拷问 | — |

### 1.2 领域内自主分层（Domain-Autonomous Tiering）

每个领域均以**该领域博士研究者标准**独立标注分层，方便你既以 `hep-ph QCD` 主攻视角审视自身核心路径，也能以专业标准评估任意跨领域分支：
- **`[核心必通]`**（102 节点）：该领域博士生的通用核心底座与主干方法（领域内目标通常为 **L3**；非主攻领域可先稳固在 **L1–L2**）。
- **`[分支拓展]`**（53 节点）：细分前沿方向与高阶专题（领域内目标 **L2**，本子方向冲刺 **L3–L4**）。
- **`[跨界接口]`**（12 节点）：与实验探针、数值软件生态或相邻物理领域的输入输出接口（目标 **L2**，重在读懂误差语义与适用边界）。

---

## 2. 七大领域全局依赖图（Global Domain Dependency Graph）

```mermaid
flowchart TD
    D1["01 Foundations 公共数理与场论底座 (F1-F3 · 21)"]
    D2["02 HEP-PH QCD 强相互作用主攻锚点 (QCD1-QCD5 · 36)"]
    D3["03 HEP-PH EW/Flavor/BSM 标准模型与新物理 (EW1-EW3 · 22)"]
    D4["04 HEP-TH Formal 形式场论/弦论/量子引力 (TH1-TH4 · 27)"]
    D5["05 Gravity & Cosmology 广义相对论与宇宙学 (COS1-COS3 · 20)"]
    D6["06 Condensed Matter 凝聚态与量子多体 (CM1-CM3 · 21)"]
    D7["07 Quantum Physics 量子基础/信息/光学AMO (QP1-QP3 · 20)"]

    D1 -->|"QFT/DimReg/RGE/色代数"| D2
    D1 -->|"规范破缺/反常/群表示"| D3
    D1 -->|"几何拓扑/示性类/超代数"| D4
    D1 -->|"黎曼几何/热场论/路径积分"| D5
    D1 -->|"Wilson RG/统计场论/Keldysh"| D6
    D1 -->|"高阶QM/几何相位/统计"| D7

    D2 <-->|"SMEFT/味物理/强CP/EW修正"| D3
    D2 <-->|"多圈振幅/禁闭/大N/全息QCD"| D4
    D2 <-->|"QGP/高密核物质/BBN与轴子"| D5
    D2 <-->|"格点规范场量子模拟/张量网络"| D7

    D3 <-->|"SUSY/GUT/正性界/沼泽地"| D4
    D3 <-->|"暗物质/重子生成/相变引力波"| D5
    D3 <-->|"原子钟与EDM精密测新物理"| D7

    D4 <-->|"黑洞熵/引力波振幅/AdS全息"| D5
    D4 <-->|"广义对称性/TQFT/SPT/SYK"| D6
    D4 <-->|"全息纠缠/量子纠错/OTOC混沌"| D7

    D6 <-->|"拓扑量子计算/张量网络/ETH-MBL"| D7
    D6 <-->|"对称性破缺/Higgs机制/BKT相变"| D1
```

---

## 3. 跨领域概念统一桥梁图（Cross-Domain Conceptual Bridges）

现代理论物理的真正壁垒不在细分名词，而在是否看穿不同领域背后共享的**同一套数学与物理语言**：

```mermaid
flowchart LR
    subgraph B1["桥梁 1 · 重整化群与有效场论 (RG & EFT)"]
        F3_5["F3.5 Wilson RG"] --- QCD3_1["QCD3.1 QCD EFTs"] --- EW3_7["EW3.7 SMEFT/HEFT"] --- CM3_1["CM3.1 临界现象 RG"] --- TH4_4["TH4.4 引力 EFT"] --- COS2_7["COS2.7 暴胀 EFT"]
    end

    subgraph B2["桥梁 2 · 对称性、拓扑与反常 (Symmetry & Anomaly)"]
        F1_7["F1.7 手征反常"] --- F2_5["F2.5 示性类与指标定理"] --- TH1_3["TH1.3 tHooft反常"] --- TH1_4["TH1.4 广义对称性"] --- CM2_3["CM2.3 拓扑序/CS"] --- CM2_5["CM2.5 SPT与LSM"]
    end

    subgraph B3["桥梁 3 · 散射振幅、双拷贝与引力波 (Amplitudes)"]
        F1_8["F1.8 旋量螺旋度"] --- QCD2_1["QCD2.1 色分解/BCFW"] --- TH4_1["TH4.1 双拷贝/BCJ"] --- TH4_5["TH4.5 PM引力波振幅"] --- COS1_3["COS1.3 引力波与PN"]
    end

    subgraph B4["桥梁 4 · 量子信息、混沌与全息引力 (QI & Holography)"]
        QP1_2["QP1.2 纠缠度量"] --- QP1_5["QP1.5 OTOC与混沌界"] --- QP2_4["QP2.4 量子纠错码"] --- TH3_7["TH3.7 全息纠缠/QES"] --- COS1_4["COS1.4 黑洞热力学"] --- CM3_2["CM3.2 ETH与MBL"]
    end

    subgraph B5["桥梁 5 · 量子模拟与超冷多体精密探针 (Simulation & AMO)"]
        QP3_4["QP3.4 冷原子BEC/BCS"] --- QP2_5["QP2.5 规范场量子模拟"] --- CM3_5["CM3.5 张量网络DMRG"] --- QCD4_6["QCD4.6 格点QCD接口"] --- QP3_6["QP3.6 原子钟/EDM探BSM"]
    end
```

---

## 4. 七大领域与 24 模块总控仪表盘（Master Dashboard）

> 说明：提供 Obsidian 双链与标准 Markdown 相对路径链接。标记 `★` 者为你的博士主攻锚点领域（`hep-ph QCD`）。

### 领域 01 · 公共数学物理与高阶理论底座（`01_Foundations/` · 21 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **F1** | [[F1_Math_and_QFT_Foundations]] ([打开](01_Foundations/F1_Math_and_QFT_Foundations.md)) | `F1.1`–`F1.8` | 8 | 8 / 0 / 0 | 0 / 8 待测 | 色代数、复分析/特殊函数、BRST、DimReg/RGE、IRC、Renormalons、反常、旋量螺旋度 |
| **F2** | [[F2_Geometry_Topology_and_Symmetries]] ([打开](01_Foundations/F2_Geometry_Topology_and_Symmetries.md)) | `F2.1`–`F2.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | 微分流形、黎曼几何、纤维丛、同伦/上同调、示性类与指标定理、Kähler/CY、李群超代数 |
| **F3** | [[F3_Advanced_Core_Physics_Bridge]] ([打开](01_Foundations/F3_Advanced_Core_Physics_Bridge.md)) | `F3.1`–`F3.6` | 6 | 5 / 1 / 0 | 0 / 6 待测 | 辛几何/Noether、协变电动力/辐射、散射/Berry相位、路径积分、Wilson RG、热与非平衡场论 |

### 领域 02 · ★ `hep-ph QCD` 强相互作用精耕主干（`02_HEP_PH_QCD/` · 36 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **QCD1** | [[QCD1_Perturbative_QCD_and_Collider]] ([打开](02_HEP_PH_QCD/QCD1_Perturbative_QCD_and_Collider.md)) | `QCD1.1`–`QCD1.9` | 9 | 6 / 3 / 0 | 0 / 9 待测 | $e^+e^-$、DIS/OPE、DGLAP/PDF、共线因子化、喷注子结构、重求和、TMD、小$x$、簇射 |
| **QCD2** | [[QCD2_MultiLoop_and_Amplitudes]] ([打开](02_HEP_PH_QCD/QCD2_MultiLoop_and_Amplitudes.md)) | `QCD2.1`–`QCD2.7` | 7 | 4 / 3 / 0 | 0 / 7 待测 | 色分解/BCFW、单圈幺正性、NLO减除、IBP/SecDec、微分方程、NNLO/N$^3$LO、理论误差 |
| **QCD3** | [[QCD3_QCD_Effective_Field_Theories]] ([打开](02_HEP_PH_QCD/QCD3_QCD_Effective_Field_Theories.md)) | `QCD3.1`–`QCD3.7` | 7 | 4 / 2 / 1 | 0 / 7 待测 | EFT范式、ChPT、HQET、NRQCD/pNRQCD、SCET基础与重求和、LEFT/SMEFT接口 |
| **QCD4** | [[QCD4_NonPerturbative_Hadron_and_3D]] ([打开](02_HEP_PH_QCD/QCD4_NonPerturbative_Hadron_and_3D.md)) | `QCD4.1`–`QCD4.7` | 7 | 0 / 4 / 3 | 0 / 7 待测 | 形状因子/LCDA、TMD/GPD、奇特态、求和规则、DSE/FRG、格点/LaMET、QGP与重离子 |
| **QCD5** | [[QCD5_Pheno_and_Computational_Tools]] ([打开](02_HEP_PH_QCD/QCD5_Pheno_and_Computational_Tools.md)) | `QCD5.1`–`QCD5.6` | 6 | 5 / 1 / 0 | 0 / 6 待测 | FeynCalc/FORM、Kira/AMFlow、MG5/POWHEG/Pythia、Matching/Merging、Rivet/FastJet、工程 |

### 领域 03 · 标准模型电弱、味物理、中微子与 BSM（`03_HEP_PH_EW_BSM/` · 22 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **EW1** | [[EW1_Electroweak_Higgs_and_Precision]] ([打开](03_HEP_PH_EW_BSM/EW1_Electroweak_Higgs_and_Precision.md)) | `EW1.1`–`EW1.7` | 7 | 4 / 2 / 1 | 0 / 7 待测 | GWS电弱、Higgs机制与测量、EWPO/$S,T,U$、VBS与EW Sudakov、$(g-2)_\mu$、顶夸克接口 |
| **EW2** | [[EW2_Flavor_CP_and_Neutrinos]] ([打开](03_HEP_PH_EW_BSM/EW2_Flavor_CP_and_Neutrinos.md)) | `EW2.1`–`EW2.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | CKM、FCNC/GIM与介子混合、CP破坏与EDM、稀有$B/K$衰变、PMNS振荡、Seesaw、cLFV |
| **EW3** | [[EW3_BSM_Models_and_Pheno]] ([打开](03_HEP_PH_EW_BSM/EW3_BSM_Models_and_Pheno.md)) | `EW3.1`–`EW3.8` | 8 | 3 / 4 / 1 | 0 / 8 待测 | 层级问题、MSSM、复合希格斯/额外维、QCD轴子、暗区传送门/LLP、GUT、SMEFT全局拟合、搜寻统计 |

### 领域 04 · `hep-th` 形式场论、弦论与量子引力（`04_HEP_TH_Formal/` · 27 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **TH1** | [[TH1_NonPerturbative_QFT_and_Symmetries]] ([打开](04_HEP_TH_Formal/TH1_NonPerturbative_QFT_and_Symmetries.md)) | `TH1.1`–`TH1.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | 孤子/磁单极/瞬子、大$N$/矩阵模型、't Hooft反常、广义对称性、禁闭、Resurgence、TQFT/CS |
| **TH2** | [[TH2_CFT_SUSY_and_Integrability]] ([打开](04_HEP_TH_Formal/TH2_CFT_SUSY_and_Integrability.md)) | `TH2.1`–`TH2.7` | 7 | 3 / 4 / 0 | 0 / 7 待测 | 任意维CFT、2D Virasoro、共形自举、$\mathcal{N}=1$ SUSY、Seiberg/SW对偶、可积性、正性界 |
| **TH3** | [[TH3_String_Theory_and_Holography]] ([打开](04_HEP_TH_Formal/TH3_String_Theory_and_Holography.md)) | `TH3.1`–`TH3.7` | 7 | 4 / 3 / 0 | 0 / 7 待测 | 玻色弦、超弦与GSO、D-膜/对偶/M理论、AdS/CFT字典、全息QCD、紧化/沼泽地、全息纠缠/QES |
| **TH4** | [[TH4_Modern_Amplitudes_and_Quantum_Gravity]] ([打开](04_HEP_TH_Formal/TH4_Modern_Amplitudes_and_Quantum_Gravity.md)) | `TH4.1`–`TH4.6` | 6 | 2 / 2 / 2 | 0 / 6 待测 | 双拷贝/BCJ/KLT、正格拉斯曼/Amplituhedron、BMS/天球全息、引力EFT、PM引力波振幅、JT/SYK |

### 领域 05 · 广义相对论、标准宇宙学与粒子宇宙学（`05_Gravity_Cosmology/` · 20 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **COS1** | [[COS1_General_Relativity_and_Black_Holes]] ([打开](05_Gravity_Cosmology/COS1_General_Relativity_and_Black_Holes.md)) | `COS1.1`–`COS1.7` | 7 | 4 / 3 / 0 | 0 / 7 待测 | 爱因斯坦方程、经典黑洞解/Penrose图、引力波/PN、弯曲时空QFT/Hawking辐射、奇点/ADM、QNM、修正引力 |
| **COS2** | [[COS2_Standard_Cosmology_and_Inflation]] ([打开](05_Gravity_Cosmology/COS2_Standard_Cosmology_and_Inflation.md)) | `COS2.1`–`COS2.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | FLRW/Friedmann、热历史/BBN、暴胀慢滚、线性微扰/Mukhanov-Sasaki、CMB、LSS/EFTofLSS、非高斯/对撞机 |
| **COS3** | [[COS3_Particle_Cosmology_DM_and_GW]] ([打开](05_Gravity_Cosmology/COS3_Particle_Cosmology_DM_and_GW.md)) | `COS3.1`–`COS3.6` | 6 | 4 / 1 / 1 | 0 / 6 待测 | WIMP/非热暗物质、轴子/波动DM、多信使探测、重子/轻子生成、一阶相变引力波、PBH/中子星接口 |

### 领域 06 · 凝聚态与量子多体物理（`06_Condensed_Matter/` · 21 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **CM1** | [[CM1_Band_Symmetry_and_ManyBody]] ([打开](06_Condensed_Matter/CM1_Band_Symmetry_and_ManyBody.md)) | `CM1.1`–`CM1.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | 能带与对称性、元激发/Kubo、费米液体/格林函数、BCS/非常规超导、量子磁性/Hubbard/Kondo、玻色化、安德森局域化 |
| **CM2** | [[CM2_Topological_Phases_and_Quantum_Matter]] ([打开](06_Condensed_Matter/CM2_Topological_Phases_and_Quantum_Matter.md)) | `CM2.1`–`CM2.7` | 7 | 4 / 3 / 0 | 0 / 7 待测 | Berry几何/IQHE、拓扑绝缘体/Weyl/Majorana、FQHE/拓扑序、量子自旋液体、SPT/LSM、莫尔平带、量子临界/奇异金属 |
| **CM3** | [[CM3_NonEquilibrium_and_Computational_CMT]] ([打开](06_Condensed_Matter/CM3_NonEquilibrium_and_Computational_CMT.md)) | `CM3.1`–`CM3.7` | 7 | 3 / 2 / 2 | 0 / 7 待测 | 临界现象RG/BKT、ETH/MBL/量子疤痕、Floquet与非平衡、软物质/活性流体、张量网络DMRG、DFT/DMFT/QMC、谱学接口 |

### 领域 07 · 量子基础、量子信息与量子光学/AMO（`07_Quantum_Physics/` · 20 节点）

| 模块 | 文件链接 | 节点范围 | 节点数 | 分层（核/分/接） | 校准进度 | 核心主线 |
| :--- | :--- | :---: | :---: | :---: | :---: | :--- |
| **QP1** | [[QP1_Quantum_Foundations_and_Open_Systems]] ([打开](07_Quantum_Physics/QP1_Quantum_Foundations_and_Open_Systems.md)) | `QP1.1`–`QP1.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | 混合态/POVM/CPTP、纠缠与Bell定理、Lindblad开放系统、退相干与测量、量子混沌/OTOC、量子热力学、相对论QI |
| **QP2** | [[QP2_Quantum_Information_and_Computation]] ([打开](07_Quantum_Physics/QP2_Quantum_Information_and_Computation.md)) | `QP2.1`–`QP2.7` | 7 | 5 / 2 / 0 | 0 / 7 待测 | 线路/Clifford/BQP、Shor/Grover/QSVT、量子香农信息论、纠错码/表面码、量子模拟、QKD、量子计量/QFI |
| **QP3** | [[QP3_Quantum_Optics_and_AMO]] ([打开](07_Quantum_Physics/QP3_Quantum_Optics_and_AMO.md)) | `QP3.1`–`QP3.6` | 6 | 4 / 1 / 1 | 0 / 6 待测 | 量子光场/压缩态/HOM、腔与电路QED、激光冷却/光镊里德堡、超冷原子BEC/BCS-BEC、光力学、物理比特与新物理精密测 |

### 全库汇总

| 汇总入口 | 领域数 | 模块数 | 总节点数 | 分层分布（核心/分支/接口） | 校准进度 |
| :--- | :---: | :---: | :---: | :---: | :---: |
| [[99_Calibration_Log]] ([打开](99_Calibration_Log.md)) | **7** | **24** | **167** | **102 / 53 / 12** | **0 / 167 待测** |

---

## 5. 使用与长期迭代建议

1. **先抓主攻脊梁，再画跨领域版图**：作为 `hep-ph QCD` 博士生，建议优先把 `01_Foundations`（尤其 `F1`、`F3`）与 `02_HEP_PH_QCD` 核心节点校准到真实基线，再按兴趣与课题交叉需求对 `EW`、`TH`、`COS`、`CM`、`QP` 进行逐模块摸底。
2. **善用语义编号发起口试校准**：在对话中直接指定任意节点 ID（例如 `F1.2`、`QCD1.3`、`EW1.4`、`TH1.4`、`COS2.4`、`CM2.1`、`QP1.5`）即可立刻启动博士口试级压力测试，并将定级、阻塞缺口与伪懂陷阱回写进对应模块与 [[99_Calibration_Log]]。
3. **跨领域学习时善用“桥梁图”**：进入一个陌生领域（如凝聚态拓扑序或宇宙学暴胀）前，先从第 3 节桥梁图找到你已熟悉的对应概念（如 Chern-Simons/反常或 EFT/Wilson RG），可极大压缩从 `L0` 到 `L2` 的跨界成本。
