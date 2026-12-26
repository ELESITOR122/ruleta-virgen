rvfx @s emote_arriba
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " da pulgar arriba.", "color": "white"}]
playsound minecraft:entity.item.pickup master @a ~ ~ ~ 0.8 0.8
execute if score #activo rv.v matches 1 run function ruleta:fx/g_arriba
