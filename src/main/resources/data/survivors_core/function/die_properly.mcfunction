scoreboard players reset @s survivors_core.deaths

execute if entity @s[tag=bypasses_protection] run return run gamemode spectator

execute if items entity @s container.* totem_of_undying[custom_data~{second_chance:true}] run return run clear @s totem_of_undying[custom_data~{second_chance:true}]

gamemode spectator