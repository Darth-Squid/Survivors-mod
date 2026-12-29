title @a times 0.2s 1.8s 1s 
playsound entity.wither.ambient master @a ~ ~1 ~ 1 0.95 1
title @a title {"text": "You get 2 lives...", "color": "blue"}

scoreboard players set @a FB_Active 0
#tag @a add bypasses_protection

schedule function survivors_core:counter/0 60
schedule function survivors_core:counter/1 120
schedule function survivors_core:x_start 180
