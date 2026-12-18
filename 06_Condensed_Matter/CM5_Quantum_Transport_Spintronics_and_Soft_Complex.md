---
module: "CM5"
domain: "06_Condensed_Matter"
title: 量子输运、自旋电子学与软物质/复杂系统交叉
node_count: 6
core_count: 1
branch_count: 3
interface_count: 2
tags:
  - condensed-matter
  - quantum-transport
  - statistical-physics
  - interdisciplinary
---

# CM5 · 量子输运、自旋电子学与软物质/复杂系统交叉（Quantum Transport, Spintronics & Soft/Complex Systems）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块完成凝聚态物理向 **介观超导器件**、**非线性光学与非微扰流体电子输运**、**无序复杂系统统计物理** 以及 **生物物理/人工智能交叉前沿** 的系统性收官与接口打通。其中 `CM5.1`（约瑟夫森结、Andreev 反射与介观超导）为超导量子器件与拓扑量子计算实验读取的核心必通节点；其余节点涵盖贝里曲率偶极驱动的非线性光电流与霍尔效应、电子粘滞流体力学、复本对称破缺（RSB）与堵塞相变、随机热力学及 AI 驱动材料/多体物理。此处最常见的「伪懂」包括：把金属-超导界面的亚能隙电导翻倍归因于普通单电子隧穿而非双电子 Andreev 反射、在时间反演不变体系中忽略费米面非中心对称分布产生的贝里曲率偶极贡献、混淆电子动量弛豫（Umklapp/杂质）与动量守恒电子-电子散射主导的流体力学区、把自旋玻璃中的淬火平均与退火平均混为一谈、以及把神经网络势能面（MLIP）的外推预测当成无条件物理真理。

---

## 模块内部依赖图

```mermaid
flowchart LR
    CM5_1["CM5.1 超导约瑟夫森结与介观超导"]
    CM5_2["CM5.2 非线性光学响应与拓扑光电流"]
    CM5_3["CM5.3 电子流体力学与非局域输运"]
    CM5_4["CM5.4 玻璃态、自旋玻璃与复本对称破缺"]
    CM5_5["CM5.5 生物物理与统计物理交叉前沿"]
    CM5_6["CM5.6 AI 与机器学习凝聚态应用"]

    CM5_4 --> CM5_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **CM5.1** | 超导约瑟夫森结、Andreev 反射与介观超导 | `[核心必通]` | `CM1.4`, `CM1.7`, `CM2.2` | `CM4.4` | 待测 | L3 |
| **CM5.2** | 非线性光学响应与拓扑光电流 | `[分支拓展]` | `F8.3`, `F8.4`, `CM1.1`, `CM1.2`, `CM2.1`, `CM4.3`, `CM4.5`, `CM6.4`, `CM6.5` | — | 待测 | L2 |
| **CM5.3** | 电子流体力学与非局域输运 | `[分支拓展]` | `F9.7`, `CM1.1`, `CM1.3`, `CM1.7`, `CM2.1`, `CM3.4`, `CM6.3`, `CM6.5` | — | 待测 | L2 |
| **CM5.4** | 玻璃态、自旋玻璃与复本对称破缺 | `[分支拓展]` | `F4.6`, `F5.6`, `F9.6`, `F10.2`, `F10.4`, `CM1.5`, `CM1.7`, `CM3.1` | `CM5.6` | 待测 | L2 |
| **CM5.5** | 生物物理与统计物理交叉前沿 | `[跨界接口]` | `CM3.1`, `CM3.4`, `QP1.6` | — | 待测 | L2 |
| **CM5.6** | AI 与机器学习凝聚态应用 | `[跨界接口]` | `CM3.5`, `CM3.6`, `CM5.4` | — | 待测 | L2 |

---

## 节点详细档案

### CM5.1 超导约瑟夫森结、Andreev 反射与介观超导
- **分层**：`[核心必通]` | **前置依赖**：`CM1.4`, `CM1.7`, `CM2.2` | **解锁下游**：`CM4.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 约瑟夫森效应（Josephson Effect）微观与唯象物理：DC 约瑟夫森关系 $I_s = I_c \sin\varphi$（Ambegaokar-Baratoff 公式 $I_c R_n = \frac{\pi \Delta}{2e}\tanh\frac{\Delta}{2k_B T}$）、AC 约瑟夫森关系 $\frac{d\varphi}{dt} = \frac{2eV}{\hbar}$ 与 Shapiro 台阶（$V_n = n \frac{hf}{2e}$）；RCSJ（电阻电容分流结）模型与热相位滑移（Phase slips）
- 正常金属-超导（N-S）界面的 Andreev 反射与 BTK 理论（Blonder-Tinkham-Klapwijk）：入射电子反向反射为空穴同时向超导体注入一个 $2e$ 库珀对的动量-自旋反演过程；无势垒极限（$Z=0$）下亚能隙电导翻倍（$G_{NS} = 2G_{NN}$）与隧穿极限（$Z \gg 1$）下恢复 BCS 准粒子态密度峰
- 约瑟夫森结中的 Andreev 束缚态（Andreev Bound States, ABS）与短结极限色散 $E_\pm(\varphi) = \pm \Delta \sqrt{1 - \tau \sin^2(\varphi/2)}$（Kulik-Omelyanchuk 关系与超流携带机制）；多重 Andreev 反射（MAR）导致的亚能隙电流台阶（$eV = 2\Delta/n$）
- 宏观量子干涉与介观超导电路：DC SQUID 磁通周期 $\Phi_0 = \frac{h}{2e}$ 与 Fraunhofer 衍射图样；$\pi$-结（铁磁弱连接或 $d$-波节点干涉导致基态相位差 $\varphi=\pi$）与拓扑超导 $4\pi$ 周期分数约瑟夫森效应（马约拉纳零模宇称保护交叉 $E_\pm \propto \pm \cos(\varphi/2)$ 及非平衡 Shapiro 缺失奇数台阶判据）

#### 硬核自检判据
- **L2 判据**：看到实验给出的 N-S 结微分电导 $dI/dV$ 曲线或超导结磁通调制曲线时，能立刻区分高透射 Andreev 平台（亚能隙增强）、低透射隧穿态密度峰与 Fano/Kondo 零偏压异常（ZBP），并由 Fraunhofer 旁瓣对称性判断结内超流密度空间分布是否均匀。
- **L3 判据**：合上教材完成：（1）求解一维 Bogoliubov-de Gennes（BdG）方程在具有 $\delta$ 势垒 $H\delta(x)$ 的 N-S 阶跃界面处的散射匹配条件，完整推导 BTK 公式中 Andreev 反射概率 $A(E)$ 与正常反射概率 $B(E)$，并验证 $Z=0$ 时 $|eV|<\Delta$ 区间电导精确加倍及超额电流（Excess current）；（2）解出 S-N-S 短结（$L \ll \xi$）透射率 $\tau$ 下 Andreev 束缚态能谱 $E_\pm(\varphi) = \pm \Delta\sqrt{1-\tau\sin^2(\varphi/2)}$ 并求导验证零温约瑟夫森电流公式；（3）推导 RCSJ 模型在过阻尼（$\beta_c \ll 1$）下的 I-V 特性曲线以及射频驱动下的贝塞尔函数 Shapiro 台阶宽度。
- **L4 判据**：能用 Usadel/Eilenberger 准经典格林函数方程处理扩散（Dirty limit）S-N-S 结与 S-F-S $\pi$ 结中的邻近效应（Proximity effect）及长程自旋三重态诱导；能辨析拓扑约瑟夫森结中非平衡准粒子毒化（Quasiparticle poisoning）、Landau-Zener 跃迁及常规高透射 ABS 造成的假 $4\pi$ 信号。

#### 常见“伪懂陷阱”
1. **认为“约瑟夫森电流只来自隧道势垒中库珀对的直接隧穿，而正常电流区没有 Andreev 束缚态”**：在 S-N-S 或高透射量子点接触结中，超流几乎完全由位于超导能隙内的离散 Andreev 束缚态随相位 $\varphi$ 的色散携带（$I = \frac{2e}{\hbar}\sum_n \frac{\partial E_n}{\partial \varphi}f(E_n)$），而在低透射隧道结极限（$\tau \ll 1$）时 ABS 贴近能隙边缘且连续态也参与贡献。
2. **看到 $dI/dV$ 在零偏压出现电导峰或 Shapiro 缺失奇台阶就直接宣称观测到马约拉纳 $4\pi$ 结**：局域无序导致的平庸 Andreev 束缚态（Quasi-Majorana states）在零偏压同样可以钉扎出接近 $2e^2/h$ 的电导峰；而在高透射 $\tau \to 1$ 的普通短结中，Landau-Zener 绝热/非绝热隧穿穿过微小反交叉能隙时同样会激发出伪 $4\pi$ 周期与奇台阶压制！
3. **把直流 SQUID 的临界电流极大值调制直接当成超导量子比特的能级劈裂**：宏观 SQUID 在经典相位区由两个结的正弦电流叠加给出 $I_{c,\text{tot}}(\Phi) = 2I_c |\cos(\pi\Phi/\Phi_0)|$，而量子比特（如 Transmon/Fluxonium）需要把相位 $\varphi$ 与结电荷 $Q$ 量子化为共轭算符 $[\varphi, N] = i$，且约瑟夫森能 $E_J$ 与充电能 $E_C = e^2/2C$ 之比决定了系统工作在电荷敏感区还是相干非线性振子区。

#### 经典教材与综述锚点
- Tinkham, *Introduction to Superconductivity* (2nd ed.), Ch. 6
- Nazarov & Blanter, *Quantum Transport: Introduction to Nanoscience*, Ch. 1–4
- Blonder, Tinkham & Klapwijk, *Transition from metallic to tunneling regimes in superconducting microconstrictions: Excess current, charge imbalance, and supercurrent conversion*, Physical Review B 25, 4515 (1982)
- Fu & Kane, *Josephson current and noise at a superconductor/quantum-spin-Hall-insulator/superconductor junction*, Physical Review B 79, 161408(R) (2009)

---

### CM5.2 非线性光学响应与拓扑光电流
- **分层**：`[分支拓展]` | **前置依赖**：`F8.3`, `F8.4`, `CM1.1`, `CM1.2`, `CM2.1`, `CM4.3`, `CM4.5`, `CM6.4`, `CM6.5` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 非线性响应微扰框架与体光伏效应（Bulk Photovoltaic Effect, BPVE）：在破缺空间反演对称性（Noncentrosymmetric）的晶体中，二阶光学电导张量 $\sigma^{(2)}_{abc}(0; \omega, -\omega)$ 产生无外部 $p$-$n$ 结的直流光电流；长度规范（Length gauge, $\mathbf{r} \cdot \mathbf{E}$）与速度规范（Velocity gauge）中的协变导数 $r^a_{nm;b}$ 及发散抵消求和规则
- 移位电流（Shift Current）与注入电流（Injection Current）：线性极化光在带间跃迁时电子实空间波包中心（Wannier 中心）突变位移 $R_{nm}^a = \mathcal{A}_n^a - \mathcal{A}_m^a - \partial_{k_a}\arg r_{nm}^b$ 导致的带间几何**移位电流**（依赖时间反演对称、无弛豫时间 $\tau$ 依赖）；圆偏振光打破正负动量布居对称性在时间反演下产生的**圆光电流效应（CPGE）/ 注入电流**（正比于弛豫时间 $\tau$，并在 Weyl 半金属中给出由手征节点拓扑荷决定的量子化 CPGE 阶梯）
- 贝里曲率偶极（Berry Curvature Dipole, BCD）与量子非线性霍尔效应：在时间反演不变但破缺反演的金属（如双层/少层 $\text{WTe}_2$）中，二阶直流与倍频横向电流 $J_a^{(2\omega)} \propto \tau \varepsilon_{abc} D_{bd} E_c E_d$，核心受费米面上的偶极矩 $D_{bd} = \int \frac{d^d k}{(2\pi)^d} f_0 \partial_{k_b}\Omega_d$ 驱动；与量子度规偶极（Quantum Metric Dipole）在 $\mathcal{PT}$ 对称反铁磁体（如 $\text{MnBi}_2\text{Te}_4$ 偶数层）中诱发的**内禀（$\tau^0$）非线性霍尔效应**对比
- 高阶谐波产生（HHG）与超快泵浦-探测（Pump-Probe）：强激光驱动下非微扰能带内布洛赫振荡与带间隧穿重连对拓扑不变量的超快读取，以及手征超导/CDW 态的时间分辨非线性 Kerr 与二次谐波（SHG）探针

#### 硬核自检判据
- **L2 判据**：给定晶体的磁点群对称性（是否破缺 $\mathcal{P}$、是否保留 $\mathcal{T}$ 或 $\mathcal{PT}$），能立即判断体系是否允许移位电流、常规 CPGE、贝里曲率偶极非线性霍尔效应或量子度规偶极内禀非线性霍尔效应，并说出各自对弛豫时间 $\tau$ 的标度依赖（$\tau^0$ vs $\tau^1$ vs $\tau^2$）。
- **L3 判据**：合上教材完成：（1）在弛豫时间近似下的半经典玻尔兹曼输运方程中将分布函数展开至电场二阶 $f = f_0 + f_1 + f_2$，并结合反常速度项 $-\frac{e}{\hbar}\mathbf{E}\times\boldsymbol{\Omega}$ 严格导出由贝里曲率偶极 $D_{ab}$ 主导的二阶非线性霍尔电导公式；（2）从二阶密度矩阵微扰论在长度规范下推导出移位电流电导 $\sigma_{\text{shift}}^{abb}(0; \omega, -\omega)$ 表达式，证明其中出现的规范不变移位矢量 $R_{nm}^a$ 对布洛赫波函数局域相位变换 $\psi_n \to e^{i\theta_n(\mathbf{k})}\psi_n$ 严格保持不变；（3）验证二维 $\mathcal{PT}$ 对称绝缘/金属体系中 $\Omega(\mathbf{k}) \equiv 0$ 时，为什么贝里曲率偶极消失但量子度规带归一化/带间修正仍可驱动 $\tau^0$ 阶的二阶非线性霍尔信号。
- **L4 判据**：能用图解微扰论或 Keldysh 格林函数处理长度规范与速度规范中低频发散的精确相消（Sum rules），分析电子-电子/激子相互作用（如激子移位电流 Excitonic shift current）以及非线性斜散射/侧跳（Skew scattering / Side jump）对测量非线性霍尔信号的竞争贡献。

#### 常见“伪懂陷阱”
1. **认为“存在时间反演对称性（$\mathcal{T}$）就必然禁止一切霍尔效应”**：$\mathcal{T}$ 对称性通过 Onsager 倒易关系禁止的是**线性**反常霍尔电导（$\sigma_{xy}^{(1)} = 0$）；在破缺反演的 $\mathcal{T}$ 对称非磁性材料中，费米面偏心与 Berry 曲率奇宇称分布结合，允许强烈的**二阶非线性霍尔效应**。
2. **用单粒子数值代码计算非线性光学电导时直接套用截断的速度规范 $\mathbf{p}\cdot\mathbf{A}$ 而未补齐高带虚跃迁求和规则**：在有限截断能带模型中，速度规范会在 $\omega \to 0$ 处产生 $1/\omega^2$ 的非物理虚假发散，必须谨慎运用广义导数或完整带间矩阵元恢复规范不变性。
3. **把所有实验测得的倍频横向电压 $V_{xy}^{2\omega}$ 都归因于内禀贝里曲率偶极**：热电效应（焦耳热与温度梯度引起的 Nernst/Seebeck 二次响应）、非均匀样品边界整流及杂质引发的非线性斜散射在 $\tau^1$ 和 $\tau^2$ 阶均会混入同频率信号，必须通过改变温度提取 $\sigma_{\text{NLH}} / \sigma_{xx}$ 与 $\sigma_{xx}^2$ 标度来剥离。

#### 经典教材与综述锚点
- Sodemann & Fu, *Quantum Nonlinear Hall Effect Induced by Berry Curvature Dipole in Time-Reversal Invariant Materials*, Physical Review Letters 115, 216806 (2015)
- Sipe & Shkrebtii, *Second-order optical response in semiconductors*, Physical Review B 61, 5337 (2000)
- Orenstein, Moore, Morimoto, Torchinsky, Harter & Hsieh, *Topology and Symmetry of Quantum Materials via Nonlinear Optical Responses*, Annual Review of Condensed Matter Physics 12, 247 (2021)
- Du, Lu & Xie, *Nonlinear Hall effects*, Nature Reviews Physics 3, 744 (2021)

---

### CM5.3 电子流体力学与非局域输运
- **分层**：`[分支拓展]` | **前置依赖**：`F9.7`, `CM1.1`, `CM1.3`, `CM1.7`, `CM2.1`, `CM3.4`, `CM6.3`, `CM6.5` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 电子输运的三重尺度区间与渡越：平均自由程对比 $\ell_{\text{ee}}$（动量守恒的电子-电子散射长度）、$\ell_{\text{mr}}$（杂质/声子/Umklapp 动量弛豫长度）与器件特征宽度 $W$；弹道区（Ballistic: $\ell_{\text{ee}}, \ell_{\text{mr}} \gg W$）、扩散欧姆区（Diffusive: $\ell_{\text{mr}} \ll W, \ell_{\text{ee}}$）与流体力学区（Hydrodynamic: $\ell_{\text{ee}} \ll W \ll \ell_{\text{mr}}$）
- 粘滞电子流（Viscous Electron Flow）与 Gurzhi 效应：Navier-Stokes 动量守恒方程引入电子剪切粘度 $\eta \sim v_F \ell_{\text{ee}}$（及体粘度 $\zeta$）；Poiseuille 抛物线速度剖面导致的电导随温度升高而增大（$dR/dT < 0$，由于 $\ell_{\text{ee}} \propto T^{-2}$ 减小使粘度 $\eta$ 降低从而减小边界摩擦损耗）的 Gurzhi 效应，以及受阻通道中出现的涡旋（Whirlpools）与**负非局域电阻**（Negative nonlocal resistance）
- 石墨烯与 Weyl 半金属中的电子流体力学：电中性点附近的 Dirac 流体（Dirac fluid，电子-空穴等离子体双流体动力学），导致 Wiedemann-Franz 定律严重违背（洛伦兹数 $L = \kappa / (\sigma T) \gg L_0$，由于电场下电子-空穴反向运动受到强烈库仑拖曳而热流由双极同向运动承担无阻尼）
- 量子流体中的反常输运系数与霍尔粘度（Hall / Odd Viscosity）：破缺时间反演对称性的二维电子流（如强磁场或反常霍尔流体）中出现非耗散反对称粘度张量 $\eta_H$，修正霍尔电导的非局域 $q^2$ 梯度项（与导向中心拓扑自旋及 Wen-Zee 项关联）及受限沟道中的奇异流场分布

#### 硬核自检判据
- **L2 判据**：给定电子体系各散射平均自由程与样品尺寸 $(\ell_{\text{ee}}, \ell_{\text{mr}}, W)$，能立刻判断其所处的输运区间，并说明为何在常规高浓度杂质金属中永远看不到粘滞电子流（以及为什么在超高迁移率石墨烯、$\text{PdCoO}_2$ 或 $\text{GaAs}$ 二维电子气中能够观测到）。
- **L3 判据**：合上教材完成：（1）在宽度为 $W$ 的二维带状通道（取无滑移边界条件 $v_x(\pm W/2)=0$）下求解带欧姆阻尼的稳态线性化 Navier-Stokes 方程 $\eta \nabla^2 v_x - \frac{n m^*}{\tau_{\text{mr}}} v_x = e n E_x$，导出通道平均电阻率对 Gurzhi 长度 $D_\nu = \sqrt{\nu \tau_{\text{mr}}}$ 的依赖关系并证明在 $W \ll D_\nu$ 时呈现反常标度 $R \propto \eta / W^2$；（2）针对半无限大二维流体面在点源电流注入几何下求解粘滞 Stokes 流流函数，证明注入点旁侧可形成流场回流涡旋并导致局部静电势分布出现负非局域电阻信号；（3）推导 Dirac 流体双流体线性响应方程组，计算电中性处热导率发散极限（对电子-空穴相对摩擦解耦）如何产生巨大超额洛伦兹数 $L / L_0 \gg 1$。
- **L4 判据**：能从线性化 Boltzmann 碰撞积分（区分偶宇称与奇宇称角动量模态的各向异性弛豫，即二维断层 Tomographic 流体力学效应 $\gamma_m \propto m^4$）推导剪切粘度 $\eta$ 与霍尔粘度 $\eta_H$ 的微观 Kubo/动力学表达式，并在实验输运分析中把粘滞效应引起的负非局域电压与弹道聚焦效应（Ballistic focusing）严格区分。

#### 常见“伪懂陷阱”
1. **将“电子粘滞区出现负非局域电阻”视为仅由流体力学专属的现象**：在纯弹道区（$\ell_{\text{ee}}, \ell_{\text{mr}} \gg W$），电子从注入电极直线弹道射向对面边界反弹同样可以在邻近探针处产生负的非局域电压（弹道飞越/聚焦效应）；必须依赖随温度升高粘滞负信号先增强再随 $\ell_{\text{mr}}$ 缩短而消失的非单调温度曲线或实空间扫描成像（如扫描氮空位磁力计）来确证粘滞流。
2. **在二维费米液体计算剪切粘度时忽略二维碰撞相空间的断层异常（Tomographic Effect）**：由于二维圆形费米面运动学约束，正反冲对撞导致角向奇宇称谐波模式（$m$ 为奇数）的弛豫率显著慢于偶宇称模式（$\tau_{\text{odd}}^{-1} \sim (T/E_F)^4$ vs $\tau_{\text{even}}^{-1} \sim (T/E_F)^2$），使得二维电子气在低温下出现超越传统单弛豫时间近似的非局域广义粘滞行为。
3. **误以为电流体流动总能完美满足“无滑移边界条件（No-slip boundary）”**：实际原子级光滑的石墨烯边缘或静电门控边界更接近部分滑移乃至镜面反射（Slip length $\zeta_s$ 很大甚至 $\zeta_s \to \infty$），无滑移极限下的 Gurzhi 增强效应往往因滑移边界而大幅减弱甚至被掩盖。

#### 经典教材与综述锚点
- Lucas & Fong, *Hydrodynamics of electrons in graphene*, Journal of Physics: Condensed Matter 30, 053001 (2018)
- Gurzhi, *Hydrodynamic effects in solids at low temperature*, Soviet Physics Uspekhi 11, 255 (1968)
- Narozhny, Gornyi, Mirlin & Schmalian, *Hydrodynamic Approach to Electronic Transport in Graphene*, Annalen der Physik 529, 1700043 (2017)
- Scaffidi, Nandi, Schmidt, Mackenzie & Moore, *Hydrodynamic Electron Flow and Hall Viscosity*, Physical Review Letters 118, 226601 (2017)

---

### CM5.4 玻璃态、自旋玻璃与复本对称破缺
- **分层**：`[分支拓展]` | **前置依赖**：`F4.6`, `F5.6`, `F9.6`, `F10.2`, `F10.4`, `CM1.5`, `CM1.7`, `CM3.1` | **解锁下游**：`CM5.6`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 淬火无序系统统计力学与自旋玻璃模型：Edwards-Anderson（EA）短程自旋玻璃与 Sherrington-Kirkpatrick（SK）无限程平均场自旋玻璃（$J_{ij} \sim \mathcal{N}(0, J^2/N)$）；自发破缺时间反演与 Edwards-Anderson 序参量 $q_{\text{EA}} = \frac{1}{N}\sum_i \langle S_i \rangle^2$（磁化 $\overline{\langle S_i \rangle} = 0$ 但 $q_{\text{EA}} > 0$）
- 复本方法（Replica Method）与 Parisi 复本对称破缺（Replica Symmetry Breaking, RSB）：淬火自由能的复本极限 $\overline{\ln Z} = \lim_{n \to 0} \frac{\overline{Z^n} - 1}{n}$；SK 模型的复本对称（RS）解在低温（低于 de Almeida-Thouless 线）处由于负熵与负纵向质量模态而失稳；Parisi 分层连续 RSB 方案（1-RSB $\to \infty$-RSB）及超度量性（Ultrametricity）自由能谷地树状几何结构、重叠概率分布 $P(q)$ 与物理非自平均性（Non-self-averaging）
- 动力学玻璃态与随机一阶相变（RFOT）：$p$-自旋球形模型（$p \ge 3$）中的动力学阻塞温度 $T_d$（Mode-Coupling 模耦合奇点与衰老动力学 Aging / 违背涨落-耗散定理 FDT）与热力学 Kauzmann 危机温度 $T_K$（构造熵 Configurational entropy $\Sigma(T)$ 归零与 1-RSB 解）
- 结构玻璃、无限维硬球极限与堵塞相变（Jamming）：无淬火无序的自生玻璃化（Self-generated glassiness）、高维液体至理想玻璃（Gardner 相变，边缘稳定态 Marginal stability）的精确解析解，以及零温非晶态软球体系的堵塞相变（等静定条件 Isostaticity $z_c = 2d$、临界标度与低频非声子准局域模）

#### 硬核自检判据
- **L2 判据**：能用物理语言清晰解释为什么自旋玻璃不存在均匀铁磁或交错反铁磁长程序却有明确的相变特征（非线性磁化率 $\chi_3$ 发散），并能说明复本对称解（RS）在低温下为何必定失败、重叠分布函数 $P(q)$ 出现非平凡连续支撑意味着怎样的能量地形结构。
- **L3 判据**：合上教材完成：（1）对 SK 模型执行复本技巧 $\overline{Z^n}$ 高斯积分与 Hubbard-Stratonovich 变换，写出鞍点方程并求解复本对称（RS）序参量 $q$，显式计算 RS 解在 $T \to 0$ 时的反常负熵 $S(0) = -N/(2\pi)$；（2）线性分析复本空间 Hessian 矩阵（Replicon 模态）在对称鞍点处的稳定性，导出零外场与有限外场下的 de Almeida-Thouless（AT）失稳条件；（3）写出 Parisi 1-RSB 矩阵块结构，计算自由能与态复杂度（Complexity）$\Sigma$ 对块大小参数 $m \in [0,1]$ 的变分条件。
- **L4 判据**：能对比动力学物理态（Cugliandolo-Kurchan 衰老动力学与有效温度 $T_{\text{eff}} = T/X(q)$）与静态 Parisi 分布函数 $P(q)$ 的对应关系，并理解从高维硬球玻璃（Gardner 边缘稳定相）到物理三维有限维液滴（Droplet）图像 vs RSB 争议之间的核心数学与物理障碍。

#### 常见“伪懂陷阱”
1. **混淆“退火平均（Annealed average $\ln \overline{Z}$）”与“淬火平均（Quenched average $\overline{\ln Z}$）”**：在实验自旋玻璃中杂质交换键 $J_{ij}$ 是固定不变的（淬火），物理可观测量由 $\overline{\ln Z}$ 决定；若错误地交换求对数和平均顺序，意味着允许无序键 $J_{ij}$ 随自旋一起热涨落达平衡，会直接抹掉阻挫与玻璃相。
2. **以为复本对称破缺中的“$n \to 0$ 解析延拓”只是无物理意义的纯数学把戏**：虽然复本空间构造是形式上的，但 Parisi ansatz 精确给出了任意纯态间的重叠分布 $P(q)$（后被 Talagrand 与 Guerra 用严格数学概率方法完全证明），且 $P(q)$ 的非平凡宽度等价于真实系统自由能谷之间呈现层次化的超度量结构。
3. **认为结构玻璃相变温度 $T_g$ 是一个精确的热力学相变点**：常规实验观测到的玻璃化转变 $T_g$ 取决于降温速率（动力学弛豫时间 $\tau_\alpha$ 超越实验观测时间窗时的动力学冻结），而理论上的理想热力学玻璃转变（Kauzmann 温度 $T_K$）在真实三维冷却中由于动力学急剧变慢而难以直接达到。

#### 经典教材与综述锚点
- Mézard, Parisi & Virasoro, *Spin Glass Theory and Beyond*
- Nishimori, *Statistical Physics of Spin Glasses and Information Processing: An Introduction*
- Parisi, Urbani & Zamponi, *Theory of Simple Glasses: Exact Solutions in Infinite Dimensions*
- Liu & Nagel, *The Jamming Transition and the Marginally Jammed Solid*, Annual Review of Condensed Matter Physics 1, 347 (2010)

---

### CM5.5 生物物理与统计物理交叉前沿
- **分层**：`[跨界接口]` | **前置依赖**：`CM3.1`, `CM3.4`, `QP1.6` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 随机热力学与非平衡稳态（NESS）：过阻尼朗之万动力学与离散态主方程（Master equation）中的轨迹熵（Trajectory entropy）、内能与热/功定义（Sekimoto 框架）；精细平衡破缺下的非平衡稳态环流（Probability currents）与熵产生率 $\dot{S}_{\text{tot}} \ge 0$；Jarzynski 等式、Crooks 涨落定理与 Hatano-Sasa 稳态热力学推广
- 热力学不确定关系（Thermodynamic Uncertainty Relation, TUR）与速度极限：在稳态连续时间马尔可夫过程中任意广义流 $J$ 的相对涨落受限于总熵产生 $\sigma$：$\frac{\text{Var}(J)}{\langle J \rangle^2} \ge \frac{2k_B}{\sigma}$（精密生物钟、分子马达步进精度与能量耗散之间的普适贸易权衡），以及向量子开放系统与离散周期驱动协议的修正边界
- 细胞内的液-液相分离（LLPS）与无膜细胞器（Biomolecular Condensates）：多价大分子（IDP 蛋白质与 RNA）的 Flory-Huggins 聚合物溶液理论与“Sticker-and-Spacer”微相结构；耦合化学反应循环（ATP 驱动的磷酸化/去磷酸化）的**活性相分离**——打破常规 Ostwald 熟化规律从而主动调控凝聚体尺度的稳态抑制机制
- 生命信息热力学与感官自适应：Hopfield 动力学校对（Kinetic proofreading，消耗化学自由能超越平衡态识别错误率下界）、信息引擎（Maxwell 妖与反馈控制下的 Sagawa-Ueda 信息热力学不等式 $W \le -\Delta F + k_B T I$）及细胞趋化性（Chemotaxis）中的能量消耗与信号保真度/信息处理极限

#### 硬核自检判据
- **L2 判据**：给定一个生物化学反应网络（如分子马达周期或动力学校对三态环路），能写出其主方程转移速率、计算驱动亲和势（Chemical affinity $\mathcal{A} = \Delta \mu / k_B T$）与稳态净流，并用 TUR 与动力学校对定性评估提高识别精度或降低时间抖动所需的最低 ATP 水解耗散代价。
- **L3 判据**：合上教材完成：（1）对一维连续时间两态或三态马尔可夫循环网络，解析推导其稳态概率流与总熵产生率 $\dot{S}_{\text{tot}} = \sum_{i<j}(J_{ij})\ln\frac{k_{ij}p_i}{k_{ji}p_j}$，并结合大偏差理论（Level-2.5 large deviation rate function）证明经典稳态 TUR 不等式 $\frac{\text{Var}(J)}{\langle J\rangle^2} \ge \frac{2k_B}{\Sigma}$；（2）写出带一阶非平衡化学反应源项的 Cahn-Hilliard（Model B）修饰自由能方程 $\partial_t \phi = M\nabla^2(\frac{\delta F}{\delta \phi}) - k_{\text{chem}}(\phi - \phi_0)$，用线性稳定性分析证明非平衡化学循环如何在有限波矢 $k_* > 0$ 处截断粗化过程并稳定单分散液滴尺寸；（3）推导双通道 Hopfield 动力学校对模型中的不可逆耗散步骤如何将平衡错配率 $\epsilon_0 = e^{-\Delta G / k_B T}$ 压低至 $\epsilon_0^2$。
- **L4 判据**：能运用非厄米/非互易多组分广义流体力学与活性相分离场论（Active Model B+）分析多组分生物凝聚体的界面张力与多相润湿调控；能结合随机控制与信息论计算连续感官网络对时变外部配体浓度的最优贝叶斯滤波功耗极限。

#### 常见“伪懂陷阱”
1. **将平衡态热力学二定律直接套用于细胞内微小涨落轨迹**：宏观不可逆性 $\langle \Delta S_{\text{tot}}\rangle \ge 0$ 仅在系综平均意义下成立；在纳米尺度的单分子马达或酶催化单次轨迹中，瞬时负熵产生事件（违反“瞬间二定律”的逆向步进）不仅存在，而且其出现概率严格受 Crooks 涨落定理约束。
2. **盲目把稳态 TUR 公式 $\text{Var}(J)/\langle J\rangle^2 \ge 2/\Sigma$ 套用到周期外部驱动（Floquet）或含惯性欠阻尼/量子相干体系**：经典稳态 TUR 的严格推导前提是时间齐次的过阻尼马尔可夫动力学与局域精细平衡；在时变周期驱动或存在速度奇变量/强相干动力学时，相对涨落可跌破 $2/\Sigma$（需改用广义指数松弛边界）。
3. **认为细胞内任何生物分子凝聚体的形成都能直接套用两相 Flory-Huggins 平衡相图解释**：细胞内液滴处于高度拥挤的多组分非平衡环境中，受到骨架弹性网络约束（抑制粗化）和酶催化的持续化学驱动（主动产生或溶解凝聚体），仅用静态平衡相分离会错判核化阈值与尺寸分布。

#### 经典教材与综述锚点
- Seifert, *Stochastic thermodynamics, fluctuation theorems and molecular machines*, Reports on Progress in Physics 75, 126001 (2012)
- Peliti & Pigolotti, *Stochastic Thermodynamics: An Introduction*
- Barato & Seifert, *Thermodynamic Uncertainty Relation for Biomolecular Processes*, Physical Review Letters 114, 158101 (2015)
- Hyman, Weber & Jülicher, *Liquid-Liquid Phase Separation in Biology*, Annual Review of Cell and Developmental Biology 30, 39 (2014)

---

### CM5.6 AI 与机器学习凝聚态应用
- **分层**：`[跨界接口]` | **前置依赖**：`CM3.5`, `CM3.6`, `CM5.4` | **解锁下游**：无
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 机器学习原子间势（MLIP）与第一性原理分子动力学加速：对称性不变（Behler-Parrinello 对称函数、SOAP）与 $E(3)$ 等变图神经网络（Equivariant GNN, 如 NequIP / MACE）架构，将 DFT 精度力场从数百原子尺度推广至百万原子长尺度动力学（热导率、相变、非晶与缺陷动力学），以及多体局域环境的力/应力张量自动微分与主动学习（Active learning）采样策略
- 晶态材料发现与结构预测：晶体图神经网络（CGCNN / 等变图表示）预测电子带隙、超导 $T_c$ 代理特征与生成扩散模型（Crystal diffusion / Flow matching）定向生成稳定三维晶体结构（结合空间群 Wyckoff 位置约束与凸包 Convex hull 热力学稳定性验证）
- 机器学习识别物相与实验谱学反演：监督与无监督学习（PCA、变分自编码器 VAE、扩散映射与量子纠缠数据分类）在无预先构造序参量时从蒙特卡洛构型/量子模拟器快照中自动提取拓扑绕数或 Ising/BKT 相变边界；基于机器学习求解格林函数解析延拓（替代传统最大熵 MaxEnt）与 ARPES/STM 图像噪声去除
- 神经量子态（Neural Quantum States, NQS）与阻挫多体求解深化：结合对称性群投影与图神经网络/Transformer 架构处理二维高阻挫反铁磁体（如 $J_1$-$J_2$ 正方/三角/Kagome 晶格量子自旋液体竞争基态）与连续空间/格点费米子（FermiNet / Slater-Backflow 神经波函数）；对比自旋玻璃与神经网络损失地形（Loss landscape）及自然梯度随机重构（SR / MinSR）在百万参数规模下的可扩展性

#### 硬核自检判据
- **L2 判据**：面对一篇将 MLIP 或晶体生成模型用于新材料发现的论文，能立刻核查其训练数据集覆盖的相空间/温度压强范围、能量和力的 RMSE 与目标物理能量尺度对比、外推稳定性测试（是否出现“非物理原子坍缩”），以及新预测晶体是否在竞争相构成的完整凸包（$E_{\text{hull}} \le 0$）上真正热力学稳定。
- **L3 判据**：合上教材完成：（1）推导 $E(3)$ 等变消息传递神经网络中利用球谐函数 $Y_{\ell m}(\hat{\mathbf{r}}_{ij})$ 与 Clebsch-Gordan 张量积构造保持三维旋转/反演协变性的张量特征（如二阶应力或偶极矢量输出）的数学原则；（2）针对 $S=1/2$ 阻挫海森堡模型写出 RBM 或图神经网络变分波函数 $\Psi_\theta(\sigma)$，在考虑自旋翻转与晶格对称性投影后推导复数参数下的对数导数算符 $O_k(\sigma)$ 与最小步随机重构（MinSR）矩阵求逆恒等式（将复杂度从参数维数 $N_p^3$ 降至样本数 $N_s^3$）；（3）解释为什么监督学习的神经网络可以区分二维 Ising 顺磁与铁磁相却难以直接在不提供相位/非局域特征（如 Wilson loop）的前提下区分 Toric Code 拓扑序与平庸积态。
- **L4 判据**：能结合物理对称性与渐近界（如强关联库仑尖点 Kato cusp condition 与长程静电 Ewald 求和）诊断神经网络势能面和神经量子态的表达瓶颈（Sign problem 学习复杂度——在高度阻挫模型中波函数符号结构对泛化能力构成的指数门槛），并将 MLIP 嵌入路径积分分子动力学（PIMD）定量模拟轻元素超导/铁电体的核量子效应。

#### 常见“伪懂陷阱”
1. **认为“只要晶体生成模型产出的结构满足 DFT 负形成能（$E_f < 0$）就是稳定可合成的新材料”**：负形成能仅仅说明相对于单质稳定，材料要真实热力学稳定必须位于所有已知二元/三元竞争相组成的凸包之下（Energy above hull $E_{\text{hull}} \approx 0$），且还要通过声子谱无虚频（动力学稳定）与有限温动力学势垒考验。
2. **把基于有限DFT泛函（如 PBE）训练出来的 MLIP 当成超越 DFT 精度的新物理**：机器学习势能面只能以低成本逼近其训练标签所用的量子化学/DFT 泛函本身；若上游 PBE 泛函对强关联 $d/f$ 电子（如铜氧化物/镍基体）或范德华色散存在系统性偏差，MLIP 会以高速度忠实复现这些系统误差。
3. **以为神经量子态（NQS）在阻挫自旋液体或费米子体系中已完全克服了“符号问题（Sign problem）”**：尽管 NQS 不受量子蒙特卡洛负符号采样爆炸的直接约束，但在强阻挫或大费米面体系中，学习正确的高维节面（Nodal surface）或 Marshall 符号律偏离本身依然构成极具挑战性的非凸优化与泛化瓶颈，能量越低并不自动保证长程纠缠/关联性质精确收敛（必须检验能量方差 $V$-score 与多尺度关联）。

#### 经典教材与综述锚点
- Carleo, Cirac, Cranmer, Daudet, Schuld, Tishby, Vogt-Maranto & Zdeborová, *Machine learning and the physical sciences*, Reviews of Modern Physics 91, 045002 (2019)
- Behler, *Four Generations of High-Dimensional Neural Network Potentials*, Chemical Reviews 121, 10037 (2021)
- Carrasquilla & Melko, *Machine learning phases of matter*, Nature Physics 13, 431 (2017)
- Carleo & Troyer, *Solving the quantum many-body problem with artificial neural networks*, Science 355, 602 (2017)
