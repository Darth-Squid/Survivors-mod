execute if score @s FB_Active matches 0 run scoreboard players set @s FB_Active 2
execute as @a if score @s FB_Active matches 2 run function survivors_core:first_blood/reward
#execute as @a if score @s FB_Active matches 2 run say "A"
