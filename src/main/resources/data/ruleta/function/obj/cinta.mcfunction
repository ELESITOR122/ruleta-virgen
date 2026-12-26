function ruleta:mirar
execute unless entity @e[tag=rv.blanco,tag=!rv.esposado] run return run title @s actionbar {"text": "Apunta a alguien que no tenga cinta", "color": "red"}
item replace entity @s weapon.mainhand with minecraft:air
function ruleta:anim/usar_cinta
tag @e[tag=rv.blanco] add rv.esposado
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@e[tag=rv.blanco]", "color": "gold"}, {"text": " quedó pegado con cinta: pierde su próximo turno.", "color": "white"}]
tag @e remove rv.blanco
