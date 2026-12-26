bossbar set ruleta:turno players @a
bossbar set ruleta:turno visible true
bossbar set ruleta:turno name ["",{"text":"Turno de ","color":"gray"},{"selector":"@e[tag=rv.turno]","color":"gold"}]
execute store result score #len rv.v if data storage ruleta:juego cargador[]
execute if score #len rv.v matches 1 as @a at @s run playsound minecraft:block.bell.resonate master @s ~ ~ ~ 0.7 0.6
execute if score #len rv.v matches 1 run title @a actionbar {"text":"Queda UN disparo...","color":"dark_red","bold":true}
