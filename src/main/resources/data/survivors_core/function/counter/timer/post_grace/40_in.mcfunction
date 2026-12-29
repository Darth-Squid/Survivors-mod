playsound block.respawn_anchor.charge master @a ~ ~1 ~ 1
bossbar set overtime value 4
schedule function survivors_core:counter/timer/post_grace/50_in 12000

gamerule locator_bar true
title @a times 0.1s 2s 0.5s
title @a actionbar "Locator bar is now on. Range is currently 48 blocks"
execute as @a run attribute @s waypoint_transmit_range base set 48