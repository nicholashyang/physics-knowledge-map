---
module: "TH5"
domain: "04_HEP_TH_Formal"
title: SymTFT、缺陷共形场论与代数 QFT 前沿
node_count: 7
core_count: 1
branch_count: 6
interface_count: 0
tags:
  - hep-th
  - symtft
  - bcft
  - rg-flow
  - aqft
  - localization
  - calabi-yau
  - duality-web
---

# TH5 · SymTFT、缺陷共形场论与代数 QFT 前沿（SymTFT, Defects & Algebraic QFT Frontiers）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块把高能形式理论从传统的局域算符微扰与常规群论拉向当代结构场论的五大支点：**以对称拓扑场论（SymTFT）统一广义对称性与跨维度反常、以边界/缺陷 CFT 刻画非局域延展探针、以 RG 单调性定理（$c/F/a$-定理）锁定有效自由度的不可逆演化、以 von Neumann 代数与超对称局域化提供超越微扰的非微扰严格解，并以费曼积分 Calabi-Yau 几何、正几何及 2+1D 对偶网打通振幅、宇宙学与强关联凝聚态**。

---

## 模块内部依赖图

```mermaid
flowchart LR
    TH5_1["TH5.1 SymTFT 与广义规范化"]
    TH5_2["TH5.2 缺陷与边界共形场论"]
    TH5_3["TH5.3 RG 单调性定理与共形流形"]
    TH5_4["TH5.4 代数 QFT 与引力交叉"]
    TH5_5["TH5.5 局域化与精确配分函数"]
    TH5_6["TH5.6 Calabi-Yau 积分与正几何"]
    TH5_7["TH5.7 QFT 与凝聚态对偶网"]

    TH5_1 --> TH5_2
    TH5_1 --> TH5_7
    TH5_3 --> TH5_2
    TH5_3 --> TH5_5
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **TH5.1** | 对称拓扑场论（SymTFT / 夹心构造）与广义规范化 | `[分支拓展]` | `F2.4`, `F5.3`, `TH1.3`, `TH1.4`, `TH1.7` | `TH5.2`, `TH5.7` | 待测 | L2 |
| **TH5.2** | 缺陷与边界共形场论（BCFT/DCFT） | `[分支拓展]` | `F4.3`, `F5.2`, `TH2.1`, `TH2.2`, `TH2.3`, `TH5.1`, `TH5.3` | — | 待测 | L2 |
| **TH5.3** | 重整化群单调性定理与共形流形 | `[核心必通]` | `F1.4`, `F3.5`, `F5.3`, `TH1.3`, `TH2.1`, `TH2.2` | `TH5.2`, `TH5.5`, `TH6.6` | 待测 | L3 |
| **TH5.4** | 代数 QFT 与引力的交叉（Crossed Product 与代数跃迁） | `[分支拓展]` | `F3.6`, `F4.5`, `F5.1`, `TH2.1`, `TH3.7`, `QP1.1`, `QP1.2` | `TH6.1`, `TH6.3`, `TH6.6` | 待测 | L2 |
| **TH5.5** | 局域化与精确配分函数（Pestun 局域化与 SCI） | `[分支拓展]` | `F2.5`, `F5.4`, `TH2.4`, `TH2.5`, `TH3.4`, `TH5.3` | `TH6.7` | 待测 | L2 |
| **TH5.6** | 散射振幅的卡拉比-丘几何与正几何前沿 | `[分支拓展]` | `F1.2`, `F2.6`, `QCD2.4`, `TH4.1`, `TH4.2` | `TH6.1` | 待测 | L2 |
| **TH5.7** | 量子场论与凝聚态对偶网（2+1D 对偶网与 3D 镜像对称） | `[分支拓展]` | `TH1.4`, `TH1.5`, `TH1.7`, `TH5.1`, `CM2.3`, `CM2.5`, `CM2.7` | — | 待测 | L2 |

---

## 节点详细档案

### TH5.1 对称拓扑场论（SymTFT / 夹心构造）与广义规范化
- **分层**：`[分支拓展]` | **前置依赖**：`F2.4`, `F5.3`, `TH1.3`, `TH1.4`, `TH1.7` | **解锁下游**：`TH5.2`, `TH5.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **夹心构造（Sandwich Construction）**：将任意 $d$-维具有有限对称性（可逆或非可逆）的量子场论 $\mathcal{T}$ 沿一根有限区间维数展开为 $(d+1)$-维拓扑体理论（SymTFT，如 Dijkgraaf-Witten / $BF$ 规范理论）夹在两块边界之间——一侧为承载全部动力学自由度的非拓扑**物理边界（Physical Boundary）**，另一侧为纯粹拓扑的**对称边界（Symmetry / Topological Boundary $\mathcal{B}_{\text{sym}}$）**
- **对称性范畴化（Categorical Symmetries）**：$d$-维拓扑对称算符与带电/扭曲扇区（Twisted sectors）的融合（Fusion）、编织（Braiding）与 $F$-符号（Associator）统一编码在 $(d+1)$-维 SymTFT 体拓扑缺陷的 Drinfeld 中心 $\mathcal{Z}(\mathcal{C})$ 中；离散规范化（Gauging）、半规范化（Half-space gauging）及 Kramers-Wannier 自对偶统统化简为对称边界 $\mathcal{B}_{\text{sym}}$ 上拉格朗日代数（Lagrangian Algebra）的切换
- **跨维度反常统一与 SymTFT 分类**：有限群/高形式对称性的 't Hooft 反常（包括混合反常与非可逆对称性障碍）表现为 SymTFT 体作用量中的拓扑扭曲项（如上同调类 $\omega \in H^{d+1}(BG, U(1))$），而“理论是否允许对称性保持的唯一有能隙真空（SPT 存在性）”等价于体 SymTFT 是否存在无反常的能隙/磁单极凝聚边界（Fiber Functor 存在性）
- **广义电荷（Generalized Charges）与 Club Sandwich**：用 SymTFT 体线/面算符端点刻画带电局域算符、扭曲算符及延展缺陷算符的多重态结构；通过 Club Sandwich（折叠界面）处理非拓扑对偶界面与连续对称性的拓扑全息（如 $U(1)$ 连续对称性的无限维 SymTFT / SymTh）

#### 硬核自检判据
- **L2 判据**：能用夹心图景说明为什么两个看似不同的 $d$-维 QFT（例如 2D Ising CFT 与其 $\mathbb{Z}_2$ 规范化理论、或 4D $SU(N)$ 与 $PSU(N)$ 规范理论）共享同一个 $(d+1)$-维 SymTFT，仅区别于拓扑对称边界条件（Dirichlet vs Neumann）；能解释拉格朗日代数在体算符中挑选出“哪些任意子可以在边界凝聚”的物理意义。
- **L3 判据**：针对 2D $\mathbb{Z}_2$ 对称性，显式写出 3D $\mathbb{Z}_2$ 环面码（$BF$ 理论 $S = \frac{2}{2\pi}\int b_1 \cup \delta a_1$）中的四类体线算符 $\{1, e, m, f\}$ 与两类能隙边界条件（$e$-凝聚对应 $\mathcal{T}$，$m$-凝聚对应 $\mathcal{T}/\mathbb{Z}_2$），并通过 $e \leftrightarrow m$ 电磁对偶界面显式构建 2D Ising 临界点处的非可逆 Kramers-Wannier 对偶缺陷 $\mathcal{D}$ 及其融合规则 $\mathcal{D} \times \mathcal{D} = 1 + \eta$。
- **L4 判据**：对带反常的 2D $\mathbb{Z}_2$（3D 双半子模型 Double Semion，$s,\bar{s}$ 自旋 $\pm i$）或 4D 带有混合 0-形式/1-形式反常的理论，从体 SymTFT 扭曲上同调项证明为何没有任何磁单极凝聚边界能让理论拥有对称且非简并的有能隙真空（Anomaly-inflow 阻塞机制），并能判定何种离散规范化将反常转化为非可逆对称性。

#### 常见“伪懂陷阱”
1. **将 SymTFT 与全息 AdS/CFT 混为一谈**：SymTFT 的体空间是**纯拓扑（能隙无穷大、度规无关）**且仅分离了对称结构与动力学，没有涌现引力与全息径向标度流，夹心厚度可以任意缩为零而不改变局域动力学。
2. **以为“存在非可逆对称性”就必定意味着所有带电算符都无法局域化**：实际上同一对称性在某一组边界条件下表现为非可逆对称性（如 Ising 中的 $\mathcal{D}$ 线），在切换对称边界后可能等价于普通的群对称性加上特定反常（只要同属一个 Morita 等价类 / 同一 SymTFT 的不同边界）；真正的内禀不变量是体 Drinfeld 中心与可实现的带隙相图，而非单个表示下的可逆性。

#### 经典教材与综述锚点
- Shao, *What's Done Cannot Be Undone: TASI Lectures on Non-Invertible Symmetries*
- Freed, Moore, Teleman, *Topological symmetry in quantum field theory*
- Schäfer-Nameki, *ICTP Lectures on (Non-)Invertible Generalized Symmetries*, Phys. Rept. 1063 (2024)
- Gaiotto, Kapustin, Seiberg, Willett, *Generalized Global Symmetries*, JHEP 02 (2015)

---

### TH5.2 缺陷与边界共形场论（BCFT/DCFT）
- **分层**：`[分支拓展]` | **前置依赖**：`F4.3`, `F5.2`, `TH2.1`, `TH2.2`, `TH2.3`, `TH5.1`, `TH5.3` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **对称破缺与边界/缺陷共形群**：$d$-维 CFT 引入余维数 $q = d - p$ 的平坦/球面共形缺陷 $\mathcal{D}_p$ 后，共形对称群 $SO(d+1, 1)$ 破缺为 $SO(p+1, 1) \times SO(q)$；边界情形（BCFT, $p=d-1$）对应 $SO(d,1)$ 残余对称性及垂直方向平移破缺所导致的位移算符（Displacement Operator $D^i$，标度维数严格锁定为 $\Delta_D = p+1$）
- **两点函数、块展开与体-缺陷交叉方程（Bulk-to-Defect Crossing）**：在边界/缺陷存在下，体算符两点函数 $\langle \mathcal{O}_1(x_1)\mathcal{O}_2(x_2) \rangle_{\mathcal{D}}$ 依赖共形交比，既可经由**体 OPE 通道**（包含缺陷期望值 $a_{\mathcal{O}}$）展开，也可经由**缺陷 OPE 通道**（体算符退化为缺陷局域算符 $\hat{\mathcal{O}}$ 之和，由体-缺陷耦合系数 $b_{\mathcal{O}\hat{\mathcal{O}}}$ 控制）展开，二者相等给出 BCFT/DCFT 自举方程
- **2D BCFT 与 Cardy 条件**：反射边界条件将左右手 Virasoro 代数粘合为单一对角 Virasoro 代数（$T(z) = \bar{T}(\bar{z})$），边界态 $|B\rangle$ 满足 Ishibashi 条件 $(L_n - \bar{L}_{-n})|B\rangle = 0$；闭弦通道（柱面振幅 $\langle B_a | q^{L_0+\bar{L}_0-c/12} | B_b \rangle$）与开弦通道（带边界能谱配分函数 $\text{Tr}_{\mathcal{H}_{ab}} \tilde{q}^{L_0-c/24}$）的模变换等价性锁定物理 Cardy 边界态为整数非负线性组合
- **边界与缺陷 RG 流单调性**：2D 边界熵 $g = \langle 0 | B \rangle$（Affleck-Ludwig $g$-定理与 Friedan-Konechny 证明）、2D 表面缺陷在 4D 中的 Weyl 反常系数 $b$ 与 $b$-定理（Jensen-O'Bannon）、线缺陷（Wilson / 't Hooft 线与单极缺陷）的 $g$-定理（Cuomo-Komargodski-Raviv-Moshe）

#### 硬核自检判据
- **L2 判据**：能区分“拓扑缺陷（应力张量连续穿过，$D^i = 0$）”与“一般共形缺陷（位移算符 $D^i \neq 0$）”，并解释为何即使体 CFT 是自由的，仅局域在边界或低维缺陷上的相互作用也能触发非平凡的缺陷 RG 流。
- **L3 判据**：对 2D 临界 Ising 模型（$c=1/2$），手写三个原初场 $\{1, \epsilon, \sigma\}$ 对应的 Ishibashi 态，利用模 $S$-矩阵通过 Cardy 条件显式求解三个基本边界态 $|+\rangle, |-\rangle, |f\rangle$ 及其边界简并度 $g_+ = g_- = 1/\sqrt{2}$ 与 $g_f = 1$，验证自由边界向固定自旋边界流动满足 $g_{\text{UV}} > g_{\text{IR}}$；推导高维 BCFT 中单一体算符一点函数 $\langle \mathcal{O}(x_\perp, \vec{x}) \rangle = a_{\mathcal{O}} / (2x_\perp)^{\Delta_{\mathcal{O}}}$ 仅由垂直距离决定。
- **L4 判据**：能利用 Ward 恒等式证明位移算符 $D^i$ 的两点函数归一化 $C_D$ 与缺陷自由能/纠缠熵曲率修正的精确关系，并在缺陷 CFT 自举中设置带正性的边界通道方程与负定耦合问题（在部分通道中 $b_{\mathcal{O}\hat{\mathcal{O}}}^2$ 与 $a_{\mathcal{O}} \lambda_{\mathcal{O}\mathcal{O}\mathcal{O}'}$ 符号无统一正性）的处理策略。

#### 常见“伪懂陷阱”
1. **认为 BCFT 中体-边交叉方程的体通道系数 $a_{\mathcal{O}} \lambda_{12\mathcal{O}}$ 像普通四点函数那样天然满足正定性**：缺陷通道系数 $b_{1\hat{\mathcal{O}}}^2$ 在反射正性下确实非负（对相同体算符两点函数），但体通道涉及体一点函数系数 $a_{\mathcal{O}}$ 与体 OPE 系数 $\lambda_{12\mathcal{O}}$ 的乘积，符号可正可负，这使得传统基于单纯正性的 SDP 自举不能直接原封不动套用。
2. **误把边界中心荷或“有效维数”当作定义边界自由度的普遍单调量**：在 $d=2$ 时边界自由度由 $g$-因子（而非体 $c$）刻画；在 $d=4$ 的 2D 表面缺陷中由 Weyl 反常系数 $b$（而非 $d_{\text{eff}}$）刻画；而在 $d=3$ 边界（2D 边界）则由球面边界反常 $b$-系数或带边界半球自由能 $\tilde{F}$ 刻画，各自对应精确的几何反常或纠缠量。

#### 经典教材与综述锚点
- Cardy, *Boundary Conformal Field Theory*
- Billò, Gonçalves, Lauria, Meineri, *Defects in Conformal Field Theory*, JHEP 04 (2016)
- Andrei et al., *Boundary and Defect CFT: Open Problems and Applications*, J. Phys. A 53 (2020)
- Friedan & Konechny, *On the Boundary Entropy of One-Dimensional Quantum Systems at Low Temperature*, Phys. Rev. Lett. 93 (2004)

---

### TH5.3 重整化群单调性定理与共形流形
- **分层**：`[核心必通]` | **前置依赖**：`F1.4`, `F3.5`, `F5.3`, `TH1.3`, `TH2.1`, `TH2.2` | **解锁下游**：`TH5.2`, `TH5.5`, `TH6.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- **RG 流不可逆性与自由度计数**：Wilson 积分掉高能模式引起的粗粒化直觉如何严格转化为量子场论定理——存在局域理论空间上的单调递减函数 $C_{\text{UV}} \ge C_{\text{IR}}$（2D **$c$-定理**、3D **$F$-定理**、4D **$a$-定理**），以及各维度中流末端极限的共形对称性增强问题
- **2D Zamolodchikov $c$-定理**：利用二维能动量张量分量 $T, \Theta \equiv T^\mu{}_\mu$ 构造单调函数 $C(r) = 2z^4\langle T(z)T(0)\rangle - 4z^3\bar{z}\langle T(z)\Theta(0)\rangle - 6z^2\bar{z}^2\langle \Theta(z)\Theta(0)\rangle$，借助能量张量守恒与反射正性证明 $\dot{C} = r \partial_r C \le 0$，且仅当 $\Theta = 0$（共形不动点）取等号，$C$ 退化为 Virasoro 中心荷 $c$
- **4D Komargodski-Schwimmer $a$-定理**：利用背景度规共形补偿子（Dilaton $\tau$，即 $g_{\mu\nu} = e^{-2\tau}\hat{g}_{\mu\nu}$）捕获 4D Weyl 反常 $\Delta a$ 与 $\Delta c$ 的 Wess-Zumino 有效作用量；将 $\Delta a$ 映射为低能 2-to-2 无质量 Dilaton 散射振幅 $(\partial\tau)^4$ 系数（$s^2 + t^2 + u^2$ 项），通过光学定理与前向色散关系（正性积分 $\Delta a = \frac{1}{\pi}\int_0^\infty \frac{ds}{s^3}\sigma_{\text{tot}}(s) > 0$）严格证明 $a_{\text{UV}} > a_{\text{IR}}$
- **3D $F$-定理与信息论统一证明（Casini-Huerta）**：3D 无 Weyl 反常，单调量取为欧氏三维球面 $S^3$ 经紫外正则化后的自由能 $F = -\ln |Z_{S^3}|$；Casini-Huerta 利用纠缠熵的强次可加性（SSA）与共形映射（球面纠缠熵等价于 $S^3$ 自由能或双曲空间热熵），对 2D $c$-定理、3D $F$-定理及 4D $a$-定理给出了纯量子信息论/洛伦兹因果性证明
- **标度不变性 vs 共形不变性（Scale vs Conformal Invariance）**：能量张量迹 $T^\mu{}_\mu = \partial_\mu V^\mu$（Virial 流 $V^\mu$）与算符重整化改进条件；为何 2D 幺正标度不变局域理论（有限能隙/两点函数限制下）必共形不变（Polchinski-Zamolodchikov），以及 4D 中的局部微扰与非微扰论证（Luty-Polchinski-Rattazzi 等）与反例边界（如无能动量张量理论、非幺正弹性理论）
- **共形流形（Conformal Manifold）**：由精确边缘算符（Exactly Marginal Operators, $\Delta = d$）张成的耦合常数空间；Zamolodchikov 度规 $G_{ij} = |x|^{2d}\langle \mathcal{O}_i(x)\mathcal{O}_j(0)\rangle$、$a/c/F$ 在共形流形上的常数性，以及 4D $\mathcal{N}=1$ Leigh-Strassler 方法与 $\mathcal{N}=2$ Argyres-Douglas/Gaiotto 空间

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚为什么 4D 证明 $a$-定理不能直接照搬 2D 的 $TT$ 关联函数证明（4D 中不存在一个能把反常系数 $a$ 与两点函数正谱密度直接绑定的两体组合，必须进入四点函数/Dilaton 散射）；能解释为何 4D 中 Weyl 反常 $c$-系数没有单调定理（存在 $c_{\text{IR}} > c_{\text{UV}}$ 的反例，如自由外尔费米子流向自由标量或某些超对称 RG 流）。
- **L3 判据**：合上书完整复现 2D Zamolodchikov $c$-定理的微扰与非微扰证明（写出 $F(r), G(r), H(r)$ 三个关联函数、应用 $\bar{\partial} T + \frac{1}{4}\partial \Theta = 0$ 导出微分方程并由 $\langle \Theta \Theta \rangle \ge 0$ 得出单调性）；对 4D Komargodski-Schwimmer 证明，手写出 4D Weyl 反常的 WZ 作用量中 $a$-反常对应的 $(\partial\tau)^2 \Box\tau$ 与 $(\partial\tau)^4$ 项，并通过 $s$-道前向色散关系验证 $\Delta a > 0$。
- **L4 判据**：能独立使用 Casini-Huerta 的 LorentzBoost/强次可加性不等式（在光锥上构造倾斜与旋转的圆盘集合）导出 2D 纠缠熵函数 $c_{\text{EE}}(R) = R S'(R)$ 的单调性 $c'_{\text{EE}}(R) \le 0$，以及 3D 圆盘纠缠熵 $S(R) = \alpha R - F(R)$ 的三阶导组合 $R S''(R) - S'(R) \le 0$（从而证明 $F_{\text{UV}} > F_{\text{IR}}$）；能用 Leigh-Strassler 论证判定 4D $\mathcal{N}=1$ 规范理论的精确边缘形变维数。

#### 常见“伪懂陷阱”
1. **认为“只要有标度不变性（$\beta_i = 0$）就自动有共形不变性”**：标度不变仅要求 $T^\mu{}_\mu = \partial_\mu V^\mu$，只有当 Virial 流 $V^\mu$ 本身能写成某个对称张量散度 $\partial_\nu L^{\mu\nu}$ 时才能通过改进能量张量使 $T^\mu{}_\mu = 0$；在非幺正理论（如 4D 线性化 Maxwell 在 $d\neq 4$ 维的“伪共形”规范场或某些高导数理论）中存在有标度不变但无共形不变的显式反例。
2. **误以为 $a$-定理中的 $a$ 是“态密度系数”而可以随意通过高温热力学 $F \sim T^4$ 读取**：在 $d=4$，自由能高温系数（Stefan-Boltzmann 常数）与反常系数 $a$ 并不存在普适比例关系（例如自由玻色子与自由费米子的 $a/\text{DOF}_{\text{thermal}}$ 比值不同）；在 $d=2$ 之所以两者统一，是因为 Cardy 公式将高温熵直接锁定于 Virasoro 中心荷 $c$。
3. **混淆 $c$-定理中的中心荷 $c$ 与 $F$-定理中的 $F$ 在紫外处的物理符号与减除**：3D 球面自由能 $F = -\ln |Z_{S^3}|$ 含有 $R^3 \Lambda^3$ 和 $R \Lambda$ 等紫外发散局域抵消项，只有经过局域反项减除后的有限常数部分才是 RG 单调量（且必须保证自由场 $F > 0$）。

#### 经典教材与综述锚点
- Zamolodchikov, *Irreversibility of the Flux of the Renormalization Group in a 2D Field Theory*, JETP Lett. 43 (1986)
- Komargodski & Schwimmer, *On Renormalization Group Flows in Four Dimensions*, JHEP 12 (2011)
- Casini & Huerta, *A Finite Entanglement Entropy and the c-Theorem*, Phys. Lett. B 600 (2004); *On the RG Running of the Entanglement Entropy of a Circle*, Phys. Rev. D 85 (2012)
- Polchinski, *Scale and Conformal Invariance in Quantum Field Theory*, Nucl. Phys. B 303 (1988)

---

### TH5.4 代数 QFT 与引力的交叉（Crossed Product 与代数跃迁）
- **分层**：`[分支拓展]` | **前置依赖**：`F3.6`, `F4.5`, `F5.1`, `TH2.1`, `TH3.7`, `QP1.1`, `QP1.2` | **解锁下游**：`TH6.1`, `TH6.3`, `TH6.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **Haag-Kastler 公理与局域算符代数网**：为时空开区域 $\mathcal{O}$ 分配 von Neumann 算符代数 $\mathcal{A}(\mathcal{O})$，通过局域性（类空间区域代数对易）、Reeh-Schlieder 定理（局域代数作用在真空上稠密生成全希尔伯特空间）与 Bisognano-Wichmann 定理（Rindler 楔区模算符等价于 Lorentz Boost 生成元 $K$）刻画 QFT 内禀纠缠结构
- **von Neumann 因子分类（Type I, II, III）**：
  - **Type I**（普通量子力学、全息边界有限 $N$ 理论）：存在纯态、密度矩阵 $\rho$ 与明确定义的迹 $\text{Tr}$ 及绝对冯·诺依曼熵
  - **Type $\text{III}_1$**（所有局域连续 QFT 因果菱形区域，如 Minkowski Rindler 楔区、大 $N$ 极限下单轨边界代数）：由于紫外纠缠发散，既无密度矩阵也无定义良好的迹，冯·诺依曼熵发散（但**Araki 相对熵** $S(\Psi|\Phi)$ 与模流 $\Delta^{it}$ 仍严格良定义）
  - **Type $\text{II}_\infty$ 与 Type $\text{II}_1$**：存在重整化迹 $\text{Tr}$ 与有限**熵差**（仅相差一个态无关无限常数），其中 Type $\text{II}_1$ 存在最大熵态（迹归一化为 $\text{Tr}(1) = 1$）
- **Tomita-Takesaki 模理论**：给定循环分离矢量 $|\Omega\rangle$（Cyclic & Separating），定义 Tomita 算符 $S_\Omega a |\Omega\rangle = a^\dagger |\Omega\rangle$ 与极分解 $S_\Omega = J \Delta^{1/2}$；模共轭 $J$ 将代数映射为其对易子代数 $J \mathcal{A} J = \mathcal{A}'$，模算符 $\Delta = e^{-K}$ 生成代数内部模自同构流 $\sigma_t(a) = \Delta^{it} a \Delta^{-it}$
- **引力交叉积构造（Witten Crossed Product）与 $\text{Type III}_1 \to \text{Type II}$ 跃迁**：在微扰量子引力（$G_N \to 0$ / $1/N$ 展开）中，必须将体 ADM 哈密顿量 $H_{\text{ADM}}$（或观察者哈密顿量 $H_{\text{obs}}$）以规范不变约束的形式与边界/区域 QFT 代数做**交叉积** $\mathcal{A} \rtimes_\alpha \mathbb{R}$（加入时间平移生成元 $h + X$）；该代数跃迁瞬间消除无穷大真空涨落，使代数从 Type $\text{III}_1$ 降为 Type $\text{II}_\infty$（AdS 永恒黑洞，CLPW/Witten）或 Type $\text{II}_1$（dS 静态片观察者代数，CLPW），其代数冯·诺依曼熵在半经典极限下**精确重现广义熵 $S_{\text{gen}} = \frac{A}{4G_N} + S_{\text{bulk}} + \text{const}$**

#### 硬核自检判据
- **L2 判据**：能讲清楚为什么普通局域量子场论在空间子区域上根本不存在合法的“约化密度矩阵 $\rho_A$”（因为区域代数属于 Type $\text{III}_1$），以及为何一旦开启 $O(G_N)$ 引力涨落（通过 Crossed Product 把视界时间平移能量/面积算符并入可观测量代数），原本发散的冯·诺依曼熵就神奇地正则化为定义良好的广义熵（仅差全局加性常数）。
- **L3 判据**：合上书推导 Tomita-Takesaki 基本性质 $S_\Omega^2 = 1, J^2 = 1, J\Delta J = \Delta^{-1}$；在自由 Rindler 楔区中验证 Bisognano-Wichmann 定理 $\Delta = e^{-2\pi K_{\text{boost}}}$；写出单边永恒黑洞（TFD 态，视界外 Type $\text{III}_1$ 代数 $\mathcal{A}_R$）与外加边界时间平移生成元 $H_R - H_L$ 构造交叉积代数 $\mathcal{A}_R \rtimes \mathbb{R}$ 的显式生成元 $\{e^{i h t} a e^{-i h t}, \, h + X\}$，验证非平凡中心被消除并显式写出半经典态 $\widehat{\Phi}$ 的密度矩阵与代数熵如何还原广义熵 $S_{\text{gen}}$。
- **L4 判据**：能从 Araki 相对熵的单调性出发严格阐述为什么 $S_{\text{rel}}(\rho | \sigma)$ 在 QFT 连续极限下严格有限，并能对比有限因果菱形（Subregion Crossed Product / Dressed Observables）中引入边缘引力模式与观察者时钟后代数从 Type $\text{III}_1$ 跃迁为 Type $\text{II}$ 的条件与界限。

#### 常见“伪懂陷阱”
1. **认为“把量子场论放到格点上就解决了 Type $\text{III}_1$ 问题，Crossed Product 只是数学游戏”**：格点截断破坏了局域洛伦兹对称性与连续统紫外标度，使熵变成依赖于格距 $a$ 的非普适发散量 $A/a^{d-2}$；Crossed Product 揭示的是在**连续统**半经典极限下，引力的微分同胚约束（时间重参数化/面积涨落）本身充当了自然且普适的调节器，直接解释了为什么引力广义熵中的面积项与体量子修正相加后 UV 有限。
2. **混淆“模哈密顿量 $K = -\ln\Delta$”与“单侧物理哈密顿量”**：仅当区域为 Rindler 楔区且态为真空（或共形映射到球面的 CFT 真空态）时，模流才是局域几何流（Boost）；对一般时空区域或一般激发态，模哈密顿量 $K$ 高度非局域且状态依赖。

#### 经典教材与综述锚点
- Witten, *APS Medal for Exceptional Achievement in Research: Invited article on entanglement properties of quantum field theory*, Rev. Mod. Phys. 90 (2018)
- Witten, *Gravity and the Crossed Product*, JHEP 10 (2022)
- Chandrasekaran, Longo, Penington, Witten, *An Algebra of Observables for de Sitter Space*, JHEP 02 (2023)
- Haag, *Local Quantum Physics: Fields, Particles, Algebras*

---

### TH5.5 局域化与精确配分函数（Pestun 局域化与 SCI）
- **分层**：`[分支拓展]` | **前置依赖**：`F2.5`, `F5.4`, `TH2.4`, `TH2.5`, `TH3.4`, `TH5.3` | **解锁下游**：`TH6.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **超对称局域化（Supersymmetric Localization）原理**：在紧致流形（如 $S^4, S^3, S^1 \times S^3$）上保持至少一个费米型超对称荷 $Q$（$Q^2 = B$，其中 $B$ 为紧致等距群或 $R$-对称生成元）；向作用量添加 $Q$-恰当变形项 $S \to S + t Q V$（满足 $Q^2 V = 0$ 且玻色部分半正定），在 $t \to \infty$ 极限下配分函数与 BPS 算符期望值严格局域到 $QV = 0$ 的**BPS 鞍点流形**上，且仅保留精准单圈超行列式（One-loop Superdeterminant）
- **Pestun 4D $\mathcal{N}=2$ $S^4$ 局域化**：$S^4$ 上 $\mathcal{N}=2$ 规范理论的无限维路径积分精确约化为有限维厄米矩阵模型（包含单圈 Nekrasov 因子与南北极瞬子配分函数 $|Z_{\text{inst}}|^2$）；严格计算 1/2-BPS 圆形 Wilson 圈期望值 $\langle W \rangle$，并在大 $N$ 强耦合极限复现 $\text{AdS}_5 \times S^5$ 弦论面积 $\sim e^{\sqrt{\lambda}}$（精确检验 AdS/CFT 非微扰全息字典）
- **3D $S^3$ 局域化与 $F$-最大化（$F$-Maximization）**：Kapustin-Willett-Yaakov 将 3D $\mathcal{N}\ge 2$ Chern-Simons-物质理论的 $S^3$ 配分函数化为有限维矩阵积分；结合 `TH5.3` 3D $F$-定理，红外超共形 $R$-荷由对试验 $R$-荷 $\Delta$ 极大化自由能 $F(\Delta) = -\ln |Z_{S^3}(\Delta)|$ 精确锁定（类似 4D $a$-最大化），并由此严格验证 ABJM 理论自由能的 $N^{3/2}$ 标度（$\text{AdS}_4 \times S^7$ M2-膜特征标度）
- **超共形指标（Superconformal Index, SCI）与黑洞微观态计数**：$S^1 \times S^{d-1}$ 上带复化化学势（Fugacities）的超对称指标 $\mathcal{I} = \text{Tr}_{\mathcal{H}} [(-1)^F e^{-\beta \{Q, Q^\dagger\}} \dots]$ 对耦合常数连续形变不变；突破早期“复化学势对消误判”（实化学势下 $(-1)^F$ 抵消给出 $O(1)$，但在复化学势鞍点下展现 $O(N^2)$ 解除禁闭增长），成功在 $\mathcal{N}=4$ SYM 与 ABJM 中精确匹配 5D/4D 超对称 BPS 黑洞的 Bekenstein-Hawking 熵（Cabo-Bizet–Cassani–Martelli–Murthy / Benini–Hristov–Zaffaroni）

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚为什么 $Q$-恰当变形 $t QV$ 在无限维路径积分里不会改变 $Q$-闭观测量的期望值（除非变形改变了场空间无穷远边界渐近行为或引入反常），以及为什么早期人们直接把实化学势代入 4D $\mathcal{N}=4$ SYM 超共形指标没看到黑洞 $N^2$ 熵，而引入复化角动量/电荷化学势后却能精确复现黑洞熵。
- **L3 判据**：合上书用有限维超对称积分模型证明局域化原理（Duistermaat-Heckman 定理原型：$\frac{d}{dt}\int e^{-S - t Q V} = 0$）；对 4D $\mathcal{N}=4$ $SU(N)$ SYM 在 $S^4$ 上（单圈因子与瞬子因子均为 1）写出高斯矩阵模型 $Z_{S^4} = \int da\, \Delta(a)^2 e^{-\frac{8\pi^2}{g_{\text{YM}}^2}\text{Tr}(a^2)}$，利用 Wigner 半圆律求大 $N$ 本征值分布并算出圆形 1/2-BPS Wilson 圈期望值 $\langle W \rangle = \frac{2}{\sqrt{\lambda}}I_1(\sqrt{\lambda}) \sim e^{\sqrt{\lambda}}$；用 ABJM 矩阵模型重现 $F \sim N^{3/2}$ 标度动机。
- **L4 判据**：能读懂并操作 4D $\mathcal{N}=1$ 超共形指标的椭圆伽马函数 $\Gamma(z; p, q)$ 积分表示，识别 Bethe Ansatz 求解或 Cardy-like 高温/小角速度复鞍点极限下的大 $N$ 渐近展开，以提取对应 AdS 黑洞的微观自由能与领头对数修正 $\ln N$。

#### 常见“伪懂陷阱”
1. **认为“局域化不需要考虑拓扑扇区或零模，只要令 $QV=0$ 就算完”**：局域化方程 $QV=0$ 的解空间往往包含连续模空间（库仑分支参数 $a$）以及点状瞬子/磁单极构型（如 $S^4$ 南北极处的 Nekrasov 瞬子），漏掉点状奇异解会丢失全部非微扰瞬子贡献。
2. **误以为“超共形指标对耦合常数完全独立，因此永远看不到强耦合相变或黑洞态”**：指标确实不依赖边际耦合常数 $g_{\text{YM}}$，因此零耦合算出的指标与强耦合完全相等；难点不在于指标本身失效，而在于**大 $N$ 鞍点极限**与复化化学势平面上的相结构（禁闭 vs 解禁闭鞍点），只有取正确复化学势才能阻止玻色/费米态之间的精细 $(-1)^F$ 抵消。

#### 经典教材与综述锚点
- Pestun, *Localization of gauge theory on a four-sphere and supersymmetric Wilson loops*, Commun. Math. Phys. 313 (2012)
- Pestun et al., *Localization techniques in quantum field theories*, J. Phys. A 50 (2017)
- Kapustin, Willett, Yaakov, *Exact Results for Wilson Loops in Superconformal Chern-Simons Theories with Matter*, JHEP 03 (2010)
- Cabo-Bizet, Cassani, Martelli, Murthy, *Microscopic origin of the Bekenstein-Hawking entropy of supersymmetric $\text{AdS}_5$ black holes*, JHEP 10 (2019)

---

### TH5.6 散射振幅的卡拉比-丘几何与正几何前沿
- **分层**：`[分支拓展]` | **前置依赖**：`F1.2`, `F2.6`, `QCD2.4`, `TH4.1`, `TH4.2` | **解锁下游**：`TH6.1`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **超越多重对数函数（Beyond MPLs）的费曼积分**：一圈及许多无质量多圈积分可由广义多重对数（GPLs / Chen 迭代积分）描述，但自两圈有质量日出图（Sunrise）、十点 $\mathcal{N}=4$ NMHV 双盒图及双黑洞 3PM/4PM 积分起，出现**椭圆曲线（Elliptic Curve）与高维卡拉比-丘（Calabi-Yau $l$-fold）周期积分**
- **Picard-Fuchs 微分方程、周期（Periods）与 Griffiths 横截性**：通过最大割（Maximal Cut / Baikov 表示）识别费曼积分关联的代数簇几何（如 $K3$ 曲面、$\text{CY}_3$）；积分主函数满足由 Picard-Fuchs 算子控制的微分方程，其解由镜像对称周期与全纯 Yukawa 耦合组织，实现非微扰/解析数值高速求值与渐近展开（联系 $\varepsilon$-分解标准型 Canonical Form 的广义扩展）
- **宇宙学多胞体（Cosmological Polytopes）与边界波函数**：将平直空间微扰振幅（`TH4.2`）推广至 FRW / de Sitter 时空的平等时宇宙学波函数系数 $\Psi_n$；每个费曼图对应一个正宇宙学多胞体 $\mathcal{P}_G$，波函数的全纯结构由 $\mathcal{P}_G$ 的正规形式（Canonical Form）决定，多胞体面结构一一对应能量极点（总能量极点 $E_{\text{tot}} \to 0$ 还原平直散射振幅，部分能量极点给出因子化/宇宙学光学定理 Cosmological Cutting Rules）
- **Surfaceology（曲面论与全圈振幅计数问题）**：Arkani-Hamed 等人将微扰彩色标量（$\text{Tr}\,\phi^3$）及 Yang-Mills/NLSM（经由 $\delta$-变形与运动学移位）的全圈积分与全树图振幅重写为带边界二维曲面（Marked Surfaces）上的组合计数问题——曲面上弦线（Curves）的交叉结构与热带化（Tropicalization / $u$-variables）自然生成满足局域性与幺正性的全圈“微扰被积函数”（无需费曼图展开，直接以几何 $c$-向量/扇形组合出全圈表达式）

#### 硬核自检判据
- **L2 判据**：能讲清楚为什么两圈等质量 Sunrise 图无法用多重对数函数（GPLs）写出解析解（最大割对应一条非零亏格椭圆曲线的周期积分），以及如何从宇宙学多胞体的不同面读出“平直散射振幅极限（总能量极点留数）”与“子图因子化”。
- **L3 判据**：在 Baikov 参数化或 Feynman 参数化下，对 2D 两圈等质量 Sunrise 积分计算最大割，显式得到椭圆曲线的模积分形式 $\int \frac{dx}{\sqrt{P_4(x)}}$ 并导出二阶 Picard-Fuchs 方程；对简单的两顶点/三顶点链图，手动构造对应的宇宙学多胞体（由不等式组 $x_v + \sum y_e \ge 0$ 等定义）并由其顶点/面几何直接算出带总能量极点与部分能量极点的宇宙学波函数系数 $\Psi$。
- **L4 判据**：能追踪如何利用 Twisted Cohomology（扭曲上同调与交截数 Intersection Numbers）或 Frobenius 方法构建 Calabi-Yau 费曼积分的 $\varepsilon$-因子化正则基，并在 Surfaceology 框架下用曲面三角剖分的 $u$-坐标（$u_C + \prod_{C'} u_{C'}^{\#(C, C')} = 1$）写出一圈彩色标量振幅的统一积分测度与被积函数。

#### 常见“伪懂陷阱”
1. **认为“费曼图上只要有内部圈就一定出现椭圆或 Calabi-Yau 函数”**：是否出现高亏格/Calabi-Yau 几何取决于运动学尺度与质量分布是否破坏了最大割能被有理化（Rationalizable）的条件——例如 4D 无质量 $n \le 7$ 点一圈和大量低点无质量两圈振幅依然完全停留在多重对数函数（亏格 0）中。
2. **混淆“宇宙学多胞体”与“Amplituhedron”的投影空间**：Amplituhedron 描述的是平直时空在壳散射振幅（依赖动量守恒 $\sum p_i = 0$），总能量极点并不直接位于其内部，而是隐藏在宇宙学波函数 $\Psi_n$ 的正几何多胞体面中（因为宇宙学没有时间平移不变性，能量不守恒，$E_{\text{tot}}$ 成为独立的几何极点方向）。

#### 经典教材与综述锚点
- Bonisch, Duhr, Fischbach, Klemm, Nega, *Feynman Integrals in Dimensional Regularization and Extensions of Calabi-Yau Motives*, JHEP 09 (2022)
- Bourjaily, McLeod, Spradlin, von Hippel, Vergu, *Elliptic Double-Box Integrals: Massless Scattering Amplitudes beyond Polylogarithms*, Phys. Rev. Lett. 120 (2018)
- Arkani-Hamed, Benincasa, Postnikov, *Cosmological Polytopes and the Wavefunction of the Universe*
- Arkani-Hamed, Frost, Plamondon, Salvatori, Thomas, *All Loop Scattering as a Counting Problem*

---

### TH5.7 量子场论与凝聚态对偶网（2+1D 对偶网与 3D 镜像对称）
- **分层**：`[分支拓展]` | **前置依赖**：`TH1.4`, `TH1.5`, `TH1.7`, `TH5.1`, `CM2.3`, `CM2.5`, `CM2.7` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **2+1D 经典粒子-涡旋对偶（Boson-Boson / Peskin-Dasgupta-Halperin Duality）**：$2+1$ 维复标量场（XY / Wilson-Fisher $O(2)$ 模型）与耦合到动态 $U(1)$ 规范场的复标量场（Abelian Higgs 模型）之间的红外对偶；全局 $U(1)$ 粒子流 $j_\mu$ 映射为对偶规范理论的拓扑磁通流 $\frac{1}{2\pi}\epsilon_{\mu\nu\rho}\partial^\nu a^\rho$，经典涡旋拓扑激发映射为对偶基本标量粒子
- **2+1D 费米子-玻色子对偶网（3D Bosonization & Web of Dualities）**：以**单一无质量 Dirac 费米子 + 半整数 level Chern-Simons 项（$\psi \leftrightarrow \phi + U(1)_1$）**为“种子对偶”，通过规范化背景流 $A$ 与添加背景 Chern-Simons 反项（即 $SL(2,\mathbb{Z})$ 作用，对应 `TH5.1` 拓扑边界操作），像雪球一样系统推导出整张红外对偶网：
  - **Son 粒子-半子/复合材料费米子对偶（半满朗道能级 $\nu=1/2$）**
  - **费米子-费米子对偶（QED$_3$ with $N_f=1$ $\leftrightarrow$ 自由 Dirac 费米子，或与 $N_f=2$ QED$_3$ / 易平面 NCCP$^1$ 临界点的 $SO(4)/SO(5)$ 涌现对称性）**
  - **凝聚态应用**：拓扑绝缘体表面态的强关联有能隙对称表面态（T-Pfaffian）、解禁闭量子临界点（DQCP，`CM2.7`）的多重对偶等价描述
- **3D $\mathcal{N}=4$ 超对称镜像对称（3D Mirror Symmetry）**：Intriligator-Seiberg 提出的红外对偶：交换一对理论的库仑分支（Coulomb Branch，由磁单极算符 Monopole Operators 与规范标量参数化）与希格斯分支（Higgs Branch，超对称 Kähler/Hyperkähler 商空间），并交换质量形变与 Fayet-Iliopoulos（FI）参数以及全局味对称性与拓扑对称性；与箭图规范理论（Quiver Gauge Theories）及 D3-D5-NS5 膜系（Hanany-Witten 构造，S-对偶）之间的几何同构
- **时间反演反常与 $\text{Pin}^\pm$ 规范一致性**：2+1D 单一 Dirac 费米子在半整数 CS level（如 $U(1)_{-1/2}$）下不能简单裸写成 $\frac{1}{2}\int A dA$，必须通过三维流形边界上的 $\eta$-不变量（APS 指标定理）与体 3+1D SPT（拓扑绝缘体体相）严格定义，对偶网每一步都必须精确匹配时间反演/宇称反常（Parity Anomaly）与自旋结构依赖（Spin vs $\text{Spin}^c$）

#### 硬核自检判据
- **L2 判据**：能用一句话讲清楚为什么 2+1D 中“单一无质量 Dirac 费米子”和“耦合到一个带 Chern-Simons 项的 $U(1)$ 规范场的 Wilson-Fisher 玻色子”可以在红外描述完全相同的物理（通过磁通附加 Flux Attachment 把玻色子变成费米子），以及为什么在 3D 镜像对称下，一侧受量子修正（单圈和瞬子/磁单极效应）极大的库仑分支恰好对应另一侧经典精确受保护的希格斯分支。
- **L3 判据**：合上书从种子对偶（带有规范化的背景 $\text{Spin}^c$ 联络 $A$）出发，通过对 $A$ 路径积分（推广为动态规范场 $a$）并加上相应的 $BF$ 耦合，显式推导出经典的 **玻色子-玻色子粒子涡旋对偶** 与 **费米子-费米子 $N_f=1$ QED$_3$ 对偶**，并验证两侧在质量形变 $m > 0$ 与 $m < 0$ 时的有能隙拓扑相（包括后台拓扑 CS 接触项与局域简并度）完全一致；验证 3D $\mathcal{N}=4$ SQED（$N_f=1$ 超多重态）与自由扭曲超多重态（Twisted Hypermultiplet）的镜像等价。
- **L4 判据**：能在自旋流形上写出带有 APS $\eta$-不变量的精确拉格朗日量（严格处理半整数 CS level 的反常流入），检验对偶网推导每一步中的全局反常匹配（如 $\mathbb{Z}_2^T$ 与 $\text{Spin}^c$ 反常）；能使用 Hanany-Witten 膜构造（D3 膜悬于 NS5 与 D5 膜之间）通过型 IIB 弦论 S-对偶（交换 NS5 $\leftrightarrow$ D5）直接读出任意线性箭图 3D $\mathcal{N}=4$ 理论的镜像对偶箭图并核对两侧模空间维度。

#### 常见“伪懂陷阱”
1. **认为“2+1D 玻色化对偶在紫外就是精确算符等价”**：除了少数超对称理论（如某些 ABJ/3D 镜像对偶在 $\mathcal{N}=4$ 受保护扇区精确成立），一般的 2+1D 费米子-玻色子对偶网只是**红外不动点（IR Universality Class）等价**——两边有不同的紫外自由度，只有在流动到红外共形临界点（或有能隙拓扑相）时才匹配。
2. **随手写出半整数 Chern-Simons 项 $\frac{1}{2} \frac{1}{4\pi} \int a \, da$ 而忽略规范不变性**：半整数 level 的 $U(1)$ Chern-Simons 项在大规范变换下不是规范不变的（差半个整数乘 $2\pi$），它在物理上必须和**一个 Dirac 费米子的行列式相位（即 $-\frac{\pi}{2}\eta(D_a)$）**成对出现才整体规范不变，缺一不可。

#### 经典教材与综述锚点
- Seiberg, Senthil, Wang, Witten, *A Duality Web in 2+1 Dimensions and Condensed Matter Physics*, Annals Phys. 374 (2016)
- Karch & Tong, *Particle-Vortex Duality from 3D Bosonization*, Phys. Rev. X 6 (2016)
- Intriligator & Seiberg, *Mirror Symmetry in Three Dimensional Gauge Theories*, Phys. Lett. B 387 (1996)
- Senthil, Son, Wang, Xu, *Duality between $(2+1)d$ quantum critical points*, Phys. Rept. 827 (2019)
