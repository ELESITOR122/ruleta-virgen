execute unless score #anim rv.v matches 0 run return 0
function ruleta:mirar
rvfx @e[tag=rv.blanco] shake
effect give @a[tag=rv.blanco] minecraft:darkness 2 0 true
execute as @e[tag=rv.blanco] at @s run playsound minecraft:entity.goat.screaming.ambient master @s ~ ~ ~ 0.6 1
tag @e remove rv.blanco
