execute unless score #activo rv.v matches 1 run return run tellraw @s {"text":"Primero inicia una partida con /function ruleta:empezar","color":"red"}
execute if score #anim rv.v matches 1.. run return run tellraw @s {"text":"Espera a que termine la animación","color":"red"}
tag @e[type=armor_stand,tag=rv.bot,limit=1,sort=random] add rv.queda
kill @e[type=armor_stand,tag=rv.bot,tag=!rv.queda]
tag @e remove rv.queda
tag @e remove rv.turno
clear @a minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"pistola"}]
tag @s add rv.turno
data modify storage ruleta:juego cargador prepend value {a:1b}
bossbar set ruleta:turno name {"text":"Duelo final"}
tellraw @a {"text":"[Ruleta] Duelo final: dispárale al bot","color":"gold"}
