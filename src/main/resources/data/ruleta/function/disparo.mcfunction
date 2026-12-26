execute store result score #bala rv.v run data get storage ruleta:juego cargador[0].a
data remove storage ruleta:juego cargador[0]
execute if score #bala rv.v matches 1 if score #propio rv.v matches 0 at @e[tag=rv.tirador,limit=1] anchored eyes positioned ^-0.15 ^-0.2 ^1.1 facing entity @e[tag=rv.blanco,limit=1] eyes run function ruleta:anim/inicio_hilo
execute if score #bala rv.v matches 1 if score #propio rv.v matches 1 at @e[tag=rv.tirador,limit=1] anchored eyes positioned ^ ^-0.1 ^0.5 run particle minecraft:splash ~ ~ ~ 0.15 0.15 0.15 0.1 60 force
execute if score #bala rv.v matches 1 run function ruleta:mojado
execute if score #bala rv.v matches 1 run title @a[tag=rv.blanco] times 0 15 8
execute if score #bala rv.v matches 1 run title @a[tag=rv.blanco] subtitle {"text":"estás empapado","color":"white"}
execute if score #bala rv.v matches 1 run title @a[tag=rv.blanco] title {"text":"¡SPLASH!","color":"aqua","bold":true}
execute if score #bala rv.v matches 0 as @e[tag=rv.tirador] run function ruleta:seco
execute if score #bala rv.v matches 1 run execute as @a at @s run playsound ruleta:disparo player @s ~ ~ ~ 1
rvfx @a[tag=rv.tirador] recoil
execute if score #bala rv.v matches 1 run function ruleta:luz/destello
execute if score #bala rv.v matches 1 run rvfx @a destello
execute if score #bala rv.v matches 1 run rvfx @e[tag=rv.blanco] cegado
