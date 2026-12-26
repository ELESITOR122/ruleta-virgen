execute at @e[tag=rv.tirador,limit=1] anchored eyes positioned ^-0.15 ^-0.2 ^0.9 run fill ~ ~ ~ ~ ~ ~ minecraft:light[level=15] replace minecraft:air
execute at @e[tag=rv.tirador,limit=1] anchored eyes positioned ^-0.15 ^-0.2 ^0.9 run particle minecraft:flash ~ ~ ~ 0 0 0 0 1 force
execute at @e[tag=rv.tirador,limit=1] anchored eyes positioned ^-0.15 ^-0.2 ^0.9 run particle minecraft:end_rod ~ ~ ~ 0.05 0.05 0.05 0.12 18 force
execute at @e[tag=rv.blanco,limit=1] run fill ~ ~2 ~ ~ ~2 ~ minecraft:light[level=12] replace minecraft:air
