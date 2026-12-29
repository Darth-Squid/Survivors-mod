playsound block.respawn_anchor.charge master @a ~ ~1 ~ 1.08 1.15 0.9
title @a actionbar {"text": "Grace ends in 5 minutes!", "color": "red", "bold": true, "italic": true, "underlined": true}
say Grace ends in 5 minutes!
schedule function survivors_core:counter/timer/1min 4800