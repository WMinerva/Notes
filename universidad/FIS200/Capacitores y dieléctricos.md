---
id: '"Capacitores y dieléctricos"'
aliases:
tags:
date: "Dec 07 2026"
---
## Capacitores y dieléctricos

**Qué es (en simple):** un capacitor es un "tanque" que almacena carga y energía eléctrica. Está hecho de dos conductores separados por un aislante (por ejemplo, dos placas paralelas). Al conectarlo a una batería, una placa se llena de carga positiva y la otra de carga negativa.

**Qué nos permite calcular:**
- Cuánta carga guarda un capacitor para cierto voltaje.
- Cuánta energía almacena.
- Qué pasa cuando se conectan varios capacitores juntos.

**Por qué es importante:**
- Está en casi todos los aparatos electrónicos: flash de cámaras, filtros de fuentes de poder, pantallas táctiles, desfibriladores, circuitos de tiempo.
- Es un componente básico de los circuitos RC (que veremos en la parte de circuitos).

**Cómo se aplica a un objeto:** el flash de una cámara carga un capacitor lentamente con una batería pequeña y luego libera toda la energía de golpe en una fracción de segundo.

### Capacitancia

La **capacitancia** indica cuánta carga puede guardar el capacitor por cada voltio aplicado. Depende solo de su forma (tamaño de las placas y separación), no de la carga ni del voltaje.

**Ecuaciones:**

$$C = \frac{Q}{\Delta V}$$

Capacitor de placas paralelas (área $A$, separación $d$):

$$C = \varepsilon_0\,\frac{A}{d}$$

Esfera conductora aislada de radio $R$:

$$C = 4\pi\varepsilon_0\,R$$

**Unidades:** $1\ \text{F} = 1\ \text{C/V}$ (faradio). En la práctica se usan $\mu\text{F}$, $\text{nF}$ y $\text{pF}$.

**Idea útil:** placas más grandes o más cercanas → más capacitancia.

### Energía almacenada

**Qué calcula:** el trabajo que costó cargar el capacitor, que queda guardado en el campo eléctrico entre las placas.

$$U = \tfrac{1}{2}\,Q\,\Delta V = \tfrac{1}{2}\,C\,(\Delta V)^2 = \frac{Q^2}{2C}$$

Energía por unidad de volumen (densidad de energía del campo eléctrico):

$$u = \tfrac{1}{2}\,\varepsilon_0\,E^2$$

### Conexión de capacitores

**En paralelo** (mismos extremos, **mismo voltaje**): las placas se "suman" como si fuera un capacitor más grande.

$$C_{eq} = C_1 + C_2 + \cdots$$

**En serie** (uno detrás de otro, **misma carga**): el equivalente es más pequeño que el menor de todos.

$$\frac{1}{C_{eq}} = \frac{1}{C_1} + \frac{1}{C_2} + \cdots$$

> Ojo: es al revés que en las resistencias. En capacitores el paralelo suma directo y el serie usa inversos.

| Conexión | Qué es igual | Qué se reparte |
|---|---|---|
| Paralelo | Voltaje $\Delta V$ | Carga: $Q_{total} = Q_1 + Q_2 + \cdots$ |
| Serie | Carga $Q$ | Voltaje: $\Delta V_{total} = \Delta V_1 + \Delta V_2 + \cdots$ |

### Dieléctricos

**Qué es (en simple):** un material aislante que se coloca entre las placas. Sus moléculas se alinean con el campo y lo **debilitan** dentro del material, así que el capacitor puede guardar más carga con el mismo voltaje.

**Qué calcula:** cuánto aumenta la capacitancia al introducir un material (papel, vidrio, plástico, aceite) en vez de aire o vacío.

**Ecuaciones:** $\kappa$ es la constante dieléctrica del material ($\kappa = 1$ en el vacío, $\kappa > 1$ en otros materiales).

$$C = \kappa\,C_0 = \kappa\,\varepsilon_0\,\frac{A}{d}$$

Campo dentro del dieléctrico:

$$E = \frac{E_0}{\kappa}$$

**Idea útil:** además de aumentar la capacitancia, el dieléctrico permite usar voltajes más altos sin que salte una chispa entre las placas.