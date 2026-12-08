---
id: '"Circuitos 2"'
aliases:
tags:
date: "Dec 08 2026"
---

## 14. Circuitos RC (carga y descarga de un capacitor)

**Qué es (en simple):** un circuito con una resistencia y un capacitor en serie. El capacitor no se llena de golpe: la resistencia frena el flujo de carga, así que se llena (o se vacía) poco a poco. Al principio entra mucha corriente y, a medida que el capacitor se llena, la corriente va disminuyendo hasta cero. Es como llenar un balde con una manguera angosta: al inicio el agua entra rápido y al final apenas gotea.

**Qué nos permite calcular:**
- Cuánto tiempo tarda un capacitor en cargarse o descargarse.
- La carga, el voltaje y la corriente en cualquier instante.
- Cuánto tarda la corriente en bajar a cierta fracción de su valor inicial.

**Por qué es importante:** es la base de todo circuito que necesita medir o controlar tiempos: temporizadores, intermitentes, filtros de señal, flash de cámaras, marcapasos y el parpadeo de las luces de emergencia.

**Cómo se aplica a un objeto:** en un temporizador, se elige $R$ y $C$ para que el capacitor alcance cierto voltaje en el tiempo deseado. Si se quiere más tiempo, se aumenta $R$ o $C$.

### Constante de tiempo

Indica qué tan lento es el proceso. Mayor $R$ o mayor $C$ → más lento.

$$\tau = R\,C$$

**Unidades:** $\tau$ se mide en segundos ($\Omega\cdot\text{F} = \text{s}$).

### Carga del capacitor (inicialmente descargado)

**Qué pasa:** al cerrar el interruptor, el capacitor descargado se comporta como un cable (pasa toda la corriente inicial). Al final, ya cargado, se comporta como un circuito abierto (no pasa corriente).

**Ecuaciones:**

Carga:

$$q(t) = C\,\varepsilon\left(1 - e^{-t/RC}\right) = Q_{max}\left(1 - e^{-t/RC}\right)$$

Voltaje en el capacitor y en la resistencia:

$$\Delta V_C(t) = \varepsilon\left(1 - e^{-t/RC}\right)$$

$$\Delta V_R(t) = \varepsilon\,e^{-t/RC}$$

Corriente:

$$I(t) = I_0\,e^{-t/RC} \qquad\text{con}\qquad I_0 = \frac{\varepsilon}{R}$$

Valores extremos:

$$Q_{max} = C\,\varepsilon \qquad\qquad I_{final} = 0$$

### Descarga del capacitor (inicialmente con carga $Q_0$)

**Qué pasa:** se quita la batería y se conecta el capacitor a la resistencia. La carga y la corriente decaen de forma exponencial.

**Ecuaciones:**

$$q(t) = Q_0\,e^{-t/RC}$$

$$\Delta V_C(t) = \Delta V_0\,e^{-t/RC}$$

$$I(t) = I_0\,e^{-t/RC} \qquad\text{con}\qquad I_0 = \frac{Q_0}{RC} = \frac{\Delta V_0}{R}$$

### Tiempo para llegar a cierta fracción

Si se pide el tiempo en el que una cantidad decae a una fracción $f$ de su valor inicial (por ejemplo, $f = 0.10$ para el $10\,\%$), se despeja de la exponencial:

$$f = e^{-t/RC} \qquad\Rightarrow\qquad t = -R\,C\,\ln f = R\,C\,\ln\!\left(\frac{1}{f}\right)$$

Tiempo para que decaiga a la mitad:

$$t_{1/2} = R\,C\,\ln 2 \approx 0.693\,\tau$$

### Valores de referencia

| Tiempo | En la carga (capacitor) | Corriente (respecto de $I_0$) |
|---|---|---|
| $t = \tau$ | $63.2\,\%$ de $Q_{max}$ | $36.8\,\%$ |
| $t = 2\tau$ | $86.5\,\%$ | $13.5\,\%$ |
| $t = 3\tau$ | $95.0\,\%$ | $5.0\,\%$ |
| $t = 5\tau$ | $99.3\,\%$ | $0.7\,\%$ |

**Regla práctica:** después de unos $5\tau$ se considera que el capacitor está completamente cargado o descargado.

### Energía en la carga

Durante la carga, la batería entrega en total $Q_{max}\,\varepsilon = C\varepsilon^2$. La mitad queda almacenada en el capacitor y la otra mitad se disipa como calor en la resistencia (sin importar cuánto valga $R$).

$$U_C = \tfrac{1}{2}\,C\,\varepsilon^2 \qquad\qquad U_R = \tfrac{1}{2}\,C\,\varepsilon^2$$

**Idea útil:** el voltaje $\varepsilon$ de la batería **no** afecta el tiempo que tarda la corriente en bajar a cierta fracción de su valor inicial, solo cambia el tamaño de $I_0$. El tiempo depende únicamente de $R$ y $C$.