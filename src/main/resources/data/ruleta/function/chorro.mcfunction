tag @e remove rv.tirador
tag @s add rv.tirador
clear @s minecraft:carrot_on_a_stick[minecraft:custom_data~{rv:"pistola"}]
scoreboard players set #anim rv.v 1
execute if entity @s[tag=rv.bot] anchored eyes positioned ^ ^ ^ run summon minecraft:item_display ~ ~ ~ {Tags:["rv.fx", "rv.pistolafx"],brightness:{sky:0,block:12},teleport_duration:1,item:{id:"minecraft:carrot_on_a_stick",count:1,components:{"minecraft:custom_model_data":7101}},transformation:{left_rotation:[0.0000f,0.0000f,0.0000f,1.0000f],right_rotation:[0f,0f,0f,1f],translation:[-0.4500f,-0.5500f,0.6000f],scale:[0.6000f,0.6000f,0.6000f]}}
execute anchored eyes positioned ^ ^ ^ run tp @e[type=item_display,tag=rv.pistolafx] ~ ~ ~ ~ ~
execute if score #propio rv.v matches 0 run rvfx @s aim
execute if score #propio rv.v matches 1 run rvfx @s aimself
playsound minecraft:item.armor.equip_leather master @a ~ ~ ~ 1 1.2
function ruleta:remate
execute unless score #pausa rv.v matches 1.. run rvcine duelo
