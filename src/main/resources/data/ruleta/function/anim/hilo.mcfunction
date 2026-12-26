particle minecraft:dust{color:[0.35,0.75,1.0],scale:0.7} ~ ~ ~ 0.02 0.02 0.02 0 3 force
scoreboard players add #h rv.v 1
execute if score #h rv.v matches ..35 positioned ^ ^ ^0.2 unless entity @e[tag=rv.blanco,distance=..1.4] run function ruleta:anim/hilo
