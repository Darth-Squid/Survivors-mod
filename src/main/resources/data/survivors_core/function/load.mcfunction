say Survivors Core pack is active!
say type /function survivors_core:help for list of functions

scoreboard objectives add survivors_core.deaths deathCount

scoreboard objectives add Level level "Level"
scoreboard objectives setdisplay list Level

scoreboard objectives add HP health {"text":"❤","color":"red"}

scoreboard objectives add FB_Active dummy "FB"
scoreboard objectives setdisplay sidebar FB_Active

advancement revoke @a only survivors_core:first_blood
advancement grant @a only survivors_core:flairs/ted_armour_flair

team add spectators "Spectators"
team modify spectators color dark_gray
