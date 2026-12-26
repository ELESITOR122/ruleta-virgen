tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " está fuera.", "color": "red"}]
tag @s remove rv.vivo
clear @s minecraft:carrot_on_a_stick[minecraft:custom_data~{rv_any:1b}]
ride @s dismount
gamemode spectator @s
playsound minecraft:entity.lightning_bolt.thunder master @a ~ ~ ~ 0.5 0.8
effect give @a minecraft:darkness 4 0 true
execute as @a at @s run playsound minecraft:entity.wither.spawn master @s ~ ~ ~ 0.25 0.6
kill @s[type=armor_stand,tag=rv.bot]
