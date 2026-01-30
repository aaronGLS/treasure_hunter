# Treasure Hunter (Consola)

Juego de exploracion por turnos en consola (Java) donde controlas a un personaje dentro de un mapa en cuadricula. Tu objetivo es encontrar el tesoro oculto mientras gestionas recursos (HP/MP), sobrevives trampas, usas teletransportes, lees pistas y enfrentas combates.

El proyecto incluye:
- Juego completo por consola con menus estilo "UI" (bordes, colores ANSI, secciones).
- Editor de mapas (crear y editar mapas guardados).
- Persistencia en archivos (partidas, mapas e historial de personajes).
- Reportes estadisticos a partir del historial (movimientos, victorias, derrotas, etc.).

---

## Demo rapida (que se puede hacer)

- Iniciar una partida con un mapa guardado.
- Moverte por el mapa y activar casillas especiales.
- Entrar a combate contra enemigos y mejorar estadisticas al ganar.
- Guardar y cargar partidas.
- Diseñar/editar mapas y guardarlos.
- Ver reportes basados en el historial de partidas finalizadas.

---

## Requisitos

- Java 21
- Maven (recomendado 3.8+)
- Terminal con soporte ANSI (para ver colores y bordes). En Windows: Windows Terminal suele funcionar mejor que cmd clasico.

---

## Como ejecutar

1) Compilar y empaquetar:

```bash
mvn package
```

2) Ejecutar el .jar:

```bash
java -jar target/Proyecto1.jar
```

Entrada principal:
- `src/main/java/treasure_hunter/App.java`

---

## Como se juega

### Flujo general

Desde el menu principal puedes:
- Iniciar nueva partida con un mapa guardado.
- Cargar partida.
- Ver reportes.
- Disenar mapa.
- Editar mapa.

Durante una partida, el menu de juego permite:
- Mover personaje (arriba/abajo/derecha/izquierda).
- Ver estado del personaje.
- Ver ultima pista / historial de pistas.
- Guardar / cargar partida.
- Mostrar mapa.
- Salir al menu principal.

Condiciones de fin:
- Victoria: encontrar el tesoro.
- Derrota: quedar en 0 HP.

Al finalizar una partida (victoria o derrota) el personaje se registra en el historial y alimenta los reportes.

---

## Mapa, casillas y simbolos

El mapa es una cuadricula (filas x columnas). Cada celda es una `Casilla` con un efecto.

Simbolos principales (visualizacion en consola):
- `J` : jugador
- `N` : casilla normal (sin efecto)
- `M` : muro (bloquea el paso)
- `T?` / `T!` : trampa no activada / activada (si la trampa se marca como activada)
- `P?` / `P!` : pista no leida / leida
- `E` : energia (recupera HP o MP en porcentaje)
- `E*` / `E!` : enemigo activo / enemigo derrotado
- `O` : teletransporte
- `$` : tesoro reclamado

Nota: el tesoro puede verse como una casilla normal hasta que se reclama (para no revelar su ubicacion facilmente).

---

## Casillas especiales (que hacen)

Implementadas en `src/main/java/treasure_hunter/model/entidades/casillas/`.

- Trampa (`CasillaTrampa`): resta HP o MP al pisarla.
- Pista (`CasillaPista`): genera una pista dinamica (distancia o direccion) basada en tu posicion vs tesoro. Se marca como leida.
- Energia (`CasillaEnergia`): recupera un porcentaje de HP o MP.
- Enemigos (`CasillaEnemigos`): inicia combate. En derrota puede aplicar penalizacion (HP/MP/ambos; fija o porcentual) o reubicacion.
- Teletransporte (`CasillaTeletransporte`): mueve al jugador a una posicion fija o aleatoria valida. Evita bucles de teletransporte.
- Muro (`CasillaMuro`): impide el movimiento.
- Tesoro (`CasillaTesoro`): marca victoria al reclamar.

---

## Sistema de combate

Archivo principal: `src/main/java/treasure_hunter/model/combate/Combate.java`.

El combate es por turnos (jugador vs enemigo) e incluye:
- Atacar: dano basado en el ataque del jugador.
- Defender: consume MP, aumenta defensa temporalmente y reduce dano recibido.
- Curar: consume MP, recupera HP aleatorio (rango definido en el codigo).
- Huir: solo si la casilla lo permite.

Tras una victoria se ofrece una mejora (ataque/defensa/HP maximo/MP maximo).

---

## Reportes

Menu: `src/main/java/treasure_hunter/view/menus/MenuReportes.java`.

Se generan a partir del historial de personajes (partidas terminadas) y se muestran con el mismo estilo visual del resto del sistema:
- Reporte por movimientos (ganadores ordenados por movimientos, descendente)
- Reporte por batallas ganadas (ganadores ordenados por victorias, ascendente)
- Reporte de derrotas (personajes que no encontraron el tesoro)

Los reportes muestran resumen estadistico y fichas por personaje (movimientos, combates, victorias, derrotas, huida y tasa de victoria).

Clases relevantes:
- `src/main/java/treasure_hunter/model/reportes/ReporteJuego.java`
- `src/main/java/treasure_hunter/view/pantallas/PantallaReporte.java`
- `src/main/java/treasure_hunter/controller/comandos/GenerarReporteCommand.java`

---

## Editor de mapas (crear y editar)

### Disenar mapa

Comando: `src/main/java/treasure_hunter/controller/comandos/DiseñarMapaCommand.java`

Permite:
- Definir dimensiones (3 a 20 en filas/columnas).
- Definir posicion inicial y posicion del tesoro.
- Colocar casillas especiales (trampa, pista, teletransporte, muro, energia, enemigos).
- Visualizar el mapa mientras se edita.
- Guardar el mapa con un nombre (opcionalmente sobreescribir).

### Editar mapa existente

Comando: `src/main/java/treasure_hunter/controller/comandos/EditarMapaCommand.java`

Permite:
- Cambiar tipo de casilla.
- Modificar atributos (p. ej. penalizacion, destino, tipo de pista, etc.).
- Mover casillas a otra posicion.
- Mover tesoro y posicion inicial (con reglas de seguridad).
- Guardar cambios.

---

## Guardado y persistencia

Gestor principal: `src/main/java/treasure_hunter/model/persistencia/GestorPersistencia.java`.

El juego crea y usa estos directorios (relativos a donde se ejecuta el .jar):
- `partidasGuardadas/` : archivos de partidas
- `mapasGuardados/` : archivos de mapas
- `historialPersonajes/` : historial de personajes para reportes

Que se guarda:
- Partidas: estado del personaje + estructura del mapa + configuracion de casillas.
- Mapas: estructura del mapa + configuracion de casillas.
- Historial: lista de personajes con estadisticas relevantes (para reportes).

---

## Arquitectura (alto nivel)

El proyecto esta organizado por capas, con un enfoque tipo MVC:

- `controller/` : coordina flujo y ejecuta acciones via comandos.
- `model/` : logica de juego, entidades (Personaje, Mapa, Casillas), combate, reportes y persistencia.
- `view/` : menus y pantallas en consola.

Patrones usados (segun implementacion actual):
- Singleton: `GestorJuego`, `GestorPersistencia`.
- Facade: `GestorJuego` centraliza operaciones del modelo.
- Command: acciones del usuario encapsuladas en comandos (`controller/comandos/*`).
- Factory: creacion de casillas (`model/fabrica/*`).
- Memento: representacion del estado de partida/mapa para persistencia (`model/persistencia/Memento*`).

UI de consola:
- `src/main/java/treasure_hunter/model/util/DiseñoConsola.java` define bordes, colores ANSI y helpers para menus.
- `src/main/java/treasure_hunter/model/util/VistaConsola.java` centraliza entrada/salida y validacion.

---

## Estructura de carpetas

```text
src/
  main/
    java/
      treasure_hunter/
        App.java
        controller/
        model/
        view/
  test/
    java/
      treasure_hunter/
```

---

## Tests

El proyecto incluye dependencias de JUnit 5 y Mockito en `pom.xml`.

Ejecutar tests:

```bash
mvn test
```

---

## Notas

- Si no ves colores/bordes correctamente, cambia a una terminal con mejor soporte ANSI.
- Los archivos de guardado se generan al ejecutar el juego; considera agregarlos a `.gitignore` si vas a subir el repo.