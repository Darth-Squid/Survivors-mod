playsound minecraft:ui.toast.challenge_complete master @s ~ ~ ~ 1 1 1
title @s times 0.1s 5s 1.25s
title @a title {"text": "Victory", "color": "gold", "bold": true, "italic": true}

effect give @s darkness 5 0 true
effect give @s resistance 112 10
schedule function survivors_core:victory/subfunctions/give_effects 100

#scoreboard objectives add count dummy ""
#scoreboard players set @s count 0 

schedule function survivors_core:victory/victory_pt2 100