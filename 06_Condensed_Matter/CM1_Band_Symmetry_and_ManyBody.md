---
module: "CM1"
domain: "06_Condensed_Matter"
title: 能带、对称性与量子多体基础
node_count: 7
core_count: 5
branch_count: 2
interface_count: 0
tags:
  - condensed-matter
  - cmt
  - many-body
  - band-theory
---

# CM1 · 能带、对称性与量子多体基础（Band Theory, Symmetry & Many-Body Foundations）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构成整个 **凝聚态理论（Condensed Matter Theory, CMT）** 体系的微观语言与量子多体骨架，涵盖从单粒子布洛赫能带、线性响应与费米液体，到超导、量子磁性、一维玻色化与无序局域化的核心范式。此处若存在「伪懂」（如混淆正则动量与晶体准动量、把 Kubo 公式中 $q\to 0$ 与 $\omega\to 0$ 极限次序颠倒、误以为 Meissner 效应只需零电阻即可导出、或将 1D 相互作用体系强行套用准粒子图像），会在后续拓扑物态（`CM2`）与非平衡/数值多体（`CM3`）中引发系统性概念塌方。

---

## 模块内部依赖图

```mermaid
flowchart LR
    CM1_1["CM1.1 晶体对称性与能带理论"]
    CM1_2["CM1.2 二次量子化与线性响应"]
    CM1_3["CM1.3 费米液体与多体格林函数"]
    CM1_4["CM1.4 常规与非常规超导理论"]
    CM1_5["CM1.5 量子磁性与强关联电子"]
    CM1_6["CM1.6 玻色化与一维 Luttinger 液体"]
    CM1_7["CM1.7 无序系统与安德森局域化"]

    CM1_1 --> CM1_2
    CM1_1 --> CM1_5
    CM1_1 --> CM1_7
    CM1_2 --> CM1_3
    CM1_2 --> CM1_5
    CM1_2 --> CM1_7
    CM1_3 --> CM1_4
    CM1_3 --> CM1_5
    CM1_3 --> CM1_6
    CM1_3 --> CM1_7
    CM1_5 --> CM1_4
    CM1_5 --> CM1_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **CM1.1** | 晶体对称性、能带理论与半经典动力学 | `[核心必通]` | `F1.1`, `F6.1`, `F7.4`, `F7.7`, `F8.2`, `F9.5`, `CM6.1`, `CM6.4`, `QP7.1`, `QP7.3` | `CM1.2`, `CM1.5`, `CM1.7`, `CM2.1`, `CM2.2`, `CM2.6`, `CM3.6`, `CM3.7`, `CM4.3`, `CM5.2`, `CM5.3` | 待测 | L3 |
| **CM1.2** | 二次量子化、元激发与线性响应理论 | `[核心必通]` | `F1.2`, `F4.2`, `F6.6`, `F8.3`, `F9.4`, `CM1.1`, `CM6.2`, `CM6.3`, `QP6.7` | `CM1.3`, `CM1.5`, `CM1.7`, `CM2.1`, `CM3.1`, `CM3.3`, `CM3.7`, `CM5.2` | 待测 | L3 |
| **CM1.3** | 费米液体理论与微扰多体格林函数 | `[核心必通]` | `F1.2`, `F1.4`, `F9.5`, `CM1.2`, `CM6.3` | `CM1.4`, `CM1.5`, `CM1.6`, `CM1.7`, `CM2.7`, `CM3.6`, `CM3.7`, `CM5.3` | 待测 | L3 |
| **CM1.4** | 常规与非常规超导理论 | `[核心必通]` | `F1.3`, `F9.5`, `CM1.3`, `CM1.5`, `CM6.2` | `QCD7.3`, `CM2.2`, `CM2.4`, `CM2.6`, `CM3.1`, `CM3.3`, `CM4.4`, `CM5.1` | 待测 | L3 |
| **CM1.5** | 量子磁性、自旋模型与强关联电子 | `[核心必通]` | `F4.3`, `F9.6`, `CM1.1`, `CM1.2`, `CM1.3`, `CM6.6` | `CM1.4`, `CM1.6`, `CM2.4`, `CM2.6`, `CM2.7`, `CM3.5`, `CM3.6`, `CM4.3`, `CM4.4`, `CM5.4`, `QP5.1` | 待测 | L3 |
| **CM1.6** | 玻色化、Luttinger 液体与一维多体物理 | `[分支拓展]` | `F4.4`, `F4.7`, `F10.3`, `CM1.3`, `CM1.5` | `CM2.3`, `CM2.7`, `CM3.1`, `CM3.5`, `QP5.3` | 待测 | L2 |
| **CM1.7** | 无序系统、安德森局域化与介观输运 | `[分支拓展]` | `F1.4`, `CM1.1`, `CM1.2`, `CM1.3`, `CM6.7` | `CM2.1`, `CM2.2`, `CM3.2`, `CM5.1`, `CM5.3`, `CM5.4` | 待测 | L2 |

---

## 节点详细档案

### CM1.1 晶体对称性、能带理论与半经典动力学
- **分层**：`[核心必通]` | **前置依赖**：`F1.1`, `F6.1`, `F7.4`, `F7.7`, `F8.2`, `F9.5`, `CM6.1`, `CM6.4`, `QP7.1`, `QP7.3` | **解锁下游**：`CM1.2`, `CM1.5`, `CM1.7`, `CM2.1`, `CM2.2`, `CM2.6`, `CM3.6`, `CM3.7`, `CM4.3`, `CM5.2`, `CM5.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Bravais 晶格、倒格矢与第一布里渊区（First Brillouin Zone）；Bloch 定理 $\psi_{n\mathbf{k}}(\mathbf{r}) = e^{i\mathbf{k}\cdot\mathbf{r}} u_{n\mathbf{k}}(\mathbf{r})$ 及周期性规范（Periodic gauge）与规范自由度
- 点群、230 种空间群（点式 Symmorphic vs 非点式 Nonsymmorphic 的螺旋轴/滑移面）与 1651 种磁空间群（Shubnikov 群）；小群（Little group）表示、Kramers 简并与对称性保护的能带黏连（Band sticking）
- 紧束缚近似（Tight-Binding, Slater-Koster 参数化）、$\mathbf{k}\cdot\mathbf{p}$ 微扰论（含自旋轨道耦合 SOC）与 Wannier 函数构造（指数局域化条件与最大局域化 Wannier 函数 MLWF）
- 半经典波包动力学：群速度 $\mathbf{v}_n(\mathbf{k}) = \frac{1}{\hbar}\nabla_{\mathbf{k}}\varepsilon_n(\mathbf{k})$、有效质量张量 $(m^{-1})_{\alpha\beta} = \frac{1}{\hbar^2}\frac{\partial^2 \varepsilon}{\partial k_\alpha \partial k_\beta}$、玻尔兹曼输运方程（弛豫时间近似与 Hall/热电输运）
- 磁场下的半经典轨道、Onsager 量子化面积律与 Peierls 替换 $t_{ij} \to t_{ij} \exp\left(\frac{ie}{\hbar}\int_j^i \mathbf{A}\cdot d\mathbf{l}\right)$

#### 硬核自检判据
- **L2 判据**：给定任意二维晶格（如蜂窝、Kagome 或 Lieb 晶格）的紧束缚哈密顿量，能迅速识别布里渊区高对称点的小群对称性，判断简并度来源（对称性保护 vs 偶然简并）以及开启 SOC 后的能隙打开规律。
- **L3 判据**：合上教材完成：（1）推导含滑移面对称性的一维/二维非点式晶格在布里渊区边界处的必然双简并（证明两个对称操作在小群上的投影表示反对易）；（2）写出石墨烯近邻紧束缚模型并在 $K, K'$ 点展开得到无质量 Dirac 锥；（3）用玻尔兹曼方程推导任意各向异性费米面在弱磁场下的电导张量与 Hall 系数，以及空穴有效质量为何取负曲率对应的正电荷运动。
- **L4 判据**：能处理强自旋轨道耦合与双群（Double groups）表示下的能带表示论（Topological Quantum Chemistry / Elementary Band Representations, EBR），判断给定对称指标的能带是否存在指数局域的对称 Wannier 函数（Wannier obstruction）。

#### 常见“伪懂陷阱”
1. **混淆晶体准动量 $\hbar\mathbf{k}$ 与机械动量 $\mathbf{p}$**：以为 Bloch 态是动量本征态，或者把外力方程 $\hbar\dot{\mathbf{k}} = \mathbf{F}_{\text{ext}}$ 误解为晶格总动量变化，忽略了晶格周期势通过倒格矢 $\mathbf{G}$ 吸收动量（Umklapp 过程）。
2. **忽略紧束缚模型中的轨道位置嵌入（Atomic embedding）**：在计算 Berry 联络、电极化或光跃迁矩阵元时，忘记在 Fourier 变换中保留胞内原子坐标 $\boldsymbol{\tau}_\alpha$（$\psi_{\mathbf{k}\alpha} \propto \sum_{\mathbf{R}} e^{i\mathbf{k}\cdot(\mathbf{R}+\boldsymbol{\tau}_\alpha)} |\mathbf{R},\alpha\rangle$），导致算出的几何相位和量子度规完全错误。
3. **误以为只要能带孤立就能构造指数局域 Wannier 函数**：当孤立能带具有非零陈数（Chern number）时，布里渊区上不存在全局光滑且周期的规范选择，必然出现 Wannier 阻塞。

#### 经典教材与综述锚点
- Ashcroft & Mermin, *Solid State Physics*, Ch. 8–12, 16
- Dresselhaus, Dresselhaus & Jorio, *Group Theory: Application to the Physics of Condensed Matter*
- Vanderbilt, *Berry Phases in Electronic Structure Theory*, Ch. 2–3
- Xiao, Chang & Niu, *Berry phase effects on electronic properties*, Reviews of Modern Physics (2010)

---

### CM1.2 二次量子化、元激发与线性响应理论
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F4.2`, `F6.6`, `F8.3`, `F9.4`, `CM1.1`, `CM6.2`, `CM6.3`, `QP6.7` | **解锁下游**：`CM1.3`, `CM1.5`, `CM1.7`, `CM2.1`, `CM3.1`, `CM3.3`, `CM3.7`, `CM5.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 费米子与玻色子二次量子化、场算符 $\psi_\sigma^\dagger(\mathbf{r})$、单体与两体算符表示、粒子-空穴变换与正规序
- 晶格与多体集体元激发：声学/光学声子（Harmonic lattice）、磁振子（Holstein-Primakoff 变换与自旋波）、等离激元（Plasmons）、激子（Wannier-Mott 与 Frenkel 激子）
- 线性响应与 Kubo 公式：推迟响应函数 $\chi_{AB}^R(t-t') = -\frac{i}{\hbar}\theta(t-t')\langle [A(t), B(t')] \rangle$、Lehmann 谱表示与 Kramers-Kronig 因果色散关系
- 涨落-耗散定理（Fluctuation-Dissipation Theorem, FDT）：$S_{AA}(\omega) = -\frac{2}{1 - e^{-\beta\hbar\omega}}\text{Im}\chi_{AA}^R(\omega)$ 与耗散功率正定性
- 电流-电流关联与光导率 $\sigma_{\alpha\beta}(\mathbf{q},\omega)$（顺磁项 + 抗磁项）、f-求和规则（f-sum rule）与 Onsager 倒易关系；动力学结构因子 $S(\mathbf{q},\omega)$

#### 硬核自检判据
- **L2 判据**：看到实验或论文中的光学电导 $\text{Re}\,\sigma(\omega)$、中子散射 $S(\mathbf{q},\omega)$ 或介电函数 $\varepsilon(\mathbf{q},\omega)$ 曲线时，能立刻读出 Drude 权重、带间跃迁阈值、等离激元零点（$\varepsilon=0$）与求和规则守恒约束。
- **L3 判据**：合上教材完成：（1）在相互作用绘景下从密度矩阵演化推导 Kubo 公式与 Lehmann 表示，并严格证明涨落-耗散定理及 f-求和规则 $\int_0^\infty d\omega\,\text{Re}\,\sigma(\omega) = \frac{\pi n e^2}{2m}$；（2）用 Holstein-Primakoff 变换推导铁磁与反铁磁海森堡链的线性自旋波色散（分别给出 $\omega\propto q^2$ 与 $\omega\propto |q|$）及反铁磁零点量子涨落对交错磁化强度的压低；（3）计算无相互作用电子气的 Lindhard 极化函数 $\Pi_0(\mathbf{q},\omega)$ 并区分粒子-空穴连续谱与高频等离激元支。
- **L4 判据**：能在规范不变性要求下严格处理直流电导极限（先 $\mathbf{q}\to 0$ 后 $\omega\to 0$）与静态屏蔽/Meissner 极限（先 $\omega\to 0$ 后 $\mathbf{q}\to 0$）的非对易性，以及在强磁场/非互易介质中推导热电与热霍尔 Kubo 公式（含磁化流修正）。

#### 常见“伪懂陷阱”
1. **颠倒 Kubo 公式中 $\mathbf{q}\to 0$ 与 $\omega\to 0$ 的极限顺序**：$\lim_{\omega\to 0}\lim_{\mathbf{q}\to 0}$ 给出输运（直流电导），而 $\lim_{\mathbf{q}\to 0}\lim_{\omega\to 0}$ 给出热力学静态响应（压缩率/抗磁磁化率）；在超导体中前者看准粒子耗散、后者才看超流刚度（Meissner 响应）。
2. **遗漏抗磁项（Diamagnetic term）导致规范不变性破缺**：在晶格紧束缚模型中，电流算符通过 Peierls 相位对矢势求一阶导得到顺磁流，求二阶导得到抗磁项（动能张量）；若丢掉抗磁项，对自由电子或绝缘体会算出非零的虚部发散电导或破坏 f-求和规则。
3. **混淆外场响应 $\chi$ 与总场响应（不可约极化 $\Pi$）**：在带长程库仑相互作用的电子气中，实验探针通常耦合于外势（测得 $\chi = \Pi/(1-V\Pi)$），而费米面屏蔽与电导率定义对应于对总宏观电场的响应。

#### 经典教材与综述锚点
- Bruus & Flensberg, *Many-Body Quantum Theory in Condensed Matter Physics*, Ch. 1–6
- Coleman, *Introduction to Many-Body Physics*, Ch. 3–4, 10
- Mahan, *Many-Particle Physics*, Ch. 3
- Altland & Simons, *Condensed Matter Field Theory*, Ch. 7

---

### CM1.3 费米液体理论与微扰多体格林函数
- **分层**：`[核心必通]` | **前置依赖**：`F1.2`, `F1.4`, `F9.5`, `CM1.2`, `CM6.3` | **解锁下游**：`CM1.4`, `CM1.5`, `CM1.6`, `CM1.7`, `CM2.7`, `CM3.6`, `CM3.7`, `CM5.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Landau 费米液体理论（Fermi Liquid Theory, FLT）：绝热连续性、准粒子激发寿命 $\tau^{-1} \propto (\varepsilon-\mu)^2 + (\pi k_B T)^2$、Landau 相互作用函数 $f_{\mathbf{k}\sigma,\mathbf{k}'\sigma'}$ 与 Landau 参数 $F_l^s, F_l^a$
- 热力学与集体模重整化：有效质量 $m^*/m = 1 + F_1^s/3$、压缩率 $\kappa/\kappa_0 = (m^*/m)/(1+F_0^s)$、自旋磁化率 $\chi_s/\chi_{s0} = (m^*/m)/(1+F_0^a)$、Pomeranchuk 不稳定性判据 $1 + F_l^{s,a}/(2l+1) < 0$ 与零声（Zero sound）
- 有限温 Matsubara 虚时格林函数 $\mathcal{G}(\mathbf{k}, i\omega_n)$、Wick 定理与费曼图规则、频率求和（Contour integration）与解析延拓 $i\omega_n \to \omega + i0^+$
- Dyson 方程 $G^{-1} = G_0^{-1} - \Sigma$、谱函数 $A(\mathbf{k},\omega) = -\frac{1}{\pi}\text{Im}\,G^R(\mathbf{k},\omega)$、准粒子权重 $Z = \left(1 - \left.\frac{\partial\text{Re}\Sigma}{\partial\omega}\right|_{\omega=0}\right)^{-1}$ 与 Luttinger 定理（费米面体积守恒）
- 随机相位近似（RPA）动态屏蔽、Hartree-Fock 与 Migdal-Eliashberg 电声耦合、Bethe-Salpeter 方程、Ward 恒等式与 Baym-Kadanoff 守恒近似（$\Phi$-可导近似）

#### 硬核自检判据
- **L2 判据**：能从自能 $\Sigma^R(\mathbf{k},\omega)$ 的低频标度直接判定体系是费米液体（$\text{Im}\Sigma \sim \omega^2$）、边缘费米液体（$\text{Im}\Sigma \sim |\omega|$）还是非费米液体（$\text{Im}\Sigma \sim |\omega|^\alpha, \alpha<1$）；能说明为何弱排斥作用不轻易破坏三维费米液体（Shankar RG 论证）。
- **L3 判据**：合上教材完成：（1）用相空间积分严格证明 3D 费米液体准粒子散射率 $\tau^{-1} \propto (\varepsilon-\mu)^2$（并指出 2D 中存在额外对数因子 $\omega^2 \ln(E_F/|\omega|)$）；（2）用 Matsubara 频率求和计算 RPA 环图极化 $\Pi_0(\mathbf{q},i\Omega_m)$，导出 3D Thomas-Fermi 屏蔽长度与 Friedel 振荡；（3）利用 Ward 恒等式与 Galilean 不变性推导 $m^*/m = 1 + F_1^s/3$，并用 Luttinger-Ward 泛函证明 Luttinger 定理。
- **L4 判据**：能用 Shankar 费米面重整化群分析前向散射（$F$ 通道边缘）与 Cooper 通道（BCS 不稳定性）的流方程，并结合 Baym-Kadanoff $\Phi$-可导框架构造同时满足粒子数、能量与动量守恒的顶点修正（如电导率计算中的 Maki-Thompson 与 Aslamazov-Larkin 图）。

#### 常见“伪懂陷阱”
1. **误认为准粒子权重 $Z$ 就是有效质量比的倒数**：仅当自能纯粹依赖频率（$\partial\Sigma/\partial\mathbf{k}=0$，如无穷维 DMFT 极限）时才有 $m^*/m = Z^{-1}$；一般情形下 $m^*/m = Z^{-1} \left(1 + \frac{m}{k_F}\frac{\partial\text{Re}\Sigma}{\partial k}\right)^{-1}$，波矢依赖同样关键。
2. **计算输运电导时只插入自能而忽略顶点修正（Vertex corrections）**：单一自能气泡图给出单粒子寿命 $\tau_{\text{sp}}$，而非输运弛豫时间 $\tau_{\text{tr}}$（缺少 $(1-\cos\theta)$ 权重因子）；在弱小角散射或向列涨落主导时，$\tau_{\text{tr}} \gg \tau_{\text{sp}}$，丢掉顶点修正会严重高估电阻率并破坏 Ward 恒等式。
3. **把 Luttinger 定理当成对所有强关联体系绝对成立的定理**：在具有拓扑序（如分数化费米液体 $\text{FL}^*$）或 Mott 绝缘体（格林函数出现零点面即 Luttinger surface）的体系中，传统费米面体积可发生 Oshikawa 意义下的修正。

#### 经典教材与综述锚点
- Nozières & Pines, *The Theory of Quantum Liquids*
- Coleman, *Introduction to Many-Body Physics*, Ch. 6–8
- Bruus & Flensberg, *Many-Body Quantum Theory in Condensed Matter Physics*, Ch. 7–16
- Shankar, *Renormalization-group approach to interacting fermions*, Reviews of Modern Physics (1994)

---

### CM1.4 常规与非常规超导理论
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F9.5`, `CM1.3`, `CM1.5`, `CM6.2` | **解锁下游**：`QCD7.3`, `CM2.2`, `CM2.4`, `CM2.6`, `CM3.1`, `CM3.3`, `CM4.4`, `CM5.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Cooper 不稳定性与 BCS 平均场理论：配对哈密顿量、Bogoliubov-Valatin 变换、Bogoliubov 准粒子谱 $E_{\mathbf{k}} = \sqrt{\xi_{\mathbf{k}}^2 + |\Delta_{\mathbf{k}}|^2}$、BCS 能隙方程与普遍比值 $2\Delta_0 / (k_B T_c) \approx 3.53$、比热跳变 $\Delta C / C_n \approx 1.43$
- Gor'kov 异常格林函数与 Nambu-Gor'kov 矩阵形式；电声耦合强耦合 Eliashberg 理论与库仑赝势 $\mu^*$
- Ginzburg-Landau（GL）宏观唯象与微观推导：复序参量 $\psi(\mathbf{r})$、相干长度 $\xi$ 与 London 穿透深度 $\lambda_L$、第一类/第二类超导体（$\kappa = \lambda/\xi \lessgtr 1/\sqrt{2}$）、Abrikosov 磁通涡旋晶格与磁通量子化 $\Phi_0 = h/(2e)$
- Meissner 效应与 Anderson-Higgs 机制：规范不变性与相位模式（Bogoliubov-Anderson-Goldstone 模）被长程库仑相互作用推升至等离子体频率，电磁场获得质量；Josephson 效应（DC/AC 与 SQUID 干涉）
- 非常规超导配对对称性分类：点群不可约表示、自旋单态（$s, d_{x^2-y^2}$）vs 自旋三态（$p$-波如 $^3\text{He}$ / 手征 $p+ip$）；节点准粒子与低温幂律行为、铜氧化物（$d$-波）与铁基超导（$s_\pm$）的自旋涨落配对机制与 Kohn-Luttinger 机制

#### 硬核自检判据
- **L2 判据**：能通过低温比热、穿透深度 $\Delta\lambda(T)$、核磁共振 $1/(T_1 T)$（Hebel-Slichter 峰有无）与相敏实验（如三晶环磁通量子化）区分全能隙 $s$-波、节点 $d$-波与 $s_\pm$-波超导体。
- **L3 判据**：合上教材完成：（1）用 Bogoliubov 变换和变分波函数两种方式求解 BCS 基态与能隙方程，算出 $T=0$ 能隙 $\Delta_0 = 2\hbar\omega_D e^{-1/N(0)V}$ 与 $T_c$；（2）利用 Gor'kov 方程在 $T\to T_c$ 展开导出 GL 自由能系数；（3）用线性响应 Kubo 公式严格证明 BCS 态下横向电磁响应核在 $\omega=0, \mathbf{q}\to 0$ 时不抵消抗磁项（存在能隙抑制顺磁响应），从而严格导出 Meissner 效应与 London 方程；（4）计算二维 $d_{x^2-y^2}$ 节点超导体的低能态密度 $N(E)\propto |E|$ 与比热 $C(T)\propto T^2$。
- **L4 判据**：能在强关联或拓扑体系中处理无序对配对的影响（Anderson 定理在 $s$-波非磁性杂质中的成立与在非常规超导/磁性杂质中的失效，Abrikosov-Gor'kov 理论）、Bogoliubov-de Gennes（BdG）非均匀态涡旋核态（Caroli-de Gennes-Matricon 态），以及从排斥 Hubbard 模型推导自旋涨落介导的配对本征值方程。

#### 常见“伪懂陷阱”
1. **认为“Meissner 效应等价于零电阻（理想导体）”**：理想导体（$\rho=0$）只能冻结磁场变化（$\partial_t \mathbf{B}=0$），取决于场冷/零场冷历史；Meissner 效应是热力学平衡态的完全抗磁性（$\mathbf{B}=0$），源于规范对称性自发破缺（Anderson-Higgs 机制）。
2. **误以为 BCS 超导体的 $U(1)$ 全局规范对称性是“真正破缺的规范对称性”**：根据 Elitzur 定理，局域规范对称性不能自发破缺；超导体实质上是 $U(1)$ 物质场与电磁规范场耦合后的 Higgs 相（规范玻色子获得质量，物理可观测量如磁通涡旋和 Josephson 相对相位严格规范不变）。
3. **看到“排斥相互作用”就认为不能形成超导**：只要有效配对相互作用在动量空间存在结构（如反铁磁自旋涨落集中在 $\mathbf{Q}=(\pi,\pi)$），通过让能隙变号（$\Delta_{\mathbf{k}+\mathbf{Q}} = -\Delta_{\mathbf{k}}$，如 $d$-波或 $s_\pm$-波），纯排斥作用反而能产生净吸引的配对通道。

#### 经典教材与综述锚点
- Tinkham, *Introduction to Superconductivity*
- Coleman, *Introduction to Many-Body Physics*, Ch. 14
- Altland & Simons, *Condensed Matter Field Theory*, Ch. 6
- Sigrist & Ueda, *Phenomenological theory of unconventional superconductivity*, Reviews of Modern Physics (1991)
- Scalapino, *A common thread: The pairing interaction for unconventional superconductors*, Reviews of Modern Physics (2012)

---

### CM1.5 量子磁性、自旋模型与强关联电子
- **分层**：`[核心必通]` | **前置依赖**：`F4.3`, `F9.6`, `CM1.1`, `CM1.2`, `CM1.3`, `CM6.6` | **解锁下游**：`CM1.4`, `CM1.6`, `CM2.4`, `CM2.6`, `CM2.7`, `CM3.5`, `CM3.6`, `CM4.3`, `CM4.4`, `CM5.4`, `QP5.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 强关联格点原型模型：单带 Hubbard 模型、多轨道 Hubbard-Kanamori 模型与大 $U/t$ 极限的 Schrieffer-Wolff 变换导出 $t$-$J$ 模型及反铁磁超交换（Superexchange, $J = 4t^2/U$）
- Mott 金属-绝缘体转变（Mott-Hubbard vs 电荷转移型 Zaanen-Sawatzky-Allen 分类）、Brinkman-Rice 图像（Gutzwiller 近似下 $Z\to 0, m^*\to\infty$）与 Slater 反铁磁绝缘体的本质区别
- 量子自旋模型家族：横场 Ising 模型（Jordan-Wigner 严格解）、XY 模型、海森堡（Heisenberg）模型、Dzyaloshinskii-Moriya (DM) 反对称交换与几何阻挫（Frustration）
- 自旋相干态路径积分与 Haldane 映射（1D 反铁磁链映射到带 $\theta = 2\pi S$ 拓扑项的 $O(3)$ 非线性 $\sigma$ 模型，区分整数自旋 Haldane 能隙与半整数自旋无能隙行为）
- 局域磁矩形成（Anderson 杂质模型）、Schrieffer-Wolff 导出 Kondo 模型、单通道 Kondo 效应（Poor Man's Scaling 与 $T_K \sim D e^{-1/(2\rho J)}$）、RKKY 相互作用与 Doniach 相图（重费米子 Kondo 晶格 vs 磁有序）

#### 硬核自检判据
- **L2 判据**：能一眼区分带绝缘体、Slater 绝缘体与 Mott 绝缘体在无磁有序高温区、能隙尺度及掺杂演化上的差异；能用 Doniach 相图解释重费米子体系中 Kondo 屏蔽与 RKKY 磁有序的竞争。
- **L3 判据**：合上教材完成：（1）用 Schrieffer-Wolff 规范变换从半满 Hubbard 模型二阶展开导出海森堡超交换 $J = 4t^2/U$（以及掺杂后的 $t$-$J$ 模型，含三格点项）；（2）用 Jordan-Wigner 变换严格求解 1D 横场 Ising 模型，给出精确临界点 $h_c = J$ 与准粒子谱；（3）用 Anderson 的 Poor Man's Scaling 推导反铁磁 Kondo 耦合单圈流方程 $\frac{dJ}{d\ln D} = -2\rho J^2$ 并导出 Kondo 温度 $T_K$；（4）用自旋相干态路径积分推导出单自旋 Berry 相位项 $iS\int dt\,\dot{\phi}(1-\cos\theta)$。
- **L4 判据**：能用大 $N$ 奴隶玻色子（Slave-boson / Slave-fermion）平均场理论分析重费米子 Kondo 晶格的杂化能隙与大/小费米面跃迁，以及熟练处理 1D 自旋链的 Haldane 猜想与 Lieb-Schultz-Mattis 约束。

#### 常见“伪懂陷阱”
1. **把 Mott 绝缘体当成反铁磁长程序导致的能带折叠（Slater 绝缘体）**：Mott 绝缘体源于局域库仑排斥 $U$ 禁止双占据，即使在 $T \gg T_N$（无任何长程磁序的顺磁态）依然打开 $\mathcal{O}(U)$ 的电荷能隙，打破了单粒子 Bloch 能带计数。
2. **误认为 Kondo 效应是杂质磁矩与单个传导电子的简单局域配对**：Kondo 单态是多体集体屏蔽云（Screening cloud，尺度 $\xi_K \sim \hbar v_F / k_B T_K$），且在 $T \ll T_K$ 形成 Abrikosov-Suhl 费米面共振峰，构成 Nozières 局域费米液体。
3. **在 Jordan-Wigner 变换中忽略一维以上维度的弦算符（String operator）非局域性**：一维中 Jordan-Wigner 将局域自旋映为局域费米子，但在二维及以上，弦算符会产生规范统计通量（Chern-Simons 附着），不再给出简单的自由费米子模型。

#### 经典教材与综述锚点
- Auerbach, *Interacting Electrons and Quantum Magnetism*
- Coleman, *Introduction to Many-Body Physics*, Ch. 16–18
- Fradkin, *Field Theories of Condensed Matter Physics*, Ch. 2–4, 7
- Hewson, *The Kondo Problem to Heavy Fermions*

---

### CM1.6 玻色化、Luttinger 液体与一维多体物理
- **分层**：`[分支拓展]` | **前置依赖**：`F4.4`, `F4.7`, `F10.3`, `CM1.3`, `CM1.5` | **解锁下游**：`CM2.3`, `CM2.7`, `CM3.1`, `CM3.5`, `QP5.3`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 一维费米液体失效的微观根源：费米面退化为两个孤立点 $\pm k_F$、$2k_F$ Peierls 嵌套发散、粒子-空穴激发具有严格线性色散 $\omega = v_F |q|$（形成相干玻色集体模），准粒子权重 $Z=0$
- Abelian 玻色化字典（Bosonization dictionary）：手征场 $\psi_{R/L}(x) \sim \frac{U_{R/L}}{\sqrt{2\pi a}} e^{\pm i k_F x} e^{-i(\pm\phi(x) - \theta(x))}$、共轭场对易关系 $[\phi(x), \nabla\theta(x')] = i\pi\delta(x-x')$ 与 Klein 因子
- Tomonaga-Luttinger 液体（TLL）哈密顿量：Luttinger 参数 $K$ 与声速 $u$、单粒子格林函数与关联函数的非普适幂律衰减（由 $K$ 连续调控）、单粒子谱函数无准粒子峰而呈边沿奇点
- 自旋-电荷分离（Spin-Charge Separation）：带自旋一维电子气分解为独立的荷电激发（Holon, $u_\rho, K_\rho$）与自旋激发（Spinon, $u_\sigma, K_\sigma$）；$g$-ology（$g_1, g_2, g_3, g_4$）分类
- Sine-Gordon 模型与微扰重整化群：Umklapp 散射导致的 1D Mott 绝缘体转变、Kane-Fisher 单个杂质在 Luttinger 液体中的输运（排斥作用 $K<1$ 下任意弱杂质在 $T\to 0$ 切断导线）；Non-Abelian 玻色化与 $SU(2)_1$ WZW 理论（用于半整数自旋 XXZ/海森堡链）

#### 硬核自检判据
- **L2 判据**：给定一维相互作用电子的 Luttinger 参数 $K_\rho, K_\sigma$，能直接写出电荷密度波（CDW）、自旋密度波（SDW）与超导（SS/TS）关联函数的幂律指数并判断主导不稳定性；能定性解释 Kane-Fisher 物理。
- **L3 判据**：合上教材完成：（1）用玻色化将无自旋相互作用费米子（$g_2, g_4$）对角化为自由标量场，导出 $K$ 与 $u$ 的解析表达式；（2）计算 TLL 的实空间单粒子格林函数 $\langle \psi_R(x,\tau)\psi_R^\dagger(0,0)\rangle$ 并给出局域隧穿态密度 $\rho(\omega) \propto |\omega|^{(K+K^{-1})/2 - 1}$；（3）计算 Sine-Gordon 余弦项 $\cos(\beta\phi)$ 的标度维数，导出半满一维体系发生 Mott 相变的临界 $K_c$ 以及 XXZ 自旋链的 BKT 相变点（$\Delta = 1$）。
- **L4 判据**：能用 Abelian/Non-Abelian 玻色化处理耦合一维链（阶梯模型 Ladders、耦合线构造 Coupled-wire construction 用于分数量子霍尔态与手征自旋液体）及边界玻色化（Boundary CFT 用于多通道 Kondo 效应）。

#### 常见“伪懂陷阱”
1. **认为玻色化只是“弱耦合微扰技巧”**：实际上玻色化是非微扰的算符恒等式，它把费米子体系中的前向四费米相互作用（无论多强）精确化为二次型自由玻色子，反而把质量项/背散射化为非线性余弦项。
2. **忽略 Klein 因子或紫外截断 $a$ 的作用**：在多通道或带自旋体系中丢掉 Klein 因子会导致不同种类费米子算符对易而非反对易，使背散射项或配对算符的相对符号彻底算错。
3. **把 1D 金属中的 CDW/SDW 发散磁化率误以为真正存在长程序**：受 Mermin-Wagner 定理限制，1D 零温下连续对称性不能自发破缺，不存在真正长程有序，仅表现为幂律准长程序（Quasi-long-range order）。

#### 经典教材与综述锚点
- Giamarchi, *Quantum Physics in One Dimension*
- Gogolin, Nersesyan & Tsvelik, *Bosonization and Strongly Correlated Systems*
- Fradkin, *Field Theories of Condensed Matter Physics*, Ch. 5–6
- Shankar, *Quantum Field Theory and Condensed Matter*, Ch. 16

---

### CM1.7 无序系统、安德森局域化与介观输运
- **分层**：`[分支拓展]` | **前置依赖**：`F1.4`, `CM1.1`, `CM1.2`, `CM1.3`, `CM6.7` | **解锁下游**：`CM2.1`, `CM2.2`, `CM3.2`, `CM5.1`, `CM5.3`, `CM5.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 杂质平均微扰图论（Impurity-averaged diagrammatics）：Born 近似与自洽 Born 近似（SCBA）、Diffuson（梯子图，导出经典扩散子 $1/(Dq^2 - i\omega)$）与 Cooperon（最大交叉图，时间反演路径相干背散射）
- 弱局域化（Weak Localization, WL）与弱反局域化（Weak Anti-Localization, WAL，强自旋轨道耦合下 Berry 相位 $\pi$ 导致相消干涉）、负磁阻效应与相位相干长度 $L_\phi$
- 安德森局域化单参数标度理论（Abrahams-Anderson-Licciardello-Ramakrishnan 标度函数 $\beta(g) = d\ln g / d\ln L$）：$d \le 2$ 正交对称类下任意弱无序均局域化，$d=3$ 存在迁移率边（Mobility edge）与金属-绝缘体相变
- 无序平均的场论技术：副本技巧（Replica trick）、超对称方法（Efetov Supersymmetry, SUSY）与 Keldysh 非线性 $\sigma$ 模型（NLSM）；对称类与随机矩阵理论（Wigner-Dyson 三类 GOE/GUE/GSE 与十重类扩展）
- 介观相干输运：Landauer-Büttiker 散射矩阵公式 $G = \frac{2e^2}{h}\text{Tr}(t^\dagger t)$、电导量子化、普适电导涨落（UCF, $\delta G \sim e^2/h$）、散粒噪声（Shot noise）与 Altshuler-Aronov 相互作用修正

#### 硬核自检判据
- **L2 判据**：给定系统的维度、时间反演对称性与自旋旋转对称性（是否有磁场或强 SOC），能立刻判断其属于正交/幺正/辛对称类、低温电导修正是 WL 还是 WAL，以及磁阻的符号特征。
- **L3 判据**：合上教材完成：（1）求和梯子图推导经典扩散子与 Einstein 关系 $\sigma = e^2 \nu D$；（2）求和最大交叉图（Cooperon）并计算 2D 弱局域化对电导的对数修正 $\delta\sigma \propto -\frac{e^2}{\pi h}\ln(L_\phi/\ell)$；（3）利用 Landauer 公式推导一维弹道量子点接触的阶梯电导量子化以及双势垒共振隧穿的 Breit-Wigner 电导峰。
- **L4 判据**：能推导并分析扩散性非线性 $\sigma$ 模型（$Q$-矩阵场论）的弱耦合 $\beta$ 函数（一圈及两圈），理解为何二维正交类无序金属终将局域化而二维辛类或带 $\theta=\pi$ 拓扑项（量子霍尔平台相变）可出现非平庸退局域临界点。

#### 常见“伪懂陷阱”
1. **认为“无序平均可以直接平均格林函数的分子和分母”**：物理观测量对应对自由能或格林函数乘积求无序平均（Quenched average, $\overline{\ln Z}$），而非对配分函数求平均（Annealed average, $\ln\overline{Z}$）；单粒子平均态密度在局域化转变处完全光滑无奇点，局域化信息藏在两粒子关联（扩散子/IPR）中。
2. **将无序平均后的扩散子（Diffuson）误当成相互作用引起的集体激发**：在无相互作用无序电子中，Diffuson 与 Cooperon 源于同一杂质构型下延迟与超前格林函数 $G^R G^A$ 的相干配对，反映的是单粒子概率守恒与时间反演干涉。
3. **混淆弹性平均自由程 $\ell$ 与相位相干长度 $L_\phi$**：弹性杂质散射只破坏动量而不破坏量子相位相干（因此才有 WL 与 UCF）；只有非弹性散射（电声、电电散射）或动态磁性杂质才会切断 $L_\phi$。

#### 经典教材与综述锚点
- Altland & Simons, *Condensed Matter Field Theory*, Ch. 5, 11
- Akkermans & Montambaux, *Mesoscopic Physics of Electrons and Photons*
- Datta, *Electronic Transport in Mesoscopic Systems*
- Evers & Mirlin, *Anderson transitions*, Reviews of Modern Physics (2008)
- Lee & Ramakrishnan, *Disordered electronic systems*, Reviews of Modern Physics (1985)
