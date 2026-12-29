playsound minecraft:block.trial_spawner.eject_item master @s ~ ~ ~ 1 1 1
loot spawn ~ ~ ~ loot survivors_core:first_blood
title @s times 0.3s 1s 0.5s 
title @s title [{"text":"First Blood","bold":true,"italic":true,"color":"dark_red"}]
scoreboard players set @a FB_Active 1