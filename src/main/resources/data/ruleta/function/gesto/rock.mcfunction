rvfx @s emote_rock
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " hace cuernos de rock.", "color": "white"}]
playsound minecraft:entity.item.pickup master @a ~ ~ ~ 0.8 0.8
execute if score #activo rv.v matches 1 run function ruleta:fx/g_rock
