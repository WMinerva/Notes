---
id: '"Flujo Electrico y Ley de Gauss"'
aliases:
tags:
date: "Nov 28 2026"
---
## 1. Flujo Eléctrico ($\Phi_E$)
Es la medida del número de líneas de campo eléctrico que atraviesan una superficie determinada. Para un campo uniforme y una superficie plana:

$$
\Phi_E = E \cdot A \cdot \cos(\theta)
$$

* $\Phi_E$: Flujo eléctrico (en $\text{N}\cdot\text{m}^2/\text{C}$).
* $E$: Magnitud del campo eléctrico.
* $A$: Área de la superficie.
* $\theta$: Ángulo entre el vector campo eléctrico ($\vec{E}$) y el vector normal (perpendicular) a la superficie.

---

## 2. Ley de Gauss
Establece que el flujo eléctrico total ($\Phi_E$) a través de cualquier **superficie cerrada** (llamada *superficie gaussiana*) es igual a la carga neta encerrada en su interior ($Q_{\text{enc}}$) dividida entre la permitividad del vacío ($\varepsilon_0$).

$$
\Phi_E = \oint \vec{E} \cdot d\vec{A} = \frac{Q_{\text{enc}}}{\varepsilon_0}
$$

> [!tip] Ideas clave para dominar la Ley de Gauss
> 1. **La forma no importa:** Si encierras una carga de $+5\text{ }\mu\text{C}$ dentro de una esfera pequeña o dentro de un cubo gigante, el flujo total que sale de ambas superficies es **exactamente el mismo**.
> 2. **Carga externa = Flujo neto cero:** Si una carga está *fuera* de la superficie cerrada, todas sus líneas que entran por un lado vuelven a salir por otro; el flujo neto que aporta es $0$.
> 3. **¿Para qué se usa?** Para hallar el campo eléctrico ($E$) fácilmente en distribuciones de carga con **alta simetría** (esferas, cilindros/cables largos y planos infinitos).

> [!note] Concepto intuitivo: ¿Qué es el Flujo Eléctrico ($\Phi_E$)?
> Aunque la palabra "flujo" suena a movimiento, en electrostática **nada se mueve**. Es simplemente una forma matemática de contar **cuántas líneas de campo eléctrico atraviesan un área**.
> 
> **Analogía:** Es como medir cuánta lluvia entra en un balde:
> * Depende de qué tan fuerte llueve (**Intensidad del campo, $E$**).
> * Depende de qué tan ancha sea la boca del balde (**Área, $A$**).
> * Depende de si el balde está derecho hacia arriba o inclinado (**Orientación, $\cos\theta$**). Si lo pones completamente de lado, no entra ni una gota ($\Phi_E = 0$).

