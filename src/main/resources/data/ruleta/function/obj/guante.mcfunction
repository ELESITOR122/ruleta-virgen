function ruleta:mirar
execute unless entity @e[tag=rv.blanco] run return run title @s actionbar {"text": "Apunta a alguien", "color": "red"}
execute if entity @e[tag=rv.blanco,tag=rv.bot] run return run function ruleta:bot/robado
execute store result score #hay rv.v run clear @a[tag=rv.blanco,limit=1] minecraft:carrot_on_a_stick[minecraft:custom_data~{rv_obj:1b}] 0
execute if score #hay rv.v matches 0 run return run title @s actionbar {"text": "No tiene objetos", "color": "red"}
item replace entity @s weapon.mainhand with minecraft:air
function ruleta:anim/usar_guante
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " roba un objeto con el Guante Ladrón.", "color": "white"}]
function ruleta:robar
tag @e remove rv.blanco
