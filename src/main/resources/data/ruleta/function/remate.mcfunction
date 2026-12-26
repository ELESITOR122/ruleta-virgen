execute store result score #vivos rv.v if entity @e[tag=rv.vivo]
execute unless score #vivos rv.v matches 2 run return 0
execute unless score #propio rv.v matches 0 run return 0
execute unless data storage ruleta:juego cargador[0]{a:1b} run return 0
scoreboard players set @e[tag=rv.blanco] rv.vidas 1
scoreboard players set #pausa rv.v 70
rvcine finish
execute as @a at @s run playsound ruleta:finish player @s ~ ~ ~ 1

