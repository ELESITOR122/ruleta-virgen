function ruleta:limpiar
gamemode adventure @a[gamemode=spectator]
tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"text": "Partida detenida.", "color": "gray"}]
rvcine stop
