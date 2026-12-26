tag @e remove rv.blanco
tag @s add rv.blanco
scoreboard players set #propio rv.v 1
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " se apunta a sí mismo...", "color": "white"}]
function ruleta:chorro
