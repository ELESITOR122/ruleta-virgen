item replace entity @s weapon.mainhand with minecraft:air
function ruleta:anim/usar_lupa
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " usa la Lupa.", "color": "white"}]
execute if data storage ruleta:juego cargador[0]{a:1b} run tellraw @s {"text": "El disparo actual es AGUA", "color": "aqua"}
execute if data storage ruleta:juego cargador[0]{a:0b} run tellraw @s {"text": "El disparo actual es AIRE", "color": "gray"}
