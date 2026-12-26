tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@e[tag=rv.turno]", "color": "gold"}, {"text": " está pegado con cinta y pierde el turno.", "color": "gray"}]
tag @e[tag=rv.turno] remove rv.esposado
tag @e remove rv.turno
function ruleta:avanzar
