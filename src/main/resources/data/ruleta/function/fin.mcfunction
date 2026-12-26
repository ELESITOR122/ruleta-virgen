tellraw @a ["", {"text": "[Ruleta] ", "color": "dark_red"}, {"selector": "@e[tag=rv.vivo]", "color": "gold"}, {"text": " gana la Ruleta Virgen!", "color": "green"}]
title @a title {"selector":"@e[tag=rv.vivo]","color":"gold"}
title @a subtitle {"text":"es el único que quedó seco","color":"aqua"}
execute as @a at @s run playsound minecraft:ui.toast.challenge_complete master @s
rvcine victoria
function ruleta:limpiar
gamemode adventure @a[gamemode=spectator]
execute at @e[type=marker,tag=rv.centro,limit=1] run tp @a ~ ~ ~-4
