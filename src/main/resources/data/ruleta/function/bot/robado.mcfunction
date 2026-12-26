item replace entity @s weapon.mainhand with minecraft:air
function ruleta:anim/usar_guante
function ruleta:dar_objeto
tag @e remove rv.blanco
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"text": "Le robaste un objeto a un bot.", "color": "gray"}]
