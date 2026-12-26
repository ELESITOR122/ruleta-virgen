tag @a remove rv.sentado
execute as @e[type=armor_stand,tag=rv.asiento] on passengers run tag @s add rv.sentado
execute as @a[tag=rv.vivo,tag=!rv.sentado,tag=!rv.bot,scores={rv.id=1}] run ride @s mount @e[type=armor_stand,tag=rv.a1,limit=1]
execute as @a[tag=rv.vivo,tag=!rv.sentado,tag=!rv.bot,scores={rv.id=2}] run ride @s mount @e[type=armor_stand,tag=rv.a2,limit=1]
execute as @a[tag=rv.vivo,tag=!rv.sentado,tag=!rv.bot,scores={rv.id=3}] run ride @s mount @e[type=armor_stand,tag=rv.a3,limit=1]
execute as @a[tag=rv.vivo,tag=!rv.sentado,tag=!rv.bot,scores={rv.id=4}] run ride @s mount @e[type=armor_stand,tag=rv.a4,limit=1]
execute as @a[tag=rv.vivo,tag=!rv.sentado,tag=!rv.bot,scores={rv.id=5}] run ride @s mount @e[type=armor_stand,tag=rv.a5,limit=1]
execute as @a[tag=rv.vivo,tag=!rv.sentado,tag=!rv.bot,scores={rv.id=6}] run ride @s mount @e[type=armor_stand,tag=rv.a6,limit=1]
