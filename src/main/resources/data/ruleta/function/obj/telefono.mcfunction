execute store result score #len rv.v if data storage ruleta:juego cargador[]
execute if score #len rv.v matches ..1 run return run title @s actionbar {"text": "No hay disparos futuros", "color": "red"}
item replace entity @s weapon.mainhand with minecraft:air
function ruleta:anim/usar_telefono
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@s", "color": "gold"}, {"text": " contesta el Teléfono.", "color": "white"}]
scoreboard players remove #len rv.v 1
execute store result storage ruleta:juego tmp.len int 1 run scoreboard players get #len rv.v
function ruleta:llamada with storage ruleta:juego tmp
