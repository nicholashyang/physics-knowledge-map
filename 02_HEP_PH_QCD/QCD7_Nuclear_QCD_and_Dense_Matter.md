---
module: "QCD7"
domain: "02_HEP_PH_QCD"
title: 核 QCD、致密物质与高能核物理
node_count: 7
core_count: 0
branch_count: 5
interface_count: 2
tags:
  - hep-ph
  - qcd
  - nuclear-qcd
  - dense-matter
  - neutron-stars
  - qgp
  - upc
---

# QCD7 · 核 QCD、致密物质与高能核物理（Nuclear QCD & Dense Matter）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块打通标准粒子物理微扰 QCD 与原子核、致密天体及极端高能重离子物理之间的边界：涵盖原子核部分子结构（nPDF）、衔接 QCD 与多体核物理的手征有效核力（Chiral EFT）、高重子化学势下的色超导与强关联冷夸克物质、约束中子星核心状态方程的多信使天体物理接口、强磁场与涡旋诱导的手征反常输运、QGP 从极端远离平衡向流体力学的快速演化（吸引子与 EKT），以及利用超周边碰撞（UPC）准实光子成像核胶子的现代实验探针。

---

## 模块内部依赖图

```mermaid
flowchart LR
    QCD7_1["QCD7.1 核部分子分布函数 nPDF 与核修正"]
    QCD7_2["QCD7.2 核力手征有效场论与核物质"]
    QCD7_3["QCD7.3 超高密冷 QCD 与色超导相"]
    QCD7_4["QCD7.4 致密星 QCD 状态方程与多信使"]
    QCD7_5["QCD7.5 强磁场、涡旋与手征输运"]
    QCD7_6["QCD7.6 QGP 热化、流体化与吸引子"]
    QCD7_7["QCD7.7 光子-强子与超周边碰撞 UPC"]

    QCD7_1 --> QCD7_7
    QCD7_2 --> QCD7_3
    QCD7_2 --> QCD7_4
    QCD7_3 --> QCD7_4
    QCD7_6 --> QCD7_5
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **QCD7.1** | 核部分子分布函数（nPDF）与核修正效应 | `[分支拓展]` | `QCD1.2`, `QCD1.3`, `QCD1.8`, `QCD4.2`, `QCD8.1`, `QCD8.4`, `QCD8.6` | `QCD7.7` | 待测 | L2 |
| **QCD7.2** | 核力手征有效场论与少体/多体核物理接口 | `[跨界接口]` | `QCD3.1`, `QCD3.2`, `QCD4.6`, `QCD8.2` | `QCD7.3`, `QCD7.4` | 待测 | L2 |
| **QCD7.3** | 超高密冷 QCD 与色超导相 | `[分支拓展]` | `F3.6`, `QCD1.6`, `QCD4.7`, `QCD7.2`, `CM1.4` | `QCD7.4` | 待测 | L2 |
| **QCD7.4** | 致密星内部 QCD 状态方程与多信使约束 | `[跨界接口]` | `F9.2`, `F9.5`, `QCD4.7`, `QCD7.2`, `QCD7.3`, `QCD8.1`, `COS1.1` | `COS3.6` | 待测 | L2 |
| **QCD7.5** | 强磁场、涡旋与手征输运现象（CME / CVE / 极化） | `[分支拓展]` | `F1.7`, `F3.6`, `QCD4.7`, `QCD7.6` | — | 待测 | L2 |
| **QCD7.6** | 夸克胶子等离子体热化与流体化前沿 | `[分支拓展]` | `F3.6`, `F4.6`, `F5.6`, `F9.7`, `QCD1.8`, `QCD4.7` | `QCD7.5` | 待测 | L2 |
| **QCD7.7** | 光子-强子与超周边碰撞（UPC）物理 | `[分支拓展]` | `F3.2`, `QCD1.8`, `QCD4.2`, `QCD7.1`, `QCD8.6` | — | 待测 | L2 |

---

## 节点详细档案

### QCD7.1 核部分子分布函数（nPDF）与核修正效应
- **分层**：`[分支拓展]` | **前置依赖**：`QCD1.2`, `QCD1.3`, `QCD1.8`, `QCD4.2`, `QCD8.1`, `QCD8.4`, `QCD8.6` | **解锁下游**：`QCD7.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 核修正比 $R_i^A(x, Q^2) = f_i^{p/A}(x, Q^2) / f_i^p(x, Q^2)$ 的四大 $x$ 区间特征：小 $x$ **核遮蔽（Shadowing, $x \lesssim 0.05$）**、中低 $x$ **反遮蔽（Antishadowing, $x \sim 0.1$）**、中等 $x$ **EMC 效应（$0.3 \lesssim x \lesssim 0.7$）** 与大 $x$ **Fermi 运动拖尾（$x \gtrsim 0.8$ 乃至超核子运动学区 $x > 1$）**
- 物理微观机制之争：小 $x$ 量子相干多散射与胶子融合饱和（$Q_{s,A}^2 \propto A^{1/3} Q_{s,p}^2$） vs 线性 DGLAP 演化下的高扭度边界条件；EMC 效应中的核子虚度修改（Off-shell modification）vs 短程关联核子对（Short-Range Correlations, SRC）贡献
- 全局 QCD 拟合框架：质量数 $A$ 显式参数化拟合（EPPS21 / nCTEQ15）与无偏神经网络参数化（nNNPDF3.0），同位旋自由度分离（中子过剩对 $u/d$ 比修正）
- 关键实验约束探针：固定靶核 DIS 与 Drell-Yan、LHC $p\text{Pb}$ 中的 $W/Z$ 产生、双喷注快度关联、单举强子、重味 $D^0 / J/\psi$ 前向压低与孤立直接光子

#### 硬核自检判据
- **L2 判据**：能看懂 $R_g^{\text{Pb}}(x, Q^2)$ 与 $R_q^{\text{Pb}}(x, Q^2)$ 误差带图，指出为何传统固定靶 DIS 对小 $x$ 核胶子几乎无约束力而必须依赖 LHC $p\text{Pb}$ 双喷注、重味与 UPC 数据；区分共线 nPDF 核遮蔽和 CGC 非线性饱和的适用边界。
- **L3 判据**：写出满足同位旋对称性与核子动量/重子数求和规则的核结构函数 $F_2^A(x, Q^2)$ 卷积表达式，验证为何动量求和规则要求小 $x$ 遮蔽或 EMC 压低在部分子层面通常伴随反遮蔽补偿；估算核靶中 Fermi 动量展宽对大 $x$ 标度的定量修正量级。
- **L4 判据**：能在使用 $p\text{Pb}$ 或 $AA$ 硬探针提取 QGP 介质能量损失（$R_{AA}$）时，把初态冷核物质效应（nPDF + 核横动量展宽）的误差带与末态热介质效应做严谨协方差分离。

#### 常见“伪懂陷阱”
1. **认为“EMC 效应仅仅是核子在原子核里做简单热运动（Fermi 运动）的展宽效果”**：纯 Fermi 运动仅在 $x > 0.7$ 抬高 $R_A$，而 EMC 效应在 $0.3 < x < 0.7$ 呈现出显著的斜率下降（小于 1），揭示了核介质中核子内部夸克动量分布发生了真实的动力学软化（如束缚能/SRC 导致）。
2. **把 $R_{p\text{Pb}}$ 的压低全部归因于“胶子饱和（CGC）”或全部归因于“线性 nPDF”**：在当前 LHC 运动学区，两者往往都能通过调整非微扰参数拟合同一单举截面，真正区分需要借助双粒子方位角关联、多能标 $Q^2$ 演化斜率以及未来 EIC 极小 $x$ 覆盖。

#### 经典教材与综述锚点
- Eskola, Paakkinen, Paukkunen, Salgado, *EPPS21: A global QCD analysis of nuclear PDFs* (Eur. Phys. J. C)
- Abdul Khalek, Ethier, Rojo, van Nielen, *nNNPDF3.0: evidence for a modified partonic structure in heavy nuclei* (Eur. Phys. J. C)
- Arneodo, *Nuclear effects in structure functions* (Physics Reports)
- Hen, Miller, Piasetzky, Weinstein, *Nucleon-Nucleon Correlations, Short-Lived Excitations, and the Quarks Within* (Rev. Mod. Phys.)

---

### QCD7.2 核力手征有效场论与少体/多体核物理接口
- **分层**：`[跨界接口]` | **前置依赖**：`QCD3.1`, `QCD3.2`, `QCD4.6`, `QCD8.2` | **解锁下游**：`QCD7.3`, `QCD7.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- **Weinberg 核力功率计数（Power Counting）的精髓与难点**：核子-核子（$NN$）散射长度 $a_{s,t} \gg 1/m_\pi$ 表明存在浅束缚态（氘核）与近阈值虚态，散射振幅本身不能直接微扰展开；因此按 $Q/\Lambda_\chi$ 展开的是**不可约核力势 $V_{\text{eff}}$**，再将其代入 Lippmann-Schwinger / Schrödinger 方程非微扰迭代求解
- 手征核力的阶梯构造：LO（单 $\pi$ 交换 OPE + 两个 S-波接触项 $C_S, C_T$）、NLO（双 $\pi$ 交换 TPE + $\mathcal{O}(Q^2)$ 接触项）、N$^2$LO（**三核子力 $3N$ 自然涌现**：双 $\pi$ 交换含 $c_{1,3,4}$ 顶点、单 $\pi$-接触项 $c_D$ 与三核子接触项 $c_E$）及 N$^3$LO/N$^4$LO 精密截断正则化方案（动量截断 $\Lambda_{\text{cut}} \sim 450\text{–}550\text{ MeV}$）
- 从手征势到核物质状态方程（EOS）：多体微扰论（MBPT）、耦合簇方法（CCSD）、量子蒙特卡洛（AFDMC / QMC）与自洽格林函数（SCGF）计算对称核物质饱和点（$n_0 \approx 0.16\text{ fm}^{-3}, E/A \approx -16\text{ MeV}$）及纯中子物质压力与对称能 $S_0, L$
- 与格点 QCD 的桥梁：利用 Lüscher 有限体积多强子散射形式与 HAL QCD 势方法从第一性原理 QCD 提取 $NN$ 与超子-核子（$YN$）低能常数（LECs）的挑战（信噪比问题与伪激发态污染）

#### 硬核自检判据
- **L2 判据**：能讲清为什么在手征 EFT 中三核子力（$3N$）比两核子力高两阶被自然压低但对原子核结合能与核物质饱和（Saturation）却不可或缺；能读懂纯中子物质压力带随截断动量 $\Lambda$ 及高阶项截断变化的不确定度估算方式。
- **L3 判据**：写出手征 EFT 在 LO 的单 $\pi$ 交换动量空间势函数 $V_{\text{OPE}}(\mathbf{q})$ 与张量力结构，并结合 Lippmann-Schwinger 方程解释为何必须引入调节子截断 $\Lambda$ 以及有限截断方案下 Kaplan-Savage-Wise (KSW) 功率计数与 Weinberg 功率计数的争议要点。
- **L4 判据**：能评估手征 EFT 在高密核物质（超过 $1.5\text{–}2 n_0$）失效的具体判据（Fermi 动量 $k_F \sim \Lambda_b$ 导致展开收敛破坏），并将 $2N+3N$ 手征算符一致地耦合至电弱外流（Two-body currents）用于 $\beta$ 衰变或中微子-核散射截面计算。

#### 常见“伪懂陷阱”
1. **认为“手征 EFT 里的截断参数 $\Lambda$ 可以像重整化微扰 QFT 那样推向无穷大 $\Lambda \to \infty$”**：在仅保留有限阶接触项的 Weinberg 方案下，奇异张量力 $1/r^3$ 使方程在 $\Lambda \to \infty$ 时存在极限环与病态发散行为，因此手征核力必须作为固定截断窗口（通常 $450\text{–}600\text{ MeV}$）内的低能 EFT 使用，而非可重整化全理论。
2. **忽略 $3N$ 力在核物质饱和中的决定性角色**：仅凭精确拟合 $NN$ 相移的纯两体力几乎总是过束缚核物质并偏离 Coester 带，必须包含 $\text{N}^2\text{LO}$ 的排斥性 $3N$ 贡献才能同时正确再现饱和密度 $n_0$ 与结合能。

#### 经典教材与综述锚点
- Epelbaum, Hammer, Meißner, *Modern Theory of Nuclear Forces* (Rev. Mod. Phys.)
- Machleidt & Entem, *Chiral effective field theory and nuclear forces* (Physics Reports)
- Weinberg, *Nuclear forces from chiral Lagrangians* (Phys. Lett. B / Nucl. Phys. B)
- Hammer, König, van Kolck, *Nuclear effective field theory: status and perspectives* (Rev. Mod. Phys.)

---

### QCD7.3 超高密冷 QCD 与色超导相
- **分层**：`[分支拓展]` | **前置依赖**：`F3.6`, `QCD1.6`, `QCD4.7`, `QCD7.2`, `CM1.4` | **解锁下游**：`QCD7.4`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 低温高化学势（$T \ll \mu_q$, $\mu_q \gg \Lambda_{\text{QCD}}$）微扰 QCD 状态方程：热力学势 $\Omega(\mu_q)$ 的高阶展开（$\text{N}^2\text{LO}$ 及基于硬密环 HDL 重求和的软区 $\text{N}^3\text{LO}$ 贡献），无质量渐近自由极限下的共形极限压力 $P_{\text{free}}$ 与声速 $c_s^2 \to 1/3$
- **色超导配对机制（Color Superconductivity）**：费米面附近任意弱吸引（单胶子交换在 $\mathbf{3}\otimes\mathbf{3} = \bar{\mathbf{3}}_A \oplus \mathbf{6}_S$ 的反对称色反三重态 $\bar{\mathbf{3}}_A$ 通道吸引）触发 Cooper 不稳定性；由于静态磁胶子未被 Debye 屏蔽而仅受 Landau 阻尼，Gap 标度遵循 Son 的非 BCS 标度律 $\Delta \sim \frac{\mu}{g^5} \exp\!\left(-\frac{3\pi^2}{\sqrt{2} g}\right)$
- 核心对称性破缺相图：两味色超导（**2SC 相**：仅 $u, d$ 夸克以其中两色配对，残留 $SU(2)_c$ 非阿贝尔禁闭规范群） vs 三味**色-味锁定相（CFL, Color-Flavor Locked phase**：$SU(3)_c \times SU(3)_L \times SU(3)_R \times U(1)_B \to SU(3)_{c+L+R}$，所有 8 个胶子通过 Higgs 机制获质量、手征对称性与重子数同时自发破缺）
- 中等密度复杂修正与连续性猜想：奇异夸克质量 $m_s$ 叠加电中性与 $\beta$ 平衡引起的费米动量失配（$p_F^u \neq p_F^d \neq p_F^s$），诱发 Gapless CFL、LOFF 空间调制晶相或 K-介子凝聚；Schäfer-Wilczek **夸克-强子连续性（Quark-Hadron Continuity）**猜想（CFL 相的低能激发谱与超流超核物质的一一映射及拓扑涡旋结构比较）

#### 硬核自检判据
- **L2 判据**：能写出 CFL 相的序参量与对称性破缺模式，解释为何 CFL 相既是一个颜色超导体又是一个电磁绝缘体（存在混合光子 $\tilde{\gamma}$ 不破缺）和重子超流体（自发破缺 $U(1)_B$），并说明为什么 2SC 相反而保留了未破缺的 $SU(2)_c$ 规范对称性。
- **L3 判据**：用 $SU(3)_c$ 色 Fierz 恒等式证明单胶子交换在 $\bar{\mathbf{3}}_A$ 通道的吸引因子比 $\mathbf{6}_S$ 通道强且反号；对比经典接触相互作用 BCS 标度 $\exp(-c/g^2)$ 与 QCD 长程磁胶子交换 $\exp(-3\pi^2/(\sqrt{2}g))$ 的物理来源差异。
- **L4 判据**：能分析 $m_s^2/\mu_q$ 量级化学势分裂下强子化超导相之间的竞争平衡，或讨论带有色超导配对能隙 $\sim \Delta^2 \mu^2$ 项的高密 QCD 状态方程对微扰压力基准线的修正范围。

#### 常见“伪懂陷阱”
1. **将色超导等同于普通凝聚态 BCS 超导并套用指数 $e^{-c/g^2}$**：由于横向磁胶子在 $\mu_q \gg T$ 介质中不存在静态磁屏蔽（仅有频率相关的动力学 Landau 阻尼），共线前向散射的对数增强把能隙指数从 $1/g^2$ 抬高到了 $1/g$，因此在中等高密区能隙 $\Delta$ 可高达几十甚至上百 MeV。
2. **认为 2SC 相和 CFL 相的差异仅仅在于“有没有奇异夸克 $s$ 参与”**：CFL 相通过锁住色与味指标彻底打破了全部 8 个色规范生成元并自发破缺了手征对称性（存在类赝 Goldstone 八重态介子），而 2SC 相保留了完全未破缺的 $SU(2)_c$ 规范对称性和原始手征对称性，两者拥有截然不同的低能自由度与热力学性质。

#### 经典教材与综述锚点
- Alford, Schmitt, Rajagopal, Schäfer, *Color superconductivity in dense quark matter* (Rev. Mod. Phys.)
- Son, *Superconductivity by long-range color magnetic interaction in high-density quark matter* (Phys. Rev. D)
- Schäfer & Wilczek, *Continuity of Quark and Hadron Matter* (Phys. Rev. Lett.)
- Rajagopal & Wilczek, *The Condensed Matter Physics of QCD* (in *At the Frontier of Particle Physics*)

---

### QCD7.4 致密星内部 QCD 状态方程与多信使约束
- **分层**：`[跨界接口]` | **前置依赖**：`F9.2`, `F9.5`, `QCD4.7`, `QCD7.2`, `QCD7.3`, `QCD8.1`, `COS1.1` | **解锁下游**：`COS3.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 静态球对称致密星结构方程：Tolman-Oppenheimer-Volkoff (**TOV**) 方程及其与微观状态方程 $P(\varepsilon)$ 之间的双射关系；星体最大质量 $M_{\text{TOV}}$、半径 $R_{1.4}$ 与双星并合引力波潮汐形变度 $\Lambda = \frac{2}{3} k_2 (R c^2 / G M)^5$
- **三段式理论拼接与模型无关推断**：低密区 $n \lesssim 1.1\text{–}2 n_0$ 锚定在手征 EFT（`QCD7.2`），高密渐近区 $n \gtrsim 40 n_0$ 锚定在带化学势微扰 QCD（`QCD7.3`），中间强非微扰未知区（$2 n_0 \text{–} 40 n_0$）通过分段多方态（Polytropes）、声速参数化或高斯过程（GP）仅受热力学稳定性（$dP/d\varepsilon \ge 0$）与相对论因果律（$c_s^2 \le 1$）约束
- 多信使天文观测联合约束：大质量射电脉冲星 Shapiro 延迟测量（$M \gtrsim 2.0\,M_\odot$，强烈排除过软核物质 EOS）、LIGO/Virgo 双中子星并合 GW170817 潮汐形变约束（$\Lambda_{1.4} \lesssim 580$，排除过硬核物质 EOS）、NICER X 射线热斑轮廓对 PSR J0030+0451 与 J0740+6620 质量-半径的同时限制
- 前沿核心争议：高密核心内是否发生**向解禁闭夸克物质的强一阶相变**（导致 $M\text{-}R$ 图上出现“双胞胎星 Twin stars”分支或双中子星并合后波形主频 $f_{\text{peak}}$ 突变）还是**平滑连续交叉（Crossover / Quarkyonic 物质）**；**声速平方 $c_s^2$ 是否必然在中高密区突破共形极限 $1/3$** 出现大峰值以及迹反常 $\Delta = 1/3 - P/\varepsilon$ 的符号变号物理意义

#### 硬核自检判据
- **L2 判据**：能读懂中子星 $P(\varepsilon)$ 状态方程约束带图与 $M\text{-}R$ 平面图，阐明“$2\,M_\odot$ 下限要求中高密 EOS 足够硬，而 GW170817 潮汐形变上限要求低中密区 EOS 不能太硬”这一挤压效应如何必然把声速 $c_s^2$ 推向超越 $1/3$ 的区域。
- **L3 判据**：从静态球对称度规与理想流体能动张量出发推导 TOV 方程；说明如何将高密 pQCD 边界条件（不仅是一条压力线，还有重子数密度 $n_B(\mu_B)$ 积分一致性约束）传递并压低中间密度（$5\text{–}10 n_0$）EOS 自由度。
- **L4 判据**：能将核与 QCD 理论计算的不确定度（手征 EFT 与 pQCD 误差）与天文多信使似然函数（脉冲星质量、$\Lambda$ 后验分布、NICER 等高线）通过贝叶斯框架耦合，诊断强一阶相变潜热 $\Delta\varepsilon$ 空间与非微扰声速峰的统计显著性。

#### 常见“伪懂陷阱”
1. **认为“只有中子星中心密度达到 $40 n_0$ 以上，高密微扰 QCD 约束才有用”**：由于热力学量 $P(\mu_B)$ 满足 $n_B = dP/d\mu_B$ 的因果单调与积分一致性约束（压力从中心到高密渐近界面的积分路径受限），$40 n_0$ 处的 pQCD 精准边界条件能够向低密度反向传播，显著压缩中子星核心（$3\text{–}7 n_0$）允许的状态方程空间。
2. **把 $c_s^2 > 1/3$ 当作“违反相对论因果性”或“直接证明没有夸克物质”**：相对论因果性极限是 $c_s^2 \le 1$（光速），而 $1/3$ 只是无相互作用/共形场论标度不变极限值；在强关联致密核子/夸克物质中，由于标度对称性破缺与相互作用排斥（如 Quarkyonic 体制），$c_s^2$ 在到达渐近共形极限之前完全可以显著超过 $1/3$。

#### 经典教材与综述锚点
- Baym, Hatsuda, Kojo, Powell, Song, Takatsuka, *From hadrons to quarks in neutron stars: a review* (Rep. Prog. Phys.)
- Lattimer & Prakash, *The Equation of State of Hot, Dense Matter and Neutron Stars* (Physics Reports)
- Annala, Gorda, Kurkela, Nättilä, Vuorinen, *Evidence for quark-matter cores in massive neutron stars* (Nature Physics)
- Kojo, *QCD equations of state and speed of sound in neutron stars* (AAPPS Bulletin)

---

### QCD7.5 强磁场、涡旋与手征输运现象（CME / CVE / 极化）
- **分层**：`[分支拓展]` | **前置依赖**：`F1.7`, `F3.6`, `QCD4.7`, `QCD7.6` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 非对心重离子碰撞（Off-central $AA$）的极端电磁与角动量环境：旁观核子产生瞬时超强磁场（$eB \sim m_\pi^2 \text{–} 10 m_\pi^2 \sim 10^{18}\text{–}10^{19}\text{ Gauss}$）及巨大轨道角动量向 QGP 转移形成极端流体力学热涡旋度（Thermal vorticity $\varpi_{\mu\nu} = \frac{1}{2}(\partial_\nu \beta_\mu - \partial_\mu \beta_\nu)$）
- 手征反常驱动的非耗散宏观输运效应：**手征磁效应（CME）** $\mathbf{J}_V = \frac{N_c e^2}{2\pi^2} \mu_5 \mathbf{B}$（轴化学势 $\mu_5$ 来自非微扰 QCD Sphaleron 拓扑荷跃迁的局域涨落）、手征分离效应（CSE）及其耦合激发的**手征磁波（CMW）**，以及**手征涡旋效应（CVE）** $\mathbf{J}_V \propto \mu_V \mu_5 \boldsymbol{\omega}$
- 相对论**手征动力学理论（CKT）**与自旋流体力学：由 Dirac 场的 Wigner 函数 $\hbar$-展开导出带 Berry 曲率 $\mathbf{\Omega}_{\mathbf{p}} = \pm \frac{\hat{\mathbf{p}}}{2|\mathbf{p}|^2}$ 的动量空间反常输运方程（含洛伦兹不变性要求的侧跳 Side-jump 机制）及包含自旋密度张量演化的相对论自旋流体力学
- 实验观测与本底分离：RHIC 同质异位素碰撞（Isobar $^{96}_{44}\text{Ru} + ^{96}_{44}\text{Ru}$ vs $^{96}_{40}\text{Zr} + ^{96}_{40}\text{Zr}$）探寻 CME 信号中，椭圆流 $v_2$、共振态衰变与局域电荷守恒产生的巨额非 CME 本底；**整体超子极化（Global $\Lambda$ Polarization）**随碰撞能量 $\sqrt{s_{NN}}$ 升高而降低的定量成功与局域纵极化 $P_z$ 对热剪切张量（Thermal shear $\xi_{\mu\nu}$）的依赖

#### 硬核自检判据
- **L2 判据**：能讲清为什么 CME 电流在欧姆定律下是无耗散的（时间反演宇称 $\mathcal{T}$-even 输运系数），为何 CME 探测需要二阶电荷关联量 $\Delta\gamma = \gamma_{\text{OS}} - \gamma_{\text{SS}}$，以及为什么 Isobar 碰撞结果不按简单 $B^2$ 预期呈现差异后仍需精细扣除多重数和 $v_2$ 差异本底。
- **L3 判据**：从无质量 Dirac 费米子在恒定磁场中的最低 Landau 能级（LLL）简并度出发，直观导出 CME 系数 $\frac{e^2}{2\pi^2} \mu_5$ 并与三角手征反常方程 $\partial_\mu j_5^\mu \propto \mathbf{E}\cdot\mathbf{B}$ 交叉验证；写出自由 Dirac 粒子的热力学平衡自旋极化矢量的 Cooper-Frye 积分（Becattini 公式）与热涡旋度 $\varpi_{\mu\nu}$ 的线性关系。
- **L4 判据**：能从 4 维量子 Wigner 函数的 $\hbar$-展开中推导带电磁场与碰撞项的 CKT 方程，理解 Lorentz 协变性如何迫使粒子坐标定义依赖于参考系观察者矢量 $u^\mu$（Side-jump），或将自旋弛豫时间尺度的微观散射率耦合进流体力学演化模拟。

#### 常见“伪懂陷阱”
1. **认为 CME 要求整个碰撞系统整体净拓扑荷 $Q_W \neq 0$**：实际上重离子碰撞中平均 $\langle \mu_5 \rangle = 0$，但逐事例（Event-by-event）拓扑荷涨落产生局域非零 $\mu_5$，因而电荷分离的方向在上下半球之间随机反转，无法通过单粒子电荷分布直接测量，必须依赖双粒子方位角关联 $\gamma_{\alpha\beta} = \langle \cos(\phi_\alpha + \phi_\beta - 2\Psi_{\text{RP}}) \rangle$。
2. **忽略强子化瞬间和早期电磁场衰变时间的不确定性**：真空中旁观核子产生的极强磁场在 $\tau \sim 0.1\text{ fm}/c$ 即衰减几个数量级，磁场在有限电导率 QGP 介质中的磁流体动力学（MHD）保留时间极大影响了最终 CME 信号的真实强度。

#### 经典教材与综述锚点
- Kharzeev, Liao, Voloshin, Wang, *Chiral magnetic and vortical effects in high-energy nuclear collisions—A status report* (Prog. Part. Nucl. Phys.)
- Fukushima, Kharzeev, Warringa, *The Chiral Magnetic Effect* (Phys. Rev. D)
- Son & Yamamoto, *Berry Curvature, Triangle Anomalies, and the Chiral Magnetic Effect in Fermi Liquids* (Phys. Rev. Lett.); Stephanov & Yin (Phys. Rev. Lett.)
- Becattini & Lisa, *Polarization and Vorticity in the Quark-Gluon Plasma* (Annu. Rev. Nucl. Part. Sci.)

---

### QCD7.6 夸克胶子等离子体热化与流体化前沿
- **分层**：`[分支拓展]` | **前置依赖**：`F3.6`, `F4.6`, `F5.6`, `F9.7`, `QCD1.8`, `QCD4.7` | **解锁下游**：`QCD7.5`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 重离子碰撞极早期的核心悖论：初始非平衡强色电磁场（Glasma，纵向压力 $P_L < 0$）如何在极其短的时间尺度（$\tau \lesssim 0.5\text{–}1\text{ fm}/c$）内演变为可由相对论黏滞流体力学精确描述的状态——**流体化（Hydrodynamization）早于局域热平衡（Thermalization）**
- 弱耦合 **Bottom-up 热化场景（Baier-Mueller-Schiff-Son, BMSS）**：高占据数硬胶子（$f \sim 1/\alpha_s$，在 $\tau \sim Q_s^{-1}$ 时）受纵向 Bjorken 膨胀稀释、动量各向异性引发等离子体不稳定性，随后通过共线辐射劈裂生成大量软胶子形成热库，并最终从硬胶子抽干能量完成热化（标度 $\tau_{\text{th}} \sim \alpha_s^{-13/5} Q_s^{-1}$）
- **QCD 有效动力学理论（EKT）**：Arnold-Moore-Yaffe (AMY) 玻尔兹曼输运方程（整合动态介质 Debye 屏蔽下的 $2\leftrightarrow 2$ 散射与受 **LPM 效应**抑制的 $1\leftrightarrow 2$ 共线分裂/合并），以及将 Glasma 经典场（Classical-statistical lattice simulation）无缝对接至黏滞流体力学的预平衡线性响应桥梁（如 KøMPøST）
- **流体力学吸引子（Hydrodynamic Attractors）**：在 Bjorken 对称性流场（及更一般几何）下，梯度展开（Gradient expansion）是发散渐近级数（存在非微扰瞬变非流体模式 Transseries 贡献）；系统即便处于压差极大（$P_L/P_T \ll 1$）且 Knudsen 数 $\text{Kn} \sim 1$ 的远平衡区，依然迅速收敛到一条与初态无关的普适吸引子解上

#### 硬核自检判据
- **L2 判据**：能用一句话讲清“流体化（Hydrodynamization）”与“各向同性热化（Isotropization / Thermalization）”的区别，画出压强比 $P_L/P_T$ 在吸引子演化下随标度化时间 $w = \tau T_{\text{eff}} / (4\pi \eta/s)$ 收敛的典型曲线行为。
- **L3 判据**：从无质量非对称 Bjorken 膨胀流体力学能动张量守恒方程 $\partial_\tau \varepsilon = - \frac{\varepsilon + P_L}{\tau}$ 出发，代入一阶 Navier-Stokes 及二阶 Israel-Stewart 剪切黏滞弛豫方程，推导出以无量纲变量 $w$ 表示的压强各向异性微分方程，并找出其强/弱耦合两端的渐近定态与早时吸引子固定点。
- **L4 判据**：能分析经典场论格点模拟（高占据数 $f \gg 1$）何时因量子涨落与占据数降至 $f \sim \mathcal{O}(1)$ 而必须切换至 EKT（避免经典紫外 Rayleigh-Jeans 灾难），或在吸引子框架下通过 Borel 求和/超渐近分析分离流体力学梯度级数与非微扰弛豫模式。

#### 常见“伪懂陷阱”
1. **认为“流体力学成立的必要条件是压强完全各向同性 $P_L \approx P_T$”**：实测拟合和 EKT/AdS-CFT 数值演化证明，二阶黏滞流体力学在 $P_L / P_T \sim 0.3\text{–}0.5$ 时即已定量准确，流体力学生效的本质是系统演化坍缩至吸引子解、记忆丧失对早期初态细节的依赖，而非微观粒子已完全热平衡。
2. **把经典统计规范场模拟一直运行到很晚的时间 $\tau$**：经典场近似仅在胶子占据数 $f(\mathbf{p}) \gg 1$ 时有效；随着系统膨胀稀释进入 $f \lesssim 1$ 区域，经典统计模拟会因缺乏量子受激辐射/散射抵消而错误地把能量导向高动量格点紫外截止模式，必须及时切换到量子统计（Bose-Einstein）驱动的 EKT。

#### 经典教材与综述锚点
- Berges, Heller, Mazeliauskas, Venugopalan, *QCD thermalization: Ab initio approaches and interdisciplinary connections* (Rev. Mod. Phys.)
- Baier, Mueller, Schiff, Son, *"Bottom-up" thermalization in heavy ion collisions* (Phys. Lett. B)
- Arnold, Moore, Yaffe, *Effective kinetic theory for high temperature gauge theories* (JHEP)
- Heller & Spalinski, *Hydrodynamics Beyond the Gradient Expansion: Resurgence and Resummation* (Phys. Rev. Lett.)

---

### QCD7.7 光子-强子与超周边碰撞（UPC）物理
- **分层**：`[分支拓展]` | **前置依赖**：`F3.2`, `QCD1.8`, `QCD4.2`, `QCD7.1`, `QCD8.6` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 超周边碰撞（UPC, 撞击参数 $b > R_A + R_B$）的电磁学基础：**Weizsäcker-Williams 等效光子近似**，相对论重离子（高原子序数 $Z$）相干发射准实光子（虚度 $Q^2 \lesssim 1/R_A^2$），光子通量增强因子正比于 $Z^2$（双光子过程增强达 $Z^4 \sim 4.5\times 10^7$ for Pb）
- **衍射矢量介子光生（Photoproduction of Vector Mesons）**：$\gamma + A \to V + A^{(*)}$（$V = \rho^0, J/\psi, \Upsilon$）；领头阶下基于双胶子交换的截面正比于核胶子分布的平方 $[x g_A(x, \mu^2)]^2$；区分**相干过程（Coherent，$p_T \lesssim 1/R_A$，原子核保持基态）**与**非相干过程（Incoherent，$p_T \sim 1/R_p$，核子打碎并探测靶核胶子空间涨落，Good-Walker 图像）**
- 核遮蔽与小 $x$ 成像：LHC PbPb UPC 中 $J/\psi$ 截面压低对低至 $x \sim 10^{-5}$ 核胶子分布（`QCD7.1`）与胶子饱和模型的极端敏感性；利用**零度量能器前向中子多重数触发（ZDC 0n0n / 0nXn / XnXn）**结合撞击参数分布拆分双向对称碰撞中“谁发射光子、谁作为核靶”的快度模糊性
- 纯 QED 与新物理交叉前沿：$\gamma\gamma \to e^+e^- / \mu^+\mu^-$（超高亮度检验低动量端 QED 强场非微扰修正）、$\gamma\gamma \to \gamma\gamma$ 光-光散射的首次实验证实、$\gamma\gamma \to \tau^+\tau^-$ 限制 $(g-2)_\tau$ 磁矩及共振类轴子粒子（ALP）搜寻

#### 硬核自检判据
- **L2 判据**：能从微分截面 $d\sigma/dt$（即 $p_T^2$ 分布）一眼区分相干光生峰（极陡的核形状因子衍射谷）与非相干贡献，并解释为什么在远离中快度（$|y| > 0$）时同一个末态 $J/\psi$ 对应着“高能光子打低 $x$ 核靶”与“低能光子打高 $x$ 核靶”两个截然不同的 $x$ 分支叠加。
- **L3 判据**：从高速运动电荷 $Z e$ 的 Liénard-Wiechert 电磁场出发做傅里叶分析与玻因廷能流积分，导出撞击参数依赖的等效光子数密度 $n(\omega, b)$，并说明截断距离 $b_{\min} \approx R_A$ 如何决定最大光子能量 $\omega_{\max} \sim \gamma / R_A$；根据双胶子交换振幅与核形状因子的傅里叶关系，导出动量转移 $t$ 分布与横向核胶子密度分布的映射关系。
- **L4 判据**：能利用 Good-Walker 衍射理论构造包含核子几何形状涨落（Hot-spots 模型）的非相干 $J/\psi$ 截面预言，或将软光子发射概率与库仑激发中子多重数（ZDC 0nXn / XnXn）的理论模型直接嵌入光子-核截面的去卷积求解中以分别提取高 $x$ 与极小 $x$ 分支。

#### 常见“伪懂陷阱”
1. **认为“在对称 $AA$ UPC 中，只要测到了前向高快度的 $J/\psi$，就自动测到了最小 $x$ 的胶子”**：在 $y \neq 0$ 处截面实际上是 $W_{\gamma A}(+y) \sigma_{\gamma A\to J/\psi A}(+y) + W_{\gamma A}(-y) \sigma_{\gamma A\to J/\psi A}(-y)$ 之和，其中“高能光子 + 极低 $x$”分支受到高能光子通量指数衰减的压低，如果不通过前向中子触发（控制平均撞击参数 $b$ 从而改变光子能谱权重）解耦，极易在分析中被相对高 $x$ 分支主导！
2. **忽略核内电磁强场下的重离子末态库仑激发对所谓“纯排他性”截面的影响**：由于 $\alpha_{\text{em}} Z \approx 0.6$（对 Pb），单次或多次独立交换额外低能准实光子使原子核发生巨偶极共振（GDR）并放出中子的概率不可忽略，排他性分析必须精确建模电磁解离（EMD）概率与强子强相互作用背景的区分。

#### 经典教材与综述锚点
- Baltz, Baur, d'Enterria et al., *The Physics of Ultraperipheral Collisions at the LHC* (Physics Reports)
- Klein & Nystrand, *Exclusive vector meson production in relativistic heavy ion collisions* (Phys. Rev. C)
- Klein & Mäntysaari, *Imaging the nucleus with high-energy photons* (Nature Reviews Physics)
- Bertulani, Klein, Nystrand, *Physics of ultra-peripheral nuclear collisions* (Annu. Rev. Nucl. Part. Sci.)
