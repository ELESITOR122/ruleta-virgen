scoreboard players add #son rv.v 1
scoreboard players add #lat rv.v 1
execute if score #son rv.v matches 300.. at @e[type=marker,tag=rv.centro] run playsound minecraft:ambient.cave ambient @a ~ ~3 ~ 0.6 0.6
execute if score #son rv.v matches 300.. run scoreboard players set #son rv.v 0
execute if score #lat rv.v matches 24.. as @e[tag=rv.turno,scores={rv.vidas=1}] at @s run playsound minecraft:entity.warden.heartbeat master @s ~ ~ ~ 1 1
execute if score #lat rv.v matches 24.. run scoreboard players set #lat rv.v 0
