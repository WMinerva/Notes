---
id: '"Leyes de Maxwell"'
aliases:
tags:
date: "Dec 08 2026"
---

# Ecuaciones de Maxwell y ondas electromagnéticas

## 30. Corriente de desplazamiento

**Qué es (en simple):** Maxwell notó que a la ley de Ampère le faltaba algo. Cuando un capacitor se carga, entra corriente por un cable, pero **entre las placas no pasa carga**. Aun así, el campo eléctrico entre las placas cambia, y ese cambio también crea un campo magnético. Es como si ahí hubiera una "corriente" ficticia, llamada corriente de desplazamiento.

**Qué nos permite entender:** que un campo **eléctrico que cambia** produce un campo **magnético**, igual que un campo magnético que cambia produce uno eléctrico (Faraday). Esa simetría es la que hace posibles las ondas electromagnéticas.

**Ecuaciones:**

Corriente de desplazamiento:

$$I_d = \varepsilon_0\,\frac{d\Phi_E}{dt}$$

Ley de Ampère-Maxwell (Ampère corregida):

$$\oint \vec{B}\cdot d\vec{l} = \mu_0\left(I + \varepsilon_0\,\frac{d\Phi_E}{dt}\right)$$

---

## 31. Ecuaciones de Maxwell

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

## 32. Ondas electromagnéticas

**Qué es (en simple):** un campo eléctrico que cambia crea un campo magnético, y ese campo magnético que cambia crea uno eléctrico, y así sucesivamente. Ambos campos se "empujan" mutuamente y viajan por el espacio sin necesitar ningún material. Eso es una onda electromagnética (luz, ondas de radio, rayos X...).

**Características principales:**
- Se propagan en el vacío con la misma rapidez, $c$.
- Son **transversales**: $\vec{E}$ y $\vec{B}$ son perpendiculares entre sí y a la dirección de propagación.
- $\vec{E}$ y $\vec{B}$ oscilan **en fase** (llegan a su máximo al mismo tiempo).
- Transportan energía y momento.

**Qué nos permite calcular:** la rapidez de la luz, la longitud de onda o frecuencia de una señal, la potencia que recibe una superficie y la presión que ejerce la luz.

**Por qué es importante:** explica la luz, la radio, el WiFi, los hornos de microondas, los rayos X y el funcionamiento de las antenas. Maxwell predijo que la luz es una onda electromagnética al notar que su rapidez calculada coincidía con la medida.

**Cómo se aplica a un objeto:** una antena emisora hace oscilar cargas, y eso genera una onda. Una antena receptora detecta el voltaje que esa onda induce en ella.

**Ecuaciones:**

Rapidez de las ondas electromagnéticas en el vacío:

$$c = \frac{1}{\sqrt{\mu_0\,\varepsilon_0}} = 3.00\times10^{8}\ \text{m/s}$$

Relación entre los campos:

$$E = c\,B \qquad\Rightarrow\qquad \frac{E_{max}}{B_{max}} = c$$

Onda plana que viaja en la dirección $x$:

$$E = E_{max}\cos(k\,x - \omega\,t) \qquad\qquad B = B_{max}\cos(k\,x - \omega\,t)$$

Relaciones entre las cantidades de la onda:

$$c = \lambda\,f \qquad\qquad k = \frac{2\pi}{\lambda} \qquad\qquad \omega = 2\pi f \qquad\qquad c = \frac{\omega}{k}$$

En un medio con índice de refracción $n$:

$$v = \frac{c}{n}$$

### Energía y potencia de la onda

Vector de Poynting (dirección y cantidad de energía que fluye por unidad de área y de tiempo):

$$\vec{S} = \frac{1}{\mu_0}\,\vec{E}\times\vec{B}$$

Densidad de energía (los campos eléctrico y magnético aportan la **mitad** cada uno):

$$u = \varepsilon_0\,E^2 = \frac{B^2}{\mu_0}$$

Intensidad (valor promedio de la potencia por unidad de área):

$$I = S_{prom} = \frac{E_{max}\,B_{max}}{2\mu_0} = \frac{E_{max}^2}{2\mu_0\,c} = \tfrac{1}{2}\,\varepsilon_0\,c\,E_{max}^2$$

Fuente puntual que emite en todas direcciones:

$$I = \frac{P_{fuente}}{4\pi\,r^2}$$

**Idea útil:** la intensidad baja con el **cuadrado** de la distancia: al duplicar la distancia, queda un cuarto.

### Momento y presión de radiación

La luz empuja los objetos que ilumina (muy poco, pero se mide).

Momento de una cantidad de energía $U$ absorbida:

$$p = \frac{U}{c}$$

Presión de radiación:

$$P_{rad} = \frac{I}{c} \quad \text{(superficie que absorbe)} \qquad\qquad P_{rad} = \frac{2I}{c} \quad \text{(superficie que refleja)}$$

### Espectro electromagnético

Todas son la misma onda, solo cambia la frecuencia (de menor a mayor frecuencia):

| Tipo | Longitud de onda aproximada | Ejemplos de uso |
|---|---|---|
| Ondas de radio | $> 1\ \text{m}$ | Radio, TV, WiFi |
| Microondas | $1\ \text{mm}$ a $1\ \text{m}$ | Hornos, radar, celulares |
| Infrarrojo | $700\ \text{nm}$ a $1\ \text{mm}$ | Calor, controles remotos |
| Luz visible | $400$ a $700\ \text{nm}$ | Lo que vemos |
| Ultravioleta | $10$ a $400\ \text{nm}$ | Bronceado, esterilización |
| Rayos X | $0.01$ a $10\ \text{nm}$ | Radiografías |
| Rayos gamma | $< 0.01\ \text{nm}$ | Radioterapia, procesos nucleares |

Energía de un fotón (si tu curso lo incluye):

$$E = h\,f = \frac{h\,c}{\lambda} \qquad\qquad h = 6.626\times10^{-34}\ \text{J·s}$$