execute unless score #anim rv.v matches 0 run return 0
function ruleta:mirar
rvfx @e[tag=rv.blanco] shake
tag @e remove rv.blanco
rvfx @s shake
