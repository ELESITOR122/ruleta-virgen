execute if score @s rv.vidas matches 3.. run return run title @s actionbar {"text": "Ya tienes la vida llena", "color": "red"}
item replace entity @s weapon.mainhand with minecraft:air
function ruleta:anim/usar_galleta
scoreboard players add @s rv.vidas 1
playsound minecraft:entity.generic.eat master @a ~ ~ ~
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " come una Galleta (+1 vida).", "color": "green"}]
