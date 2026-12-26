execute at @e[tag=rv.tirador,limit=1] anchored eyes positioned ^ ^ ^ run tp @e[type=item_display,tag=rv.pistolafx] ~ ~ ~ ~ ~
execute if score #anim rv.v matches 3 if score #propio rv.v matches 0 run execute as @e[type=item_display,tag=rv.pistolafx] run data merge entity @s {start_interpolation:0,interpolation_duration:7,transformation:{left_rotation:[0.0000f,0.0000f,0.0000f,1.0000f],right_rotation:[0f,0f,0f,1f],translation:[-0.2000f,-0.3000f,0.9000f],scale:[0.6000f,0.6000f,0.6000f]}}
execute if score #anim rv.v matches 3 if score #propio rv.v matches 1 run execute as @e[type=item_display,tag=rv.pistolafx] run data merge entity @s {start_interpolation:0,interpolation_duration:8,transformation:{left_rotation:[0.0000f,1.0000f,0.0000f,0.0000f],right_rotation:[0f,0f,0f,1f],translation:[0.0000f,-0.2500f,0.9000f],scale:[0.6000f,0.6000f,0.6000f]}}
execute if score #anim rv.v matches 12 at @e[tag=rv.tirador] run playsound minecraft:block.tripwire.click_on master @a ~ ~ ~ 1 0.8
execute if score #anim rv.v matches 16 run function ruleta:disparo
execute if score #anim rv.v matches 16 if score #propio rv.v matches 0 run execute as @e[type=item_display,tag=rv.pistolafx] run data merge entity @s {start_interpolation:0,interpolation_duration:2,transformation:{left_rotation:[-0.2164f,0.0000f,0.0000f,0.9763f],right_rotation:[0f,0f,0f,1f],translation:[-0.2000f,-0.2000f,0.6500f],scale:[0.6000f,0.6000f,0.6000f]}}
execute if score #anim rv.v matches 16 if score #propio rv.v matches 1 run execute as @e[type=item_display,tag=rv.pistolafx] run data merge entity @s {start_interpolation:0,interpolation_duration:2,transformation:{left_rotation:[0.0000f,0.9763f,0.2164f,0.0000f],right_rotation:[0f,0f,0f,1f],translation:[0.0000f,-0.1800f,1.0000f],scale:[0.6000f,0.6000f,0.6000f]}}
execute if score #anim rv.v matches 19 if score #propio rv.v matches 0 run execute as @e[type=item_display,tag=rv.pistolafx] run data merge entity @s {start_interpolation:0,interpolation_duration:4,transformation:{left_rotation:[0.0000f,0.0000f,0.0000f,1.0000f],right_rotation:[0f,0f,0f,1f],translation:[-0.2000f,-0.3000f,0.9000f],scale:[0.6000f,0.6000f,0.6000f]}}
execute if score #anim rv.v matches 19 if score #propio rv.v matches 1 run execute as @e[type=item_display,tag=rv.pistolafx] run data merge entity @s {start_interpolation:0,interpolation_duration:4,transformation:{left_rotation:[0.0000f,1.0000f,0.0000f,0.0000f],right_rotation:[0f,0f,0f,1f],translation:[0.0000f,-0.2500f,0.9000f],scale:[0.6000f,0.6000f,0.6000f]}}
execute if score #anim rv.v matches 25 run execute as @e[type=item_display,tag=rv.pistolafx] run data merge entity @s {start_interpolation:0,interpolation_duration:5,transformation:{left_rotation:[0.2588f,0.0000f,0.0000f,0.9659f],right_rotation:[0f,0f,0f,1f],translation:[-0.4500f,-0.7000f,0.5000f],scale:[0.6000f,0.6000f,0.6000f]}}
execute if score #anim rv.v matches 1 run effect give @a minecraft:darkness 3 0 true
execute if score #anim rv.v matches 1 run rvfx @a[tag=rv.tirador] zoom
execute if score #anim rv.v matches 3 run rvfx @a[tag=rv.blanco] zoom
execute if score #anim rv.v matches 2 run execute as @a at @s run playsound minecraft:entity.warden.heartbeat master @s ~ ~ ~ 1 0.8
execute if score #anim rv.v matches 7 run execute as @a at @s run playsound minecraft:entity.warden.heartbeat master @s ~ ~ ~ 1 0.9
execute if score #anim rv.v matches 11 run execute as @a at @s run playsound minecraft:entity.warden.heartbeat master @s ~ ~ ~ 1 1.0
execute if score #anim rv.v matches 14 run execute as @a at @s run playsound minecraft:entity.warden.heartbeat master @s ~ ~ ~ 1 1.15
execute if score #anim rv.v matches 5 run execute as @e[tag=rv.tirador] at @s run playsound minecraft:block.note_block.hat master @s ~ ~ ~ 0.6 0.6
execute if score #anim rv.v matches 9 run execute as @e[tag=rv.tirador] at @s run playsound minecraft:block.note_block.hat master @s ~ ~ ~ 0.8 0.8
execute if score #anim rv.v matches 13 run execute as @e[tag=rv.tirador] at @s run playsound minecraft:block.note_block.hat master @s ~ ~ ~ 1 1.0
execute if score #anim rv.v matches 14 run execute at @e[type=marker,tag=rv.centro,limit=1] run setblock ~ ~2 ~ minecraft:air
execute if score #anim rv.v matches 16 run execute at @e[type=marker,tag=rv.centro,limit=1] run setblock ~ ~2 ~ minecraft:lantern[hanging=true]
execute if score #anim rv.v matches 17 if score #bala rv.v matches 1 run rvfx @e[tag=rv.blanco] shake
execute if score #anim rv.v matches 17 if score #bala rv.v matches 1 run effect give @a[tag=rv.blanco] minecraft:nausea 5 0 true
execute if score #anim rv.v matches 17 if score #bala rv.v matches 1 run effect give @a[tag=rv.blanco] minecraft:blindness 1 0 true
execute if score #anim rv.v matches 17 if score #bala rv.v matches 1 run execute as @e[tag=rv.blanco] at @s run playsound minecraft:entity.player.splash.high_speed master @s ~ ~ ~ 1 0.8
execute if score #anim rv.v matches 17 if score #bala rv.v matches 1 run execute as @a at @s run playsound minecraft:entity.lightning_bolt.impact master @s ~ ~ ~ 0.5 0.6
execute if score #anim rv.v matches 19 if score #bala rv.v matches 1 run execute at @e[type=marker,tag=rv.centro,limit=1] run setblock ~ ~2 ~ minecraft:air
execute if score #anim rv.v matches 21 if score #bala rv.v matches 1 run execute at @e[type=marker,tag=rv.centro,limit=1] run setblock ~ ~2 ~ minecraft:lantern[hanging=true]
execute if score #anim rv.v matches 23 if score #bala rv.v matches 1 run execute at @e[type=marker,tag=rv.centro,limit=1] run setblock ~ ~2 ~ minecraft:air
execute if score #anim rv.v matches 25 if score #bala rv.v matches 1 run execute at @e[type=marker,tag=rv.centro,limit=1] run setblock ~ ~2 ~ minecraft:lantern[hanging=true]
execute if score #anim rv.v matches 20 if score #bala rv.v matches 1 if score #turbo rv.v matches 1 run rvfx @e[tag=rv.blanco] shake
execute if score #anim rv.v matches 18 if score #bala rv.v matches 0 run effect clear @a minecraft:darkness
execute if score #anim rv.v matches 18 if score #bala rv.v matches 0 run rvfx @a[tag=rv.tirador] wide
execute if score #anim rv.v matches 20 if score #bala rv.v matches 0 run execute as @e[tag=rv.blanco] at @s run playsound minecraft:entity.player.breath master @s ~ ~ ~ 1 1
execute if score #anim rv.v matches 19 run function ruleta:luz/apagar
execute if score #anim rv.v matches 21 if score #bala rv.v matches 1 run function ruleta:luz/destello
execute if score #anim rv.v matches 23 run function ruleta:luz/apagar
scoreboard players add #anim rv.v 1
execute if score #anim rv.v matches 32.. run function ruleta:resolver
