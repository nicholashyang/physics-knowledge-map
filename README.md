# Physics Knowledge Map · 现代理论物理知识边界档案

一套贯通**高阶本科核心（博士资格考 / Landau-Lifshitz 视角）至前沿科研**的理论物理个人知识边界校准库与学科依赖图谱（Obsidian Vault + GitHub Markdown 双兼容）。

全库覆盖 **7 大平等物理学领域、50 个专题模块、340 个知识节点**（`176 核心必通 / 130 分支拓展 / 34 跨界接口`），通过可证伪的 `L0–L4` 能力阶梯、前置/下游双向依赖有向无环图（DAG）、常见“伪懂陷阱”与三阶博士口试校准协议，系统区分 **Known Knowns（真懂）**、**False Knowns（以为懂了）**、**Known Unknowns（明确缺口）** 与 **Unknown Unknowns（未知盲区）**。

> 核心入口：[总览图谱 (00_Physics_Master_Map.md)](00_Physics_Master_Map.md) · [校准日志 (99_Calibration_Log.md)](99_Calibration_Log.md)

---

## 核心设计原则

### 1. 可证伪的五级能力阶梯（`L0–L4`）
| 等级 | 名称 | 核心判据 |
| :---: | :--- | :--- |
| **L0** | 未知盲区 | 未接触或仅听过名词，无法说出其解决的核心问题与上下游位置 |
| **L1** | 地图认知 | 了解物理图像与学科位置，但关键定义、公式与适用条件模糊 |
| **L2** | 论文可读 | 掌握核心方程与假设边界，能精读领域内顶刊方法部分并复核量纲与极限 |
| **L3** | 独立可算 | 能合上教材从第一性原理推导核心结论，或独立复现标准 Benchmark 计算/资格考级硬题 |
| **L4** | 科研可改 | 深刻理解近似失效区与隐藏陷阱，能在新课题中推广、改进或组合方法 |

### 2. 每个节点的五维档案结构
每个模块内的所有节点均包含统一规格的检验卡片：
- **分层与拓扑依赖**：标明 `[核心必通]` / `[分支拓展]` / `[跨界接口]`，以及全库双向对称校验的 `前置依赖` 与 `解锁下游` 节点 ID。
- **核心内容清单**：精炼列出该方向必须掌握的关键概念、数学工具与物理机制。
- **硬核自检判据（`L2 / L3 / L4`）**：具体的推导题、算符验证、资格考级深水区检验或工具实战任务，拒绝模糊自评。
- **常见“伪懂陷阱”（False Knowns Traps）**：直击物理学子最容易“表面会算、深究出错”的典型误区（如 Legendre 退化约束、辐射反作用因果性、系综不等价、DimReg UV/IR 混用、Glauber 胶子等）。
- **经典教材与综述锚点**：精选领域内公认的权威教材与综述文献（Author + Title）。

### 3. 七大领域平等架构与跨领域概念桥梁
所有七大领域按各自学科博士培养与科研标准独立定标、完全平等，并在总控图谱中梳理了 **7 条跨领域概念统一桥梁**：
1. **重整化群与有效场论（RG & EFT）**：Wilson RG $\leftrightarrow$ QCD EFTs $\leftrightarrow$ SMEFT/HEFT $\leftrightarrow$ 临界现象 RG $\leftrightarrow$ 引力 EFT $\leftrightarrow$ 暴胀 EFT
2. **对称性、拓扑、SymTFT 与反常**：指标定理 $\leftrightarrow$ 范畴论 $\leftrightarrow$ 广义对称性 $\leftrightarrow$ SymTFT $\leftrightarrow$ 拓扑序/CS $\leftrightarrow$ 分形子
3. **散射振幅、正几何与引力波**：旋量螺旋度 $\leftrightarrow$ 色分解/BCFW $\leftrightarrow$ 双拷贝/BCJ $\leftrightarrow$ 正几何/CY $\leftrightarrow$ EOB/WQFT
4. **量子信息、混沌、非平衡与全息**：OTOC/混沌界 $\leftrightarrow$ 测量诱导相变 MIPT $\leftrightarrow$ QEC/qLDPC $\leftrightarrow$ 全息纠缠/QES $\leftrightarrow$ 代数与广义熵 $\leftrightarrow$ 复杂度
5. **量子基础、光学激光与精密探针**：Wigner-Eckart $\leftrightarrow$ 激光与光学腔 $\leftrightarrow$ BEC/BCS-BEC $\leftrightarrow$ 里德堡阵列 $\leftrightarrow$ 量子传感器寻 BSM $\leftrightarrow$ 引力纠缠检验
6. **极端致密物质、核天体与强场**：核力与同位旋 $\leftrightarrow$ 恒星核合成 $\leftrightarrow$ 色超导 $\leftrightarrow$ 致密星 EOS $\leftrightarrow$ 中子星并合 $\leftrightarrow$ 强场 QED
7. **数值计算、统计推断与 AI/ML 前沿**：FFT 与 MCMC $\leftrightarrow$ 物理统计与 ML $\leftrightarrow$ 可微编程与符号问题 $\leftrightarrow$ AI 喷注 $\leftrightarrow$ 异常检测 $\leftrightarrow$ AI 材料与 NQS $\leftrightarrow$ QML 边界

---

## 七大领域全景视图

```mermaid
flowchart TD
    D1["01 Foundations 数理、四大力学与场论底座 (F1-F10 · 68)"]
    D2["02 HEP-PH QCD 强相互作用与核/强子物理 (QCD1-QCD8 · 56)"]
    D3["03 HEP-PH EW/Flavor/BSM 电弱、粒子导论与新物理 (EW1-EW6 · 41)"]
    D4["04 HEP-TH Formal 经典/形式场论、弦论与量子引力 (TH1-TH7 · 47)"]
    D5["05 Gravity & Cosmology 经典天体、GR与宇宙学 (COS1-COS6 · 40)"]
    D6["06 Condensed Matter 固体物理、凝聚态与量子多体 (CM1-CM6 · 41)"]
    D7["07 Quantum Physics 量子力学、原子激光与量子信息 (QP1-QP7 · 47)"]

    D1 --> D2
    D1 --> D3
    D1 --> D4
    D1 --> D5
    D1 --> D6
    D1 --> D7
    D2 <--> D3
    D2 <--> D4
    D2 <--> D5
    D2 <--> D7
    D3 <--> D4
    D3 <--> D5
    D3 <--> D7
    D4 <--> D5
    D4 <--> D6
    D4 <--> D7
    D6 <--> D7
```

---

## 领域目录与模块索引

| 领域 | 目录与前缀 | 模块数 | 节点数 | 分层（核/分/接） | 涵盖从高阶本科到前沿的主题 |
| :--- | :--- | :---: | :---: | :---: | :--- |
| **01 · Foundations** | [`01_Foundations/`](01_Foundations/) (`F1`–`F10`) | 10 | 68 | 52 / 12 / 4 | 数理方法、分析力学、经典电动力学与光学、热统、计算物理与误差分析、QFT/规范场底座、几何拓扑、四大力学高阶桥梁、随机动力学/RMT/流体、代数 QFT/范畴论/格点原理 |
| **02 · HEP-PH QCD** | [`02_HEP_PH_QCD/`](02_HEP_PH_QCD/) (`QCD1`–`QCD8`) | 8 | 56 | 22 / 26 / 8 | 核物理与强子导论、微扰与对撞机 QCD、多圈与振幅、QCD EFTs、3D 结构与非微扰接口、唯象工具链、EEC/NLP/PanScales/AI 喷注、核 QCD 与致密星 |
| **03 · HEP-PH EW & BSM** | [`03_HEP_PH_EW_BSM/`](03_HEP_PH_EW_BSM/) (`EW1`–`EW6`) | 6 | 41 | 16 / 19 / 6 | 粒子运动学/树图 QED/探测器、电弱精密检验与 Higgs、味物理/CP/中微子、BSM 模型与 SMEFT、NSI/HNL/EDM/量子传感器寻新物理、宇宙学自然性/暗 QCD/自动化匹配 |
| **04 · HEP-TH Formal** | [`04_HEP_TH_Formal/`](04_HEP_TH_Formal/) (`TH1`–`TH7`) | 7 | 47 | 21 / 24 / 2 | 经典场论与对称性导论、非微扰场论与广义对称性、CFT/SUSY/可积性、弦论与 AdS/CFT、双拷贝与引力 EFT、SymTFT/BCFT/Crossed Product/局域化、dS/平坦全息/副本虫洞/复杂度 |
| **05 · Gravity & Cosmology** | [`05_Gravity_Cosmology/`](05_Gravity_Cosmology/) (`COS1`–`COS6`) | 6 | 40 | 20 / 15 / 5 | 经典天体物理（恒星/核合成/辐射转移/吸积/星系）、广义相对论与黑洞热力学、暴胀与 CMB/LSS、暗物质/重子生成/相变引力波、数值相对论/EOB/WQFT/EMRI/EHT、暗能量/$H_0$-$S_8$ 张力/21cm/宇宙学自举 |
| **06 · Condensed Matter** | [`06_Condensed_Matter/`](06_Condensed_Matter/) (`CM1`–`CM6`) | 6 | 41 | 19 / 18 / 4 | 本科固体物理核心（倒易点阵/声子/Drude-Sommerfeld/能带/半导体/磁介电/缺陷）、能带/格林函数/BCS/强关联、拓扑绝缘体/FQHE/自旋液体/莫尔平带、RG/ETH-MBL/DMRG/DMFT、分形子/非厄米 NHSE/交变磁体/MIPT、约瑟夫森结/电子流体/RSB/AI 材料 |
| **07 · Quantum Physics** | [`07_Quantum_Physics/`](07_Quantum_Physics/) (`QP1`–`QP7`) | 7 | 47 | 26 / 16 / 5 | 本科核心量子力学（Dirac/WKB/氢原子/角动量与 Wigner-Eckart/微扰散射）、原子分子与激光物理、混合态/纠缠/Lindblad/量子混沌 OTOC、量子线路/QSVT/香农信息/表面码/计量、量子光学/cQED/冷原子 BEC、qLDPC/GKP/拓扑计算/QMA/经典阴影、里德堡阵列/强场 QED/BMV/光钟 |
| **总计** | [00_Physics_Master_Map.md](00_Physics_Master_Map.md) | **50** | **340** | **176 / 130 / 34** | 全库 340 节点跨领域双向依赖校验一致 |

---

## 仓库目录结构

```text
physics-knowledge-map/
├── README.md                                  # 仓库说明（当前文件）
├── 00_Physics_Master_Map.md                   # 七大领域总览图谱、跨领域桥梁图与 50 模块仪表盘
├── 99_Calibration_Log.md                      # 校准进度总表、阻塞缺口队列、伪懂曝光台与口试协议
├── 01_Foundations/                            # F1–F10：数理方法、四大力学、计算物理、几何拓扑与场论底座
├── 02_HEP_PH_QCD/                             # QCD1–QCD8：核物理导论、微扰/多圈/EFT/非微扰/工具链/前沿与致密物质
├── 03_HEP_PH_EW_BSM/                          # EW1–EW6：运动学与探测器、电弱/Higgs/味/中微子/BSM/精密探针与紫外匹配
├── 04_HEP_TH_Formal/                          # TH1–TH7：经典场论、非微扰与广义对称性/CFT/SUSY/弦论/全息/量子引力
├── 05_Gravity_Cosmology/                      # COS1–COS6：经典天体、GR与黑洞/暴胀与CMB/暗物质/引力波天体/暗能量与张力
├── 06_Condensed_Matter/                       # CM1–CM6：本科固体物理、多体/超导/拓扑序/非平衡与数值/分形子/输运与交叉
└── 07_Quantum_Physics/                        # QP1–QP7：本科QM/原子分子激光、开放系统与混沌/信息与计算/光学AMO/qLDPC/强场检验
```

---

## 快速上手与迭代工作流

1. **打开方式**
   - **Obsidian**：将仓库根目录直接作为 Vault 打开，即可原生渲染所有 `[[双链]]`、Callout 与内部依赖图。
   - **GitHub / VS Code**：通过 [00_Physics_Master_Map.md](00_Physics_Master_Map.md) 与各目录中的标准相对路径即可直接跳转阅读。
2. **两阶段校准防自我欺骗**
   - **快速自标**：根据当前状态对感兴趣模块填入初评（拿不准一律向下取整）。
   - **三阶口试级校准**（详见 [99_Calibration_Log.md](99_Calibration_Log.md)）：按「物理图像定位（L1/L2） $\rightarrow$ 无书白板推导（L3） $\rightarrow$ 边界反例与伪懂陷阱识别（L3+/L4）」逐节点检验；只要被卡住，即诚实降级并将上游缺失的 `[核心必通]` 节点记入「阻塞型前置缺口清单」。
3. **版本演进**：每完成一轮节点校准、补充推导笔记或修正认知误区后提交 Git，将个人知识版图的演进过程沉淀为可追溯的历史快照。
