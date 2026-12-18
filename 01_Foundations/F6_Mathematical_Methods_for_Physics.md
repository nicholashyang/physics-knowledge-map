---
module: "F6"
domain: "01_Foundations"
title: 物理数学方法
node_count: 7
core_count: 7
branch_count: 0
interface_count: 0
tags:
  - physics
  - mathematical-methods
  - differential-equations
  - complex-analysis
  - foundations
---

# F6 · 物理数学方法（Mathematical Methods for Physics）

> 返回总览：[[00_Physics_Master_Map]] | 校准日志：[[99_Calibration_Log]]

本模块构成整个理论物理与实验物理（经典力学、电动力学、量子力学、统计物理及高阶场论）通用的高年级本科至博士资格考数学底座。此处若存在「伪懂」（如漏掉 $\partial_i\partial_j(1/r)$ 中的 $\delta$ 接触项、在存在零模时强行构造标准格林函数、混用特殊函数归一化约定或留数围道方向），会在后续多极展开、散射振幅解析延拓、格林函数传播子及量子微扰论推导中直接表现为系统性失误。

---

## 模块内部依赖图

```mermaid
flowchart LR
    F6_1["F6.1 线性代数与矩阵谱理论"]
    F6_2["F6.2 多元微积分与矢量分析"]
    F6_3["F6.3 常微分方程与 Sturm-Liouville"]
    F6_4["F6.4 偏微分方程与分离变量"]
    F6_5["F6.5 经典特殊函数体系"]
    F6_6["F6.6 积分变换与复变函数"]
    F6_7["F6.7 经典变分法与泛函极值"]

    F6_1 --> F6_3
    F6_1 --> F6_5
    F6_2 --> F6_3
    F6_2 --> F6_4
    F6_2 --> F6_6
    F6_2 --> F6_7
    F6_6 --> F6_4
    F6_6 --> F6_5
    F6_3 --> F6_4
    F6_3 --> F6_5
    F6_3 --> F6_7
    F6_5 --> F6_4
```

---

## 节点状态总表

| ID | 节点名称 | 分层 | 前置依赖 | 解锁下游 | 当前等级 | 目标等级 |
| :--- | :--- | :---: | :--- | :--- | :---: | :---: |
| **F6.1** | 线性代数、内积空间与矩阵谱理论（厄米/酉/正规算符、SVD、特征值微扰、张量积） | `[核心必通]` | — | `F1.1`, `F2.1`, `F4.2`, `F4.5`, `F6.3`, `F6.5`, `F7.3`, `F7.4`, `F7.5`, `F9.1`, `F9.2`, `CM1.1`, `QP1.1` | 待测 | L3 |
| **F6.2** | 多元微积分、矢量分析与曲线坐标系（梯度/散度/旋度、Gauss/Stokes 定理、曲线坐标拉梅系数、Dirac $\delta$ 分布微积分） | `[核心必通]` | — | `F2.1`, `F3.2`, `F4.7`, `F6.3`, `F6.4`, `F6.6`, `F6.7`, `F7.1`, `F7.2`, `F7.3`, `F8.1`, `F8.2`, `COS1.1` | 待测 | L3 |
| **F6.3** | 常微分方程、边值问题与 Sturm-Liouville 理论（Frobenius 级数、正交完备性、格林函数构造与自伴边值条件） | `[核心必通]` | `F6.1`, `F6.2` | `F3.2`, `F4.1`, `F4.2`, `F6.4`, `F6.5`, `F6.7`, `F7.4`, `F8.2`, `F9.2`, `F9.3`, `COS1.4` | 待测 | L3 |
| **F6.4** | 偏微分方程与分离变量法（Laplace/Poisson/波动/热传导定解条件、特征线法、唯一性定理与镜像法） | `[核心必通]` | `F6.2`, `F6.3`, `F6.5`, `F6.6` | `F3.2`, `F4.3`, `F4.4`, `F4.7`, `F7.7`, `F8.2`, `F8.4`, `F9.2`, `COS1.2` | 待测 | L3 |
| **F6.5** | 经典特殊函数体系（Legendre 与球谐函数 $Y_\ell^m$、Bessel/Hankel、Hermite/Laguerre、Gamma/Beta 函数） | `[核心必通]` | `F6.1`, `F6.3`, `F6.6` | `F1.2`, `F3.2`, `F3.3`, `F4.1`, `F6.4`, `F8.3`, `F9.3`, `F9.5`, `COS2.4`, `QP1.3` | 待测 | L3 |
| **F6.6** | 积分变换与复变函数核心（Fourier/Laplace 变换、卷积与 Parseval 定理、留数定理与柯西主值积分） | `[核心必通]` | `F6.2` | `F1.2`, `F3.2`, `F3.3`, `F4.1`, `F4.2`, `F6.4`, `F6.5`, `F7.4`, `F8.4`, `F8.5`, `F9.2`, `CM1.2` | 待测 | L3 |
| **F6.7** | 经典变分法与泛函极值（Euler-Lagrange 方程、Beltrami 恒等式、Lagrange 乘子、二阶变分与 Sturm-Liouville 变分原理） | `[核心必通]` | `F6.2`, `F6.3` | `F3.1`, `F3.4`, `F4.1`, `F7.1`, `F7.7`, `F8.6`, `F10.1`, `TH1.1`, `COS1.1` | 待测 | L3 |

---

## 节点详细档案

### F6.1 线性代数、内积空间与矩阵谱理论（厄米/酉/正规算符、SVD、特征值微扰、张量积）
- **分层**：`[核心必通]` | **前置依赖**：无 | **解锁下游**：`F1.1`, `F2.1`, `F4.2`, `F4.5`, `F6.3`, `F6.5`, `F7.3`, `F7.4`, `F7.5`, `F9.1`, `F9.2`, `CM1.1`, `QP1.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 抽象内积空间（Hilbert 空间有限维原型）、Riesz 表示、Gram-Schmidt 正交化与 Cauchy-Schwarz / 三角不等式
- 伴随算符 $A^\dagger$、正规算符（Normal: $[A, A^\dagger] = 0$）、厄米（Hermitian）与酉（Unitary）算符的谱定理与完备性投影分解 $A = \sum_i \lambda_i P_i$
- 奇异值分解（SVD: $A = U\Sigma V^\dagger$）、极分解（Polar Decomposition）与广义逆（Moore-Penrose Pseudoinverse）
- 非正规矩阵的 Jordan 标准型、亏损（Defective）矩阵与奇异点（Exceptional Points）下的广义本征矢
- 矩阵特征值微扰理论（非简并至二阶、简并微扰的子空间对角化）、Rayleigh 商变分界与矩阵指数 $\exp(A)$ 计算
- 向量空间直和 $\oplus$ 与张量积 $\otimes$（Kronecker 积、迹与部分迹、Schmidt 分解）

#### 硬核自检判据
- **L2 判据**：给定任意矩阵，能立刻判定其是否正规（可酉对角化）、是否正定，并区分实对称、复对称与厄米矩阵在特征值实性与本征矢正交性上的根本差异；能说明 $V_1 \otimes V_2$ 与 $V_1 \oplus V_2$ 的维度与算符作用法则。
- **L3 判据**：合上书证明谱定理（有限维正规算符必可酉对角化）与 Rayleigh-Ritz 极值定理；独立推导 $2\times 2$ 与一般 $N\times N$ 矩阵的二阶非简并及一阶简并特征值微扰公式；手算给定非方阵的完整 SVD 分解及 $M = \begin{pmatrix} a & b \\ 0 & a \end{pmatrix}$ 的矩阵指数 $\exp(tM)$。
- **L4 判据**：能分析非厄米耦合系统在参数接近奇异点（Jordan 块合并）时的分支点行为（$\Delta \lambda \propto \epsilon^{1/2}$ 而非 $\epsilon$），并运用对称广义本征值问题 $K\mathbf{v} = \lambda M\mathbf{v}$ 处理经典简正模与广义 SVD 数据降维。

#### 常见“伪懂陷阱”
1. **把“复对称矩阵”当成“厄米矩阵”**：认为只要 $A^T = A$ 特征值就一定实且能酉对角化，实际上只有 $A^\dagger = A$ 才成立；一般复对称矩阵甚至可能不可对角化（如 $\begin{pmatrix} 1 & i \\ i & -1 \end{pmatrix}$ 是幂零 Jordan 块）。
2. **简并微扰直接套用非简并分母**：忽略简并子空间内的微扰对角化步骤，导致遇到 $E_n^{(0)} = E_m^{(0)}$ 时直接发散或选错零阶基矢，进而算错二阶能量修正与一阶态修正。
3. **滥用特征值代替奇异值分析**：对非正规（Non-normal）矩阵，仅看特征值分布无法控制瞬态增长或逆矩阵条件数，必须依赖 SVD 与伪谱（Pseudospectra）。

#### 经典教材与综述锚点
- Hassani, *Mathematical Physics: A Modern Introduction to Its Foundations*, Ch. 2–5
- Arfken, Weber & Harris, *Mathematical Methods for Physicists*, Ch. 2–3
- Mathews & Walker, *Mathematical Methods of Physics*, Ch. 6

---

### F6.2 多元微积分、矢量分析与曲线坐标系（梯度/散度/旋度、Gauss/Stokes 定理、曲线坐标拉梅系数、Dirac $\delta$ 分布微积分）
- **分层**：`[核心必通]` | **前置依赖**：无 | **解锁下游**：`F2.1`, `F3.2`, `F4.7`, `F6.3`, `F6.4`, `F6.6`, `F6.7`, `F7.1`, `F7.2`, `F7.3`, `F8.1`, `F8.2`, `COS1.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 标量场与矢量场微积分：梯度 $\nabla\phi$、散度 $\nabla\cdot\mathbf{A}$、旋度 $\nabla\times\mathbf{A}$、矢量拉普拉斯 $\nabla^2\mathbf{A}$ 与指标符号（$\delta_{ij}, \epsilon_{ijk}$ 缩并恒等式）
- 正交曲线坐标系通用理论：拉梅（Lamé）度规系数 $h_i = |\partial\mathbf{r}/\partial q_i|$、体积元与面积元、$\nabla, \nabla\cdot, \nabla\times, \nabla^2$ 的坐标无关通用表达式，以及正交基矢 $\hat{e}_i$ 的求导法则
- Gauss 散度定理、Stokes 旋度定理、Green 恒等式及带奇点/非单连通域时的边界修正
- Helmholtz 分解定理（任意速降三维矢量场唯一分解为无旋纵向部分与无散横向部分）
- Dirac $\delta$ 分布微积分：广义函数导数 $\delta'(x)$、复合函数 $\delta(f(x))$、高维坐标变换 Jacobian、以及 $\nabla^2(1/r) = -4\pi\delta^3(\mathbf{r})$ 与 $\partial_i\partial_j(1/r)$ 的接触项

#### 硬核自检判据
- **L2 判据**：面对任意正交曲线坐标（柱坐标、球坐标、抛物线坐标或椭球坐标），能直接利用拉梅系数写出 $\nabla^2\phi$ 与 $\nabla\times\mathbf{A}$；能判断给定矢量场何时存在全局标量势或矢量势，并识别拓扑非平凡区域（如直导线磁场 $\mathbf{B} \propto \hat{\phi}/r$）。
- **L3 判据**：合上书用 $\epsilon_{ijk}$ 指标法证明矢量拉普拉斯恒等式 $\nabla\times(\nabla\times\mathbf{A}) = \nabla(\nabla\cdot\mathbf{A}) - \nabla^2\mathbf{A}$；从球坐标或柱坐标基矢导数出发显式算出 $\nabla^2 \mathbf{A}$ 的径向分量；严格推导 $\partial_i\partial_j\left(\frac{1}{r}\right) = \frac{3x_i x_j - r^2 \delta_{ij}}{r^5} - \frac{4\pi}{3}\delta_{ij}\delta^3(\mathbf{r})$ 与 $\nabla\cdot\left(\frac{\hat{r}}{r^2}\right) = 4\pi\delta^3(\mathbf{r})$。
- **L4 判据**：能在电磁多极展开、超精细费米接触项或带电连续介质边界奇异面（体/面偶极层跳变）中严格处理分布意义下的二阶导数与主值积分分离。

#### 常见“伪懂陷阱”
1. **遗漏 $\partial_i\partial_j(1/r)$ 的 $\delta$ 接触项**：直接对 $r\neq 0$ 表达式求导并拿去积分，会彻底丢掉 $-\frac{4\pi}{3}\delta_{ij}\delta^3(\mathbf{r})$，导致点偶极子电场在原点处不满足 $\nabla\cdot\mathbf{E} = -4\pi\mathbf{p}\cdot\nabla\delta^3(\mathbf{r})$，也算不出 s 态原子超精细结构接触相互作用。
2. **曲线坐标下直接把矢量拉普拉斯当成分量拉普拉斯**：在直角坐标以外，$\nabla^2 \mathbf{A}$ 的第 $i$ 个分量**不等于** $\nabla^2 A_i$，因为局部正交基矢 $\hat{e}_i(q)$ 随空间位置变化。
3. **在非单连通域或包含奇点时盲目套用 Stokes/Gauss 定理**：对 $\mathbf{F} = \frac{-y\hat{x}+x\hat{y}}{x^2+y^2}$ 沿包含原点的闭路积分误以为 $\nabla\times\mathbf{F}=0$ 故环流为零，忽略了原点奇线破坏单连通性。

#### 经典教材与综述锚点
- Arfken, Weber & Harris, *Mathematical Methods for Physicists*, Ch. 1, 3
- Jackson, *Classical Electrodynamics*, Ch. 1 & Ch. 4 (for $\partial_i\partial_j(1/r)$ contact term)
- Hassani, *Mathematical Physics*, Ch. 1 & Ch. 7

---

### F6.3 常微分方程、边值问题与 Sturm-Liouville 理论（Frobenius 级数、正交完备性、格林函数构造与自伴边值条件）
- **分层**：`[核心必通]` | **前置依赖**：`F6.1`, `F6.2` | **解锁下游**：`F3.2`, `F4.1`, `F4.2`, `F6.4`, `F6.5`, `F6.7`, `F7.4`, `F8.2`, `F9.2`, `F9.3`, `COS1.4`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 线性二阶常微分方程的奇点分类（常点、正则奇点、非正则奇点）与 Fuchs 定理
- Frobenius 幂级数解法：指标方程（Indicial Equation）三类情形（根差非整数、重根、根差为正整数时的对数解与降阶法）
- Sturm-Liouville（SL）算符标准自伴形式：$\mathcal{L}u = -\frac{d}{dx}\left[p(x)\frac{du}{dx}\right] + q(x)u = \lambda w(x)u$，积分因子转化、Lagrange 恒等式与自伴边界条件（Dirichlet / Neumann / Robin / 周期 / 奇异端点有界性）
- SL 本征值谱性质：实特征值、离散无下界趋于 $+\infty$、带权 $w(x)$ 正交性、完备性与节点定理（Sturm 振荡与比较定理）
- 两点边值问题格林函数构造：$G(x,\xi)$ 连续性与一阶导数跳变 $G'(\xi^+,\xi) - G'(\xi^-,\xi) = -\frac{1}{p(\xi)}$；本征函数展开式与 Fredholm 择一定理（存在零模时的修正格林函数）

#### 硬核自检判据
- **L2 判据**：给定任意二阶线性 ODE，能立即分类其所有有限及无穷远奇点，判断是否可用 Frobenius 级数求解；能把任意二阶算符化为自伴 SL 形式并读出权函数 $w(x)$。
- **L3 判据**：合上书用 Frobenius 方法解出指标根差为整数且出现 $\ln x$ 的典型 ODE（如零阶 Bessel 或特殊 Legendre 变体）；独立构造给定非齐次边界条件与微分算符的精确格林函数，并在算符具有零本征值（如 Neumann 问题 $-u'' = f$）时验证相容条件 $\int f u_0\,dx = 0$ 与构造正交修正格林函数 $G_{\text{mod}}(x,\xi)$。
- **L4 判据**：能利用 Sturm-Liouville 节点的比较定理估计未知势阱束缚态数目，或在量子力学 WKB / 散射理论中衔接正则奇点与无穷远非正则奇点的渐近行为（Stokes 现象雏形）。

#### 常见“伪懂陷阱”
1. **存在零模时强行套用标准格林函数构造**：当齐次边值问题 $\mathcal{L}u_0 = 0$ 有非平凡解（如两端绝热 Neumann 边界或周期边界下的常数模）时，标准跳变条件无解；必须使用满足 $\mathcal{L}G_{\text{mod}} = \delta(x-\xi) - \frac{u_0(x)u_0(\xi)}{\|u_0\|^2}$ 的广义/修正格林函数。
2. **认为指标根差为整数时第二个解必然含 $\ln x$**：对整数根差 $\alpha_1 - \alpha_2 = N \in \mathbb{Z}^+$，递推系数在 $n=N$ 处可能出现 $0/0$ 型而非 $c/0$，此时无对数项（例如球 Bessel 函数对应半整数阶 Bessel 方程）。
3. **忽略权函数与边界项对自伴性的破坏**：未将算符乘以积分因子化为 SL 型就直接正交投影，或者在无穷区间遗漏平方可积边界条件导致“伪连续谱”或非厄米边界漏流。

#### 经典教材与综述锚点
- Arfken, Weber & Harris, *Mathematical Methods for Physicists*, Ch. 7–8, 10
- Courant & Hilbert, *Methods of Mathematical Physics*, Vol. 1, Ch. 5–6
- Mathews & Walker, *Mathematical Methods of Physics*, Ch. 1, 9

---

### F6.4 偏微分方程与分离变量法（Laplace/Poisson/波动/热传导定解条件、特征线法、唯一性定理与镜像法）
- **分层**：`[核心必通]` | **前置依赖**：`F6.2`, `F6.3`, `F6.5`, `F6.6` | **解锁下游**：`F3.2`, `F4.3`, `F4.4`, `F4.7`, `F7.7`, `F8.2`, `F8.4`, `F9.2`, `COS1.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 二阶线性 PDE 的分类（椭圆型、双曲型、抛物型）与典范化；一阶与二阶双曲 PDE 的特征线法（d'Alembert 解、依赖域与影响域、激波形成雏形）
- 定解问题适定性（Hadamard Well-posedness）：Dirichlet / Neumann / Robin 边界条件与 Cauchy 初值条件在不同类型 PDE 中的匹配与唯一性定理（能量积分法与极值原理）
- 直角、柱、球坐标系下的分离变量法：Laplace、Helmholtz、波动与热传导方程（含非齐次边界的叠加与特解分离技巧）
- 自由空间格林函数（Laplace $-1/(4\pi|\mathbf{r}-\mathbf{r}'|)$、Helmholtz 推迟/超前格林函数、热核 $K(x,t)$）与 Green 第二恒等式边值积分表示
- 镜像法（Method of Images）：接地/孤立导体平面、导体球、介质界面及一维半空间热传导镜像构造

#### 硬核自检判据
- **L2 判据**：拿到一个 PDE 定解问题，能立刻判断它是椭圆、双曲还是抛物型，并指出边界/初值条件是否欠定或过定（例如为何对 Laplace 方程给全闭边界上的 Cauchy 条件是不适定的）。
- **L3 判据**：合上书用能量法证明波动方程与热传导方程的解唯一性；用特征线法解带初边值的半无界弦振动或一阶非线性平流方程；独立完成柱坐标/球坐标内部与外部混合边值问题的分离变量求解，并推导带电孤立导体球与点电荷系统的镜像电荷位置与大小。
- **L4 判据**：能用时空格林函数与 Duhamel 原理统一处理含源且带时变非齐次边界的抛物/双曲方程，并分析孤立多导体电容矩阵或介质柱散射的级数收敛加速。

#### 常见“伪懂陷阱”
1. **在椭圆型方程闭边界上同时给定 Dirichlet 与 Neumann 条件**：以为给定了函数值和法向导数“信息更充分”，实则造成过定（Overdetermined）不适定问题，微小高频扰动即指数发散。
2. **孤立/定电位导体球镜像法漏掉球心电荷**：只在 $r' = R^2/d$ 放一个镜像电荷 $q' = -q R/d$ 只能保证球面为零电位（接地）；若球总电荷 $Q$ 固定或电势为 $V_0$，必须在球心补充第二个镜像电荷 $q_0$。
3. **混淆抛物型扩散与双曲型波动的因果性**：热传导方程在任意 $t>0$ 都会在全空间给出非零尾部（无限传播速度），且逆时间求解 $t<0$ 是指数不适定的，不能像波动方程那样任意反向追踪初值。

#### 经典教材与综述锚点
- Courant & Hilbert, *Methods of Mathematical Physics*, Vol. 2, Ch. 3–6
- Arfken, Weber & Harris, *Mathematical Methods for Physicists*, Ch. 9–10
- Mathews & Walker, *Mathematical Methods of Physics*, Ch. 8

---

### F6.5 经典特殊函数体系（Legendre 与球谐函数 $Y_\ell^m$、Bessel/Hankel、Hermite/Laguerre、Gamma/Beta 函数）
- **分层**：`[核心必通]` | **前置依赖**：`F6.1`, `F6.3`, `F6.6` | **解锁下游**：`F1.2`, `F3.2`, `F3.3`, `F4.1`, `F6.4`, `F8.3`, `F9.3`, `F9.5`, `COS2.4`, `QP1.3`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- Gamma 函数 $\Gamma(z)$ 与 Beta 函数 $B(p,q)$：解析延拓（负半轴简单极点）、Euler 反射公式 $\Gamma(z)\Gamma(1-z)=\pi/\sin(\pi z)$、Stirling 渐近展开及高斯积分族
- Legendre 多项式 $P_\ell(x)$、连带 Legendre 函数 $P_\ell^m(x)$ 与球谐函数 $Y_\ell^m(\theta,\phi)$：母函数、Rodrigues 公式、Condon-Shortley 相位约定、加法定理（Addition Theorem）与多极展开
- Bessel 族函数：$J_\nu, Y_\nu$（Neumann 函数）、修正 Bessel $I_\nu, K_\nu$、Hankel 函数 $H_\nu^{(1,2)}$ 与球 Bessel 函数 $j_\ell, y_\ell, h_\ell^{(1,2)}$；小宗量与大宗量渐近行为、Sommerfeld 辐射边界条件与平面波分波展开 $e^{ikz} = \sum_\ell (2\ell+1)i^\ell j_\ell(kr) P_\ell(\cos\theta)$
- Hermite 多项式 $H_n(x)$ 与连带 Laguerre 多项式 $L_n^{(\alpha)}(x)$：母函数、阶梯算符（Ladder Operators）结构及量子谐振子/氢原子归一化积分

#### 硬核自检判据
- **L2 判据**：看到物理问题中的柱对称、球对称、谐振子或库仑径向方程，能立刻识别所需的特殊函数族及物理正则性筛除的非物理支（如原点剔除 $Y_\nu, y_\ell$，无穷远散射外行波在 $e^{-i\omega t}$ 约定下选 $h_\ell^{(1)}$）。
- **L3 判据**：合上书从母函数或 Rodrigues 公式出发推导 Legendre 多项式的递推关系与归一化系数 $\frac{2}{2\ell+1}$；证明球谐函数加法定理 $P_\ell(\hat{n}\cdot\hat{n}') = \frac{4\pi}{2\ell+1}\sum_{m=-\ell}^\ell Y_\ell^m(\hat{n}) Y_\ell^{m*}(\hat{n}')$；用鞍点法（Steepest Descent）从积分表示推导 $\Gamma(z+1)$ 的 Stirling 公式与 $J_\nu(x)$ 的大宗量渐近相移。
- **L4 判据**：能在多维高斯积分、维数正规化圈图参数化（Feynman 参数化 + Beta/Gamma 函数）以及分波散射相移计算中熟练运用 $J_\nu$、球 Hankel 与 $\Gamma$ 函数解析延拓。

#### 常见“伪懂陷阱”
1. **混用不同教材的连带 Laguerre 多项式约定**：数学（Szegő/Arfken）与部分量子力学教材（Griffiths vs Landau-Lifshitz）对 $L_n^{(k)}(x)$ 的下标及 $k!$ 系数约定不同，直接混拼公式会导致氢原子归一化与 $\langle r^k \rangle$ 矩阵元错掉阶乘因子。
2. **漏掉 Condon-Shortley 相位或混淆共轭关系**：忽视 $Y_\ell^m$ 中的 $(-1)^m$ 相位会导致角动量升降算符 $L_\pm Y_\ell^m$ 出现符号错误，且 $Y_\ell^{-m} = (-1)^m (Y_\ell^m)^*$ 中的 $(-1)^m$ 不可省略。
3. **混用时间因子 $e^{-i\omega t}$ 与 $e^{+i\omega t}$ 下的 Hankel 函数选择**：在 $e^{-i\omega t}$ 下 $H_\nu^{(1)}(kr) \sim e^{+ikr}/\sqrt{r}$ 代表外行波，而在工程惯用 $e^{+j\omega t}$ 下外行波反而是 $H_\nu^{(2)}$。

#### 经典教材与综述锚点
- Arfken, Weber & Harris, *Mathematical Methods for Physicists*, Ch. 13–18
- Abramowitz & Stegun / NIST DLMF (*Digital Library of Mathematical Functions*)
- Hassani, *Mathematical Physics*, Ch. 14–16, 20

---

### F6.6 积分变换与复变函数核心（Fourier/Laplace 变换、卷积与 Parseval 定理、留数定理与柯西主值积分）
- **分层**：`[核心必通]` | **前置依赖**：`F6.2` | **解锁下游**：`F1.2`, `F3.2`, `F3.3`, `F4.1`, `F4.2`, `F6.4`, `F6.5`, `F7.4`, `F8.4`, `F8.5`, `F9.2`, `CM1.2`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 解析函数（Cauchy-Riemann 条件）、调和共轭、Cauchy 积分定理与 Cauchy 积分公式
- Taylor 与 Laurent 级数展开、孤立奇点分类（可去奇点、$n$ 阶极点、本性奇点）与支点/割线（Branch Points & Branch Cuts）及 Riemann 面
- 留数定理（Residue Theorem）与围道积分技巧：Jordan 引理、压轴极点（Indentation）、钥匙孔（Keyhole / Hankel）围道绕行割线
- 柯西主值积分 $\mathcal{P}\int$、Sokhotski-Plemelj 恒等式 $\frac{1}{x \pm i0^+} = \mathcal{P}\frac{1}{x} \mp i\pi\delta(x)$ 与 Kramers-Kronig 因果色散关系
- Fourier 变换（$L^1/L^2$ 与缓增分布意义）、Plancherel/Parseval 定理、卷积定理与采样；Laplace 变换与 Bromwich 反演围道（收敛横坐标与瞬态响应极点/支割线贡献）

#### 硬核自检判据
- **L2 判据**：看到复平面被积函数时，能迅速判断奇点类型、正确画出避免割线的单值分支围道，并根据指数因子符号判断上半平面或下半平面闭环是否满足 Jordan 引理。
- **L3 判据**：合上书用钥匙孔围道计算含非整数幂或 $\ln x$ 的实积分（如 $\int_0^\infty \frac{x^{\alpha-1}}{1+x}\,dx$）；用 Bromwich 积分反演含支点 $\sqrt{s}$ 的扩散问题 Laplace 变换 $\tilde{f}(s) = \frac{e^{-a\sqrt{s}}}{s}$；从因果性（上半平面解析）独立推导出 Kramers-Kronig 关系。
- **L4 判据**：能用复平面围道变形处理推迟/因果格林函数极点处方（决定实轴极点向上或向下绕行），并在陡降法（Steepest Descent）或渐近级数解析延拓中识别鞍点与 Stokes 线。

#### 常见“伪懂陷阱”
1. **对实轴上的极点直接“对半留数”却忽视分支与围道方向**：半圆绕行实轴简单极点贡献 $\pm i\pi \text{Res}$ 仅当函数在无穷远收敛且小半圆半径 $\varepsilon \to 0$ 时才与主值分离；高阶极点绕行会产生发散项而不能简单取半留数！
2. **Bromwich 反演忘记支割线积分**：当 $\tilde{f}(s)$ 含有 $\sqrt{s}$ 或 $\ln s$ 时，极点之外还有沿负实轴两侧的割线跳变积分，漏掉它会丢失扩散或连续谱的幂律衰减尾部。
3. **滥用 Jordan 引理封闭围道**：忘记检验 $e^{ikz} g(z)$ 中 $k$ 的正负号与圆弧所在半平面是否匹配（或 $g(z)$ 沿虚轴并未趋于零），导致半圆弧积分发散而非趋零。

#### 经典教材与综述锚点
- Mathews & Walker, *Mathematical Methods of Physics*, Ch. 3–5
- Arfken, Weber & Harris, *Mathematical Methods for Physicists*, Ch. 11, 19–20
- Hassani, *Mathematical Physics*, Ch. 9–13

---

### F6.7 经典变分法与泛函极值（Euler-Lagrange 方程、Beltrami 恒等式、Lagrange 乘子、二阶变分与 Sturm-Liouville 变分原理）
- **分层**：`[核心必通]` | **前置依赖**：`F6.2`, `F6.3` | **解锁下游**：`F3.1`, `F3.4`, `F4.1`, `F7.1`, `F7.7`, `F8.6`, `F10.1`, `TH1.1`, `COS1.1`
- **当前等级**：`待测` | **目标等级**：`L3`

#### 核心内容清单
- 泛函（Functional）、Gateaux/Fréchet 变分与泛函导数 $\frac{\delta J}{\delta y(x)}$
- 一阶变分 $\delta J = 0$ 与 Euler-Lagrange（EL）方程：单变量、多变量、含高阶导数 $L(x,y,y',y'')$ 及多维场泛函；自由端点的自然边界条件（Natural Boundary Conditions）与可变端点横截条件（Transversality Conditions）
- Beltrami 恒等式（当 $\partial L/\partial x = 0$ 时 $L - y' \frac{\partial L}{\partial y'} = \text{const}$）及其在最速降线、极小曲面与测地线中的应用
- 约束变分法：积分型等周约束（常量 Lagrange 乘子 $\lambda$）与逐点代数/微分约束（函数型 Lagrange 乘子 $\lambda(x)$）
- 二阶变分 $\delta^2 J$、Legendre 必要条件（$\partial^2 L/\partial y'^2 \ge 0$）、Jacobi 方程与共轭点（Conjugate Points，判定平稳解是否为真极小）
- Sturm-Liouville 特征值的 Rayleigh-Ritz 变分原理与基态/激发态变分上界

#### 硬核自检判据
- **L2 判据**：拿到一个变分泛函，能立刻区分积分约束（乘子为常数）与局域约束（乘子为坐标函数），并能在端点未被固定时直接写下正确的自然边界条件 $\left.\frac{\partial L}{\partial y'}\right|_{\text{bdry}} = 0$。
- **L3 判据**：合上书推导最速降线（Brachistochrone）与旋转极小曲面（Catenoid，含 Goldschmidt 非连续解讨论）；推导含二阶导数 $y''$ 泛函的 EL 方程及全部边界项；建立 Sturm-Liouville 问题的变分泛函并证明第一激发态在与基态正交试探函数空间中的极小性。
- **L4 判据**：能通过计算二阶变分 Jacobi 算符的负特征值/共轭点来判断经典构型（如球面大圆弧超过 $\pi$、肥皂膜临界拉断、弹性杆 Euler 屈曲）何处从稳定极小退化为鞍点。

#### 常见“伪懂陷阱”
1. **认为满足 Euler-Lagrange 方程就一定是极小值**：EL 方程只是驻点（$\delta J = 0$）必要条件；一旦区间长度超过第一共轭点（例如球面上两点间超过大圆半周的劣/优弧），该测地线仍是 EL 解，但二阶变分变负，不再是局域极小。
2. **显含自变量 $x$ 时误套用 Beltrami 恒等式**：只有当被积函数 $L(y, y')$ 不显含 $x$ 时 $L - y' \partial_{y'} L$ 才守恒；此外多自变量或高阶导数泛函的 Beltrami 恒等式具有额外高阶修正项。
3. **混淆自由端点的自然边界条件与固定边界条件**：忽略变分分部积分产生的边界项 $\left[\frac{\partial L}{\partial y'} \delta y\right]_a^b$，误以为所有问题都必须强加 $\delta y|_{a,b}=0$。

#### 经典教材与综述锚点
- Courant & Hilbert, *Methods of Mathematical Physics*, Vol. 1, Ch. 4
- Gelfand & Fomin, *Calculus of Variations*, Ch. 1–5
- Arfken, Weber & Harris, *Mathematical Methods for Physicists*, Ch. 22
