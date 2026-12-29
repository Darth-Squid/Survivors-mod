playsound block.respawn_anchor.charge master @a ~ ~1 ~ 1
bossbar set overtime value 8
schedule function survivors_core:counter/timer/post_grace/wrap_it_up 12000

title @a times 0.1s 2s 0.5s
title @a actionbar "Locator bar range is now 112 blocks"
execute as @a run attribute @s waypoint_transmit_range base set 112