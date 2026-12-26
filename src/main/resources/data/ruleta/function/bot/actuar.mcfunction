scoreboard players set #bt rv.v 0
tag @e remove rv.blanco
execute store result score #d rv.v run random value 1..4
execute if score #d rv.v matches 1 run return run function ruleta:yo
tag @e[tag=rv.vivo,tag=!rv.turno,limit=1,sort=random] add rv.blanco
tp @s ~ ~ ~ facing entity @e[tag=rv.blanco,limit=1] eyes
scoreboard players set #propio rv.v 0
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " apunta a otro...", "color": "white"}]
execute at @s run function ruleta:chorro
