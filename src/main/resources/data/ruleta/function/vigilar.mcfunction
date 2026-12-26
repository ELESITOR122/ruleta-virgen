effect give @a[tag=rv.vivo] minecraft:saturation 2 0 true
effect give @a[tag=rv.vivo] minecraft:resistance 2 4 true
function ruleta:montar
kill @e[type=item,nbt={Item:{components:{"minecraft:custom_data":{rv_any:1b}}}}]
execute if score #anim rv.v matches 1.. run return 0
execute store result score #vivos rv.v if entity @e[tag=rv.vivo]
execute if score #vivos rv.v matches ..1 run return run function ruleta:fin
execute unless entity @e[tag=rv.turno] run return run function ruleta:siguiente
execute as @e[tag=rv.turno] store result score @s rv.n run clear @s minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"pistola"}] 0
execute as @e[tag=rv.turno,scores={rv.n=0}] run give @s minecraft:carrot_on_a_stick[minecraft:custom_data={rv:"pistola",rv_any:1b},minecraft:custom_model_data=7101,minecraft:custom_name='{"text":"Pistola de Agua","italic":false,"color":"aqua"}',minecraft:lore=['{"text":"Clic a un jugador: le disparas. Mirando al suelo: a ti","color":"gray"}']]
