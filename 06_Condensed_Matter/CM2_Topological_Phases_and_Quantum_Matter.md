---
module: "CM2"
domain: "06_Condensed_Matter"
title: 拓扑物态与强关联量子物质
node_count: 7
core_count: 4
branch_count: 3
interface_count: 0
tags:
  - condensed-matter
  - cmt
  - topology
  - quantum-matter
---

# CM2 · 拓扑物态与强关联量子物质（Topological Phases & Quantum Matter）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块涵盖超越 Landau 对称性自发破缺范式的现代凝聚态核心前沿：从自由费米子能带的 Berry 几何与十重分类，跃迁至长程纠缠主导的分数量子霍尔效应、拓扑序、量子自旋液体、对称性保护拓扑态（SPT）与反常入流，并延伸至莫尔平带强关联与解禁闭量子临界/非费米液体。此处最常见的「伪懂」在于混淆短程纠缠（SPT/自由拓扑绝缘体）与长程纠缠（内禀拓扑序）、把“无能隙边界态”与“拓扑序”画等号、忽视规范涨落对 Parton 平均场的禁闭效应、或将手征反常流误当作电荷不守恒。

---

## 模块内部依赖图

```mermaid
flowchart LR
    CM2_1["CM2.1 贝里几何与整数拓扑能带"]
    CM2_2["CM2.2 拓扑绝缘体、超导体与十重分类"]
    CM2_3["CM2.3 分数量子霍尔效应与拓扑序"]
    CM2_4["CM2.4 量子自旋液体与演生规范场"]
    CM2_5["CM2.5 对称性保护拓扑态与反常"]
    CM2_6["CM2.6 莫尔超晶格与平带强关联"]
    CM2_7["CM2.7 量子临界性与非费米液体"]

    CM2_1 --> CM2_2
    CM2_1 --> CM2_3
    CM2_1 --> CM2_6
    CM2_2 --> CM2_5
    CM2_3 --> CM2_4
    CM2_3 --> CM2_5
    CM2_3 --> CM2_6
    CM2_4 --> CM2_5
    CM2_4 --> CM2_7
    CM2_5 --> CM2_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **CM2.1** | 贝里几何与整数拓扑能带 | `[核心必通]` | `TH7.4`, `CM1.1`, `CM1.2`, `CM1.7`, `CM6.4` | `CM2.2`, `CM2.3`, `CM2.6`, `CM3.3`, `CM3.7`, `CM4.2`, `CM4.3`, `CM4.5`, `CM5.2`, `CM5.3`, `QP5.2` | 待测 | L3 |
| **CM2.2** | 拓扑绝缘体、拓扑超导体与十重分类 | `[核心必通]` | `F1.7`, `CM1.1`, `CM1.4`, `CM1.7`, `CM2.1` | `CM2.5`, `CM3.3`, `CM3.7`, `CM4.2`, `CM4.4`, `CM5.1`, `QP4.3` | 待测 | L3 |
| **CM2.3** | 分数量子霍尔效应与拓扑序 | `[核心必通]` | `F1.3`, `F1.7`, `F5.4`, `CM1.6`, `CM2.1` | `TH5.7`, `CM2.4`, `CM2.5`, `CM2.6`, `CM3.5`, `CM4.1`, `CM4.5`, `CM4.7`, `QP4.3` | 待测 | L3 |
| **CM2.4** | 量子自旋液体、演生规范场与分数化 | `[核心必通]` | `F1.3`, `CM1.4`, `CM1.5`, `CM2.3` | `CM2.5`, `CM2.7`, `CM3.5`, `CM3.7`, `CM4.1`, `QP5.1` | 待测 | L3 |
| **CM2.5** | 对称性保护拓扑态（SPT）与凝聚态中的反常 | `[分支拓展]` | `F1.7`, `F5.2`, `F5.3`, `TH7.6`, `CM2.2`, `CM2.3`, `CM2.4` | `TH5.7`, `CM2.7`, `CM3.5`, `CM4.1`, `CM4.7` | 待测 | L2 |
| **CM2.6** | 莫尔超晶格与平带强关联物理 | `[分支拓展]` | `CM1.1`, `CM1.4`, `CM1.5`, `CM2.1`, `CM2.3` | `CM3.6`, `CM3.7`, `CM4.5` | 待测 | L2 |
| **CM2.7** | 量子临界性、解禁闭量子临界与非费米液体 | `[分支拓展]` | `F1.4`, `CM1.3`, `CM1.5`, `CM1.6`, `CM2.4`, `CM2.5` | `TH5.7`, `CM3.1`, `CM3.5`, `CM3.7` | 待测 | L2 |

---

## 节点详细档案

### CM2.1 贝里几何与整数拓扑能带
- **分层**：`[核心必通]` | **前置依赖**：`TH7.4`, `CM1.1`, `CM1.2`, `CM1.7`, `CM6.4` | **解锁下游**：`CM2.2`, `CM2.3`, `CM2.6`, `CM3.3`, `CM3.7`, `CM4.2`, `CM4.3`, `CM4.5`, `CM5.2`, `CM5.3`, `QP5.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 绝热几何相位与纤维丛语言：Berry 联络 $\mathcal{A}_n(\mathbf{k}) = i\langle u_{n\mathbf{k}}|\nabla_{\mathbf{k}} u_{n\mathbf{k}}\rangle$、Berry 曲率 $\Omega_n(\mathbf{k}) = \nabla_{\mathbf{k}}\times\mathcal{A}_n$、多带非阿贝尔 Wilczek-Zee 联络与量子几何张量（Fubini-Study 度规 $g_{ij}$ + Berry 曲率 $\Omega_{ij}$）
- 一维电极化现代理论（King-Smith-Vanderbilt 公式）：Zak 相位、Wannier 电荷中心（WCC）与 Thouless 绝热电荷泵浦（Adiabatic charge pumping）
- 强磁场二维电子气与朗道能级（Landau levels）：磁平移群（Magnetic translation group）、Hofstadter 蝴蝶、整数量子霍尔效应（IQHE）与 Laughlin 规范论证（磁通穿刺泵浦整数电荷）
- TKNN 公式（Thouless-Kohmoto-Nightingale-den Nijs）：用 Kubo 公式将霍尔电导表示为占据态第一陈数 $\sigma_{xy} = \frac{e^2}{h} \sum_{n\in\text{occ}} C_n$，以及无外磁场反常量子霍尔绝缘体（Haldane 蜂窝晶格模型与 Qi-Wu-Zhang 模型）
- 体-边对应（Bulk-Boundary Correspondence）：Jackiw-Rebbi 畴壁零模推导手征边缘态（Chiral edge states）、反常霍尔速度 $\dot{\mathbf{r}} = \frac{1}{\hbar}\nabla_{\mathbf{k}}\varepsilon - \dot{\mathbf{k}}\times\boldsymbol{\Omega}$ 与手征边缘无背散射鲁棒性

#### 硬核自检判据
- **L2 判据**：看到二维紧束缚两带模型 $H(\mathbf{k}) = \mathbf{d}(\mathbf{k})\cdot\boldsymbol{\sigma}$，能立刻把陈数识别为映射 $\hat{\mathbf{d}}: T^2 \to S^2$ 的包裹数（Skyrmion winding number），并由能带闭合点的手征性判断陈数跳变 $\Delta C$。
- **L3 判据**：合上教材完成：（1）从线性响应 Kubo 公式严格推导干净绝缘体的 TKNN 霍尔电导公式 $\sigma_{xy} = \frac{e^2}{h}\int_{\text{BZ}}\frac{d^2k}{2\pi}\Omega_z(\mathbf{k})$；（2）写出 Haldane 蜂窝晶格模型，解析计算 $K, K'$ 点的 Dirac 质量项 $m_\pm = M \mp 3\sqrt{3}t_2\sin\phi$ 并画出 $(M/t_2, \phi)$ 拓扑相图；（3）求解带质量反转边界的 2D Dirac 方程，显式解出局域在边界的单向手征边缘模式；（4）计算 SSH 一维链的 Zak 相位、体绕数与开边界端态。
- **L4 判据**：理解强无序存在时整数量子霍尔平台为何依然精确量子化（局域化态不贡献陈数，扩展态随磁场漂浮并在临界点释放拓扑荷；实空间 Bott 指数 / 非交换几何陈数表述），以及如何在布里渊区存在简并多带时用 Wilson loop 谱计算 Wannier 中心流动。

#### 常见“伪懂陷阱”
1. **认为“没有无序也能观测到宽阔的量子霍尔平台”**：完全干净的 2D 电子气在连续改变磁场或载流子密度时，只有恰好填满整数个朗道能级的孤立点才有量子化霍尔电导；实验上宽阔的平台依赖于弱无序诱导朗道能级展宽并在能级尾产生安德森局域态（作为电子库而不改变扩展态携带的拓扑电流）。
2. **把 SSH 模型的 Zak 相位当成严格规范不变的物理量**：Zak 相位 $\gamma = \oint \mathcal{A}\,dk \pmod{2\pi}$ 依赖于原胞原点选择（平移半个晶格会翻转 $0\leftrightarrow\pi$），真正规范不变的是两个相的 Zak 相位差或固定反演对称中心下的极化量化值。
3. **认为陈数非零意味着能带在布里渊区必然处处光滑无奇点**：恰恰相反，陈数 $C \neq 0$ 是布里渊区 $U(1)$ 线丛非平庸的障碍，任何单一规范下波函数相位必然存在 Dirac 涡旋奇点，因此必须分片规范（Patches）并由过渡函数绕数定义陈数。

#### 经典教材与综述锚点
- Bernevig & Hughes, *Topological Insulators and Topological Superconductors*, Ch. 2–8
- Vanderbilt, *Berry Phases in Electronic Structure Theory*, Ch. 3–5
- Tong, *Lectures on the Quantum Hall Effect*, Ch. 1–2
- Xiao, Chang & Niu, *Berry phase effects on electronic properties*, Reviews of Modern Physics (2010)

---

### CM2.2 拓扑绝缘体、拓扑超导体与十重分类
- **分层**：`[核心必通]` | **前置依赖**：`F1.7`, `CM1.1`, `CM1.4`, `CM1.7`, `CM2.1` | **解锁下游**：`CM2.5`, `CM3.3`, `CM3.7`, `CM4.2`, `CM4.4`, `CM5.1`, `QP4.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 时间反演对称（$\mathcal{T}^2 = -1$）二维量子自旋霍尔绝缘体（QSHI）：Kane-Mele 模型、Bernevig-Hughes-Zhang（BHZ）$\text{HgTe/CdTe}$ 量子阱能带反转、螺旋边缘态（Helical edge states）与 Kramers 保护的弹性背散射禁戒
- $\mathbb{Z}_2$ 拓扑不变量：Fu-Kane Pfaffian 公式、有反演对称性时的宇称乘积判据（$\prod_{i\in\text{TRIM}}\prod_{m}\xi_{2m}(\Gamma_i) = (-1)^{\nu_0}$）；三维强/弱拓扑绝缘体 $(\nu_0; \nu_1\nu_2\nu_3)$、奇数个表面 Dirac 锥与轴子电动力学 $\mathcal{L}_\theta = \frac{\theta e^2}{4\pi^2\hbar}\mathbf{E}\cdot\mathbf{B}$ ($\theta = \pi$)
- Altland-Zirnbauer（AZ）十重分类周期表（Ten-fold way）：基于时间反演 $\mathcal{T}$、粒子-空穴 $\mathcal{C}$ 与手征对称 $\mathcal{S} = \mathcal{T}\mathcal{C}$ 在任意空间维数 $d$ 下的自由费米子 $\mathbb{Z}, \mathbb{Z}_2, 0$ 分类与 Bott 周期性（维度模 8 / 模 2）
- 拓扑超导体与 Majorana 零模：一维 Kitaev 链（D 类，端点非配对 Majorana 费米子 $\gamma_1, \gamma_2$）、二维手征 $p_x+ip_y$ 超导体（涡旋核束缚 Majorana 零模与非阿贝尔 Ising 编织统计）、$s$-波超导近邻拓扑绝缘体表面（Fu-Kane 方案）与半导体纳米线实现
- 拓扑半金属：三维 Weyl 半金属（动量空间 Berry 曲率单极子、Nielsen-Ninomiya 费米子倍增定理、表面费米弧 Fermi arcs、手征反常引起的负纵向磁阻）、Dirac 半金属与节线（Nodal-line）半金属

#### 硬核自检判据
- **L2 判据**：给定任意自由费米子 BdG 或能带哈密顿量的对称性（$\mathcal{T}^2 = \pm 1, \mathcal{C}^2 = \pm 1$）及空间维度 $d$，能查/推 AZ 十重周期表判断其拓扑分类，并说出其边界态类型（手征、螺旋、Majorana 或无保护）。
- **L3 判据**：合上教材完成：（1）求解 1D Kitaev 链在 $|\mu| < 2|t|$ 拓扑相的严格端点 Majorana 零模波函数，并验证在 $\Delta=t, \mu=0$ 甜点处相邻格点 Majorana 配对重构；（2）用 Fu-Kane 宇称判据计算 3D BHZ / $\text{Bi}_2\text{Se}_3$ 有效模型的强拓扑指数 $\nu_0$ 并解出单个表面 Dirac 锥；（3）证明在时间反演对称下，单个螺旋边缘态中非磁性杂质矩阵元 $\langle k,\uparrow | V | -k,\downarrow \rangle = 0$；（4）从三维 Weyl 锥配对导出平行电磁场 $\mathbf{E}\cdot\mathbf{B}$ 下的手征泵浦率 $\dot{n}_R - \dot{n}_L = \frac{e^2}{2\pi^2\hbar^2}\mathbf{E}\cdot\mathbf{B}$。
- **L4 判据**：能用 K 理论或对称矩阵降维（Dimensional reduction）推导 AZ 周期表的 Bott 周期性；理解相互作用如何缩减自由费米子分类（如 Fidkowski-Kitaev 证明 1D BDI 类拓扑超导体从 $\mathbb{Z}$ 塌缩为 $\mathbb{Z}_8$），以及为何磁单极子在 $\theta=\pi$ 拓扑绝缘体体相内携带半整数电荷（Witten 效应）。

#### 常见“伪懂陷阱”
1. **认为“量子自旋霍尔绝缘体的自旋霍尔电导一定严格量子化且 $S_z$ 必须守恒”**：只有在 $S_z$ 守恒（无 Rashba SOC）时才能分解成两个相反陈数的拷贝；一般存在 Rashba 耦合时 $S_z$ 不守恒，自旋霍尔电导不再精确量子化，但时间反演保护的 $\mathbb{Z}_2$ 拓扑不变量与纵向两终端电导 $2e^2/h$ 依然严格鲁棒。
2. **混淆单个 Majorana 束缚态与物理局部费米子**：单个 Majorana 零模 $\gamma = \gamma^\dagger$ 没有独立的局域占有数希尔伯特空间，必须由空间分离的一对 Majorana 共同编码一个非局域复费米子 $c = (\gamma_1 + i\gamma_2)/2$，这也是拓扑保护量子比特免受局域噪声退相干的根源。
3. **误把三维 Weyl 半金属的手征反常理解成总电荷不守恒**：总电荷在全局严格守恒，正负手征 Weyl 节点成对出现（Nielsen-Ninomiya 定理），外场 $\mathbf{E}\cdot\mathbf{B}$ 只是将电子通过能带底部从左手谷泵浦到右手谷（谷间荷不守恒），并最终被谷间散射弛豫。

#### 经典教材与综述锚点
- Bernevig & Hughes, *Topological Insulators and Topological Superconductors*, Ch. 9–17
- Hasan & Kane, *Colloquium: Topological insulators*, Reviews of Modern Physics (2010)
- Qi & Zhang, *Topological insulators and superconductors*, Reviews of Modern Physics (2011)
- Chiu, Teo, Schnyder & Ryu, *Classification of topological quantum matter with symmetries*, Reviews of Modern Physics (2016)
- Armitage, Mele & Vishwanath, *Weyl and Dirac semimetals in three-dimensional solids*, Reviews of Modern Physics (2018)

---

### CM2.3 分数量子霍尔效应与拓扑序
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F1.7`, `F5.4`, `CM1.6`, `CM2.1` | **解锁下游**：`TH5.7`, `CM2.4`, `CM2.5`, `CM2.6`, `CM3.5`, `CM4.1`, `CM4.5`, `CM4.7`, `QP4.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 强关联最低朗道能级（LLL）物理与 Laughlin 波函数 $\Psi_m(\{z_i\}) = \prod_{i<j}(z_i - z_j)^m e^{-\sum |z_i|^2 / (4\ell_B^2)}$（$\nu = 1/m$, $m$ 为奇数）、等离子体类比（Plasma analogy）与 Haldane 赝势（Pseudopotentials）
- 分数电荷准空穴/准粒子（$e^* = \pm e/m$，Laughlin 磁通穿刺论证与 Berry 相位计算）与分数统计（阿贝尔任意子编织相位 $\theta = \pi/m$）
- 复合费米子理论（Jain Composite Fermions, CF）：附着 $2p$ 个磁通量子映射到有效磁场下的整数朗道能级，统一解释 Jain 序列 $\nu = \frac{p}{2p\pm 1}$ 与 $\nu=1/2$ 处的 Halperin-Lee-Read（HLR）复合费米子费米面及 Son Dirac 复合费米子对偶
- 低能拓扑量子场论（TQFT）与 Chern-Simons 有效场论：$\mathcal{L} = \frac{m}{4\pi}\epsilon^{\mu\nu\rho} a_\mu \partial_\nu a_\rho + \frac{e}{2\pi}\epsilon^{\mu\nu\rho} A_\mu \partial_\nu a_\rho$、多组分 $K$-矩阵形式、手征 Luttinger 液体边缘态（Wen 理论，边缘关联指数由填充数固定）
- 内禀拓扑序（Intrinsic Topological Order）的核心特征：长程量子纠缠（拓扑纠缠熵 $\gamma = \ln\mathcal{D}$）、亏格 $g$ 闭流形上的基态拓扑简并度（如 Laughlin 态在环面上 $m$-重简并，不可被任何局域微扰劈裂）、非阿贝尔任意子（Moore-Read Pfaffian $\nu=5/2$ 态的 Ising 任意子与 Read-Rezayi 态的 Fibonacci 任意子）与模张量范畴（$S, T$ 矩阵与融合规则）

#### 硬核自检判据
- **L2 判据**：给定一个阿贝尔拓扑序的对称整数 $K$-矩阵与电荷矢量 $\mathbf{t}$，能立刻算出霍尔电导 $\sigma_{xy} = \frac{e^2}{h}\mathbf{t}^T K^{-1}\mathbf{t}$、环面基态简并度 $|\det K|$、准粒子分数电荷与自统计/互统计相位，以及边缘手征模数目（$K$ 的正负惯性指数）。
- **L3 判据**：合上教材完成：（1）用等离子体类比证明 Laughlin 波函数描述 $\nu=1/m$ 的均匀不可压缩液体，并用绝热 Berry 相位（或磁通穿刺）算出 Laughlin 准空穴电荷 $e/m$ 与交换统计角 $\pi/m$；（2）从 $U(1)_m$ Chern-Simons 作用量积分掉演生规范场 $a_\mu$ 得到量子化霍尔响应，并通过在环面上量子化大规范全纯模（Holonomies $W_x, W_y$ 的 Weyl 代数 $W_x W_y = e^{2\pi i/m} W_y W_x$）证明基态 $m$-重简并；（3）在带边界的 2+1D 流形上由 Chern-Simons 作用量规范不变性推导出 1+1D 手征玻色子（Chiral Luttinger liquid）边缘作用量。
- **L4 判据**：能分析非阿贝尔 Moore-Read Pfaffian 波函数与 2D 临界 Ising CFT 关联函数的共形块对应，计算四个准空穴（$\sigma$ 任意子）融合通道形成的二维拓扑简并空间与编织矩阵，并理解 $\nu=1/2$ 处粒子-空穴对称性为何促使 HLR 理论向 Son Dirac CF 修正。

#### 常见“伪懂陷阱”
1. **将“拓扑绝缘体”与“内禀拓扑序”混为一谈**：自由费米子拓扑绝缘体（如 IQHE 或 3D TI）在环面上基态唯一（简并度为 1）、拓扑纠缠熵 $\gamma=0$、无分数化任意子激发；内禀拓扑序（如 FQHE 或自旋液体）不依赖任何对称性保护，具有长程纠缠、依赖流形拓扑的基态简并与退禁闭任意子。
2. **认为 Chern-Simons 作用量中 $a_\mu$ 的规范耦合只是经典麦克斯韦项的微扰修正**：在 2+1 维中，Chern-Simons 项只有一阶导数，在低能红外极限严格主导二阶导数的 Maxwell 项；并且由于大规范变换要求作用量变化为 $2\pi\mathbb{Z}$，耦合系数 $k$（level）被拓扑量子化为整数。
3. **把所有分数霍尔效应的边缘态都当成单向无背散射的手征模**：对于 $\nu=2/3$ 等粒子-空穴共轭态，$K$-矩阵有正有负本征值，存在反向传播的电荷模与中性模（Kane-Fisher-Polchinski 理论），无序散射会重构边缘态并产生上游热输运。

#### 经典教材与综述锚点
- Tong, *Lectures on the Quantum Hall Effect*, Ch. 3–6
- Wen, *Quantum Field Theory of Many-Body Systems*, Ch. 7–8
- Fradkin, *Field Theories of Condensed Matter Physics*, Ch. 12–15
- Nayak, Simon, Stern, Freedman & Das Sarma, *Non-Abelian anyons and topological quantum computation*, Reviews of Modern Physics (2008)
- Jain, *Composite Fermions*

---

### CM2.4 量子自旋液体、演生规范场与分数化
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `CM1.4`, `CM1.5`, `CM2.3` | **解锁下游**：`CM2.5`, `CM2.7`, `CM3.5`, `CM3.7`, `CM4.1`, `QP5.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 几何阻挫与量子无序态：Anderson 共振价键（RVB）图像、短程 RVB 量子二聚体模型（Rokhsar-Kivelson 模型）与无对称性破缺的量子自旋液体（Quantum Spin Liquid, QSL）定义
- 精确可解模型基石之一：Kitaev Toric Code（$\mathbb{Z}_2$ 格点规范理论的退禁闭相）、星算符 $A_v$ 与面算符 $B_p$、四类拓扑扇区 $\{1, e, m, \varepsilon\}$（电荷、磁通 vison 与演生费米子 $\varepsilon = e\times m$ 的互半子统计）与 4 重环面简并
- 精确可解模型基石之二：Kitaev 蜂窝晶格自旋模型（Majorana 分数化 $\sigma_j^\alpha = i b_j^\alpha c_j$、静态 $\mathbb{Z}_2$ 规范通量扇区、无能隙 Dirac 巡游 Majorana 锥；施加弱时间反演破缺磁场后打开能隙变成携带非阿贝尔 Ising 任意子与半量子化热霍尔电导 $\kappa_{xy}/T = \frac{1}{2}\frac{\pi^2 k_B^2}{3h}$ 的手征自旋液体）
- Parton（奴隶粒子）构造与投射对称群（PSG, Projective Symmetry Group）：Abrikosov 费米子（$S_i = \frac{1}{2}f_i^\dagger \boldsymbol{\sigma} f_i$）与 Schwinger 玻色子（$S_i = \frac{1}{2}b_i^\dagger \boldsymbol{\sigma} b_i$）分解、局域单占据约束产生的演生 $U(1)/SU(2)/\mathbb{Z}_2$ 规范场
- 演生规范场的动力学与稳定性：Polyakov 2+1D 紧致 $U(1)$ 纯规范理论瞬子（磁单极子）禁闭机制、通过大量无能隙费米子（Dirac QSL / 费米面 QSL）或 Anderson-Higgs 机制（凝聚配对破缺至 $\mathbb{Z}_2$ QSL）抑制单极子实现退禁闭、3+1D $U(1)$ 量子自旋冰（Quantum Spin Ice）中的演生麦克斯韦光子与磁单极子

#### 硬核自检判据
- **L2 判据**：能区分有能隙 $\mathbb{Z}_2$ 自旋液体、手征自旋液体、无能隙 $U(1)$ Dirac 自旋液体与 3D $U(1)$ 量子自旋冰在低温比热、热导率、热霍尔响应以及非弹性中子散射连续谱（双自旋子连续谱取代尖锐磁振子峰）上的关键特征。
- **L3 判据**：合上教材完成：（1）验证 Toric Code 中所有 $A_v, B_p$ 互相交换，计算环面上的基态简并度，并显式演示将 $e$ 粒子绕 $m$ 粒子一周产生 $-1$ 相位（互半子统计）；（2）用 Kitaev 的四 Majorana 表示严格对角化蜂窝模型，证明面通量算符 $W_p$ 是守恒量，并在零通量扇区画出无能隙 B 相与有能隙 A 相的相边界；（3）用 Abrikosov 费米子构造正方形晶格 $\pi$-flux 与 $d$-wave 配对 $\mathbb{Z}_2$ 自旋液体平均场，说明为何需要检查 $SU(2)$ 规范冗余。
- **L4 判据**：能运用 Wen 的 PSG 分类对称性富化自旋液体的晶体对称性分数化（如自旋子携带半整数平移量子数 $T_x T_y = -T_y T_x$）；能判断 2+1D $U(1)$ Dirac 自旋液体中磁单极子算符（Monopole operators）在晶体对称性下的量子数，以判定哪些平凡对称微扰允许单极子凝聚诱发 VBS 或 Néel 不稳定性。

#### 常见“伪懂陷阱”
1. **认为“实验测不到磁有序 + 存在强烈阻挫”就等于发现了量子自旋液体**：无序杂质诱发的自旋玻璃（Spin glass）或随机单态相（Random singlet phase）同样在极低温无长程磁序且给出宽中子散射谱，真正的 QSL 必须具有长程纠缠/拓扑序或退禁闭演生规范自由度。
2. **把 Parton 平均场（Mean-field ansatz）直接当成自旋液体的存在证明**：Parton 分解引入的局域单占据约束对应强耦合演生规范场；若忽略规范涨落与紧致单极子效应，平均场经常会误判出一个在真实体系中已被禁闭（退化为普通磁有序或价键固体 VBS）的假自旋液体。
3. **误以为 Kitaev 蜂窝模型里的任意子可以在无磁场 B 相直接用来做非阿贝尔编织**：无磁场各向同性点 B 相是无能隙的（巡游 Majorana 费米子无能隙），无法隔离拓扑简并；必须施加弱三自旋时间反演破缺项打开体能隙，使 $\mathbb{Z}_2$ 涡旋束缚孤立 Majorana 零模，才进入非阿贝尔 Ising 拓扑相。

#### 经典教材与综述锚点
- Wen, *Quantum Field Theory of Many-Body Systems*, Ch. 9–10
- Savary & Balents, *Quantum spin liquids: a review*, Reports on Progress in Physics (2017)
- Kitaev, *Anyons in an exactly solved model and beyond*, Annals of Physics (2006)
- Zhou, Kanoda & Ng, *Quantum spin liquid states*, Reviews of Modern Physics (2017)
- Broholm et al., *Quantum spin liquids*, Science (2020)

---

### CM2.5 对称性保护拓扑态（SPT）与凝聚态中的反常
- **分层**：`[分支拓展]` | **前置依赖**：`F1.7`, `F5.2`, `F5.3`, `TH7.6`, `CM2.2`, `CM2.3`, `CM2.4` | **解锁下游**：`TH5.7`, `CM2.7`, `CM3.5`, `CM4.1`, `CM4.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 短程纠缠（SRE）与对称性保护拓扑态（Symmetry-Protected Topological phases, SPT）：可通过局域幺正电路（LU）连到直积态，但无法在不破缺对称性 $G$ 或不关闭体能隙的前提下连到平庸态；以 1D $S=1$ Haldane 链（AKLT 模型、边界自旋-1/2 投射表示）为相互作用玻色子 SPT 典范
- 玻色子 SPT 的群上同调分类 $H^{d+1}(G, U(1))$（Chen-Gu-Liu-Wen）与超越群上同调的配边分类（Cobordism classification，涵盖费米子 SPT 与引力/时间反演反常，如 3D 玻色子时间反演 SPT $\mathbb{Z}_2^2$）
- 规范化对偶（Gauging symmetry / Levin-Gu 对偶）：把全局对称性 $G$ 提升为动力学规范场，将 $G$-SPT 一一映射为扭曲量子规范理论（Dijkgraaf-Witten 理论）的拓扑序（如 2D $\mathbb{Z}_2$ Levin-Gu SPT 规范化对应双半子模型 Double Semion）
- 体-边对应与 't Hooft 反常入流（Anomaly inflow）：$d$-维非平庸 SPT 的 $(d-1)$-维边界必然携带无法在独立 $(d-1)$-维格点上局域实现的 't Hooft 反常，因而边界不可能处于唯一有能隙且对称的平庸态（必为对称性破缺、无能隙或表面拓扑序三选一）
- Lieb-Schultz-Mattis（LSM）定理及其广义版本（Oshikawa、Hastings、晶格对称性与反常诠释）：单胞半整数自旋系统禁止平庸有能隙基态；对称性富化拓扑序（SET，任意子分数化对称性量子数）与高阶拓扑绝缘体（HOTI，棱态/角态）

#### 硬核自检判据
- **L2 判据**：能用一句话清晰辨析 SPT、SET 与内禀拓扑序在纠缠性质、对称性依赖和边界反常上的区别；给定一个带半整数自旋/原胞的系统，能利用 LSM 定理排除平庸有能隙绝缘态并列举所有允许的红外命运。
- **L3 判据**：合上教材完成：（1）写出 1D AKLT 模型的精确价键固体基态与矩阵乘积态（MPS）表示，计算其纠缠谱二重简并并证明边界自旋-1/2 实现 $SO(3)$ 的非平庸投射表示（对应 $H^2(SO(3), U(1)) = \mathbb{Z}_2$）；（2）用 Oshikawa 磁通穿刺论证证明 1D $S=1/2$ 自旋链的 LSM 定理（动量平移 $\Delta P = \pi$ 导致简并或无能隙）；（3）解释为何 3D 时间反演拓扑绝缘体的 2D 表面除了单 Dirac 锥和磁破缺态外，还可以在保留时间反演对称下通过强相互作用进入带分数化任意子的表面拓扑序（避免 't Hooft 反常）。
- **L4 判据**：能理解 2D 玻色子整数霍尔态（BIQH）的 $K = \begin{pmatrix}0&1\\1&0\end{pmatrix}$ 场论表述（$\sigma_{xy}=2e^2/h$ 且无任意子），以及如何用反常匹配约束 2+1D 相互作用费米子/玻色子边界场论（如 $N_f=1$ QED$_3$ 的 parity anomaly 与 3D TI 表面对偶）。

#### 常见“伪懂陷阱”
1. **认为“SPT 边界必然是无能隙的”**：在一维系统（边界 0D）只能是简并孤立端态；在二维系统（边界 1D）可以是无能隙或自发破缺对称性；在三维及以上系统（边界 $\ge 2\text{D}$），强相互作用完全可以让边界打开能隙并保持所有对称性，代价是表面必须呈现内禀拓扑序（反常 SET）。
2. **以为自由费米子十重分类就是全部 SPT 分类**：十重分类只覆盖无相互作用费米子；引入相互作用后一方面某些自由拓扑态（如 1D BDI 类 $\mathbb{Z}\to\mathbb{Z}_8$）会塌缩，另一方面会出现没有自由费米子对应的纯相互作用玻色子/费米子 SPT（如 Haldane 链或 BIQH）。
3. **将高阶拓扑绝缘体（HOTI）的角态当成体拓扑不变量的普适必然产物**：HOTI 的角态/棱态通常依赖特定晶体点群对称性（如 $C_4, C_6$ 或反演）且对晶面切割（Termination）敏感，属于晶体对称性保护（填充反常 Filling anomaly），而非像手征边缘态那样对任意切口免疫。

#### 经典教材与综述锚点
- Chen, Gu, Liu & Wen, *Symmetry protected topological orders and the group cohomology of their symmetry group*, Physical Review B (2013)
- Senthil, *Symmetry-Protected Topological Phases of Quantum Matter*, Annual Review of Condensed Matter Physics (2015)
- Witten, *Fermion path integrals and topological phases*, Reviews of Modern Physics (2016)
- Wen, *Colloquium: Zoo of quantum-topological phases of matter*, Reviews of Modern Physics (2017)

---

### CM2.6 莫尔超晶格与平带强关联物理
- **分层**：`[分支拓展]` | **前置依赖**：`CM1.1`, `CM1.4`, `CM1.5`, `CM2.1`, `CM2.3` | **解锁下游**：`CM3.6`, `CM3.7`, `CM4.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 莫尔超晶格几何与连续模型：魔角转角双层石墨烯（MATBG, $\theta \approx 1.05^\circ$）、Bistritzer-MacDonald（BM）低能连续哈密顿量、层间隧穿参数 $(w_0, w_1)$、手征极限（$w_0=0$ 时的严格零能平带与全纯波函数）与莫尔布里渊区（mBZ）
- 平带的脆弱拓扑（Fragile Topology）与拓扑重费米子视角（Song-Bernevig 模型）：$C_{2z}\mathcal{T}$ 对称性保护的同手征 Dirac 点导致的 Wannier 阻塞，以及局域 AA 堆垛 $f$-轨道与巡游 $c$-电子杂化的重费米子等价描述
- 强关联对称性破缺与陈绝缘体级联：谷-自旋 $U(4)$ 近似对称性、整数填充 $\nu = 0, \pm 1, \pm 2, \pm 3$ 处的关联绝缘体（Kramers 谷间相干态 K-IVC、谷极化/自旋极化态）、陈绝缘体与超导相的近邻竞争
- 零磁场分数陈绝缘体（Fractional Chern Insulators, FCI / FQAH）：平带量子几何理想条件（Berry 曲率均匀度与 Trace condition $\text{Tr}\,g(\mathbf{k}) = |\Omega(\mathbf{k})|$，映射至最低朗道能级全纯代数）、转角过渡金属硫族化合物（如 $t\text{MoTe}_2$）与菱方多层石墨烯/hBN 体系
- 平带超流刚度（Superfluid Weight）的量子几何下界（Peotta-Törmä 机制）：在带宽 $W\to 0$ 的严格平带中传统动能贡献为零，量子度规 $g_{ij}(\mathbf{k})$ 决定超流刚度 $D_s \propto \int g_{ij}\,d^2k$ 与 Berezinskii-Kosterlitz-Thouless 临界温度上限

#### 硬核自检判据
- **L2 判据**：能清晰解释为何魔角石墨烯中莫尔平带不能简单当作单带 Hubbard 模型处理（Wannier 阻塞与投影库仑相互作用的形状因子 Form factors），以及为何实现零磁场 FCI 不仅要求陈数非零且带宽极窄，还对量子度规与 Berry 曲率分布提出苛刻要求。
- **L3 判据**：合上教材完成：（1）写出单谷 Bistritzer-MacDonald 哈密顿量，对前四壳层动量截断推导第一魔角处 Dirac 费米速度 $v^*(\alpha) = v_F \frac{1 - 3\alpha^2}{1 + 6\alpha^2}$ 归零的条件 $\alpha = w/(v_F k_\theta) = 1/\sqrt{3}$；（2）证明一般两带模型的量子几何张量半正定性导出迹不等式 $\text{Tr}\,g(\mathbf{k}) \ge |\Omega(\mathbf{k})|$，并说明取等条件（Vortexability / Ideal Chern band）与 LLL 波函数的数学对应；（3）解释在手征平带极限下库仑相互作用投影到平带后为何具有 $U(4)\times U(4)$ 增强对称性并自然选出铁磁/陈绝缘体基态。
- **L4 判据**：能在强耦合 Hartree-Fock 或拓扑重费米子框架下分析不同整数填充处的竞争基态（K-IVC vs VP vs 应变驱动的 IKS 非公度 Kekulé 螺旋态），以及评估库仑形状因子对电子-声子或纯电子配对机制的影响。

#### 常见“伪懂陷阱”
1. **以为平带中电子有效质量无穷大，所以超导超流刚度必然为零（无法导电或超导）**：在孤立的拓扑或非平庸多轨道平带中，Bloch 态随动量旋转产生的非零量子度规（Fubini-Study metric）直接贡献带间虚拟跃迁项，使 Cooper 对即便在零色散平带中也能获得有限有效质量和超流刚度。
2. **忽视库仑相互作用的 Hartree 重整化对莫尔平带色散的剧烈重塑**：在 MATBG 中，填充变化会强烈改变 AA 区域电荷堆积，导致裸平带产生 $\mathcal{O}(20\text{–}40\,\text{meV})$ 的 Hartree 色散畸变，直接照搬单粒子 BM 能带去判断费米面嵌套会得出完全错误的结论。
3. **认为任何带宽 $W \ll U$ 且 $C=1$ 的平带在部分填充下都能稳定实现 FCI**：若 Berry 曲率高度集中在布里渊区极小区域（违背理想平带条件），或相邻能带能隙小于库仑能标导致强烈能带混合，体系往往会优先形成电荷密度波（CDW）或 Wigner 晶体而非 FCI。

#### 经典教材与综述锚点
- Bistritzer & MacDonald, *Moiré bands in twisted double-layer graphene*, PNAS (2011)
- Andrei & MacDonald, *Graphene bilayers with a twist*, Nature Materials (2020)
- Balents, Dean, Efetov & Young, *Superconductivity and strong correlations in moiré flat bands*, Nature Physics (2020)
- Törmä, Peotta & Bernevig, *Superconductivity, superfluidity and quantum geometry in twisted multilayer systems*, Nature Reviews Physics (2022)
- Bernevig et al., *Twisted bilayer graphene* 系列论文（平带对称性、投影相互作用与拓扑重费米子模型）

---

### CM2.7 量子临界性、解禁闭量子临界与非费米液体
- **分层**：`[分支拓展]` | **前置依赖**：`F1.4`, `CM1.3`, `CM1.5`, `CM1.6`, `CM2.4`, `CM2.5` | **解锁下游**：`TH5.7`, `CM3.1`, `CM3.5`, `CM3.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 零温量子相变（Quantum Phase Transitions, QPT）：非热调控参数 $g$、动力学临界指数 $z$（时空各向异性标度 $\xi_\tau \sim \xi^z$）、量子-经典映射（$d$ 维量子临界点映射到 $d+z$ 维经典统计模型）与有限温量子临界扇区（Quantum critical fan, 普适标度律 $T/E_0$）
- 金属中的量子临界性与 Hertz-Millis-Moriya 理论：积分掉巡游费米子得到过阻尼 Landau 阻尼玻色传播子（$z=2$ 反铁磁 SDW，$z=3$ 铁磁/向列相），以及 Hertz-Millis 理论在 $d=2$ 下的失效（积分掉无能隙费米面产生的奇异非局域高阶顶点）
- 超越 Landau 范式的解禁闭量子临界点（Deconfined Quantum Critical Point, DQCP）：二维 $S=1/2$ 反铁磁 Néel 态与价键固体（VBS）之间的直接连续相变（或弱一级相变/伪临界性 Walking behavior）、非紧致 $\text{NCCP}^1$ 场论（演生 $U(1)$ 规范场 + 自旋子）、$SO(5)$ 演生对称性与 't Hooft 反常约束
- 非费米液体（Non-Fermi Liquids, NFL）与奇异金属（Strange Metals）：费米面耦合临界玻色子（向列相/伊辛铁磁/$U(1)$ 规范场）导致的 $\Sigma(\omega) \sim |\omega|^{2/3}$ 边缘破坏准粒子图像、线性温度电阻率 $\rho(T) \propto T$、普朗克耗散时间 $\tau_{\text{Pl}} \sim \hbar/(k_B T)$
- Sachdev-Ye-Kitaev（SYK）模型与全息对偶接口：全连接随机四费米相互作用的大 $N$ 精确鞍点解（Schwinger-Dyson 方程、$G(\tau)\sim |\tau|^{-1/2}$ 共形标度、无准粒子奇异金属、极大量子混沌 Lyapunov 指数 $\lambda_L = 2\pi k_B T/\hbar$）、格子化 SYK 奇异金属（Patel-Guo-Esterlis-Sachdev 随机 Yukawa 耦合导出 $T$-线性电阻）

#### 硬核自检判据
- **L2 判据**：能清晰阐明为何 Landau-Ginzburg-Wilson 范式通常禁止两个破缺完全不同对称性的有序相（如 $SO(3)$ Néel 与 $C_4$ VBS）之间存在无需微调的连续相变，而 DQCP 如何通过拓扑缺陷（VBS 涡旋携带自旋-1/2）实现分数化跃迁；能说明为何纯干净动量守恒体系的临界玻色子散射本身不能给出有限直流 $T$-线性电阻。
- **L3 判据**：合上教材完成：（1）推导二维金属中铁磁/向列相（$\mathbf{q}=0$）与反铁磁（$\mathbf{q}=\mathbf{Q}$）序参量与费米面耦合的单圈极化冒泡图，得出 Landau 阻尼项 $|\Omega|/q$ ($z=3$) 与 $|\Omega|$ ($z=2$)；（2）计算二维费米面耦合 $z=3$ 临界玻色子（或横向规范场）的单圈费米子自能，验证 $\text{Im}\Sigma(\omega) \propto |\omega|^{2/3}$；（3）在大 $N$ 极限下求解 SYK 模型的红外共形 Schwinger-Dyson 方程 $G(\tau)\Sigma(\tau) \sim -\delta(\tau)$ 与 $\Sigma(\tau) = J^2 G(\tau)^3$，得出标度维数 $\Delta = 1/4$ 与零温残余熵非零的特征。
- **L4 判据**：理解 2D 费米面耦合临界玻色子在大 $N$ 展开（Sung-Sik Lee 发现 1/N 展开失效的平面图堆积问题）中的技术难点及空间随机 Yukawa 耦合如何成为可控且给出真实 $T$-线性输运的普适理论；熟悉 DQCP 中 2+1D 对偶网（$\text{NCCP}^1 \leftrightarrow N_f=2\text{ QED}_3$）与数值上复共形不动点（Complex CFT / Walking）的最新争论。

#### 常见“伪懂陷阱”
1. **把单粒子自能 $\text{Im}\Sigma(\omega) \propto |\omega|$ 直接等价于直流电阻率 $\rho(T) \propto T$**：电阻率取决于动量弛豫而非单粒子散射率；若无 Umklapp 或无序破坏平移不变性，电子与临界玻色子之间的拖曳（Boson drag）会使总动量守恒、直流电导发散（$T$-线性电阻要求同时考虑顶点修正与动量耗散机制）。
2. **误以为在 $d=2$ 时 Hertz-Millis 有效作用量是严格可控的局域场论**：积分掉无能隙费米面（无限多低能模式）会产生奇异的四次及更高阶非局域顶点，直接破坏 Wilsonian 局域有效场论假设，必须把费米面片（Patch theory）与临界玻色子保留在同一低能场论中联合重整化。
3. **把 SYK 模型的最大混沌性与真实材料中的奇异金属直接划等号**：0+1D SYK 模型没有空间输运且存在零温广延残余熵；用于真实二维奇异金属的是基于随机 Yukawa 耦合的 2+1D 推广模型（克服了残余熵并自然给出 $T$-线性电阻与普朗克耗散）。

#### 经典教材与综述锚点
- Sachdev, *Quantum Phase Transitions*
- Sachdev, *Quantum Phases of Matter*
- Senthil et al., *Deconfined Quantum Critical Points*, Science (2004)
- Lee, *Recent Developments in Non-Fermi Liquid Theory*, Annual Review of Condensed Matter Physics (2018)
- Chowdhury, Georges, Parcollet & Sachdev, *Sachdev-Ye-Kitaev models and beyond: Window into non-Fermi liquids*, Reviews of Modern Physics (2022)
