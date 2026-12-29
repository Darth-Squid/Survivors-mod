title @a times 0 10 1
playsound block.respawn_anchor.charge master @a ~ ~1 ~ 0.78 1 0.9
title @a actionbar {"text": "Grace ends in 25 minutes!", "color": "dark_green", "underlined": true}
schedule function survivors_core:counter/timer/20min 6000
say Grace ends in 25 minutes!