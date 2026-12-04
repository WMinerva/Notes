---
id: '"Densidad de Carga"'
aliases:
tags:
date: "Nov 28 2026"
---
Cuando la carga no está concentrada en un punto, sino distribuida de forma continua en un objeto, se describe mediante tres tipos de densidad:

| Tipo | Símbolo | Geometría | Fórmula (Uniforme) | Diferencial ($dq$) | Unidad (SI) |
| :--- | :---: | :--- | :---: | :---: | :---: |
| **Lineal** | $\lambda$ (lambda) | 1D: Hilos, varillas, anillos | $\lambda = \frac{Q}{L}$ | $dq = \lambda \, d\ell$ | $\text{C/m}$ |
| **Superficial** | $\sigma$ (sigma) | 2D: Placas, discos, cáscaras | $\sigma = \frac{Q}{A}$ | $dq = \sigma \, dA$ | $\text{C/m}^2$ |
| **Volumétrica** | $\rho$ (rho) | 3D: Esferas sólidas, cilindros | $\rho = \frac{Q}{V}$ | $dq = \rho \, dV$ | $\text{C/m}^3$ |

> [!tip] Nota clave
> Si la distribución **no es uniforme** (es decir, hay más carga en unas zonas que en otras), la densidad es una función que depende de la posición ($\lambda(x)$, $\sigma(r)$, $\rho(r)$) y la carga total se halla integrando: $Q = \int dq$.

> [!question] ¿Fórmula Uniforme o Diferencial ($dq$)?
> 
> **Usa la fórmula uniforme ($Q = \lambda L$, $Q = \sigma A$, $Q = \rho V$) cuando:**
> * La densidad es **constante** (un número fijo) **Y** quieres hallar la carga completa de un tramo, área o volumen (muy común para hallar $Q_{\text{enc}}$ en la **Ley de Gauss**).
> 
> **Usa la forma diferencial ($dq = \lambda\,d\ell$, $dq = \sigma\,dA$, $dq = \rho\,dV$) cuando:**
> * La densidad **no es constante** (es una función, ej. $\rho(r) = a \cdot r$) y necesitas integrar para hallar la carga total ($Q = \int dq$).
> * Necesitas calcular el **Campo Eléctrico ($\vec{E}$) o Potencial ($V$) integrando** pedacito por pedacito (ej. un disco, un anillo o una varilla finita).
