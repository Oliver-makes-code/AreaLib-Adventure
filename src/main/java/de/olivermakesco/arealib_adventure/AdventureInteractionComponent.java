package de.olivermakesco.arealib_adventure;

import dev.doublekekse.area_lib.component.AreaDataComponent;
import dev.doublekekse.area_lib.data.AreaSavedData;
import net.minecraft.nbt.CompoundTag;

public class AdventureInteractionComponent implements AreaDataComponent {
    @Override
    public void load(AreaSavedData areaSavedData, CompoundTag compoundTag) {}

    @Override
    public CompoundTag save() {
        return new CompoundTag();
    }
}
