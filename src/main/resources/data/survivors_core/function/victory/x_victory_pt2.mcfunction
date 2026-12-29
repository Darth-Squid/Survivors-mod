execute as @e[type=minecraft:marker] run teleport @a ~ ~ ~ ~ ~

function survivors_core:victory/subfunctions/fireworks
stopsound @a music
playsound music_disc.mall master @a[gamemode=survival] ~ ~ ~ 1.1 1 1

weather clear
time set 11200
difficulty peaceful

#schedule function survivors_core:victory/subfunctions/close_out 2140