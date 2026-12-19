# Physics Knowledge Map · 现代理论物理知识边界档案

一套贯通**高阶本科核心（博士资格考 / Landau-Lifshitz 视角）至前沿科研**的理论物理个人知识边界校准库与学科依赖图谱（Obsidian Vault + GitHub Markdown 双兼容）。

全库覆盖 **7 大平等物理学领域、50 个专题模块、340 个知识节点**（`176 核心必通 / 130 分支拓展 / 34 跨界接口`），通过可证伪的 `L0–L4` 能力阶梯、前置/下游双向依赖有向无环图（DAG）、常见“伪懂陷阱”与三阶博士口试校准协议，系统区分 **Known Knowns（真懂）**、**False Knowns（以为懂了）**、**Known Unknowns（明确缺口）** 与 **Unknown Unknowns（未知盲区）**。

> 核心入口：[总览图谱 (00_Physics_Master_Map.md)](00_Physics_Master_Map.md) · [校准日志 (99_Calibration_Log.md)](99_Calibration_Log.md)

## PKM · Android 应用

[下载最新正式版](https://github.com/nicholashyang/physics-knowledge-map/releases/latest)（Android 8.0 及以上）。从 v0.2.0 起，应用在桌面显示为 **PKM**，底部菜单的「口试」改为「测试」。

在「图谱」中，向任一领域图标滑动，线路会沿滑动方向点亮，模块随之展开。按住可暂停，反向拖动可沿原路收回。也可以直接点选领域图标。点选模块后，从列表打开知识点详情。

### v0.3.3 · 图谱公式显示

内置节点的标题、核心议题、自检判据、伪熟练陷阱和参考文献中的公式已随应用预先排版。目录和搜索预览也能显示公式。同步后新增或修改的内容继续使用应用内的离线 KaTeX 排版。

### v0.3.0 · 折叠屏与设置

在折叠屏上，领域和模块图谱保留整块画布。展开后，如果可用窗口至少为 656 × 480 dp，模块目录和搜索页就会在左侧显示列表，右侧显示详情。遇到分隔屏幕的铰链时，两侧还要能分别放下目录和正文。点开关联知识点会保留原列表和筛选条件，返回时继续读原文。合屏时，已打开的知识点会保留在前台，仅自动预览过的搜索结果会回到列表。

「设置」首页可切换主题，显示当前模型和应用版本。展开后，点左侧分类可在右侧编辑。口试中切换内外屏会保留当前对话、输入草稿和待发送照片。

## Android 服务设置与数据迁移

在「设置 → 口试模型 → OpenAI」填写个人 API Key，选择账号可用的模型。需要更换接口时，展开「连接详情」。点击「测试连接」即可检查配置。新安装默认使用 [GPT-6 Luna](https://developers.openai.com/api/docs/models/gpt-6-luna)。官方地址固定为 `https://api.openai.com/v1`，应用会按选项添加 `/chat/completions` 或 `/responses`。测试会发送一条可能计费的短消息，只有收到有效文本才显示成功。口试时会发送所选知识点的提示、最近 11 条文字记录以及本次消息和附件。

- 在模型名下方选择「推理强度」。不同配置会分别记住每个模型的档位，从下一次口试请求起生效。选择「默认」或使用未识别的模型时，沿用服务端默认值。提高强度可能增加耗时和费用。「测试连接」只检查连通性，不验证推理强度。
- 第三方网关和 DeepSeek 使用「兼容」，请按服务商说明填写基础地址和模型名。仅本机无密钥服务可用 HTTP。改变服务地址会清除原密钥绑定。
- 升级后，旧密钥先隔离。核对显示的服务地址后再确认复用，或直接输入新密钥。若曾在旧版切换服务商后误发密钥，建议到对应服务商撤销旧密钥后换新。Android Keystore 不可用时，新的设置和密钥只保留到本次会话结束。
- 在「设置 → 数据与同步」保存或恢复 JSON 备份。0.1.2 起备份含进度、口试记录、评定和可读取的照片。旧版文件仅含进度，无法读取的旧照片会单独提示。备份上限 24 MB，文件未加密，不含服务配置和密钥。恢复前会预览数量，确认后覆盖同一节点的进度、合并并去重口试记录。
- 「同步图谱」只更新知识内容。应用会检查节点、判据和依赖关系，保留较新的有效版本。发布知识内容时请运行 `perl scripts/build_knowledge_graph.pl` 并一并提交生成的 `android/app/src/main/assets/knowledge_graph.json`。

### v0.3.2 · API 用量与费用

在「设置 → API 用量与费用」查看今天、本月或全部记录。按设备本地时间和请求开始时间统计。口试和「测试连接」各按实际发起的请求记一次，发送前的配置校验失败不计。可以查看各模型的请求数、输入与输出 tokens、预估费用，以及每次的时间、用途和结果。缓存命中已包含在输入内，推理已包含在输出内。

- **计费范围**　从启用此功能后的新请求开始记录。只使用服务返回的用量，不按文字长度推算。失败或停止的请求也可能产生费用。用量未知或缺少单价的记录单独标出，不计入费用合计。应用不查询账户账单或余额，实付金额以服务商为准。
- **单价**　预设模型按官方服务的标准付费价格估算，单位为美元。内置价于 2026-12-19 核对，来源为 [OpenAI](https://developers.openai.com/api/docs/pricing/)、[GPT-5.4 mini](https://developers.openai.com/api/docs/models/gpt-5.4-mini)、[Gemini](https://ai.google.dev/gemini-api/docs/pricing)、[Claude](https://platform.claude.com/docs/en/about-claude/pricing) 和 [DeepSeek](https://api-docs.deepseek.com/quick_start/pricing/)。内置价不会联网更新。价格调整、免费额度、折扣和节假日优惠可能造成差异。
- **自定义**　先在「口试模型」选中配置和模型，再到用量页点「设置单价」。按每百万 tokens 填写输入、缓存命中和输出价格。固定单价下缓存写入按普通输入价估算。修改只影响新请求，切换模型会分别记住单价，更换服务地址会清除该配置的自定义价格。第三方 Chat Completions 服务如需显式请求流式用量，可在「连接详情」开启「请求流式用量」，请先确认服务支持 `stream_options.include_usage`。
- **存储**　用量记录保存在应用数据库，不保存密钥、服务地址、提示词、图片或回复正文。不随应用内 JSON 备份导入或导出。清空口试记录不会删除用量，清空全部用量也不会影响学习进度和口试记录。

## Android 应用更新

从 v0.3.1 起，打开应用时只查询 [GitHub 最新发布页](https://github.com/nicholashyang/physics-knowledge-map/releases/latest) 的版本信息，成功后 12 小时内复用结果。原先关闭自动检查的设置会保留。在「设置 → 应用更新」可以随时检查版本或打开发布页。应用已取消后台任务、自动下载和请求安装的功能。语音输入由系统语音识别应用处理，PKM 不再申请录音权限。

**手动安装请选以 `-release.apk` 结尾的文件，直接覆盖升级，保留原应用。** 包名、数据库、照片目录和设置存储保持不变。v0.3.1 在 Android 13 及以上通过[签名轮换证明](https://source.android.com/docs/security/features/apksigning/v3-1)从旧证书迁移到正式证书，在 Android 8–12L 沿用原证书。若系统阻止安装，请保留原应用和数据，记录完整提示，不要关闭安全防护或卸载重装。

v0.1.0 需要手动覆盖升级。支持应用内更新的旧版可通过原入口获取兼容包，文件名以版本号和 `.apk` 结尾。兼容包与推荐包使用同一份构建，沿用原调试证书以满足旧更新器的严格校验。已装推荐包的设备请继续使用推荐包。

### 发布可升级的安装包

构建 Android 应用需要 Node.js 18 或以上版本。Gradle 会调用仓库内的 KaTeX 预排版图谱公式，无需安装 npm 依赖。若有公式无法解析，构建日志会标出节点编号和原文。

1. 在 [构建配置](android/app/build.gradle.kts) 同时递增 `versionCode` 和三段式 `versionName`。在仓库根目录运行 `(cd android && ./gradlew testDebugUnitTest lintDebug assembleRelease)`。
2. 设置 `ANDROID_HOME` 并运行[本地打包脚本](scripts/package_android_release.sh)。默认使用 Build Tools 35.0.0。`PKM_SIGNING_DIR` 指向存放 `legacy.p12`、`release.p12` 和 `release.lineage` 的目录，`PKM_PASSWORD_FILE` 指向单独保管的口令文件。密钥及口令仅在仓库外保存，务必分别备份。脚本校验多代系统上的签名、数据继承能力和安装包权限。
3. 以 `v0.3.2` 为例，将 `android/dist/` 中的 `physics-knowledge-map-v0.3.2-release.apk`、`physics-knowledge-map-v0.3.2.apk` 和各自的 `.apk.sha256` 文件一起上传到同名标签的正式发布页。将推荐包放在说明首行，核对公开下载的摘要后确认最新版本。旧版更新器仅识别兼容包名称，新版仅在推荐包已上传时提示更新。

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
