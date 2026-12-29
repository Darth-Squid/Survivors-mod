bossbar set overtime value 6
bossbar set overtime color yellow
schedule function survivors_core:counter/timer/post_grace/70_in 12000

function survivors_core:supply_drop

title @a times 0.1s 2s 0.5s
say Locator bar range is now 80 blocks
execute as @a run attribute @s waypoint_transmit_range base set 80