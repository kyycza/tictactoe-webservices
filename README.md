# Tic Tac Toe Web Service

A REST web service that saves every move of a Tic Tac Toe game to flat files and returns a
player's game history, for the Tic Tac Toe web application.

Built with Java 8 and Java EE 8 (JAX-RS, CDI, Bean Validation, JSON-B), and runs on **Payara Server 5**.

- Base URL: `http://localhost:8080/tictactoe-ws/api`
- Base package: `com.svi`

---

## 1. Setup

### Requirements

| Tool | Version |
|---|---|
| JDK | 8, the **same JDK that Payara runs on** (see the note below) |
| Maven | 3.x (or the Maven built into IntelliJ IDEA) |
| Payara Server | 5 (tested on 5.2022.3) |
| Postman | any recent version, to run the tests |

> **Build with the same JDK as Payara.** A WAR compiled with JDK 21 or newer fails to deploy on an
> older JDK with `MalformedParametersException: Invalid parameter name ""`. In IntelliJ, set
> **Project Structure → Project → SDK** and **Settings → Build Tools → Maven → Runner → JRE** to the
> JDK that `java -version` shows.

### Get the code

```powershell
git clone https://github.com/kyycza/tictactoe-webservices.git
cd tictactoe-webservices
```

### Build

```powershell
mvn clean package
```

Or, in IntelliJ, open the **Maven** panel → **Lifecycle** → **clean**, then **package**.
The result is `target\tictactoe-ws.war`.

---

## 2. Deployment (Payara Server 5)

Run these from Payara's `bin` folder (for example `...\payara5\bin`):

```powershell
.\asadmin start-domain
.\asadmin deploy --force=true "C:\full\path\to\tictactoe-webservices\target\tictactoe-ws.war"
```

- `--force=true` replaces an already deployed version, so use the same command to redeploy.
- Alternatively, open the Admin Console at `http://localhost:4848` → **Applications** → **Deploy**.

Check that it runs: open `http://localhost:8080/tictactoe-ws/api/v1/health`

```json
{ "msg": "Service is running.", "status": "UP" }
```

To undeploy or stop:

```powershell
.\asadmin undeploy tictactoe-ws
.\asadmin stop-domain
```

---

## 3. Configuration (`../../tictactoe-ws-instructor-fixes/final-project/src/main/webapp/WEB-INF/web.xml`)

Environment-specific settings are context params, not code. `ContextInitializer` reads them when
the application starts. To change them, edit `web.xml`, rebuild and redeploy.

| Context param | Default | Meaning |
|---|---|---|
| `game.history.path` | `records` | Folder of the `.txt` records. A **name** (`records`) is placed inside Payara's domain folder: `payara5\glassfish\domains\domain1\records`. A **full path** (`C:\game-records`) is used as is. |
| `cors.allowed.origins` | `http://localhost:5500,http://127.0.0.1:5500,http://localhost:8080` | Frontend addresses allowed to call the service from a browser, separated by commas. Other origins get no CORS headers. |

At startup, Payara's log (`domains\domain1\logs\server.log`) shows the values in use:

```
TicTacToe records folder: ...\domains\domain1\records
TicTacToe allowed origins: [http://localhost:5500, http://127.0.0.1:5500, http://localhost:8080]
```

### Records

| File | Content |
|---|---|
| `<gameid>.txt` | one move per line: `gameid,playerid,playerName,symbol,location,datesave` |
| `<playerid>.txt` | one game ID per line (each game once) |

If the folder or a file is deleted while the service runs, reads return 404 and the next save
creates the folder again.

---

## 4. API

All requests and responses are JSON. Every response has a `msg`.
400 and 404 responses can also have `details`, which lists exactly what was wrong.
500 responses only have the `msg`; the technical cause is written to Payara's `server.log`.

| Method | Path | Purpose |
|---|---|---|
| POST | `/v1/games/save` | Save one move of a game |
| GET | `/v1/games/{gameid}` | Return the moves of a game, oldest first |
| GET | `/v1/players/{playerid}/games` | List all games of a player |
| GET | `/v1/games` | List all saved games |
| GET | `/v1/players` | List all players found in the records |
| GET | `/v1/health` | Check that the service is running |

### POST /v1/games/save

Request (`Content-Type: application/json`):

```json
{
  "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55",
  "playerid": "5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90",
  "playerName": "Kyle",
  "symbol": "X",
  "location": 4,
  "datesave": "2021-11-11 01:00:00"
}
```

| Field | Rule |
|---|---|
| `gameid`, `playerid` | UUID |
| `playerName` | 1–12 characters, no commas |
| `symbol` | `X` or `O` |
| `location` | 0–8 (cell number, left to right, top to bottom) |
| `datesave` | `yyyy-MM-dd HH:mm:ss`, a real date |

A move is also rejected when the cell is taken, the same symbol moves twice in a row, a player
switches symbol, another player already has that symbol, or the game is already finished.

Game files and player files share the `records` folder, so an ID can't be both: `gameid` and
`playerid` must differ, a `gameid` can't be an existing player's ID, and a `playerid` can't be an
existing game's ID.

| Code | `msg` | When |
|---|---|---|
| 200 | Record saved. | The move was saved |
| 400 | Record could not be saved. | A field is missing or invalid, the body is not valid JSON, or the move breaks a rule |
| 415 | Unsupported media type. | The body is not sent as `application/json` |
| 500 | The server ran into an unexpected exception. | A file could not be written |

### GET /v1/games/{gameid}

```json
{
  "list": [
    {
      "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55",
      "playerid": "5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90",
      "playerName": "Kyle",
      "symbol": "X",
      "location": 4,
      "datesave": "2021-11-11 01:00:00"
    }
  ],
  "msg": "Records found."
}
```

### GET /v1/players/{playerid}/games

```json
{ "list": [ { "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55" } ], "msg": "Records found." }
```

Both GET endpoints answer:

| Code | `msg` | When |
|---|---|---|
| 200 | Records found. | |
| 400 | Invalid request. | The ID in the address is not a UUID |
| 404 | Record not found. | The `.txt` file doesn't exist |
| 500 | The server ran into an unexpected exception. | A file could not be read |

### GET /v1/games

```json
{ "list": [ { "gameid": "e35f5f93-51f7-4854-af72-fccc6f13bb55" } ], "msg": "Records found." }
```

Lists the IDs of all game files. Game files and player files are both `<uuid>.txt`; a game file
is recognized by its lines, which have commas.

### GET /v1/players

```json
{
  "list": [
    { "playerid": "5a1c2f0e-8b7d-4c3a-9e6f-2d4b8a7c1e90", "playerName": "Kyle" }
  ],
  "msg": "Records found."
}
```

Lists every player found in the game files, with the name they last played under. The most recently
active player comes first.

Both list endpoints answer:

| Code | `msg` | When |
|---|---|---|
| 200 | Records found. | |
| 404 | Record not found. | No games (or players) are saved yet |
| 500 | The server ran into an unexpected exception. | A file could not be read |

### Any endpoint

| Code | `msg` | When |
|---|---|---|
| 404 | Path not found. | The address doesn't exist |
| 405 | Method not allowed. | The address exists but not with that method (for example `PUT /v1/games/save`) |

---

## 5. Postman

1. **Import** `postman` (Postman Collection v2.1).
2. Deploy the service, then **Run collection**.

The collection covers all endpoints and error scenarios (29 requests). Each one tests its
status code and `msg`. A new `gameid` is generated on every run, so it can be run repeatedly.
The base URL is the collection variable `baseUrl`.

---

## 6. Project structure

```
tictactoe-webservices/
  pom.xml
  postman/tictactoe-ws.postman_collection.json
  src/main/webapp/WEB-INF/web.xml      context params: records folder, allowed CORS origins
  src/main/java/com/svi/
    Main.java                          @ApplicationPath("/api")
    config/                            ContextInitializer (reads web.xml at startup), AppConfig,
                                       CorsFilter (allows only the configured origins)
    controller/                        GameController, PlayerController, HealthController:
                                       request binding, validation, calling the service
    service/ + impl/                   business logic: move rules, sorting
    repository/ + impl/                FileStorage, GameRepository, PlayerRepository: the .txt files
    dto/request/                       SaveMoveRequest with its validation rules
    dto/response/                      ApiResponse, MessageResponse, ErrorResponse, MoveResponse,
                                       GameResponse, PlayerResponse, HealthResponse
    model/                             Move
    enums/                             Symbol (X, O), HealthStatus (UP, DOWN)
    constant/                          AppConstants, ContextKeys, ResponseMessages, ErrorMessages
    exceptions/                        RecordNotFoundException, InvalidMoveException, StorageException
    mapper/                            one ExceptionMapper per exception, GlobalExceptionMapper,
                                       ErrorResponseBuilder, MoveConverter (request -> model -> response)
    utils/                             DateUtils, MoveLineParser, GameRules, ValidationUtils
```

### Request flow

`Controller` (binds and validates the request) → `Service` (applies the game rules) →
`Repository` (reads and writes the `.txt` files). When something goes wrong, the service or
repository throws an exception and a class in `mapper/` turns it into the right status code and `msg`.
