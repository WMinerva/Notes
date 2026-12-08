---
id: '"Corriente y Resistencia"'
aliases:
tags:
date: "Dec 05 2026"
---
## 1. Corriente Eléctrica ($I$)
La **corriente eléctrica** es la rapidez con la que fluye la carga eléctrica a través de una sección transversal de un conductor (como un cable).

* **Fórmula básica:**
  $$I = \frac{\Delta Q}{\Delta t} \qquad \text{(o instantánea: } I = \frac{dQ}{dt}\text{)}$$
* **Unidad en el SI:** Ampere ($\text{A}$), donde $1\text{ A} = 1\ \frac{\text{C}}{\text{s}}$ (1 Coulomb por segundo).

> [!NOTE] Sentido Convencional vs. Flujo Real
> * **Corriente convencional:** Se define como el movimiento de cargas **positivas** (del polo $+$ al polo $-$ de una batería). Es la que usamos en todos los cálculos de circuitos.
> * **Flujo real en metales:** En los cables metálicos lo que realmente se mueve son los **electrones** (cargas negativas), que viajan en sentido opuesto a la corriente convencional (de $-$ a $+$).

### Modelo Microscópico (Velocidad de Arrastre)
Cuando aplicamos un campo eléctrico en un cable, los electrones avanzan chocando con los átomos a una velocidad promedio muy lenta llamada **velocidad de arrastre ($v_d$)**:
$$I = n \cdot q \cdot v_d \cdot A$$
* $n$: densidad de portadores de carga (electrones por unidad de volumen, en $\text{m}^{-3}$).
* $q$: carga de cada portador ($1.6 \times 10^{-19}\text{ C}$ para un electrón).
* $v_d$: velocidad de arrastre ($\text{m/s}$).
* $A$: área de la sección transversal del cable ($\text{m}^2$).

### Densidad de Corriente ($J$)
Es la corriente que pasa por cada unidad de área del conductor:
$$J = \frac{I}{A} = n \cdot q \cdot v_d \qquad \left(\text{Unidad: } \frac{\text{A}}{\text{m}^2}\right)$$

---

## 2. Resistencia ($R$) y Resistividad ($\rho$)
La **resistencia eléctrica** es la oposición que presenta un material al paso de la corriente eléctrica.

* **Unidad en el SI:** Ohm ($\Omega$), donde $1\ \Omega = 1\ \frac{\text{V}}{\text{A}}$.

### Factores Geométricos de un Conductor
La resistencia de un cable depende de su material y de su forma física:
$$R = \rho \cdot \frac{L}{A}$$
* **$\rho$ (rho):** Resistividad eléctrica del material ($\Omega \cdot \text{m}$). Es una propiedad propia de cada sustancia (muy baja en el cobre, altísima en el vidrio).
* **$L$:** Longitud del conductor ($\text{m}$). *A mayor largo, mayor resistencia.*
* **$A$:** Área transversal del cable ($\text{m}^2$). *A mayor grosor, menor resistencia.*

> [!TIP] Conductividad ($\sigma$)
> Es lo opuesto a la resistividad (qué tan fácil deja pasar la corriente un material):
> $$\sigma = \frac{1}{\rho} \qquad \left(\text{Unidad: } (\Omega \cdot \text{m})^{-1}\right)$$

---

## 3. Ley de Ohm
Establece que, en muchos materiales (llamados **óhmicos**), la corriente que circula es directamente proporcional al voltaje aplicado:

$$\Delta V = I \cdot R \qquad \Longleftrightarrow \qquad I = \frac{\Delta V}{R}$$

* **Forma microscópica:** $\vec{J} = \sigma \cdot \vec{E}$
* **Materiales Óhmicos:** Cumplen la ley (su resistencia $R$ es constante sin importar el voltaje, ej. resistores de carbón, cables metálicos a temperatura constante).
* **Materiales No Óhmicos:** Su resistencia cambia según el voltaje (ej. diodos, transistores, focos incandescentes).

---

## 4. Efecto de la Temperatura
En los metales, al aumentar la temperatura los átomos vibran más rápido y chocan más con los electrones, por lo que **la resistencia aumenta**:

$$\rho = \rho_0 \big[1 + \alpha (T - T_0)\big]$$
$$R = R_0 \big[1 + \alpha (T - T_0)\big]$$

* $\rho_0, R_0$: resistividad y resistencia a la temperatura inicial $T_0$ (usualmente $20^\circ\text{C}$).
* $\alpha$: coeficiente de temperatura de la resistividad ($\text{ }^\circ\text{C}^{-1}$).

---

## 5. Potencia Eléctrica ($P$) y Efecto Joule
Cuando la corriente atraviesa una resistencia, la energía eléctrica se transforma en calor (**Efecto Joule**). La **potencia** es la rapidez con la que se entrega o disipa esa energía:

$$P = I \cdot \Delta V$$

Combinando esta ecuación con la Ley de Ohm ($\Delta V = I \cdot R$), obtenemos las tres formas equivalentes:

| **Fórmula**                  | **¿Cuándo conviene usarla?**                                        | **Unidad**                     |
| :--------------------------- | :------------------------------------------------------------------ | :----------------------------- |
| $P = I \cdot \Delta V$       | Cuando conoces corriente y voltaje (fuentes, baterías).             | Watt ($\text{W} = \text{J/s}$) |
| $P = I^2 \cdot R$            | Cuando conoces la corriente y la resistencia (circuitos en serie).  | Watt ($\text{W}$)              |
| $P = \frac{(\Delta V)^2}{R}$ | Cuando conoces el voltaje y la resistencia (circuitos en paralelo). | Watt ($\text{W}$)              |

* **Energía consumida ($E$ o $U$):** $E = P \cdot t$ (en Joules, o en $\text{kWh}$ para recibos de luz).

---

## 6. Ejemplo Resuelto
**Problema:** Un alambre de cobre ($\rho = 1.7 \times 10^{-8}\ \Omega \cdot \text{m}$) tiene una longitud de $50\text{ m}$ y un radio de $1.0\text{ mm}$. Si se conecta a una batería de $12\text{ V}$, calcula:
a) La resistencia del alambre.
b) La corriente que circula por él.
c) La potencia disipada en forma de calor.

**Solución paso a paso:**
1. **Convertimos unidades y hallamos el área ($A$):**
   * Radio: $r = 1.0\text{ mm} = 1.0 \times 10^{-3}\text{ m}$
   * Área del círculo: $A = \pi r^2 = \pi (1.0 \times 10^{-3}\text{ m})^2 = 3.1416 \times 10^{-6}\text{ m}^2$

2. **a) Calculamos la resistencia ($R$):**
   $$R = \rho \frac{L}{A} = (1.7 \times 10^{-8}\ \Omega \cdot \text{m}) \cdot \frac{50\text{ m}}{3.1416 \times 10^{-6}\text{ m}^2} \approx \mathbf{0.27\ \Omega}$$

3. **b) Calculamos la corriente ($I$) usando Ley de Ohm:**
   $$I = \frac{\Delta V}{R} = \frac{12\text{ V}}{0.27\ \Omega} \approx \mathbf{44.4\text{ A}}$$

4. **c) Calculamos la potencia disipada ($P$):**
   $$P = I \cdot \Delta V = (44.4\text{ A}) \cdot (12\text{ V}) \approx \mathbf{533\text{ W}}$$
