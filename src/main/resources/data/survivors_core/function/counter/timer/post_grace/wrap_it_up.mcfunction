playsound block.respawn_anchor.charge master @a ~ ~1 ~ 1

execute as @a run attribute @s name_tag_distance base set 32
effect give @a[gamemode=survival] glowing 30
execute as @a[gamemode=survival] run particle witch ~ ~ ~ 1 1 1 0.2 12 normal @a

schedule function survivors_core:counter/timer/post_grace/100_in 12000

bossbar set overtime value 9
bossbar set overtime color red

title @a times 0.1s 2s 0.5s
title @a actionbar "Locator bar range is now 128 blocks"
execute as @a run attribute @s waypoint_transmit_range base set 128