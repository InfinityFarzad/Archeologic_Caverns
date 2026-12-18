package org.architectum_workshop.archeologic_caverns.common.init.block;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.entity.block.SculkAltarBlockEntity;

public interface ACBlockEntities {

    BlockEntityType<SculkAltarBlockEntity> SCULK_ALTAR_BLOCK_ENTITY = register(
            "sculk_altar", SculkAltarBlockEntity::new, ACBlocks.ALTAR.getBlock()
    );

    static <T extends BlockEntity> BlockEntityType<T> register(String name, FabricBlockEntityTypeBuilder.Factory<? extends T> entityFactory, Block... blocks) {
        Identifier id = ArcheologicCaverns.id(name);
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, FabricBlockEntityTypeBuilder.<T>create(entityFactory, blocks).build());
    }

    static void init() {}
}
