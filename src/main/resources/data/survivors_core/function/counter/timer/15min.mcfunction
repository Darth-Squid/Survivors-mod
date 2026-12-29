playsound block.respawn_anchor.charge master @a ~ ~1 ~ 0.9 1 0.9
title @a actionbar {"text": "Grace ends in 15 minutes!", "color": "yellow", "italic": true, "underlined": true}
schedule function survivors_core:counter/timer/10min 6000
say Grace ends in 15 minutes!