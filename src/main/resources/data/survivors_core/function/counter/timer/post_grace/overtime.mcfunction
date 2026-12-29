weather thunder
gamerule advance_weather false
gamerule natural_health_regeneration false

worldborder set 64 600s

execute as @a run attribute @s name_tag_distance base set 32
execute as @a run attribute @s max_health base set 60
effect give @a minecraft:instant_health 1 100

scoreboard objectives setdisplay below_name HP

title @a times 0.5s 3s 1s
title @a title [{"text":"Overtime","bold":true,"italic":true,"color":"dark_red"}]
title @a subtitle [{"text":"Natural regneration is off. Kill","italic":true,"color":"red"}]
playsound entity.lightning_bolt.thunder master @a ~ ~ ~ 1.5 1 1

bossbar set overtime value 12
bossbar set overtime color purple
bossbar set overtime style progress

effect give @a[gamemode=survival] glowing infinite 0 true