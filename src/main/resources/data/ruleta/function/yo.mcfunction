tag @e remove rv.blanco
tag @s add rv.blanco
scoreboard players set #propio rv.v 1
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " se apunta a sí mismo...", "color": "white"}]
execute as @a at @s run playsound ruleta:latidos player @s ~ ~ ~ 1
function ruleta:chorro
