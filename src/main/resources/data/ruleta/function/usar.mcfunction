scoreboard players reset @s rv.uso
execute unless score #activo rv.v matches 1 run return 0
execute if score #anim rv.v matches 1.. run return 0
execute unless items entity @s weapon.mainhand minecraft:carrot_on_a_stick[minecraft:custom_data~{rv_any:1b}] run return 0
execute if score @s rv.cd matches 1.. run return 0
scoreboard players set @s rv.cd 12
execute unless entity @s[tag=rv.turno] run return run title @s actionbar {"text": "No es tu turno", "color": "red"}
execute if items entity @s weapon.mainhand minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"pistola"}] run return run function ruleta:disparar
execute if items entity @s weapon.mainhand minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"lupa"}] run return run function ruleta:obj/lupa
execute if items entity @s weapon.mainhand minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"refresco"}] run return run function ruleta:obj/refresco
execute if items entity @s weapon.mainhand minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"galleta"}] run return run function ruleta:obj/galleta
execute if items entity @s weapon.mainhand minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"turbo"}] run return run function ruleta:obj/turbo
execute if items entity @s weapon.mainhand minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"cinta"}] run return run function ruleta:obj/cinta
execute if items entity @s weapon.mainhand minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"telefono"}] run return run function ruleta:obj/telefono
execute if items entity @s weapon.mainhand minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"inversor"}] run return run function ruleta:obj/inversor
execute if items entity @s weapon.mainhand minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"guante"}] run return run function ruleta:obj/guante
