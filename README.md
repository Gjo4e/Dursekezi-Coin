# Dursekezi Coin (Minecraft/Spigot plugin)

A lightweight currency plugin with:

- `/bal` — show your Dursekezi Coin balance
- `/baltop` — show top 10 balances
- `/exchange` — trade **64 diamonds** for **1 Dursekezi Coin** item (enchanted sunflower). Right‑click the coin to deposit **+1** into your balance.

Balances are stored in `plugins/DursekeziCoin/balances.yml`.

## Requirements
- Java 17+
- Maven 3.8+
- A Spigot/Paper server (tested against Spigot API 1.20.1)

## Build
```bash
mvn -q -e -DskipTests package
```
The plugin JAR will be at:
```
target/dursekezicoin-1.0.0.jar
```

## Install
1. Drop the JAR into your server's `plugins/` folder.
2. Start or restart the server.

## Notes
- One coin item equals one balance unit.
- The coin item is a **Sunflower** with a custom tag; players can’t fake it with an anvil.
- Permissions:
  - `dursekezicoin.bal` (default: true)
  - `dursekezicoin.baltop` (default: true)
  - `dursekezicoin.exchange` (default: true)
