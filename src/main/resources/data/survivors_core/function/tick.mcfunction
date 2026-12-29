#execute as @a if score @s death matches 1 unless items entity @s inventory.* totem_of_undying[minecraft:item_name="2nd Chance"] run gamemode spectator @s
#execute as @a if score @s death >= 1 death run clear @s minecraft:totem_of_undying
#execute as @a[gamemode=survival] if items entity @s inventory.* minecraft:totem_of_undying run clear @s totem_of_undying
#execute as @a[gamemode=survival] if score @s death = 1 death unless items entity @s container.* minecraft:totem_of_undying[item_name="2nd Chance"] run gamemode spectator @s
#say "A"

execute as @a if entity @s[scores={survivors_core.deaths=0..}] run function survivors_core:die_properly
execute as @a[gamemode=spectator] run team join spectators @s