execute unless entity @e[type=marker,tag=rv.centro] run return run tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"text": "Primero crea la sala con /function ruleta:mapa", "color": "red"}]
execute store result score #total rv.v if entity @a
function ruleta:limpiar
scoreboard players set #n rv.v 0
function ruleta:apuntar
execute if score #total rv.v matches 1 at @e[type=marker,tag=rv.centro,limit=1] run function ruleta:bot/crear
gamemode adventure @a[tag=rv.vivo]
scoreboard players set #musica rv.v 1
scoreboard players set #mus rv.v 0
execute as @a at @s run playsound ruleta:fondo record @s ~ ~ ~ 0.2
execute as @a at @s run playsound ruleta:intro player @s ~ ~ ~ 1
rvcine intro
