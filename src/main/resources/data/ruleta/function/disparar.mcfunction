execute if entity @s[x_rotation=60..90] run return run function ruleta:yo
function ruleta:mirar
execute unless entity @e[tag=rv.blanco] run return run title @s actionbar {"text": "Apunta a alguien, o mira al suelo para dispararte", "color": "red"}
scoreboard players set #propio rv.v 0
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " apunta a otro...", "color": "white"}]
function ruleta:chorro
