execute unless score #anim rv.v matches 0 run return 0
function ruleta:mirar
execute as @e[tag=rv.blanco] at @s run playsound minecraft:block.note_block.chime master @s ~ ~ ~ 1 1.4
tag @e remove rv.blanco
