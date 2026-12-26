item replace entity @s weapon.mainhand with minecraft:air
function ruleta:anim/usar_refresco
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " se toma un Refresco y expulsa el disparo.", "color": "white"}]
execute if data storage ruleta:juego cargador[0]{a:1b} run tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"text": "Salió AGUA.", "color": "aqua"}]
execute if data storage ruleta:juego cargador[0]{a:0b} run tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"text": "Salió AIRE.", "color": "gray"}]
data remove storage ruleta:juego cargador[0]
playsound minecraft:entity.generic.drink master @a ~ ~ ~
execute unless data storage ruleta:juego cargador[0] run function ruleta:recargar
