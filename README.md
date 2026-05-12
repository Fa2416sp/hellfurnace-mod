# Hell Furnace Mod (Fabric 1.21.1)

A functional Minecraft mod that adds the **Hell Furnace** — a specialized furnace that runs on nether heat instead of traditional fuel.

## Features
- **Hell Furnace Block**: A new block that smelts items without needing coal or wood.
- **Unique Ignition Mechanic**: The furnace must be lit using **Flint and Steel** or a **Fire Charge**.
- **Efficiency**: Smelts items at standard speed as long as it's lit.
- **Custom GUI**: Simplified interface with only Input and Output slots.

## Crafting Recipe
The Hell Furnace can be crafted using the following pattern in a 3x3 crafting table:
- **Top Row**: Stone, Stone, Stone
- **Middle Row**: Stone, (Empty), Stone
- **Bottom Row**: Stone, Netherrack, Stone

## Usage
1. Place the Hell Furnace block.
2. Right-click the block with **Flint and Steel** (consumes durability) or a **Fire Charge** (consumes item) to light it.
3. Open the GUI and place items in the top slot.
4. The furnace will process items automatically as long as the `LIT` state is active.

## Installation
- Requires **Fabric Loader** and **Fabric API** for Minecraft 1.21.1.
- Download the latest JAR from the releases section and place it in your `mods` folder.

## Development
This mod is built using the Fabric development environment.
- Build the project: `./gradlew build`
- Run the client for testing: `./gradlew runClient`

---
*Created by Alex*
