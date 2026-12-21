[![progress-banner](https://backend.codecrafters.io/progress/redis/8e97d63e-380f-4527-86fb-5e5c271b05e3)](https://app.codecrafters.io/users/tangkenyi2001?r=2qF)

# Redis in Java

A small Redis server written from scratch in Java. It speaks the Redis
serialization protocol (RESP), so you can talk to it with the standard
`redis-cli`. It is my solution to the
["Build Your Own Redis"](https://codecrafters.io/challenges/redis) challenge on
CodeCrafters.

## Features

- TCP server on port **6379**, the default Redis port
- Several clients at once, each on its own thread
- RESP parsing of incoming command arrays
- In-memory key-value store backed by `ConcurrentHashMap`
- Keys can expire after a set time (`EX` in seconds, `PX` in milliseconds)

### Supported commands

| Command | Example | Reply |
|---|---|---|
| `PING` | `PING` | `+PONG` |
| `ECHO` | `ECHO hello` | `$5\r\nhello` |
| `SET` | `SET fruit apple` | `+OK` |
| `SET` with expiry | `SET fruit apple PX 100` / `EX 10` | `+OK` |
| `GET` | `GET fruit` | the value, or `$-1` (null) if the key is missing or expired |

## Getting started

### Requirements

- JDK 25
- Maven

### Run the server

```sh
./your_program.sh
```

The script builds the project with Maven and starts the server on
`localhost:6379`.

### Try it out

In another terminal:

```sh
redis-cli PING                    # PONG
redis-cli SET fruit apple PX 5000 # OK
redis-cli GET fruit               # "apple"
sleep 5
redis-cli GET fruit               # (nil)
```

> Command names are case-sensitive for now, so type them in uppercase.

## How it works

A request moves through the server like this:

```
socket ─▶ RESPParser ─▶ CommandHandler ─▶ RedisFunction ─▶ ResponseParser ─▶ RESPEncoder ─▶ socket
```

1. **`server.Server`** accepts connections and starts one thread per client.
2. **`parsers.RESPParser`** reads a RESP array such as
   `*2\r\n$4\r\nECHO\r\n$3\r\nhey\r\n` into a list: `[ECHO, hey]`.
3. **`commands.CommandHandler`** looks up the command name and calls the
   matching **`RedisFunction`** (`PingFunction`, `EchoFunction`, `SetFunction`,
   `GetFunction`).
4. Each function puts its result into a list. The first item names the RESP
   reply type (`SIMPLE`, `BULK STRING`, `ARRAY`) and the rest is the data.
5. **`responses.ResponseParser`** picks the right **`RESPEncoder`** for that
   type. The encoder turns the result into RESP text, which
   **`ResponseHandler`** writes back to the socket.

The data itself lives in **`cache.Cache`**, a thread-safe singleton. It keeps
values in one map and expiry times in another. Expired keys are removed lazily:
the first `GET` after a key's expiry time deletes it.

### Project layout

```
src/main/java/
├── Main.java                 # entry point
├── server/Server.java        # socket listener, thread per client
├── parsers/RESPParser.java   # RESP request parsing
├── commands/
│   ├── CommandHandler.java   # command name → function
│   └── functions/            # PING, ECHO, SET, GET
├── cache/Cache.java          # in-memory store with expiry
├── encoders/                 # RESP reply encoders
└── responses/                # pick encoder, write reply
```

### Adding a command

1. Create a class in `commands/functions/` that implements `RedisFunction`.
2. Register it in the `functions` map in `CommandHandler`.

## Testing

Run the CodeCrafters test suite against your code:

```sh
codecrafters submit
```
