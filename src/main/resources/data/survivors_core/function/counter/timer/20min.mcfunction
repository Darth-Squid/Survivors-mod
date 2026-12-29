playsound block.respawn_anchor.charge master @a ~ ~1 ~ 0.84 1 0.9
title @a actionbar {"text": "Grace ends in 20 minutes!", "color": "green", "italic": true, "underlined": true}
schedule function survivors_core:counter/timer/15min 6000
say Grace ends in 20 minutes!
bossbar set overtime value 1