$execute store result score #f rv.v run data get storage ruleta:juego cargador[$(i)].a
execute if score #f rv.v matches 1 run tellraw @s ["", {"text": "El disparo número ", "color": "yellow"}, {"score": {"name": "#i", "objective": "rv.v"}}, {"text": " es AGUA", "color": "aqua"}]
execute if score #f rv.v matches 0 run tellraw @s ["", {"text": "El disparo número ", "color": "yellow"}, {"score": {"name": "#i", "objective": "rv.v"}}, {"text": " es AIRE", "color": "gray"}]
