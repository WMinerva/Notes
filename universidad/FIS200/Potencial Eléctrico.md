---
id: '"Potencial Electrico"'
aliases:
tags:
date: "Nov 18 2026"
---
- Se usan escalares en lugar de vectores para facilitar los cálculos.
$$
U=\frac{V}{q}
$$

## 1. Concepto Intuitivo
El **potencial eléctrico** en un punto del espacio es la cantidad de energía potencial eléctrica que tendría **cada unidad de carga** ($1\text{ C}$) si la colocáramos en ese lugar.

* **Analogía:** Es como la "altura" en una montaña. Una piedra en lo alto tiene energía por estar arriba (energía potencial), pero la **altura** de la montaña existe aunque no haya ninguna piedra ahí. El potencial eléctrico es esa "altura eléctrica".
* **Es una magnitud escalar:** No tiene dirección ni flechas (a diferencia del campo eléctrico $\vec{E}$). Se suma algebraicamente (con signos $+$ o $-$).
* **Unidad en el SI:** Voltio ($\text{V}$), donde $1\text{ V} = 1\ \frac{\text{J}}{\text{C}}$ (Joule por Coulomb).

---

## 2. Energía Potencial ($U$) vs. Potencial ($V$)

| **Característica** | **Energía Potencial Eléctrica ($U$)** | **Potencial Eléctrico ($V$)** |
| :--- | :--- | :--- |
| **¿Qué mide?** | La energía almacenada en un sistema de **dos o más cargas**. | La propiedad eléctrica de **un punto** en el espacio. |
| **¿Depende de la carga de prueba ($q_0$)?** | **Sí**, si quitas la carga, $U = 0$. | **No**, existe aunque el punto esté vacío. |
| **Unidad** | Joule ($\text{J}$) | Voltio ($\text{V} = \text{J/C}$) |
| **Relación entre ambas** | $U = q_0 \cdot V$ | $V = \frac{U}{q_0}$ |

---

## 3. Fórmulas Clave

### A. Diferencia de Potencial (Voltaje, $\Delta V$)
Es el cambio de potencial al moverse desde un punto inicial $A$ hasta un punto final $B$:
$$\Delta V = V_B - V_A = \frac{\Delta U}{q_0} = -\frac{W_{AB}}{q_0}$$
*(Donde $W_{AB}$ es el trabajo realizado por el campo eléctrico).*

### B. En un Campo Eléctrico Uniforme ($\vec{E}$ constante)
Si te mueves una distancia $d$ en la misma dirección del campo eléctrico:
$$\Delta V = -E \cdot d \cdot \cos(\theta)$$

* Si vas **a favor** del campo ($\theta = 0^\circ$): $\Delta V = -E \cdot d$
* Si vas **en contra** del campo ($\theta = 180^\circ$): $\Delta V = +E \cdot d$
* Si vas **perpendicular** al campo ($\theta = 90^\circ$): $\Delta V = 0$

### C. Potencial de una Carga Puntual ($Q$)
A una distancia $r$ de una carga puntual (tomando $V = 0$ en el infinito):
$$V = \frac{k \cdot Q}{r}$$

> [!IMPORTANT] ¡Ojo con el signo y el exponente!
> 1. En esta fórmula **SÍ se incluye el signo** de la carga $Q$ ($+$ o $-$).
> 2. La distancia $r$ **NO va al cuadrado** (a diferencia de la fuerza y el campo eléctrico).

### D. Potencial de Varias Cargas Puntuales
Como es un escalar, simplemente sumas el potencial de cada carga individual:
$$V_{\text{total}} = V_1 + V_2 + V_3 + \dots = k \sum \frac{Q_i}{r_i}$$

---

## 4. Reglas de Movimiento y Signos

> [!TIP] Resumen rápido para problemas teóricos
> * Las líneas de campo eléctrico **siempre apuntan hacia donde disminuye el potencial** (de mayor voltaje a menor voltaje).
> * **Una carga positiva ($+q$)** se mueve naturalmente hacia donde **disminuye** el potencial ($\Delta V < 0$ y $\Delta U < 0$).
> * **Una carga negativa ($-q$)** se mueve naturalmente hacia donde **aumenta** el potencial ($\Delta V > 0$, pero su energía sigue disminuyendo: $\Delta U < 0$).

---

## 5. Superficies Equipotenciales
Son regiones (líneas en 2D o superficies en 3D) donde el potencial eléctrico vale exactamente lo mismo en todos sus puntos ($V = \text{constante}$).

1. **Trabajo cero:** Mover una carga sobre una superficie equipotencial requiere **cero trabajo** ($W = 0$), porque $\Delta V = 0$.
2. **Perpendicularidad:** Las líneas de campo eléctrico siempre cruzan a las superficies equipotenciales formando un ángulo de **$90^\circ$**.
3. **Conductores en equilibrio:** Todo el volumen y la superficie de un conductor en equilibrio electrostático es una región equipotencial.

---

## 6. Ejemplo Resuelto (Cargas Puntuales)
**Problema:** Dos cargas, $q_1 = +4.0\ \mu\text{C}$ y $q_2 = -6.0\ \mu\text{C}$, están separadas por $10\text{ cm}$. Calcula el potencial eléctrico total en el punto medio $P$ entre ellas.

**Solución paso a paso:**
1. **Datos y distancias:**
   * $q_1 = +4.0 \times 10^{-6}\text{ C}$
   * $q_2 = -6.0 \times 10^{-6}\text{ C}$
   * Distancia de cada carga al punto medio: $r_1 = r_2 = 5\text{ cm} = 0.05\text{ m}$
   * $k = 9 \times 10^9\ \text{N}\cdot\text{m}^2/\text{C}^2$

2. **Potencial de $q_1$ en $P$:**
   $$V_1 = \frac{(9 \times 10^9)(+4.0 \times 10^{-6})}{0.05} = \frac{36000}{0.05} = +720,000\text{ V} = +720\text{ kV}$$

3. **Potencial de $q_2$ en $P$:**
   $$V_2 = \frac{(9 \times 10^9)(-6.0 \times 10^{-6})}{0.05} = \frac{-54000}{0.05} = -1,080,000\text{ V} = -1080\text{ kV}$$

4. **Potencial total ($V_P = V_1 + V_2$):**
   $$V_P = 720\text{ kV} + (-1080\text{ kV}) = \mathbf{-360\text{ kV}}$$
