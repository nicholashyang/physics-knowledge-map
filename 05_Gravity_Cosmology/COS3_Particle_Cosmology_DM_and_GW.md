---
module: "COS3"
domain: "05_Gravity_Cosmology"
title: 粒子宇宙学、暗物质与随机引力波
node_count: 6
core_count: 4
branch_count: 1
interface_count: 1
tags:
  - particle-cosmology
  - dark-matter
  - baryogenesis
  - phase-transitions
  - primordial-black-holes
  - gravitational-waves
---

# COS3 · 粒子宇宙学、暗物质与随机引力波（Particle Cosmology, Dark Matter & Stochastic GW）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块是高能粒子物理（BSM / 有效场论 / 有限温场论）与宇宙学、多信使天体物理深度交汇的前沿枢纽。它直面标准模型最确凿的几大观测缺口——**暗物质本质、宇宙重子不对称性以及早期宇宙强相变与原初致密天体**。博士生在此模块不仅要掌握热退耦与重子生成的经典定量计算，更要建立跨十余个数量级质量窗口（从 $10^{-22}\text{ eV}$ 模糊暗物质到 $M_\odot$ 原初黑洞）的全局唯象与多信使互补视野。

---

## 模块内部依赖图

```mermaid
flowchart LR
    COS3_1["COS3.1 暗物质观测与热/非热产生"]
    COS3_2["COS3.2 波动暗物质、轴子与轻暗物质"]
    COS3_3["COS3.3 暗物质多信使探测与 EFT"]
    COS3_4["COS3.4 重子不对称性起源"]
    COS3_5["COS3.5 一阶相变与随机引力波背景"]
    COS3_6["COS3.6 原初黑洞、拓扑缺陷与致密天体"]

    COS3_1 --> COS3_3
    COS3_2 --> COS3_3
    COS3_4 --> COS3_5
    COS3_2 --> COS3_6
    COS3_5 --> COS3_6
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **COS3.1** | 暗物质观测证据与经典热退耦 | `[核心必通]` | `F3.6`, `F9.7`, `COS2.1`, `COS2.2`, `COS2.5`, `COS2.6`, `COS6.5` | `COS3.3`, `COS5.2`, `COS5.3` | 待测 | L3 |
| **COS3.2** | 波动暗物质与轻暗物质 | `[核心必通]` | `F1.7`, `F3.5`, `F3.6`, `QCD3.2`, `TH7.4`, `COS2.1`, `COS2.2`, `COS2.3`, `COS2.5`, `COS2.6` | `EW4.5`, `EW5.1`, `COS3.3`, `COS3.6`, `COS4.4`, `COS5.3`, `QP5.6` | 待测 | L3 |
| **COS3.3** | 暗物质多信使探测与有效场论 | `[核心必通]` | `F2.4`, `F3.4`, `QCD3.1`, `QCD3.2`, `QCD3.7`, `EW6.5`, `COS3.1`, `COS3.2`, `COS6.6` | `EW4.2` | 待测 | L3 |
| **COS3.4** | 重子不对称性起源（EWBG 与 Leptogenesis） | `[核心必通]` | `F1.3`, `F1.7`, `EW6.3`, `COS2.2` | `EW5.5`, `COS3.5` | 待测 | L3 |
| **COS3.5** | 早期宇宙一阶相变与随机引力波背景 | `[分支拓展]` | `F1.3`, `F1.4`, `F3.6`, `F4.7`, `F9.2`, `F9.6`, `COS1.3`, `COS2.2`, `COS3.4` | `EW5.5`, `COS3.6`, `COS4.7` | 待测 | L2 |
| **COS3.6** | 原初黑洞（PBH）、拓扑缺陷与致密天体物理接口 | `[跨界接口]` | `F1.7`, `QCD4.7`, `QCD7.4`, `COS1.2`, `COS1.3`, `COS1.4`, `COS1.6`, `COS2.3`, `COS2.4`, `COS3.2`, `COS3.5` | `COS4.7` | 待测 | L2 |

---

## 节点详细档案

### COS3.1 暗物质观测证据与经典热退耦
- **分层**：`[核心必通]` | **前置依赖**：`F3.6`, `F9.7`, `COS2.1`, `COS2.2`, `COS2.5`, `COS2.6`, `COS6.5` | **解锁下游**：`COS3.3`, `COS5.2`, `COS5.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 多尺度暗物质观测证据：星系旋转曲线、星系团维里定理与子弹星系团（Bullet Cluster）引力透镜、CMB 声学峰第三峰与 $\Omega_c h^2 \approx 0.120$、大尺度结构与 Lyman-$\alpha$ 森林
- 热退耦（Freeze-out）Boltzmann 方程：共动数密度 $Y = n_\chi/s$ 随 $x = m_\chi/T$ 的演化 $\frac{dY}{dx} = -\frac{\lambda}{x^2}(Y^2 - Y_{\text{eq}}^2)$、热平均湮灭截面 $\langle \sigma v \rangle$ 与经典 WIMP 奇迹（$\langle \sigma v \rangle \approx 3\times 10^{-26}\text{ cm}^3/\text{s}$）
- Griest-Kamionkowski 幺正性质量上限（热遗迹 $m_\chi \lesssim 100\text{ TeV}$）与 Lee-Weinberg 质量下限（电弱相互作用热遗迹 $\gtrsim \text{GeV}$）
- 三大经典热退耦例外机制（Griest-Seckel）：共湮灭（Coannihilation）、共振湮灭（$s$-channel resonance）与禁戒通道（Forbidden DM, $m_\chi < m_{\text{final}}$）
- 长程力非微扰修正：Sommerfeld 增强（$v \to 0$ 时 $S \sim \pi\alpha/v$ 及零能共振）与束缚态形成（Bound-State Formation, BSF）对重 WIMP 遗迹丰度与间接探测的影响
- 非标准与非热产生范式：Freeze-in（FIMP，极弱耦合 $y \sim 10^{-11}$ 从热浴缓慢渗出，区分 IR vs UV freeze-in）、强相互作用大质量粒子（SIMP, $3 \to 2$ 湮灭）、Cannibal 暗物质、非对称暗物质（ADM）与早物质主导期熵稀释

#### 硬核自检判据
- **L2 判据**：面对任意新提出的暗物质候选者，能迅速判断它属于热平衡 Freeze-out、非热 Freeze-in 还是数改变（$3\to 2$）机制，并指出其遗迹丰度 $\Omega_\chi h^2$ 对耦合常数的单调性方向（Freeze-out 与 $\langle \sigma v \rangle^{-1}$ 成正比，Freeze-in 与耦合平方正比）。
- **L3 判据**：合上教材从相空间 Boltzmann 方程出发推导共动丰度方程 $\frac{dY}{dx} = -\frac{s\langle \sigma v\rangle}{Hx}(Y^2 - Y_{\text{eq}}^2)$，利用解析冻结近似求出冻结温度 $x_f = m_\chi/T_f \approx 20\text{--}25$ 及 $\Omega_\chi h^2 \propto \frac{x_f}{\sqrt{g_*} M_{\text{Pl}} \langle \sigma v \rangle}$，并手算出 $s$-wave 与 $p$-wave 湮灭截面的数值差异；独立推导 IR Freeze-in 的解析丰度标度律 $Y_\infty \propto \frac{y^2 M_{\text{Pl}}}{m_\chi}$（证明其由 $T \sim m_\chi$ 红外主导而与 $T_{\text{RH}}$ 无关）。
- **L4 判据**：能处理动力学脱耦（Kinetic decoupling）早于化学冻结时的非平衡动量分布修正（突破标准局部热平衡假定，直接求解未积分的相空间分布 $f(p,t)$），或在重电弱多重态（如 Wino/Higgsino）热退耦中联合计算耦合道 Sommerfeld 效应与辐射束缚态俘获。

#### 常见“伪懂陷阱”
1. **认为 WIMP 遗迹丰度强烈依赖暗物质质量 $m_\chi$**：由于 $\Omega_\chi \propto m_\chi Y_\infty$ 而 $Y_\infty \propto \frac{x_f}{m_\chi M_{\text{Pl}} \langle \sigma v \rangle}$，$m_\chi$ 在公式中显式相消（只留对数级的 $x_f$ 与 $g_*$ 依赖），真正决定热遗迹丰度的是 $\langle \sigma v \rangle$ 本身！
2. **用非相对论展开 $\langle \sigma v \rangle = a + b v^2$ 直接处理共振或阈值附近湮灭**：正如 Gondolo-Gelmini 经典工作所指出的，在 $s$-道共振（$2m_\chi \approx m_R$）或新通道开启阈值附近，泰勒展开彻底失效，必须使用精确的修正贝塞尔函数 $K_1, K_2$ 积分形式计算热平均。
3. **混淆化学退耦（Chemical Freeze-out）与动力学退耦（Kinetic Freeze-out）**：暗物质数密度冻结于 $x_f \sim 20$（湮灭率 $\Gamma_{\text{ann}} \sim H$），但弹性散射率受热浴靶粒子数密度（而非指数压低的 $n_\chi$）支配，因此暗物质通常在低得多的温度（$T_{\text{kd}} \sim \text{MeV--GeV}$）才脱离热浴动能平衡，该温度直接决定了最小暗物质原初微晕质量。

#### 经典教材与综述锚点
- Kolb & Turner, *The Early Universe*, Ch. 5
- Lin, *TASI Lectures on Dark Matter Physics*
- Gondolo & Gelmini, *Cosmic abundances of stable particles: Improved analysis* (Nucl. Phys. B)
- Griest & Seckel, *Three exceptions in the calculation of relic abundances* (Phys. Rev. D)

---

### COS3.2 波动暗物质与轻暗物质
- **分层**：`[核心必通]` | **前置依赖**：`F1.7`, `F3.5`, `F3.6`, `QCD3.2`, `TH7.4`, `COS2.1`, `COS2.2`, `COS2.3`, `COS2.5`, `COS2.6` | **解锁下游**：`EW4.5`, `EW5.1`, `COS3.3`, `COS3.6`, `COS4.4`, `COS5.3`, `QP5.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 波动暗物质（Wave DM）下限与相空间密度限制：Tremaine-Gunn 费米子界（$m_{\text{fermion}} \gtrsim \mathcal{O}(100\text{ eV})$）vs 玻色子相干经典波行为（$m \lesssim 10\text{ eV}$ 时单德布罗意体积内占据数 $\gg 1$）
- QCD 轴子（Axion）：Peccei-Quinn (PQ) 对称性破缺与强 CP 问题、手征微扰论给出的轴子质量关系 $m_a f_a \approx m_\pi f_\pi \frac{\sqrt{m_u m_d}}{m_u + m_d} \approx (75\text{ MeV})^2$、基准模型 KSVZ 与 DFSZ 及其光子/核子/电子耦合
- 失准机制（Misalignment Mechanism）：$\ddot{\theta} + 3H\dot{\theta} + m_a^2(T)\sin\theta = 0$，哈勃摩擦冻结至 $3H(T_{\text{osc}}) \approx m_a(T_{\text{osc}})$ 开始相干振荡（表现如冷暗物质 $\rho_a \propto a^{-3}$）；QCD 拓扑磁化率温度依赖 $m_a(T) \propto T^{-n/2}$ 与经典轴子窗口 $f_a \sim 10^{11}\text{--}10^{12}\text{ GeV}$
- 暴胀前 vs 暴胀后 PQ 破缺情景：暴胀前情景的轴子等曲率涨落（Isocurvature）对 $H_{\text{inf}}$ 的强限制；暴胀后情景的拓扑缺陷——全局宇宙弦（Axion strings）与畴壁（Domain walls，$N_{\text{DW}} = 1$ 避免畴壁灾难）辐射对轴子丰度的贡献
- 类轴子粒子（ALPs）、超轻模糊暗物质（Fuzzy DM, $m \sim 10^{-22}\text{--}10^{-19}\text{ eV}$）：Schrödinger-Poisson 方程、量子压强与孤子核（Soliton core）、Lyman-$\alpha$ 森林与超暗矮星系（UFDs）对质量的强约束
- 暗光子（Dark Photon）与亚 GeV 轻暗物质：动力学混合 $\epsilon F_{\mu\nu}F'^{\mu\nu}$、暴胀期间纵向模引力产生、天体物理冷却界（红巨星、水平分支星、SN1987A）与共振腔/卤素镜探测（ADMX, ABRACADABRA, MADMAX）

#### 硬核自检判据
- **L2 判据**：能清晰区分暴胀前（Pre-inflationary，初始失准角 $\theta_i$ 为单一自由参数，受 CMB 等曲率约束）与暴胀后（Post-inflationary，失准角空间平均且含弦/畴壁辐射，理论上对应确定的 $m_a$ 预言）两种 QCD 轴子宇宙学分支；能解释为什么费米子不可能成为质量低于 $\sim 100\text{ eV}$ 的暗物质。
- **L3 判据**：合上教材用 ChPT 推导 QCD 轴子质量与衰变常数关系 $m_a f_a$；在恒定质量与幂律温度依赖质量 $m_a(T) = m_a(0)(T_{\text{QCD}}/T)^n$ 两种情形下，利用绝热不变量 $\rho_a / m_a(T) \propto a^{-3}$ 推导失准机制给出的轴子当今遗迹密度 $\Omega_a h^2 \propto \theta_i^2 f_a^{(n+6)/(n+4)}$；从泡利不相容原理估算矮球状星系中的 Tremaine-Gunn 下限。
- **L4 判据**：能分析超轻标量场在银河系暗物质晕中的相干时间 $\tau_{\text{coh}} \sim (m v^2)^{-1}$ 与随机包络涨落对直探实验（如 Haloscope / 原子钟）灵敏度分析的影响，或理解高密度轴子模拟中宇宙弦标度解对数增长与发射谱指数 $q$ 争议的核心物理来源。

#### 常见“伪懂陷阱”
1. **认为轴子在 $T > T_{\text{osc}}$ 冻结不动时表现为暗能量所以今天也能当暗能量**：只要在辐射主导期（远早于物质-辐射相等）满足 $3H \lesssim m_a$ 开始高频振荡，谐振子势能的时间平均压强 $\langle p \rangle = \langle \frac{1}{2}\dot{a}^2 - \frac{1}{2}m_a^2 a^2 \rangle = 0$，它表现为极冷的暗物质而非暗能量（只有 $m \lesssim H_0 \sim 10^{-33}\text{ eV}$ 至今仍被哈勃摩擦冻结的场才像暗能量）。
2. **忽略轴子质量的温度依赖直接套用零温 $m_a$ 算 QCD 轴子丰度**：在 $T \sim 1\text{ GeV}$ 振荡开启时，QCD 瞬子效应尚未完全开启，轴子质量远小于零温值；若误用零温质量，算出的 $f_a$ 会偏差一个数量级以上。
3. **认为 $m \sim 10^{-22}\text{ eV}$ 的模糊暗物质仍能轻松解决所有小尺度危机**：虽然它能产生 kpc 尺度的孤子核，但最新的 Lyman-$\alpha$ 森林与超暗矮星系动力学加热观测已将单组分超轻标量暗物质质量推高至 $m \gtrsim 10^{-20}\text{--}10^{-19}\text{ eV}$。

#### 经典教材与综述锚点
- Marsh, *Axion Cosmology* (Physics Reports)
- Hui, *Wave Dark Matter* (Annu. Rev. Astron. Astrophys.)
- Di Luzio, Giannotti, Nardi, Visinelli, *The landscape of QCD axion models* (Physics Reports)
- Sikivie, *Invisible Axion Search Methods* (Rev. Mod. Phys.)

---

### COS3.3 暗物质多信使探测与有效场论
- **分层**：`[核心必通]` | **前置依赖**：`F2.4`, `F3.4`, `QCD3.1`, `QCD3.2`, `QCD3.7`, `EW6.5`, `COS3.1`, `COS3.2`, `COS6.6` | **解锁下游**：`EW4.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 直接探测（Direct Detection）核反冲理论：微分散射率 $\frac{dR}{dE_R} = \frac{\rho_\chi}{m_\chi m_N}\int_{v_{\min}}^{v_{\text{esc}}} d^3v\, v f(\mathbf{v}) \frac{d\sigma}{dE_R}$、标准晕模型（SHM）速度分布与年调制效应
- 自旋无关（SI，相干增强 $\propto A^2$）vs 自旋相关（SD）相互作用、Helm 核形状因子 $F^2(q^2)$；中微子雾/中微子地板（Neutrino Fog，太阳/大气/超新星背景中微子相干弹性核散射 CE$\nu$NS）与多吨级液氙实验现状（LZ, XENONnT, PandaX-4T）
- 亚 GeV 轻暗物质直接探测新技术：电子反冲（半导体/液氙电离）、Migdal 效应、凝聚态集体激发（声子 Phonons、磁振子 Magnons 与动态结构因子 $S(\mathbf{q}, \omega)$）
- 暗物质有效场论分层匹配：从高能简化模型/SMEFT 算符 $\xrightarrow{\text{RGE 跑动（含胶子混合）}}$ 夸克/胶子 LEFT 算符 $\xrightarrow{\text{ChPT/格点}}$ 核子矩阵元（如 $\sigma_{\pi N}$）$\xrightarrow{\text{非相对论 NREFT}}$ 核响应算符 $\mathcal{O}_1\text{--}\mathcal{O}_{15}$
- 间接探测（Indirect Detection）：星系中心与矮球状星系 $\gamma$ 射线（Fermi-LAT, H.E.S.S., CTA）、天体物理 $J$-因子（湮灭 $\propto \int \rho^2 dl$）与 $D$-因子（衰变 $\propto \int \rho dl$）、宇宙线反物质（AMS-02 反质子/正电子）与中微子望远镜（IceCube 太阳俘获）；CMB 再电离期能量注入对 $s$-wave 轻暗物质湮灭的强约束
- 对撞机探测（LHC）与多信使互补性：缺失横向动量单粒子/喷注信号（Mono-jet, Mono-$\gamma$, Mono-V）、EFT 在对撞机高能标失效与简化模型（Simplified Models）范式

#### 硬核自检判据
- **L2 判据**：看到直接探测排除曲线（$\sigma_{\text{SI}}$ vs $m_\chi$）时，能立刻解释低质量端急剧上翘（反冲能量低于探测器阈值）、高质量端呈线性上升（数密度 $n_\chi = \rho_\chi/m_\chi \propto m_\chi^{-1}$）以及底部中微子雾（$^8\text{B}$ 太阳中微子与大气中微子）的成因；能说明为何在 LHC 上不能盲目用低能 EFT 接触算符约束暗物质。
- **L3 判据**：合上教材推导出弹性核反冲最小速度 $v_{\min} = \sqrt{\frac{m_N E_R}{2\mu_{\chi N}^2}}$ 及 SI 核截面从夸克标量算符 $c_q \bar{\chi}\chi m_q \bar{q}q$ 到核子标量耦合 $f_N$（含重夸克通过迹反常积分出胶子算符 $G_{\mu\nu}^a G^{a\mu\nu}$ 的 $\frac{2}{27} f_{TG}$ 贡献）的完整匹配；写出间接探测 $\gamma$ 射线通量公式（明确区分 Majorana 与 Dirac 暗物质的 $1/2$ vs $1/4$ 因子）；估算单圈 RGE 跑动如何把纯轴矢耦合混出不可忽略的 SI 散射截面。
- **L4 判据**：能用凝聚态介电响应函数 $\text{Im}[-1/\varepsilon(\mathbf{q}, \omega)]$ 系统计算亚 MeV 暗物质与靶材电子的介质屏蔽散射率，或结合格点 QCD 与 ChPT 处理高阶双核子流（Two-body currents）对重核（如 $^{131}\text{Xe}$）SD/SI 响应的修正。

#### 常见“伪懂陷阱”
1. **在直接探测里把树图压低的动量依赖算符直接当零处理**：例如赝标量或轴矢耦合在低动量转移 $q \sim 10\text{ MeV}$ 处树图截面被 $q^2/m_N^2$ 或 $v^2$ 压低，但在从电弱标度跑到核标度的重整化群演化（RGE）或单圈箱图中，常会诱导生成无压低的 SI 算符，其贡献反而主导实验信号！
2. **在 LHC 对撞机分析中直接套用四费米子 EFT 算符 $\frac{1}{\Lambda^2}\bar{\chi}\chi\bar{q}q$**：当对撞机部分子质心能量 $\sqrt{\hat{s}}$ 接近或超过中介子质量 $M_{\text{med}}$ 时，EFT 展开彻底失效，既可能因错过共振增强而低估截面，也可能因违背微扰幺正性而高估约束。
3. **认为直接探测、间接探测与对撞机约束可以直接画在同一张 $\sigma_{\text{SI}}$ 图上无条件比较**：这种跨探针映射高度依赖底层相互作用的洛伦兹结构与中介子质量（例如 $p$-wave 湮灭在当今星系晕中因 $v \sim 10^{-3}$ 极度压低，而纯轻子亲和暗物质在树图上几乎逃避核反冲直探）。

#### 经典教材与综述锚点
- Lin, *TASI Lectures on Dark Matter Physics*
- Lewin & Smith, *Review of mathematics, numerical factors, and corrections for dark matter experiments based on elastic nuclear recoil* (Astropart. Phys.)
- Bishara, Brod, Grinstein, Zupan, *From quarks to nucleons in dark matter direct detection* (JHEP)
- Cirelli, Strumia, Zupan, *Dark Matter* (Physics Reports / comprehensive review)

---

### COS3.4 重子不对称性起源（EWBG 与 Leptogenesis）
- **分层**：`[核心必通]` | **前置依赖**：`F1.3`, `F1.7`, `EW6.3`, `COS2.2` | **解锁下游**：`EW5.5`, `COS3.5`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 观测重子不对称度：$\eta_B \equiv \frac{n_B - n_{\bar{B}}}{n_\gamma} \approx 6.1 \times 10^{-10}$（或 $Y_B = \frac{n_B - n_{\bar{B}}}{s} \approx 8.7 \times 10^{-11}$），来自 BBN 与 CMB 独立测量的一致性
- Sakharov 三大必要条件：重子数（$B$）破坏、$C$ 与 $CP$ 破坏、偏离热平衡（及 CPT 守恒下热平衡态 $n_B = n_{\bar{B}}$ 的严格证明）
- 标准模型中的手征反常与电弱 Sphaleron：$\partial_\mu J_B^\mu = \partial_\mu J_L^\mu = \frac{N_g g^2}{32\pi^2} W_{\mu\nu}^a \tilde{W}^{a\mu\nu}$；$B+L$ 破坏而 $B-L$ 严格守恒；零温瞬子压低 $e^{-4\pi/\alpha_W}$ vs 高温对称相 Sphaleron 跃迁率 $\Gamma_{\text{sph}} \sim \alpha_W^5 T^4$（打破 $B+L$ 迅速平衡）；高温化学势平衡转化系数 $Y_B = \frac{28}{79} Y_{B-L}$
- 为何纯标准模型无法解释 BAU：CKM 相位的 Jarlskog 不变量在高能被夸克质量差压低至 $\sim 10^{-20}$ 远远不够；且 $m_h = 125\text{ GeV}$ 对应的电弱相变是平滑过渡（Smooth crossover）而非强一阶相变
- 电弱重子生成（EWBG）：强一阶相变气泡壁（Bubble wall）作为非平衡源、手征电荷在壁前扩散与 CP 破坏散射、壁前未破缺相 Sphaleron 转化为重子数、壁后破缺相要求 $v(T_c)/T_c \gtrsim 1$ 以冻结 Sphaleron 防止洗出（Washout）；与电偶极矩（EDM）精密测量的强张力
- 轻子生成（Leptogenesis, Fukugita-Yanagida）：Type-I Seesaw 右手重中微子 $N_1$ 的非平衡 CP 破坏衰变（树图与单圈顶点/自能图干涉）、Davidson-Ibarra 下限（层级谱 $M_1 \gtrsim 10^9\text{ GeV}$）、洗出机制（强/弱洗出 Boltzmann 方程）、味效应（Flavored leptogenesis）与共振轻子生成（Resonant leptogenesis，低能标可检验）

#### 硬核自检判据
- **L2 判据**：能清晰解释为什么任何纯 $B+L$ 产生机制（若在电弱相变前发生且 $B-L = 0$）都会被高温 Sphaleron 彻底擦除，以及为什么电弱重子生成与电子/中子 EDM 实验存在尖锐的唯象张力。
- **L3 判据**：合上教材用 $CPT$ 守恒与幺正性证明热平衡下 $\langle B \rangle = 0$；对标准模型高温对称相的所有夸克、轻子与 Higgs 化学势联立超荷电中性、Yukawa 平衡与 Sphaleron 平衡方程，独立算出转换系数 $Y_B = \frac{28}{79} Y_{B-L}$；写出热轻子生成中 CP 不对称度 $\varepsilon_1 = \frac{\Gamma(N_1 \to L H) - \Gamma(N_1 \to \bar{L}\bar{H})}{\Gamma_{\text{tot}}}$ 的树图+单圈干涉结构（明确指出单圈必须存在非零吸收部分/切割虚部才给出 CP 破坏），并写出耦合 $(Y_{N_1}, Y_{B-L})$ Boltzmann 方程。
- **L4 判据**：能在电弱重子生成中区分半经典 WKB 力项（用于厚壁 $L_w \gg 1/T$）与 VEV 插入近似（VIA，及其近年关于高阶修正与自洽性的争议），或能在轻子生成中处理闭时路径（CTP / Schwinger-Keldysh）量子 Boltzmann 方程以精确描述准简并共振区的振荡与退相干。

#### 常见“伪懂陷阱”
1. **认为 CP 破坏相位只需要出现在拉氏量耦合里就能在衰变中产生不对称度**：仅靠拉氏量复耦合相位（Weak phase）不够！根据光学定理与 CPT，衰变过程必须同时存在不同通道的**强相位/吸收相位**（即单圈图存在在壳中间态的 Cutkosky 割线虚部），两者乘积才产生 $\Gamma(X \to f) \neq \Gamma(\bar{X} \to \bar{f})$。
2. **忽略 $T > T_{\text{EW}}$ 时 Sphaleron 率其实比哈勃率快得多**：很多初学者以为 Sphaleron 是“稀有隧穿过程”；实际上在对称相（$T \gtrsim 160\text{ GeV}$）没有指数玻尔兹曼壁垒，Sphaleron 跃迁极快（$\Gamma_{\text{sph}}/T^3 \sim 20\alpha_W^5 T \gg H$），迅速把 $B+L$ 驱动到化学平衡；真正要求慢于哈勃率的是**破缺相内部**的 Sphaleron，以防已生成的重子被洗掉。
3. **误以为 Type-I Seesaw 轻子生成中的味效应（Flavor effects）可以永远忽略**：单味近似仅在 $T \gtrsim 10^{12}\text{ GeV}$（此时所有带电轻子 Yukawa 相互作用均未进入热平衡）成立；在较低温标，轻子味退相干打开，即使总 $\varepsilon_1 = 0$ 也可通过分味洗出差异成功生成重子不对称！

#### 经典教材与综述锚点
- Riotto & Trodden, *Recent Progress in Baryogenesis* (Annu. Rev. Nucl. Part. Sci.)
- Morrissey & Ramsey-Musolf, *Electroweak Baryogenesis* (New J. Phys. review)
- Davidson, Nardi, Nir, *Leptogenesis* (Physics Reports)
- Cline, *Baryogenesis* (Les Houches lectures)

---

### COS3.5 早期宇宙一阶相变与随机引力波背景
- **分层**：`[分支拓展]` | **前置依赖**：`F1.3`, `F1.4`, `F3.6`, `F4.7`, `F9.2`, `F9.6`, `COS1.3`, `COS2.2`, `COS3.4` | **解锁下游**：`EW5.5`, `COS3.6`, `COS4.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 有限温量子场论与有效势：Matsubara 虚时间形式（玻色/费米离散频率 $\omega_n$）、Coleman-Weinberg 单圈零温势 + 有限温热修正 $V_T(\phi, T)$、高温展开中立方项 $-E T \phi^3$（来自玻色子零模）制造一阶相变势垒
- 红外问题（Linde 问题）与高阶重求和：热质量与 Daisy（Ring）重求和（Arnold-Espinosa / Parwani 方案）、三维高温有效场论维数约化（DRalgo / 3D EFT）解决微扰尺度与规范依赖问题
- 真空衰变与热成核理论：Callan-Coleman（$O(4)$ 欧氏弹跳解 Bounce action $S_4$）与 Linde 有限温成核（$O(3)$ 弹跳解 $\Gamma(T) \sim T^4 (S_3/2\pi T)^{3/2} e^{-S_3/T}$）；临界温度 $T_c$、成核温度 $T_n$（$S_3/T_n \approx 140$ 对电弱尺度）与渗流温度 $T_p$
- 宏观相变特征参数：相变强度 $\alpha = \Delta\rho_{\text{vac}}/\rho_{\text{rad}}$、逆持续时间 $\beta/H_* = T \frac{d(S_3/T)}{dT}\big|_{T_*}$、气泡壁速度 $v_w$（爆燃 Deflagration、混合 Hybrid、爆轰 Detonation 与 Runaway 过冷失控）
- 一阶相变随机引力波背景（SGWB）三大源机制：气泡壁碰撞（包络近似，仅在强过冷失控时主导）、等离子体声波（Sound waves，常规热相变绝对主导源）与磁流体湍流（MHD turbulence）
- 随机引力波能量密度谱 $\Omega_{\text{GW}}(f) h^2$ 与多波段探测窗口：LISA / 太极 / 天琴（mHz，对应电弱能标 $T_* \sim 100\text{ GeV--TeV}$）、脉冲星计时阵列 PTA（nHz，NANOGrav/EPTA/CPTA 观测到的随机信号与 MeV 相变解释）、地面第三代探测器（ET/CE，高能标相变）

#### 硬核自检判据
- **L2 判据**：给定一组相变热力学参数 $(T_*, \alpha, \beta/H_*, v_w)$，能立刻估算峰值引力波频率 $f_{\text{peak}} \propto \frac{\beta}{H_*} T_*$ 落在哪个实验频段（如 $T_* \sim 100\text{ GeV}, \beta/H_* \sim 100 \implies f_{\text{peak}} \sim \text{mHz}$，正中 LISA 甜点区），并说明增大 $\alpha$ 与减小 $\beta/H_*$ 如何拉高 $\Omega_{\text{GW}}$ 振幅。
- **L3 判据**：合上教材在高温展开下写出带立方项的有效势 $V(\phi, T) = D(T^2 - T_0^2)\phi^2 - E T \phi^3 + \frac{\lambda}{4}\phi^4$，解析求出临界温度 $T_c$ 处的势能简并值与 $\phi_c/T_c = 2E/\lambda$；写出 $O(3)$ 球对称弹跳方程 $\frac{d^2\phi}{dr^2} + \frac{2}{r}\frac{d\phi}{dr} = \frac{\partial V}{\partial\phi}$ 及薄壁近似（Thin-wall approximation）下的临界气泡半径 $R_c$ 与作用量 $S_3$；推导相变引力波频率从产生时刻红移至今天的公式。
- **L4 判据**：能指出普通一圈 Daisy 重求和有效势在 $T_n, \alpha, \beta/H_*$ 上的巨大重整化标度与规范依赖误差（可导致 $\Omega_{\text{GW}}$ 预测偏差几个数量级），并采用三维高温 EFT 维数约化（两圈匹配）或 Nielsen 恒等式系统改进计算；能处理强过冷相变中为何必须用渗流温度 $T_p$ 而非 $T_n$ 作为引力波源特征温度。

#### 常见“伪懂陷阱”
1. **认为气泡壁碰撞总是电弱相变引力波的主要来源**：对于处于稠密热等离子体中的电弱相变，气泡壁受到显著等离子体摩擦（Bödeker-Moore 摩擦与过渡辐射摩擦），很快达到终端速度而非持续加速；绝大部分释放的潜热进入流体动能，因此**声波（Sound waves）**的引力波贡献通常比纯标量场气泡壁碰撞大 2–3 个数量级。
2. **用单圈有效势算出 $\phi(T_c)/T_c > 1$ 就直接宣布模型有一阶相变且逃过规范依赖**：有效势本身在极小值之外是规范依赖的，直接从一圈有效势读出的 $\phi_c/T_c$ 带有 $\xi$-规范依赖；同时当重标量耦合很大时，高温微扰展开可能因红外发散与标度不确定性给出定性错误（把实际二阶/平滑过渡误判成强一阶相变）。
3. **把强过冷相变中的成核温度 $T_n$ 直接当成相变完成温度**：在极强过冷（$\alpha \gg 1$）期间宇宙进入短暂真空能主导暴胀，虽然每个哈勃体积产生了一个气泡（达到 $T_n$），但空间指数膨胀可能阻止气泡互相碰撞渗流，必须验证气泡占据分数达到渗流阈值且物理未转相体积随时间减小（$T_p$ 与再加热温度 $T_{\text{RH}}$ 才是正确输入）。

#### 经典教材与综述锚点
- Quiros, *Finite temperature field theory and phase transitions* (ICTP lectures)
- Caprini et al., *Science with the space-based interferometer eLISA: Cosmological phase transitions* (JCAP)
- Caprini et al., *Detecting gravitational waves from cosmological phase transitions with LISA: an update* (JCAP)
- Hindmarsh, Lüben, Lumma, Pauly, *Phase transitions in the early universe* (SciPost Phys. Lect. Notes)

---

### COS3.6 原初黑洞（PBH）、拓扑缺陷与致密天体物理接口
- **分层**：`[跨界接口]` | **前置依赖**：`F1.7`, `QCD4.7`, `QCD7.4`, `COS1.2`, `COS1.3`, `COS1.4`, `COS1.6`, `COS2.3`, `COS2.4`, `COS3.2`, `COS3.5` | **解锁下游**：`COS4.7`
- **当前等级**：`待测` | **目标等级**：`L2`

#### 核心内容清单
- 原初黑洞（PBH）形成机制：暴胀短尺度放大曲率微扰（如 USR 平台）在重新进入辐射主导视界时引力坍缩（临界坍缩阈值 $\delta_c \approx 0.4\text{--}0.45$、Choptuik 临界标度律 $M_{\text{PBH}} \propto (\delta - \delta_c)^\gamma$）、一阶相变假真空残余坍缩；PBH 质量与视界质量关系 $M_{\text{PBH}} \sim M_H(t_f) \propto T_f^{-2}$
- PBH 丰度观测窗口与多信使约束：Hawking 蒸发界（$M \lesssim 5\times 10^{14}\text{ g}$ 今日已蒸发完毕；$10^{15}\text{--}10^{17}\text{ g}$ 受 $\gamma$ 射线与 $e^\pm$ 强限制）、微引力透镜（HSC, OGLE, EROS）、CMB 吸积与 LIGO/Virgo 并合率；唯一允许 PBH 占 100% 暗物质的小行星质量窗口（$10^{17}\text{--}10^{22}\text{ g}$）
- 标量诱导次级引力波（Scalar-Induced Gravitational Waves, SIGW）：大振幅原初标量微扰 $\Delta_\mathcal{R}^2 \sim 10^{-2}$ 在二阶非线性必然伴生随机引力波背景（连接 PTA 与 LISA 对 PBH 形成机制的间接检验）
- 拓扑缺陷宇宙学与引力波：对称性自发破缺与 Kibble 机制、Nambu-Goto 局域宇宙弦网（标度演化区、弦环引力波辐射产生跨越十余个数量级频段的平坦引力波谱，受 LIGO/PTA 强约束 $G\mu \lesssim 10^{-10}$）、不稳定畴壁衰变引力波
- 致密天体物理与高密 QCD 接口：Tolman-Oppenheimer-Volkoff (TOV) 方程与中子星质量-半径曲线、双中子星并合（GW170817）对潮汐形变度 $\tilde{\Lambda}$ 的测量与重中子星（$M \gtrsim 2 M_\odot$）对高密核物质状态方程（EoS）及夸克核相变的联合约束

#### 硬核自检判据
- **L2 判据**：面对 PBH 暗物质窗口图，能准确说出不同质量区间的核心限制来源（低质量 Hawking 蒸发、中质量微引力透镜、高质量 CMB 吸积与动力学加热），并能解释为何“生成太阳质量 PBH”的暴胀模型必然同时在 PTA 频段预言可测的标量诱导引力波；能看懂中子星质量-半径图上不同核/夸克物质状态方程（软 EoS vs 硬 EoS）如何同时受最大质量 $M_{\max} \gtrsim 2M_\odot$ 与 GW170817 潮汐形变上限的双重夹击。
- **L3 判据**：合上教材估算进入视界时刻温度 $T$ 对应的视界质量 $M_H(T)$（验证 QCD 相变能标 $T \sim 150\text{ MeV}$ 恰好对应 $M_H \sim M_\odot$！）；用 Hawking 蒸发率推导临界蒸发质量 $M_* \approx 5\times 10^{14}\text{ g}$；推导相对论静态球对称流体的 TOV 方程 $\frac{dp}{dr} = -\frac{G(\rho+p)(m + 4\pi r^3 p)}{r(r - 2Gm)}$，解释为何广义相对论中压强本身产生引力导致存在最大质量极限（Buchdahl 界与 TOV 极限）。
- **L4 判据**：能处理 PBH 形成率计算中非高斯性尾巴（特别是 USR 模型中的指数尾巴）与 Compaction function（紧致度函数）而非简单高斯 Press-Schechter 估算带来的数量级修正，或能将高密微扰 QCD（$n_B \gg n_{\text{sat}}$）、手征有效场论（$n_B \lesssim 2n_{\text{sat}}$）与中子星引力波观测通过因果声速条件（$c_s^2 \le 1$）拼接进行贝叶斯状态方程重构。

#### 常见“伪懂陷阱”
1. **认为 PBH 丰度只要把高斯分布积分套进 Press-Schechter 公式就能算准**：PBH 源自概率分布的极远尾部（$\sim 7\sigma\text{--}8\sigma$ 稀有事件），原初曲率微扰哪怕极微小的非高斯性或 USR 量子扩散（Stochastic inflation）效应，都会使预言的 PBH 丰度 $f_{\text{PBH}}$ 改变好几个数量级！
2. **用单色质量谱（Monochromatic mass function）的约束直接否决扩展质量谱 PBH**：不同实验对窄峰与宽峰质量分布的灵敏度积分方式不同，评估实际暴胀模型产生的扩展 PBH 质量谱时必须做适当的积分映射（而非逐点比对单色排除线）。
3. **认为中子星内部声速永远满足共形上限 $c_s^2 \le 1/3$**：将低密核物理与 $2 M_\odot$ 重中子星观测及微扰 QCD 高密极限联立分析表明，在中子星核心的中高密度区，强相互作用物质声速极可能显著突破共形值 $c_s^2 = 1/3$（逼近因果极限 $c_s^2 \to 1$），然后再在极高密微扰 QCD 区回落至 $1/3$。

#### 经典教材与综述锚点
- Carr, Kohri, Sendouda, Yokoyama, *Constraints on primordial black holes* (Rep. Prog. Phys.)
- Vilenkin & Shellard, *Cosmic Strings and Other Topological Defects*
- Domènech, *Scalar Induced Gravitational Waves Review* (Universe)
- Lattimer & Prakash, *The Equation of State of Hot, Dense Matter and Neutron Stars* (Physics Reports)
