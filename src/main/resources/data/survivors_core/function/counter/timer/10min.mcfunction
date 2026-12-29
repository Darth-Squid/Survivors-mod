playsound block.respawn_anchor.charge master @a ~ ~1 ~ 0.97 1 0.9
title @a actionbar {"text": "Grace ends in 10 minutes!", "color": "gold", "bold": true, "italic": true, "underlined": true}
schedule function survivors_core:counter/timer/5min 6000
say Grace ends in 10 minutes!
bossbar set overtime value 2