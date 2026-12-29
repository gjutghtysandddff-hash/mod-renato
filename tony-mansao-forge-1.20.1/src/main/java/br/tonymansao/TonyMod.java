package br.tonymansao;

import net.minecraft.commands.Commands;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.*;
import net.minecraftforge.common.*;
import net.minecraftforge.event.*;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.*;

@Mod(TonyMod.ID)
public class TonyMod {
    public static final String ID = "tonymansao";
    public static final DeferredRegister<EntityType<?>> ENTIDADES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ID);
    public static final DeferredRegister<Item> ITENS = DeferredRegister.create(ForgeRegistries.ITEMS, ID);
    public static final RegistryObject<EntityType<TonyEntity>> TONY = ENTIDADES.register("tony",
        () -> EntityType.Builder.of(TonyEntity::new, MobCategory.MONSTER).sized(0.6F, 1.95F).clientTrackingRange(10).build("tony"));
    public static final RegistryObject<Item> OVO = ITENS.register("tony_spawn_egg",
        () -> new ForgeSpawnEggItem(TONY, 0xCC1111, 0x222222, new Item.Properties()));

    public TonyMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTIDADES.register(bus);
        ITENS.register(bus);
        bus.addListener((EntityAttributeCreationEvent e) -> e.put(TONY.get(), TonyEntity.atributos().build()));
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) e.accept(OVO);
        });
        MinecraftForge.EVENT_BUS.addListener((RegisterCommandsEvent e) -> e.getDispatcher().register(
            Commands.literal("tony").requires(s -> s.hasPermission(2)).then(Commands.literal("mansao").executes(c -> {
                Mansao.construir(c.getSource().getPlayerOrException());
                return 1;
            }))));
    }
}
