scoreboard players remove @e[tag=rv.blanco] rv.vidas 1
execute if score #turbo rv.v matches 1 run scoreboard players remove @e[tag=rv.blanco] rv.vidas 1
execute at @e[tag=rv.blanco] run particle minecraft:splash ~ ~1.5 ~ 0.3 0.3 0.3 1 200 force
execute at @e[tag=rv.blanco] run particle minecraft:falling_water ~ ~2 ~ 0.3 0.2 0.3 0 60 force
execute at @e[tag=rv.blanco] run playsound minecraft:entity.generic.splash master @a ~ ~ ~ 1 1
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@e[tag=rv.blanco]", "color": "gold"}, {"text": " quedó EMPAPADO!", "color": "aqua"}]
