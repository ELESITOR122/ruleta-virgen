execute unless score #anim rv.v matches 0 run return 0
function ruleta:mirar
rvfx @a[tag=rv.blanco] zoom
effect give @a[tag=rv.blanco] minecraft:darkness 2 0 true
execute as @e[tag=rv.blanco] at @s run playsound minecraft:entity.warden.heartbeat master @s ~ ~ ~ 1 1
tag @e remove rv.blanco
