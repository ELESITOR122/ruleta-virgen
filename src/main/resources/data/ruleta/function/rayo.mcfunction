scoreboard players add #pasos rv.v 1
execute positioned ~-0.05 ~-0.05 ~-0.05 as @e[tag=rv.vivo,tag=!rv.yo,dx=0,dy=0,dz=0] positioned ~-0.9 ~-0.9 ~-0.9 if entity @s[dx=0,dy=0,dz=0] run tag @s add rv.blanco
execute if score #pasos rv.v matches ..60 unless entity @e[tag=rv.blanco] positioned ^ ^ ^0.2 run function ruleta:rayo
