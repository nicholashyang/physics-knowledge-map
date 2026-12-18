---
module: "QP6"
domain: "07_Quantum_Physics"
title: 本科高阶量子力学核心
node_count: 7
core_count: 7
branch_count: 0
interface_count: 0
tags:
  - quantum-physics
  - quantum-mechanics
  - wave-mechanics
  - angular-momentum
  - perturbation-theory
  - scattering-theory
  - undergraduate-core
---

# QP6 · 本科高阶量子力学核心（Undergraduate Quantum Mechanics Core）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块对标研究生资格考试（Qualifying Exam）与 Landau-Lifshitz 第三卷 / Sakurai 级数的高阶量子力学核心底座，系统覆盖 Dirac 表象理论、一维精确模型与 WKB 半经典连接、中心势场与氢原子精细/超精细结构、角动量与对称性群表示、定态微扰与变分原理、含时动力学与绝热近似，以及全同粒子交换对称性与非相对论散射理论。此处若存在「伪懂」（如将厄米算符与严格自伴算符混淆、忽略 WKB 转折点连接公式的相位与 Langer 修正、误以为氢原子简并纯属球对称性、或在简并微扰/交换散射中漏掉正确表象与反对称化），将在后续进入路径积分、量子光学与开放量子系统时频繁遭遇基础性计算阻塞。

---

## 模块内部依赖图

```mermaid
flowchart LR
    QP6_1["QP6.1 波动力学、Dirac 符号与表象变换"]
    QP6_2["QP6.2 一维精确可解模型与量子隧穿"]
    QP6_3["QP6.3 中心势场与氢原子精细结构"]
    QP6_4["QP6.4 角动量代数、自旋与对称性定理"]
    QP6_5["QP6.5 定态近似方法：微扰论与变分原理"]
    QP6_6["QP6.6 含时量子动力学与绝热近似"]
    QP6_7["QP6.7 全同粒子与非相对论散射基础"]

    QP6_1 --> QP6_2
    QP6_1 --> QP6_3
    QP6_1 --> QP6_4
    QP6_1 --> QP6_5
    QP6_1 --> QP6_6
    QP6_2 --> QP6_5
    QP6_2 --> QP6_7
    QP6_3 --> QP6_5
    QP6_4 --> QP6_3
    QP6_4 --> QP6_5
    QP6_4 --> QP6_6
    QP6_4 --> QP6_7
    QP6_5 --> QP6_6
    QP6_5 --> QP6_7
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **QP6.1** | 波动力学、Dirac 符号与表象变换 | `[核心必通]` | — | `F3.3`, `F3.4`, `QP1.1`, `QP6.2`, `QP6.3`, `QP6.4`, `QP6.5`, `QP6.6` | 待测 | L3 |
| **QP6.2** | 一维精确可解模型与量子隧穿 | `[核心必通]` | `QP6.1` | `F3.4`, `QP6.5`, `QP6.7`, `QP7.3` | 待测 | L3 |
| **QP6.3** | 中心势场与氢原子精细结构 | `[核心必通]` | `QP6.1`, `QP6.4` | `QP6.5`, `QP7.1` | 待测 | L3 |
| **QP6.4** | 角动量代数、自旋与对称性定理 | `[核心必通]` | `QP6.1` | `F3.3`, `QP1.2`, `QP6.3`, `QP6.5`, `QP6.6`, `QP6.7`, `QP7.1` | 待测 | L3 |
| **QP6.5** | 定态近似方法：微扰论与变分原理 | `[核心必通]` | `QP6.1`, `QP6.2`, `QP6.3`, `QP6.4` | `QP6.6`, `QP6.7`, `QP7.1`, `QP7.2`, `QP7.3` | 待测 | L3 |
| **QP6.6** | 含时量子动力学与绝热近似 | `[核心必通]` | `QP6.1`, `QP6.4`, `QP6.5` | `F3.3`, `QP1.3`, `QP3.2`, `QP7.2`, `QP7.3`, `QP7.4`, `QP7.5`, `QP7.6` | 待测 | L3 |
| **QP6.7** | 全同粒子与非相对论散射基础 | `[核心必通]` | `QP6.2`, `QP6.4`, `QP6.5` | `F3.3`, `CM1.2`, `QP7.1` | 待测 | L3 |

---

## 节点详细档案

### QP6.1 波动力学、Dirac 符号与表象变换
- **分层**：`[核心必通]` | **前置依赖**：无 | **解锁下游**：`F3.3`, `F3.4`, `QP1.1`, `QP6.2`, `QP6.3`, `QP6.4`, `QP6.5`, `QP6.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 希尔伯特空间（Hilbert Space）与配备希尔伯特空间（Rigged Hilbert Space）框架下的 Dirac 左矢/右矢、外积完备性关系 $\int dx\,|x\rangle\langle x| = I$ 与连续谱 $\delta$ 归一化
- 对称算符、厄米算符（Hermitian）与严格自伴算符（Self-adjoint）的定义域差异；共同本征态完备集（CSCO）与谱分解定理
- Robertson-Schrödinger 不确定性关系：$\Delta A^2 \Delta B^2 \ge \frac{1}{4}|\langle [A,B]\rangle|^2 + \left(\frac{1}{2}\langle\{A,B\}\rangle - \langle A\rangle\langle B\rangle\right)^2$ 与最小不确定度波包
- 坐标、动量与能量表象之间的幺正变换核 $\langle x|p\rangle = \frac{1}{\sqrt{2\pi\hbar}}e^{ipx/\hbar}$、概率流密度 $\mathbf{j}$ 与连续性方程
- 三种量子绘景（Schrödinger、Heisenberg、相互作用/Dirac 绘景）、时间演化算符 $U(t,t_0)$ 的时间排序 Dyson 级数与 Ehrenfest 定理

#### 硬核自检判据
- **L2 判据**：能熟练通过插入完备性基矢将抽象算符方程（如 $[\hat{x},\hat{p}]=i\hbar$ 或平移算符 $e^{-i\hat{p}a/\hbar}$）投影到坐标表象和动量表象微分方程，并讲清为何时间不是与哈密顿量共轭的自伴算符（Pauli 定理）。
- **L3 判据**：合上书用 Cauchy-Schwarz 不等式推导完整的 Robertson-Schrödinger 不确定性关系（含反对易协方差项）并给出等号成立条件；证明一维半无穷空间 $(0,\infty)$ 上动量算符 $-i\hbar\partial_x$ 不存在自伴延拓，而有限区间 $[0,L]$ 上存在一族带相位 $e^{i\theta}$ 的自伴边界条件；写出任意含时哈密顿量的相互作用绘景演化方程。
- **L4 判据**：能处理奇异势（如 $1/r^2$ 吸引势）下径向哈密顿量的缺损指数（Deficiency indices）与自伴延拓重整化问题，并推导动量表象下含矢势 $\mathbf{A}(\mathbf{r},t)$ 的规范变换对波函数相位及正则/机械动量期望值的影响。

#### 常见“伪懂陷阱”
1. **认为“形式上满足 $\int \psi^* (\hat{A}\phi) = \int (\hat{A}\psi)^* \phi$ 就是自伴算符”**：忽略边界项与定义域匹配。例如一维无限深势阱中动量算符 $\hat{p}$ 在 $\psi(0)=\psi(L)=0$ 空间上是对称的，但其伴随算符定义域更大（无边界约束），因此它不是自伴的，没有完备正交本征基。
2. **把 Heisenberg 不确定性原理误解为“仅测量扰动导致的实验误差”**：$\Delta x \Delta p \ge \hbar/2$ 是量子态本身的统计内禀方差下界（即使对全同系综分别做无干扰理想测量依然成立），而与单次测量扰动-误差折衷（Ozawa 不等式）概念不同。
3. **混用正则动量 $\mathbf{p}$ 与机械动量 $\mathbf{p} - \frac{q}{c}\mathbf{A}$**：在磁场中 $\mathbf{p} = -i\hbar\nabla$ 不是规范不变观测量，$\langle \mathbf{p}\rangle$ 随规范选择而变，真正对应物理速度的是机械动量期望值。

#### 经典教材与综述锚点
- Sakurai & Napolitano, *Modern Quantum Mechanics*, Ch. 1–2
- Shankar, *Principles of Quantum Mechanics*, Ch. 1, 4, 9
- Cohen-Tannoudji, Diu & Laloë, *Quantum Mechanics*, Vol. 1, Ch. II–III
- Landau & Lifshitz, *Quantum Mechanics (Non-relativistic Theory)*, Vol. 3, Ch. I–II

---

### QP6.2 一维精确可解模型与量子隧穿
- **分层**：`[核心必通]` | **前置依赖**：`QP6.1` | **解锁下游**：`F3.4`, `QP6.5`, `QP6.7`, `QP7.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 一维束缚态一般性质：节点定理（Sturm-Liouville 振荡定理）、一维非简并定理、宇称对称性与任意弱吸引势必存在至少一个束缚态
- 精确可解模型：有限深方势阱超越方程、吸引/排斥 $\delta$ 势与双 $\delta$ 势阱（偶极/对称-反对称隧道劈裂 $\Delta E \propto e^{-2\kappa a}$）
- 谐振子代数解法：升降算符 $a, a^\dagger$、Fock 态矩阵元与最小不确定度相干态的时间演化
- 一维散射与传输矩阵（Transfer Matrix）：透射/反射系数幺正性 $|T|^2 + |R|^2 = 1$、双势垒共振隧穿与 Breit-Wigner 洛伦兹透射峰
- WKB 半经典近似：波函数渐近展开与有效性条件 $|d\lambda_{\text{dB}}/dx| \ll 1$、经典转折点 Airy 函数连接公式（Maslov 相位 $\pi/4$）、双势阱隧道分裂与 Gamow 势垒穿透因子、Bohr-Sommerfeld 量子化条件

#### 硬核自检判据
- **L2 判据**：能定性画出任意对称/非对称势阱中各阶本征态波函数的节点数与振幅包络（经典速度越小处概率密度越大），并解释为什么双势垒中即使单势垒透射率很低，特定能量下仍可实现 $100\%$ 共振透射。
- **L3 判据**：合上书用 WKB 连接公式推导双势阱（如 $\text{NH}_3$ 反演模型）基态与第一激发态的能量劈裂 $\Delta E = \frac{\hbar\omega}{\pi} \exp\left(-\frac{1}{\hbar}\int_{-a}^{a}|p(x)|dx\right)$（注意区分 Landau-Lifshitz 中的标准因子）；推导一维有限深势阱在 $V_0 \to 0$ 时束缚态能级的微扰级数 $|E| \propto V_0^2 a^2$；用传输矩阵求出双 $\delta$ 势垒的共振条件。
- **L4 判据**：能利用复平面 Stokes 现象（Stokes phenomenon）绕过转折点直接导出 WKB 连接公式（无需硬套 Airy 渐近式），并证明径向 WKB 近似中必须引入 Langer 替换 $l(l+1) \to (l+1/2)^2$ 才能正确给出 $r \to 0$ 的渐近行为及氢原子精确能级。

#### 常见“伪懂陷阱”
1. **单向滥用 WKB 连接公式**：Airy 连接公式在“指数衰减 $\to$ 振荡”方向是单向稳定的（指数增长项主导误差），若反向从振荡态推导出衰减态中的指数增长成分系数，微小的相位误差会造成致命的错算。
2. **误以为“任意维数下只要有吸引势就存在束缚态”**：仅在 $d=1$ 和 $d=2$ 下任意弱吸引短程势必有束缚态；在 $d=3$（三维球方势阱）中存在临界势深阈值 $V_0 a^2 > \frac{\pi^2 \hbar^2}{8m}$，低于阈值无束缚态。
3. **忽略对称双势垒与非对称双势垒共振透射率的差异**：只有当左右两势垒透射率匹配（$T_L = T_R$）时共振峰值才能达到 $1$；非对称情形下峰值受限于 $\frac{4 T_L T_R}{(T_L+T_R)^2} < 1$。

#### 经典教材与综述锚点
- Landau & Lifshitz, *Quantum Mechanics*, Vol. 3, Ch. III & Ch. VII (Quasiclassical Case)
- Griffiths & Schroeter, *Introduction to Quantum Mechanics*, Ch. 2, Ch. 9 (WKB)
- Shankar, *Principles of Quantum Mechanics*, Ch. 5, 7, 16
- Sakurai & Napolitano, *Modern Quantum Mechanics*, Ch. 2 (Harmonic Oscillator & WKB)

---

### QP6.3 中心势场与氢原子精细结构
- **分层**：`[核心必通]` | **前置依赖**：`QP6.1`, `QP6.4` | **解锁下游**：`QP6.5`, `QP7.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 球坐标分离变量、球谐函数 $Y_{lm}(\theta,\phi)$、径向约化方程 $u_{nl}(r) = r R_{nl}(r)$ 与离心有效势 $\frac{\hbar^2 l(l+1)}{2mr^2}$
- 两大精确可解三维势：三维各向同性谐振子（$SU(3)$ 简并）与 Coulomb 势（合流超几何函数 / 伴随 Laguerre 多项式与 $1/n^2$ 能谱）
- 氢原子的偶然简并与动力学对称性：Pauli-Runge-Lenz 矢量 $\mathbf{A} = \frac{1}{2m}(\mathbf{p}\times\mathbf{L} - \mathbf{L}\times\mathbf{p}) - \frac{e^2}{4\pi\varepsilon_0}\hat{\mathbf{r}}$ 与 $SO(4) \cong SU(2)\times SU(2)$ 代数推导能级
- 精细结构哈密顿量（Pauli 近似 / Foldy-Wouthuysen 展开至 $v^2/c^2$）：相对论动能修正 $H_{\text{rel}} = -\frac{p^4}{8m^3c^2}$、自旋-轨道耦合 $H_{\text{SO}}$（含 Thomas 进动 $1/2$ 因子）与 Darwin 项 $H_D = \frac{\hbar^2}{8m^2c^2}\nabla^2 V$
- 精细结构合并简并（仅依赖 $n, j$）、Lamb 位移（$2S_{1/2}$ 与 $2P_{1/2}$ 劈裂约 $1057\text{ MHz}$ 的 QED 真空涨落图像）与超精细劈裂（质子磁矩与电子的磁偶极-磁偶极 + Fermi 接触相互作用，$21\text{ cm}$ 氢线）

#### 硬核自检判据
- **L2 判据**：能清晰画出一张从氢原子 Bohr 能级 $\to$ 精细结构（$\alpha^2 \text{Ry}$ 量级）$\to$ Lamb 位移（$\alpha^3 \ln\alpha\,\text{Ry}$）$\to$ 超精细结构（$(m_e/m_p)\alpha^2 \text{Ry}$）的能级劈裂层级图，并说明每级劈裂保留或破缺了什么对称性。
- **L3 判据**：合上书用 Kramers 递推关系计算 $\langle r^{-1}\rangle, \langle r^{-2}\rangle, \langle r^{-3}\rangle$，并完整算出氢原子 $n=2$ 能级的精细结构三项贡献，验证对于 $l=0$ 态 $H_{\text{SO}}=0$ 恰好由 Darwin 项补齐使得 $2S_{1/2}$ 与 $2P_{1/2}$ 严格简并；通过 $\mathbf{L}$ 与重标度 Runge-Lenz 矢量 $\mathbf{M}$ 的对易关系 $[M_i, M_j] = i\hbar \epsilon_{ijk} L_k$ 推出 $E_n \propto -1/n^2$；推导 $1S$ 态超精细劈裂频率公式。
- **L4 判据**：能利用抛物线坐标（Parabolic coordinates）分离氢原子 Schrödinger 方程并说明它与 $SO(4)$ 生成元対易集的关系，以及理解为什么在 Dirac 方程精确解中 $2S_{1/2}$ 与 $2P_{1/2}$ 仍保持简并（Johnson-Lippmann 算符）。

#### 常见“伪懂陷阱”
1. **将自旋-轨道耦合写错 2 倍**：若直接把原子核在电子静止系看到的磁场代入磁矩能量 $-\boldsymbol{\mu}_s \cdot \mathbf{B}_{\text{eff}}$，会得到大 2 倍的结果，漏掉了电子加速参考系的相对论 Thomas 进动（Thomas Precession）因子 $1/2$。
2. **认为 $l=0$ 态精细结构只有相对论动能修正**：$S$ 态虽然没有自旋-轨道耦合，但由于电子与原子核在 $\lambda_C$ 尺度上受 Zitterbewegung 抖动影响，存在正比于 $\delta^{(3)}(\mathbf{r})$ 的 Darwin 项，且它对 $S$ 态（尤其是波函数在原点非零的态）给出关键能量移动，正好抵消了 $S$ 与 $P_{1/2}$ 的能级差。
3. **误以为质子-电子超精细相互作用仅由点偶极-偶极相互作用决定**：点偶极相互作用在 $r \neq 0$ 处对球对称 $1S$ 态角平均为零，真正主导 $1S$ 超精细劈裂（$1420\text{ MHz}$）的是偶极矢量势奇异性带来的 Fermi 接触项 $\frac{8\pi}{3}\boldsymbol{\mu}_e\cdot\boldsymbol{\mu}_p\,\delta^{(3)}(\mathbf{r})$。

#### 经典教材与综述锚点
- Sakurai & Napolitano, *Modern Quantum Mechanics*, Ch. 3, Ch. 5 (Fine Structure & Hydrogen)
- Landau & Lifshitz, *Quantum Mechanics*, Vol. 3, Ch. V (Central Field & Hydrogen)
- Griffiths & Schroeter, *Introduction to Quantum Mechanics*, Ch. 4, Ch. 7
- Bethe & Salpeter, *Quantum Mechanics of One- and Two-Electron Atoms*

---

### QP6.4 角动量代数、自旋与对称性定理
- **分层**：`[核心必通]` | **前置依赖**：`QP6.1` | **解锁下游**：`F3.3`, `QP1.2`, `QP6.3`, `QP6.5`, `QP6.6`, `QP6.7`, `QP7.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 转动生成元与角动量代数 $[J_i, J_j] = i\hbar \epsilon_{ijk} J_k$、$J^2$ 与 $J_z$ 的纯代数梯算符表示（半整数与整数自旋的出现）
- $SO(3)$ 与 $SU(2)$ 的 $2\to 1$ 同态（转动 $2\pi$ 出现负号）、Pauli 矩阵代数 $(\boldsymbol{\sigma}\cdot\mathbf{a})(\boldsymbol{\sigma}\cdot\mathbf{b}) = \mathbf{a}\cdot\mathbf{b} I + i\boldsymbol{\sigma}\cdot(\mathbf{a}\times\mathbf{b})$ 与 Bloch 矢量旋转
- Wigner $D$-矩阵 $D^{(j)}_{m'm}(\alpha,\beta,\gamma)$（Euler 角有限转动表示及其正交完备性）
- 双角动量耦合与 Clebsch-Gordan (CG) 系数、Wigner $3j$ 符号的置换对称性与三角选择定则；多角动量重耦合与 $6j$ 符号概念
- 不可约球张量算符 $T^{(k)}_q$ 定义及 Wigner-Eckart 定理：$\langle j' m' | T^{(k)}_q | j m \rangle = \langle j m; k q | j' m' \rangle \frac{\langle j' \| T^{(k)} \| j \rangle}{\sqrt{2j'+1}}$（含矢量算符投影定理）
- 离散对称性：空间反演宇称 $P$、反幺正时间反演 $\Theta$（Wigner 定理、$\Theta^2 = (-1)^{2j}$ 与半整数自旋系统无外磁场下的 Kramers 简并定理）

#### 硬核自检判据
- **L2 判据**：能直接利用 Wigner-Eckart 定理与投影定理快速判断任意多极算符（如电偶极 $k=1$、电四极 $k=2$）矩阵元的磁量子数选择定则与比值关系，并能说明为什么外加电场不破坏 Kramers 简并而磁场破坏它。
- **L3 判据**：合上书用梯算符构造 $j_1=1$ 与 $j_2=1/2$（及 $j_1=1, j_2=1$）的全部 Clebsch-Gordan 系数并核对 Condon-Shortley 相位约定；推导 $2\times 2$ 矩阵指数公式 $\exp(-i\frac{\theta}{2}\hat{\mathbf{n}}\cdot\boldsymbol{\sigma})$ 并计算任意自旋 $1/2$ 态沿任意轴测量的概率；证明矢量算符投影定理 $\langle j m'|\mathbf{V}|j m\rangle = \frac{\langle j m|\mathbf{J}\cdot\mathbf{V}|j m\rangle}{\hbar^2 j(j+1)}\langle j m'|\mathbf{J}|j m\rangle$ 以及时间反演在半整数总角动量下满足 $\Theta^2 = -1$ 从而导致 Kramers 简并。
- **L4 判据**：能使用 Schwinger 玻色子角动量表示（$J_+ = a_+^\dagger a_-$ 等）快速推导 Wigner $D$-矩阵一般公式或 CG 系数闭合式，并在晶体场群论下结合双群（Double groups）分析自旋-轨道耦合能级的对称性劈裂。

#### 常见“伪懂陷阱”
1. **将反幺正算符 $\Theta$ 当作普通幺正线性算符处理**：对反幺正算符 $\langle \Theta \psi | \Theta \phi \rangle = \langle \phi | \psi \rangle = \langle \psi | \phi \rangle^*$，因此 $\Theta$ 本身没有通常意义下的矩阵元 $\langle i|\Theta|j\rangle$ 线性变换规则，也不能通过简单的乘法相位改变其平方符号 $\Theta^2 = \pm 1$。
2. **混淆“轨道角动量只能取整数”的来源**：角动量代数本身允许半整数解，轨道角动量 $l \in \mathbb{Z}$ 并非来自 $\mathbf{L}\times\mathbf{L}=i\hbar\mathbf{L}$，而是来自波函数在三维坐标空间绕 $z$ 轴转 $2\pi$ 的单值性要求 $\psi(\phi+2\pi)=\psi(\phi)$（自旋波函数是 $SU(2)$ 旋量而非坐标函数，故无此限制）。
3. **误用 Wigner-Eckart 定理中的约化矩阵元归一化约定**：不同教材（如 Sakurai、Edmonds、Landau-Lifshitz）在 $\langle j' \| T^{(k)} \| j \rangle$ 前相差 $\sqrt{2j'+1}$ 或 $(-1)$ 相位因子，跨书查表或对比公式时必须先核对标量/单位算符的基准约定。

#### 经典教材与综述锚点
- Sakurai & Napolitano, *Modern Quantum Mechanics*, Ch. 3–4
- Edmonds, *Angular Momentum in Quantum Mechanics*
- Landau & Lifshitz, *Quantum Mechanics*, Vol. 3, Ch. IV, Ch. VIII, Ch. XIII
- Cohen-Tannoudji, Diu & Laloë, *Quantum Mechanics*, Vol. 1 Ch. VI & Vol. 2 Ch. X

---

### QP6.5 定态近似方法：微扰论与变分原理
- **分层**：`[核心必通]` | **前置依赖**：`QP6.1`, `QP6.2`, `QP6.3`, `QP6.4` | **解锁下游**：`QP6.6`, `QP6.7`, `QP7.1`, `QP7.2`, `QP7.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Rayleigh-Schrödinger 非简并定态微扰论：逐阶递推式（一阶、二阶、三阶能量修正与一阶波函数修正）、连续谱贡献与 Dalgarno-Lewis 精确闭式求和技巧
- 简并定态微扰论：简并子空间久期方程、好量子数表象选择；若一阶仍部分简并时借助 $P$ 与 $Q$ 投影算符导出二阶有效哈密顿量（近简并 / Schrieffer-Wolff 折合）
- 典型应用：氢原子 $n=2$ 线性 Stark 效应（利用宇称与 $L_z$ 对角化）与基态二次 Stark 极化率（Dalgarno-Lewis 精确值 $\alpha = \frac{9}{2}a_0^3$）；弱场/强场 Zeeman 效应与 Landé $g_J$ 因子
- Ritz 变分原理：试探波函数对基态能量的严格上界证明、正交条件下的激发态变分上界、线性变分法（广义特征值方程 $\mathbf{H}\mathbf{c} = E\mathbf{S}\mathbf{c}$）与氦原子基态屏蔽参数变分估计
- Hellmann-Feynman 定理 $\frac{\partial E_n(\lambda)}{\partial \lambda} = \langle \psi_n(\lambda)|\frac{\partial H(\lambda)}{\partial \lambda}|\psi_n(\lambda)\rangle$ 与量子力学维里定理（Virial Theorem）

#### 硬核自检判据
- **L2 判据**：面对任意物理微扰问题，能判断应采用非简并微扰、简并微扰还是近简并二阶有效哈密顿量，并能说明二阶非简并微扰总是压低基态能量的物理原因（排斥能级效应）。
- **L3 判据**：合上书推导非简并二阶能量修正与简并子空间二阶有效哈密顿量矩阵元（当一阶矩阵元在同一子块内为零时）；用 Dalgarno-Lewis 技巧（求算符 $F$ 满足 $[F, H_0]|\psi_0\rangle = V|\psi_0\rangle$）精确算出氢原子基态极化率 $\alpha = \frac{9}{2}a_0^3$（对比 Unsöld 平均能量近似的差异）；利用标度变换 $\psi(\mathbf{r}) \to \lambda^{3/2}\psi(\lambda\mathbf{r})$ 与变分驻值条件证明量子维里定理。
- **L4 判据**：能区分 Rayleigh-Schrödinger 微扰级数（能量幂级数）与 Brillouin-Wigner 微扰级数（自洽隐式级数，易推广至多体全阶求和），并能分析双势阱或 Stark 电离等情况下微扰级数的渐近发散性（Bender-Wu 奇点与隧道宽度导致的复能量虚部）。

#### 常见“伪懂陷阱”
1. **在基态极化率或二阶能量求和中直接截断离散谱、忽略连续谱贡献**：对于氢原子基态，只对离散激发态 $(n \ge 2)$ 求和仅能给出约 $81.4\%$ 的极化率（其余 $18.6\%$ 来自电离连续谱），必须用 Dalgarno-Lewis 方法或完整格林函数才能得到精确值 $\frac{9}{2}a_0^3$。
2. **一阶简并微扰有残余简并时直接套用非简并二阶公式**：若一阶简并微扰仍存在某两个本征态能量相等（如一阶矩阵元全为零的 $P$ 空间），直接对任意基矢使用二阶求和公式会导致分母为零，必须先构造经由中间高能态 $Q$ 虚跃迁的二阶有效矩阵 $W^{(2)}_{ab} = \sum_{k \notin D} \frac{V_{ak}V_{kb}}{E_D^{(0)} - E_k^{(0)}}$ 并在 $D$ 内对角化。
3. **对非变分优化的波函数误用 Hellmann-Feynman 定理**：Hellmann-Feynman 定理仅对精确本征态或严格满足参数变分驻值条件的变分波函数成立；若试探态固定了某些未优化参数，直接微分期望值会漏掉 Pulay 力项。

#### 经典教材与综述锚点
- Sakurai & Napolitano, *Modern Quantum Mechanics*, Ch. 5
- Landau & Lifshitz, *Quantum Mechanics*, Vol. 3, Ch. VI
- Shankar, *Principles of Quantum Mechanics*, Ch. 16–17
- Cohen-Tannoudji, Diu & Laloë, *Quantum Mechanics*, Vol. 2, Ch. XI

---

### QP6.6 含时量子动力学与绝热近似
- **分层**：`[核心必通]` | **前置依赖**：`QP6.1`, `QP6.4`, `QP6.5` | **解锁下游**：`F3.3`, `QP1.3`, `QP3.2`, `QP7.2`, `QP7.3`, `QP7.4`, `QP7.5`, `QP7.6`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 相互作用绘景中的含时微扰论与一阶跃迁振幅 $c_n^{(1)}(t) = \frac{1}{i\hbar}\int_{t_0}^t dt'\,V_{ni}(t') e^{i\omega_{ni}t'}$
- 常微扰与简谐微扰（共振吸收与受激辐射）；费米黄金定则（Fermi's Golden Rule）$w_{i\to f} = \frac{2\pi}{\hbar}|V_{fi}|^2 \rho(E_f)$ 的适用时间窗口 $\frac{1}{\Delta\omega_{\text{band}}} \ll t \ll \frac{1}{w_{i\to f}}$
- 二能级系统精确动力学：Rabi 公式、失谐 $\Delta = \omega - \omega_0$、广义 Rabi 频率 $\Omega_{\text{eff}} = \sqrt{\Omega^2 + \Delta^2}$、旋转波近似（RWA）及 Bloch-Siegert 位移修正
- 突然近似（Sudden Approximation，如氚核 $\beta$ 衰变为 $^3\text{He}^+$ 后的波函数投影）与绝热近似（Adiabatic Theorem）：绝热判据 $\left|\frac{\hbar \langle m(t)|\dot{H}(t)|n(t)\rangle}{(E_n(t) - E_m(t))^2}\right| \ll 1$、Landau-Zener 非绝热跃迁概率与几何相位（Berry 相位）雏形
- 半经典光与原子相互作用：电偶极近似（长波条件 $ka_0 \ll 1$）、规范等价性（$\mathbf{p}\cdot\mathbf{A}$ 速度规范 vs $\mathbf{d}\cdot\mathbf{E}$ 长度规范）及电偶极跃迁选择定则

#### 硬核自检判据
- **L2 判据**：能清晰界定什么时候可用 Fermi 黄金定则（末态为连续谱或准连续谱、短于耗尽时间且长于能量不确定度倒数），什么时候必须回到 Rabi 相干振荡图像（离散二能级窄带强驱动）。
- **L3 判据**：合上书用旋转波变换精确求解周期性驱动二能级系统的跃迁概率（Rabi 公式）；从含时微扰一阶振幅出发，经 $\text{sinc}^2$ 函数在 $t \to \infty$ 时的分布极限严格导出 Fermi 黄金定则（并标出与能量带宽相关的中间渐近时间区间）；用突然近似计算氚原子基态 $\beta$ 衰变后 $^3\text{He}^+$ 仍处于 $1S$ 基态的概率 $(16/27)^2 \cdot 2 = 512/729$；推导双态绝热近似中由参数变化率导致的动力学与几何相位项。
- **L4 判据**：能分析电磁场规范变换下长度规范与速度规范在截断至有限能级模型（如二能级近似）时为何出现差异，以及推导超出 RWA 时反向旋转项导致的 Bloch-Siegert 频移 $\delta\omega_{\text{BS}} \approx \frac{\Omega^2}{4\omega_0}$。

#### 常见“伪懂陷阱”
1. **认为“能量守恒的跃迁率在任何时间 $t$ 都线性增长（$P \propto w t$）”**：在极短时间 $t \ll \hbar/\Delta E$ 下，$P(t) \propto t^2$（量子 Zeno 效应区），只有当 $t$ 处于能量带宽与耗尽时间的中间平台区时才呈现线性跃迁率，且当 $P \sim 1$ 时一阶微扰早已失效（需用 Weisskopf-Wigner 指数衰减或 Rabi 振荡）。
2. **把“缓慢变化”当成绝热近似的唯一充分条件**：若系统在演化路径上出现能级交叉或极窄免交叉（Avoided crossing），即使外部参数变化很慢，只要满足 $\hbar|\dot{\Delta}| \gtrsim \Delta_{\min}^2$，依然会发生显著的 Landau-Zener 非绝热隧穿。
3. **在突然近似下认为系统能量守恒**：哈密顿量在 $t=0$ 瞬间突变（外部做功），演化过程虽保持波函数 $\psi(0^+)=\psi(0^-)$ 连续，但 $\langle H_{\text{new}}\rangle \neq \langle H_{\text{old}}\rangle$，因此不能按能量守恒去筛选末态。

#### 经典教材与综述锚点
- Sakurai & Napolitano, *Modern Quantum Mechanics*, Ch. 5 (Time-Dependent Perturbation & Adiabatic/Berry)
- Landau & Lifshitz, *Quantum Mechanics*, Vol. 3, Ch. VI, Ch. XI (Time-dependent & Adiabatic transitions)
- Griffiths & Schroeter, *Introduction to Quantum Mechanics*, Ch. 11
- Cohen-Tannoudji, Diu & Laloë, *Quantum Mechanics*, Vol. 2, Ch. XIII

---

### QP6.7 全同粒子与非相对论散射基础
- **分层**：`[核心必通]` | **前置依赖**：`QP6.2`, `QP6.4`, `QP6.5` | **解锁下游**：`F3.3`, `CM1.2`, `QP7.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 粒子全同性与置换对称群 $S_N$、对称化假定（Boson 全对称态 / Fermion 全反对称 Slater 行列式）及二次量子化产生/湮灭算符雏形
- 空间-自旋耦合波函数与 Pauli 不相容原理；二电子系统单重态（自旋反对称、空间对称）与三重态（自旋对称、空间反对称）
- 氦原子基态与激发态（仲氦 Parahelium 与正氦 Orthohelium）：直接库仑积分 $J$ 与交换积分 $K$ 的物理意义（非新力，而是库仑排斥在交换对称波函数下的关联期望值）
- 非相对论定态散射理论：散射渐近波函数 $\psi_{\mathbf{k}}(\mathbf{r}) \sim e^{i\mathbf{k}\cdot\mathbf{r}} + f(\theta,\phi)\frac{e^{ikr}}{r}$ 与微分散射截面 $\frac{d\sigma}{d\Omega} = |f|^2$（含全同粒子散射的干涉项 $|f(\theta) \pm f(\pi-\theta)|^2$）
- Lippmann-Schwinger 方程、一阶 Born 近似（散射振幅为势能的 Fourier 变换）及其适用条件（弱势或高能极限）；分波展开（Partial-wave Expansion）、相移 $\delta_l(k)$、散射长度 $a_s$ 与有效力程展开、低能共振（Ramsauer-Townsend 透明效应与 Breit-Wigner 公式）及光学定理 $\sigma_{\text{tot}} = \frac{4\pi}{k}\text{Im}\,f(0)$

#### 硬核自检判据
- **L2 判据**：能立刻说明为什么一阶 Born 近似的微分散射截面总是实的且前后向相等（无法满足非零散射的光学定理，必须至少算到二阶 Born 才能让 $\text{Im}\,f^{(2)}(0)$ 匹配一阶 $\sigma_{\text{tot}}^{(1)}$），并能解释电子-电子与 $\alpha$-$\alpha$ 碰撞中 $90^\circ$ 附近微分散射截面的加倍/消失。
- **L3 判据**：合上书推导屏蔽 Coulomb（Yukawa）势的一阶 Born 振幅并取屏蔽长度趋于无穷的极限核对 Rutherford 公式；写出 Lippmann-Schwinger 方程中的推迟格林函数 $G_+(E) = (E - H_0 + i0^+)^{-1}$ 并在坐标空间显式导出 $-\frac{m}{2\pi\hbar^2}\frac{e^{ik|\mathbf{r}-\mathbf{r}'|}}{|\mathbf{r}-\mathbf{r}'|}$；利用分波振幅公式 $f(\theta) = \frac{1}{k}\sum_{l=0}^\infty (2l+1)e^{i\delta_l}\sin\delta_l P_l(\cos\theta)$ 证明光学定理；计算低能 $s$ 波硬球散射截面 $\sigma = 4\pi a^2$（经典截面的 4 倍）及氦原子 $1s2s$ 单/三重态能量差 $2K$。
- **L4 判据**：能将分波相移 $\delta_l(k)$ 解析延拓至复动量 $k$ 平面，通过 $S_l(k) = e^{2i\delta_l(k)}$ 的极点位置区分束缚态（虚轴上半轴 $k = i\kappa$）、虚态（虚轴下半轴）与共振态（复平面下半平面极点，直接对应 Breit-Wigner 宽度），并掌握 Levinson 定理 $\delta_l(0) - \delta_l(\infty) = n_l \pi$。

#### 常见“伪懂陷阱”
1. **将“交换相互作用（Exchange interaction）”误解为一种新的基本力**：交换劈裂（如正氦与仲氦能量差、铁磁 Heisenberg 耦合）完全源于标准静电 Coulomb 排斥加上费米子波函数反对称化要求，使自旋三重态电子空间倾向于相互回避从而降低库仑排斥能。
2. **用一阶 Born 近似直接去检验光学定理**：因为实势 $V(\mathbf{r})$ 的 Fourier 变换在前向 $\mathbf{q}=0$ 处是纯实数，故 $\text{Im}\,f^{(1)}(0) = 0$，但 $\sigma^{(1)}_{\text{tot}} > 0$！光学定理是级数逐阶协调的：$\frac{4\pi}{k}\text{Im}\,f^{(2)}(0) = \int |f^{(1)}(\Omega)|^2 d\Omega$。
3. **忽略低能散射中束缚态阈值导致的散射长度发散**：当吸引势深刚好使一个新 $s$ 波束缚态穿过零能阈值时，散射长度 $a_s \to \pm\infty$（Unitarity limit $\sigma \to 4\pi/k^2$），这是冷原子 Feshbach 共振与 Ramsauer-Townsend 极小值的数学根源，远非 Born 近似所能描述。

#### 经典教材与综述锚点
- Sakurai & Napolitano, *Modern Quantum Mechanics*, Ch. 6–7
- Landau & Lifshitz, *Quantum Mechanics*, Vol. 3, Ch. IX, Ch. XVII (Scattering Theory)
- Griffiths & Schroeter, *Introduction to Quantum Mechanics*, Ch. 5, Ch. 10
- Joachain, *Quantum Collision Theory*
