scoreboard players add #vueltas rv.v 1
execute if score #vueltas rv.v matches 15.. run return 0
scoreboard players add #turno rv.v 1
execute if score #turno rv.v > #n rv.v run scoreboard players set #turno rv.v 1
execute as @e[tag=rv.vivo] if score @s rv.id = #turno rv.v run tag @s add rv.turno
execute unless entity @e[tag=rv.turno] run return run function ruleta:avanzar
execute if entity @e[tag=rv.turno,tag=rv.esposado] run return run function ruleta:saltar
give @a[tag=rv.turno] minecraft:carrot_on_a_stick[minecraft:custom_data={rv:"pistola",rv_any:1b},minecraft:custom_model_data=7101,minecraft:custom_name='{"text":"Pistola de Agua","italic":false,"color":"aqua"}',minecraft:lore=['{"text":"Clic a un jugador: le disparas. Mirando al suelo: a ti","color":"gray"}']]
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@e[tag=rv.turno]", "color": "gold"}, {"text": ", es tu turno.", "color": "white"}]
execute as @e[tag=rv.turno] at @s run playsound minecraft:block.note_block.bass master @s ~ ~ ~ 1 0.6
execute at @e[tag=rv.arma] as @e[tag=rv.arma] facing entity @e[tag=rv.turno,limit=1] feet run tp @s ~ ~ ~ ~ 0
