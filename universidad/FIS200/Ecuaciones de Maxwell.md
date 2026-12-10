---
id: '"Ecuaciones de Maxwell"'
aliases:
tags:
date: "Dec 09 2026"
---
## Corriente de desplazamiento

**Qué es (en simple):** Maxwell notó que a la ley de Ampère le faltaba algo. Cuando un capacitor se carga, entra corriente por un cable, pero **entre las placas no pasa carga**. Aun así, el campo eléctrico entre las placas cambia, y ese cambio también crea un campo magnético. Es como si ahí hubiera una "corriente" ficticia, llamada corriente de desplazamiento.

**Qué nos permite entender:** que un campo **eléctrico que cambia** produce un campo **magnético**, igual que un campo magnético que cambia produce uno eléctrico (Faraday). Esa simetría es la que hace posibles las ondas electromagnéticas.

**Ecuaciones:**

Corriente de desplazamiento:

$$I_d = \varepsilon_0\,\frac{d\Phi_E}{dt}$$

Ley de Ampère-Maxwell (Ampère corregida):

$$\oint \vec{B}\cdot d\vec{l} = \mu_0\left(I + \varepsilon_0\,\frac{d\Phi_E}{dt}\right)$$

---

## Ecuaciones de Maxwell

**Qué es (en simple):** cuatro ecuaciones que resumen **todo** el electromagnetismo. Ya conoces las cuatro, solo que ahora aparecen juntas.

**Por qué es importante:** de ellas salen todas las leyes que vimos (Coulomb, Biot-Savart, Faraday, etc.) y la existencia de la luz y las ondas de radio.

**Ecuaciones (forma integral):**

$$\oint \vec{E}\cdot d\vec{A} = \frac{Q_{enc}}{\varepsilon_0} \qquad \text{(Gauss)}$$

$$\oint \vec{B}\cdot d\vec{A} = 0 \qquad \text{(Gauss del magnetismo)}$$

$$\oint \vec{E}\cdot d\vec{l} = -\frac{d\Phi_B}{dt} \qquad \text{(Faraday)}$$

$$\oint \vec{B}\cdot d\vec{l} = \mu_0\,I_{enc} + \mu_0\,\varepsilon_0\,\frac{d\Phi_E}{dt} \qquad \text{(Ampère-Maxwell)}$$

**Qué dice cada una:**

| Ecuación | Qué dice en simple |
|---|---|
| Gauss | Las cargas son fuentes del campo eléctrico |
| Gauss del magnetismo | No existen cargas magnéticas aisladas; las líneas de $\vec{B}$ son lazos cerrados |
| Faraday | Un campo magnético que cambia crea un campo eléctrico |
| Ampère-Maxwell | Las corrientes y los campos eléctricos que cambian crean un campo magnético |

**Fuerza de Lorentz** (cómo actúan los campos sobre una carga; completa el conjunto):

$$\vec{F} = q\left(\vec{E} + \vec{v}\times\vec{B}\right)$$

**Forma diferencial** (para quien la use en el curso):

$$\nabla\cdot\vec{E} = \frac{\rho}{\varepsilon_0} \qquad \nabla\cdot\vec{B} = 0$$

$$\nabla\times\vec{E} = -\frac{\partial\vec{B}}{\partial t} \qquad \nabla\times\vec{B} = \mu_0\,\vec{J} + \mu_0\,\varepsilon_0\,\frac{\partial\vec{E}}{\partial t}$$

---
