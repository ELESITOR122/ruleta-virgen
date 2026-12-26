scoreboard players set #i rv.v 1
$execute if score #len rv.v matches 2.. store result score #i rv.v run random value 1..$(len)
execute store result storage ruleta:juego tmp.i int 1 run scoreboard players get #i rv.v
scoreboard players add #i rv.v 1
function ruleta:llamada2 with storage ruleta:juego tmp
