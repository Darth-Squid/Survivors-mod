#title @a subtitle {"text": "Starting in...", "color": "gray", "italic": true} 
title @a title {"text": "1", "color": "dark_green", "bold": true}
playsound block.note_block.harp master @a ~ ~1 ~ 1 0.6 1


schedule function survivors_core:grace_end 22
schedule function survivors_core:counter/timer/post_grace/overtime 22