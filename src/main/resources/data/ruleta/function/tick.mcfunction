scoreboard players remove @a[scores={rv.cd=1..}] rv.cd 1
execute as @a[scores={rv.uso=1..}] at @s run function ruleta:usar
execute if score #activo rv.v matches 1 run function ruleta:vigilar
execute if score #anim rv.v matches 1.. unless score #pausa rv.v matches 1.. run function ruleta:anim/tick
execute if score #pausa rv.v matches 1.. run scoreboard players remove #pausa rv.v 1
execute as @e[type=item_display,tag=rv.obj] run function ruleta:anim/obj
execute as @e[type=item_display,tag=rv.gesto] at @s run function ruleta:gesto/anim
execute as @e[type=item_display,tag=rv.carga] run function ruleta:carga/anim
scoreboard players add #amb rv.v 1
execute if score #amb rv.v matches 10.. at @e[type=marker,tag=rv.centro] run particle minecraft:white_ash ~ ~1.6 ~ 1.2 0.6 1.2 0 6
execute if score #amb rv.v matches 10.. run scoreboard players set #amb rv.v 0
execute if score #activo rv.v matches 1 run function ruleta:ambiente
execute if score #activo rv.v matches 1 if score #anim rv.v matches 0 as @e[type=armor_stand,tag=rv.bot,tag=rv.turno,limit=1] at @s run function ruleta:bot/pensar
execute if score #musica rv.v matches 1 run scoreboard players add #mus rv.v 1
execute if score #mus rv.v matches 3701.. run function ruleta:musica
