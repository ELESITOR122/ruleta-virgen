execute unless entity @e[type=marker,tag=rv.centro] run return run tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"text": "Primero crea la sala con /function ruleta:mapa", "color": "red"}]
execute store result score #total rv.v if entity @a
function ruleta:limpiar
scoreboard players set #n rv.v 0
function ruleta:apuntar
execute if score #total rv.v matches 1 at @e[type=marker,tag=rv.centro,limit=1] run function ruleta:bot/crear
execute at @e[type=marker,tag=rv.centro,limit=1] run function ruleta:sentar
team join rv @e[tag=rv.vivo]
gamemode adventure @a[tag=rv.vivo]
scoreboard players set @e[tag=rv.vivo] rv.vidas 3
scoreboard objectives setdisplay sidebar rv.vidas
scoreboard players set #activo rv.v 1
scoreboard players set #turbo rv.v 0
title @a times 10 40 10
title @a subtitle {"text":"Juega en primera persona (F5)","color":"gray"}
title @a title {"text":"RULETA VIRGEN","color":"dark_red","bold":true}
playsound minecraft:ambient.cave master @a ~ ~ ~ 1 0.7
function ruleta:recargar
execute store result score #turno rv.v run random value 0..5
function ruleta:siguiente
