execute unless entity @a[tag=!rv.vivo] run return 0
execute if score #n rv.v matches 6.. run return 0
scoreboard players add #n rv.v 1
tag @r[tag=!rv.vivo] add rv.nuevo
scoreboard players operation @a[tag=rv.nuevo] rv.id = #n rv.v
tag @a[tag=rv.nuevo] add rv.vivo
tag @a remove rv.nuevo
function ruleta:apuntar
