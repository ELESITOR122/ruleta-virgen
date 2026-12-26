execute at @s run playsound minecraft:block.dispenser.fail master @a ~ ~ ~ 1 1.3
execute at @e[tag=rv.blanco] run particle minecraft:smoke ~ ~1.6 ~ 0.1 0.1 0.1 0.01 10
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"text": "*click* Solo aire.", "color": "gray"}]
