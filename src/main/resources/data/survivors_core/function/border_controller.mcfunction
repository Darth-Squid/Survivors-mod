fill ~3 ~-1 ~3 ~-3 ~-1 ~-3 minecraft:reinforced_deepslate
fill ~2 ~-1 ~2 ~-2 ~2 ~-2 minecraft:bedrock
fill ~1 ~0 ~1 ~-1 ~3 ~-1 minecraft:air
setworldspawn ~ ~ ~
summon armor_stand ~ ~ ~ {ShowArms:1b,Invisible:1b,DisabledSlots:4144959,CustomName:[{"text":"Waiting for round to begin...","color":"gray"}],CustomNameVisible:1b,Invulnerable:1b,PersistenceRequired:1b,Silent:1b,equipment:{head:{id:sea_lantern}}}
gamerule respawn_radius 0
worldborder set 128
worldborder center ~ ~
execute in the_nether run worldborder set 256