data modify storage ruleta:juego cargador set value []
execute store result score #quedan rv.v run random value 2..8
scoreboard players operation #max rv.v = #quedan rv.v
scoreboard players remove #max rv.v 1
execute store result storage ruleta:juego tmp.max int 1 run scoreboard players get #max rv.v
scoreboard players set #agua rv.v 1
execute if score #max rv.v matches 2.. run function ruleta:cuantas with storage ruleta:juego tmp
scoreboard players operation #aire rv.v = #quedan rv.v
scoreboard players operation #aire rv.v -= #agua rv.v
tellraw @a ["",{"text":"[Ruleta] ","color":"dark_red"},{"text":"Cargando: "},{"score":{"name":"#agua","objective":"rv.v"},"color":"aqua"},{"text":" de agua","color":"aqua"},{"text":" y "},{"score":{"name":"#aire","objective":"rv.v"},"color":"gray"},{"text":" de aire. Orden secreto...","color":"gray"}]
scoreboard players operation #total_c rv.v = #quedan rv.v
function ruleta:carga/mostrar
function ruleta:mezclar
execute as @a at @s run playsound minecraft:item.bucket.fill master @s
execute as @e[tag=rv.vivo] run function ruleta:dar_objeto
execute as @e[tag=rv.vivo] run function ruleta:dar_objeto
