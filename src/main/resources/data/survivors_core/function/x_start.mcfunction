schedule clear survivors_core:grace_end
schedule clear survivors_core:counter/timer/post_grace/overtime

gamerule advance_time true
gamerule advance_weather true
gamemode survival @a
defaultgamemode spectator

effect give @a minecraft:instant_health 1 10 true
effect give @a minecraft:saturation 20 1 true
effect give @a minecrfat:resistance 18000
effect clear @a minecraft:blindness

execute as @a run attribute @s name_tag_distance base set 24

playsound entity.zombie_villager.cure master @a ~ ~ ~
title @a title {"text": "Go!!!", "color": "green", "bold": true}

execute as @e[name="Waiting for round to begin...",type=armor_stand] run function survivors_core:armor_stand_handler

advancement revoke @a only survivors_core:first_blood
advancement grant @a only survivors_core:flairs/ted_armour_flair
advancement grant @a only survivors_core:flairs/sky_iron_weaver_flair
advancement grant @a only survivors_core:flairs/niall_sword_flair

bossbar add overtime "Overtime"
bossbar set overtime visible true
bossbar set overtime color blue
bossbar set overtime value 0
bossbar set overtime style notched_12
bossbar set overtime max 12
bossbar set overtime players @a

schedule function survivors_core:counter/timer/25min 6000