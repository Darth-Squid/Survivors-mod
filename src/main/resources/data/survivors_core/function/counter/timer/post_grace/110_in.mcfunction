playsound block.respawn_anchor.charge master @a ~ ~1 ~ 1
bossbar set overtime value 11
schedule function survivors_core:counter/1 11940
#schedule function survivors_core:counter/timer/post_grace/overtime 

effect give @a[gamemode=survival] glowing 15
