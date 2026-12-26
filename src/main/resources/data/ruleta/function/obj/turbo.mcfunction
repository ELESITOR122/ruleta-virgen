execute if score #turbo rv.v matches 1 run return run title @s actionbar {"text": "La presión ya está al máximo", "color": "red"}
item replace entity @s weapon.mainhand with minecraft:air
function ruleta:anim/usar_turbo
scoreboard players set #turbo rv.v 1
playsound minecraft:block.piston.extend master @a ~ ~ ~
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " bombea la pistola: el siguiente chorro vale 2.", "color": "red"}]
