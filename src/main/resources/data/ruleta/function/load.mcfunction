scoreboard objectives add rv.v dummy
scoreboard objectives add rv.id dummy
scoreboard objectives add rv.cd dummy
scoreboard objectives add rv.n dummy
scoreboard objectives add rv.vidas dummy {"text":"Vidas","color":"red"}
scoreboard objectives add rv.uso minecraft.used:minecraft.carrot_on_a_stick
team add rv
team modify rv friendlyFire false
scoreboard players add #activo rv.v 0
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"text": "Cargado. 1) /function ruleta:mapa  2) /function ruleta:empezar", "color": "gray"}]
scoreboard objectives add rv.eid dummy
scoreboard objectives add rv.t dummy
bossbar add ruleta:turno "Ruleta Virgen"
bossbar set ruleta:turno color red
