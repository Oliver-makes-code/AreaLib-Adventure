package de.olivermakesco.arealib_adventure;

import dev.doublekekse.area_lib.Area;
import dev.doublekekse.area_lib.component.AreaDataComponentType;
import dev.doublekekse.area_lib.data.AreaClientData;
import dev.doublekekse.area_lib.data.AreaSavedData;
import dev.doublekekse.area_lib.registry.AreaDataComponentTypeRegistry;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

import java.util.Collection;

public class AreaLibAdventure implements ModInitializer {
	public static final String MOD_ID = "arealib_adventure";

	public static final AreaDataComponentType<AdventureInteractionComponent> ADVENTURE_INTERACTION = AreaDataComponentTypeRegistry.register(
			ResourceLocation.fromNamespaceAndPath(MOD_ID, "adventure_interaction"),
			AdventureInteractionComponent::new
	);

	@Override
	public void onInitialize() {}

	public static Collection<Area> getAreasFor(Level level) {
		if (level instanceof ServerLevel serverLevel)
			return AreaSavedData.getServerData(serverLevel.getServer()).getAreas();

		return AreaClientData.getClientLevelData().getAreas();
	}
}