---
id: '"Materiales magnéticos"'
aliases:
tags:
date: "Dec 09 2026"
---
## 39. Materiales magnéticos

**Qué es (en simple):** cada átomo se comporta como un imán diminuto por el movimiento de sus electrones. Según cómo respondan esos imanes diminutos a un campo magnético externo, los materiales se clasifican en tres grupos. Lo que importa para los cálculos es cuánto **refuerzan o debilitan** el campo.

**Qué nos permite calcular:** cuánto aumenta el campo dentro de una bobina al poner un núcleo de cierto material.

**Por qué es importante:** explica por qué los electroimanes, transformadores y motores llevan núcleos de hierro, y por qué otros materiales casi no reaccionan a un imán.

**Cómo se aplica a un objeto:** un solenoide con núcleo de hierro produce un campo cientos o miles de veces mayor que el mismo solenoide con aire.

**Tipos de materiales:**

| Tipo | Respuesta | Ejemplos |
|---|---|---|
| Diamagnético | Se opone débilmente al campo (es repelido levemente) | Cobre, agua, oro, grafito |
| Paramagnético | Se alinea débilmente con el campo (es atraído levemente) | Aluminio, platino, oxígeno |
| Ferromagnético | Se alinea **muy fuertemente**; puede quedar imantado | Hierro, níquel, cobalto |

**Ecuaciones:**

Magnetización (momento magnético por unidad de volumen):

$$\vec{M} = \frac{\sum \vec{\mu}}{V}$$

Campo total dentro del material (con $\vec{H}$ el campo creado por las corrientes libres):

$$\vec{B} = \mu_0\left(\vec{H} + \vec{M}\right)$$

Susceptibilidad magnética y permeabilidad del material:

$$\vec{M} = \chi_m\,\vec{H} \qquad\qquad \mu = \mu_0\left(1 + \chi_m\right) = \kappa_m\,\mu_0$$

Campo dentro de un material que llena una bobina (con $B_0$ el campo en el vacío):

$$B = \kappa_m\,B_0$$

Solenoide con núcleo de material:

$$B = \mu\,n\,I = \kappa_m\,\mu_0\,n\,I$$

| Tipo | Valor de $\kappa_m$ |
|---|---|
| Diamagnético | Un poco menor que 1 ($\chi_m < 0$, muy pequeña) |
| Paramagnético | Un poco mayor que 1 ($\chi_m > 0$, pequeña) |
| Ferromagnético | Mucho mayor que 1 (cientos a miles) |

**Ley de Curie** (paramagnéticos: la agitación térmica desordena los imanes diminutos, así que el efecto baja con la temperatura):

$$M = C\,\frac{B}{T}$$

### Ferromagnetismo

- Los átomos se agrupan en regiones llamadas **dominios**, donde todos los imanes diminutos apuntan igual. Un campo externo alinea los dominios y el material queda fuertemente imantado.
- **Histéresis:** al quitar el campo, el material **conserva** parte de su imantación (magnetismo remanente). Para desimantarlo hay que aplicar un campo en sentido contrario. Por eso la imantación depende de la "historia" del material.
- **Material duro** (acero, imanes permanentes): se imanta con dificultad y conserva la imantación.
- **Material blando** (hierro dulce, usado en transformadores): se imanta y desimanta fácilmente.
- **Temperatura de Curie:** por encima de cierta temperatura, el material pierde su ferromagnetismo y se comporta como paramagnético (para el hierro, aproximadamente $770\,^\circ\text{C}$).