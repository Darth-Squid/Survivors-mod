#item modify entity @s weapon.mainhand {"type": "set_components", "components":{"food", "consumable": }}
execute if items entity @s weapon.mainhand diamond_sword run item modify entity @s weapon.mainhand {"type": "set_components", "components": {"minecraft:custom_name": "Sky Iron Weaver"}}
#say A
execute if entity @s[name=MeloditeCat] run advancement revoke @s only survivors_core:flairs/sky_iron_weaver_flair