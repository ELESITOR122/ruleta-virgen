execute if score #quedan rv.v matches ..0 run return 0
execute store result storage ruleta:juego tmp.q int 1 run scoreboard players get #quedan rv.v
scoreboard players set #dado rv.v 1
execute if score #quedan rv.v matches 2.. run function ruleta:sacar with storage ruleta:juego tmp
scoreboard players operation #restoagua rv.v = #agua rv.v
execute store result score #yaagua rv.v if data storage ruleta:juego cargador[{a:1b}]
scoreboard players operation #restoagua rv.v -= #yaagua rv.v
execute if score #dado rv.v <= #restoagua rv.v run data modify storage ruleta:juego cargador append value {a:1b}
execute if score #dado rv.v > #restoagua rv.v run data modify storage ruleta:juego cargador append value {a:0b}
scoreboard players remove #quedan rv.v 1
function ruleta:mezclar
