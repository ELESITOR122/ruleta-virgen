scoreboard players set #anim rv.v 0
stopsound @a player ruleta:latidos
kill @e[type=item_display,tag=rv.pistolafx]
scoreboard players set #turbo rv.v 0
scoreboard players set #sigue rv.v 0
execute if score #propio rv.v matches 1 if score #bala rv.v matches 0 run scoreboard players set #sigue rv.v 1
tag @e remove rv.blanco
tag @e remove rv.tirador
execute as @e[tag=rv.vivo,scores={rv.vidas=..0}] at @s run function ruleta:eliminar
execute store result score #vivos rv.v if entity @e[tag=rv.vivo]
execute if score #vivos rv.v matches ..1 run return run function ruleta:fin
execute unless data storage ruleta:juego cargador[0] run function ruleta:recargar
execute if score #sigue rv.v matches 1 run return run tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"text": "Era aire: conserva el turno.", "color": "gray"}]
function ruleta:siguiente
