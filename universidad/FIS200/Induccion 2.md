---
id: '"Induccion 2"'
aliases:
tags:
date: "Dec 08 2026"
---

## 26. Autoinductancia e inductores

**Qué es (en simple):** un inductor (bobina) es un cable enrollado que se resiste a que su corriente **cambie**. Si intentas aumentar la corriente, la bobina genera un voltaje que se opone, y si intentas bajarla, genera un voltaje que la mantiene. Es como la inercia en la mecánica: un objeto pesado cuesta ponerlo en movimiento y cuesta frenarlo. La corriente por una bobina no puede saltar de golpe.

**Qué nos permite calcular:**
- El voltaje que aparece en una bobina cuando su corriente cambia.
- La inductancia $L$ de una bobina a partir de su forma.

**Por qué es importante:** los inductores se usan para filtrar señales, almacenar energía, suavizar la corriente en fuentes de poder y en circuitos de radio. También explica la chispa que salta al desconectar un aparato con motor o bobina: al cortar la corriente de golpe, se induce un voltaje muy alto.

**Cómo se aplica a un objeto:** en un solenoide, la inductancia aumenta con más vueltas, más área y un núcleo de hierro. Por eso las bobinas de los transformadores y motores llevan núcleo de hierro.

**Ecuaciones:**

Voltaje en la bobina (fem autoinducida):

$$\varepsilon_L = -L\,\frac{dI}{dt}$$

Definición de inductancia (bobina de $N$ vueltas, flujo $\Phi_B$ por vuelta):

$$L = \frac{N\,\Phi_B}{I}$$

Solenoide largo (longitud $\ell$, área $A$, $N$ vueltas, $n = N/\ell$):

$$L = \frac{\mu_0\,N^2\,A}{\ell} = \mu_0\,n^2\,A\,\ell$$

**Unidades:** $1\ \text{H} = 1\ \text{V·s/A}$ (henrio).

**Idea útil:** la inductancia depende solo de la geometría de la bobina (y del núcleo), no de la corriente.

---

## 27. Energía magnética

**Qué es (en simple):** para establecer una corriente en una bobina hay que hacer trabajo contra el voltaje que ella se opone. Esa energía no se pierde: queda almacenada en el campo magnético dentro de la bobina, igual que un capacitor guarda energía en su campo eléctrico.

**Qué nos permite calcular:** la energía almacenada en una bobina o en una región con campo magnético.

**Ecuaciones:**

Energía almacenada en un inductor:

$$U = \tfrac{1}{2}\,L\,I^2$$

Densidad de energía del campo magnético (energía por unidad de volumen):

$$u_B = \frac{B^2}{2\mu_0}$$

Comparación con el campo eléctrico:

| | Campo eléctrico | Campo magnético |
|---|---|---|
| Componente | Capacitor | Inductor |
| Energía | $U = \tfrac{1}{2}\,C\,(\Delta V)^2$ | $U = \tfrac{1}{2}\,L\,I^2$ |
| Densidad de energía | $u_E = \tfrac{1}{2}\,\varepsilon_0\,E^2$ | $u_B = \dfrac{B^2}{2\mu_0}$ |

---

## 28. Circuitos RL

**Qué es (en simple):** un circuito con una resistencia y una bobina en serie. Es el equivalente del circuito RC, pero con la **corriente** en vez del voltaje: al cerrar el interruptor, la bobina frena el aumento de la corriente y esta sube poco a poco hasta su valor final.

**Qué nos permite calcular:** cuánto tarda la corriente en establecerse o en caer, y su valor en cualquier instante.

**Por qué es importante:** explica cómo se comportan motores, relés y electroimanes al encenderse y apagarse, y se usa en filtros y circuitos de protección.

**Cómo se aplica a un objeto:** un electroimán no alcanza su máxima fuerza al instante: la corriente tarda unos cuantos $\tau$ en subir. Si $L$ es mayor, tarda más.

**Qué pasa en cada momento:**
- **Al cerrar el interruptor ($t = 0$):** la bobina se comporta como un circuito **abierto** (no deja pasar corriente de golpe).
- **Después de mucho tiempo:** la bobina se comporta como un **cable** (solo queda la resistencia).

(Es lo contrario del capacitor en un circuito RC.)

**Ecuaciones:**

Constante de tiempo:

$$\tau = \frac{L}{R}$$

**Crecimiento de la corriente** (al conectar la batería $\varepsilon$):

$$I(t) = \frac{\varepsilon}{R}\left(1 - e^{-t/\tau}\right)$$

Voltajes en cada elemento:

$$\Delta V_R = \varepsilon\left(1 - e^{-t/\tau}\right) \qquad\qquad \Delta V_L = \varepsilon\,e^{-t/\tau}$$

**Decaimiento de la corriente** (al quitar la batería, con corriente inicial $I_0$):

$$I(t) = I_0\,e^{-t/\tau}$$

Tiempo para llegar a cierta fracción $f$ del valor inicial (en el decaimiento):

$$t = -\tau\,\ln f$$

| Tiempo | En el crecimiento (corriente respecto del valor final) |
|---|---|
| $t = \tau$ | $63.2\,\%$ |
| $t = 3\tau$ | $95.0\,\%$ |
| $t = 5\tau$ | $99.3\,\%$ |

**Idea útil:** la forma de las ecuaciones es la misma que en el circuito RC, solo cambia la constante de tiempo ($\tau = L/R$ en vez de $\tau = RC$).

---

## 29. Inductancia mutua y transformadores

**Qué es (en simple):**
- **Inductancia mutua:** si una bobina está cerca de otra, la corriente variable de la primera crea un flujo que atraviesa la segunda e induce un voltaje en ella, sin que se toquen.
- **Transformador:** dos bobinas enrolladas sobre un mismo núcleo de hierro. Sirve para **subir o bajar el voltaje** de la corriente alterna.

**Qué nos permite calcular:** el voltaje y la corriente en la bobina secundaria a partir de las de la primaria, según el número de vueltas.

**Por qué es importante:**
- La electricidad se transporta a **alto voltaje** (menos corriente, menos pérdida de calor en los cables) y luego se baja a 120 V o 220 V para las casas.
- Los cargadores de teléfono y los cargadores inalámbricos usan transformadores o inducción mutua.

**Cómo se aplica a un objeto:** un cargador convierte 120 V en un voltaje mucho menor con un transformador reductor (menos vueltas en el secundario).

**Ecuaciones:**

Inductancia mutua (la bobina 2 recibe el flujo de la bobina 1):

$$M = \frac{N_2\,\Phi_{21}}{I_1}$$

$$\varepsilon_2 = -M\,\frac{dI_1}{dt}$$

**Transformador ideal** (sin pérdidas), con $N_1$ vueltas en el primario y $N_2$ en el secundario:

$$\frac{V_2}{V_1} = \frac{N_2}{N_1}$$

La potencia se conserva:

$$V_1\,I_1 = V_2\,I_2 \qquad\Rightarrow\qquad \frac{I_2}{I_1} = \frac{N_1}{N_2}$$

| Tipo | Relación de vueltas | Voltaje | Corriente |
|---|---|---|---|
| Elevador | $N_2 > N_1$ | Sube | Baja |
| Reductor | $N_2 < N_1$ | Baja | Sube |

**Idea útil:** el transformador no crea energía: si el voltaje sube, la corriente baja en la misma proporción. Solo funciona con corriente **que cambia** (alterna), porque necesita un flujo variable.