schedule clear survivors_core:counter/timer/post_grace/overtime

gamerule pvp true
gamerule keep_inventory false

effect give @a[gamemode=survival] blindness 3 20 true 
effect give @a[gamemode=survival] resistance 13 5 true 
effect give @a[gamemode=survival] fire_resistance 3 0 true
effect give @a[gamemode=survival] breath_of_the_nautilus 3 0 true
effect give @a[gamemode=survival] slowness 3 8 true 

playsound block.beacon.deactivate master @a ~ ~1 ~ 1.2 1 1
playsound block.glass.break master @a ~ ~1 ~ 0.8 1 0.7

title @a times 0s 3s 0.4s
title @a title [{"text":"Good","color":"dark_purple","obfuscated":true},{"text":"GRACE HAS ENDED","bold":true,"underlined":true,"obfuscated":false,"color":"light_purple"},{"text":"Luck","color":"dark_purple","obfuscated":true}]
title @a subtitle [{"text":"Complete the ritual.","bold":true,"italic":true,"color":"#a20707"}]

#scoreboard players set @a death 2
bossbar set overtime value 3
bossbar set overtime color green 

tag @a add bypasses_protection

schedule function survivors_core:counter/timer/post_grace/40_in 12000