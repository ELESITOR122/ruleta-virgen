item replace entity @s weapon.mainhand with minecraft:air
function ruleta:anim/usar_inversor
execute store result score #bala rv.v run data get storage ruleta:juego cargador[0].a
execute if score #bala rv.v matches 1 run data modify storage ruleta:juego cargador[0].a set value 0b
execute if score #bala rv.v matches 0 run data modify storage ruleta:juego cargador[0].a set value 1b
playsound minecraft:block.beacon.deactivate master @a ~ ~ ~
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " usa el Inversor. El disparo actual cambió.", "color": "light_purple"}]
