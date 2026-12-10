---
id: '"Ondas electromagnéticas"'
aliases:
tags:
date: "Dec 09 2026"
---
## Ondas electromagnéticas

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