scoreboard players set #activo rv.v 0
scoreboard players set #anim rv.v 0
kill @e[tag=rv.asiento]
kill @e[tag=rv.fx]
tag @e remove rv.tirador
tag @a remove rv.sentado
clear @a minecraft:carrot_on_a_stick[minecraft:custom_data~{rv_any:1b}]
tag @e remove rv.vivo
tag @e remove rv.turno
tag @e remove rv.esposado
tag @e remove rv.blanco
tag @a remove rv.yo
scoreboard players reset * rv.vidas
scoreboard players reset @a rv.id
data remove storage ruleta:juego cargador
bossbar set ruleta:turno visible false
kill @e[tag=rv.gesto]
effect clear @a minecraft:darkness
effect clear @a minecraft:nausea
effect clear @a minecraft:blindness
effect clear @a minecraft:slowness
effect clear @a minecraft:speed
effect clear @a minecraft:saturation
effect clear @a minecraft:resistance
execute at @e[type=marker,tag=rv.centro,limit=1] run setblock ~ ~2 ~ minecraft:lantern[hanging=true]
kill @e[type=armor_stand,tag=rv.bot]
scoreboard players set #bt rv.v 0
scoreboard players set #pausa rv.v 0
scoreboard players set #musica rv.v 0
stopsound @a record ruleta:fondo
stopsound @a player ruleta:latidos
rvcine off
function ruleta:luz/apagar
