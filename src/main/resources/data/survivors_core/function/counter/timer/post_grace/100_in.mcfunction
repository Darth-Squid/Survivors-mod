playsound block.respawn_anchor.charge master @a ~ ~1 ~ 1
bossbar set overtime value 10
schedule function survivors_core:counter/timer/post_grace/110_in 12000

effect give @a[gamemode=survival] glowing 10
