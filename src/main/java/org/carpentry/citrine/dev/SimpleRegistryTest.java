package org.carpentry.citrine.dev;

import net.minecraft.item.Item;
import org.carpentry.citrine.Citrine;
import org.carpentry.citrine.api.registration.SimpleItemRegistry;
import org.carpentry.citrine.dev.item.SupporterOnlyItem;

public class SimpleRegistryTest {
    static SimpleItemRegistry ITEMS = new SimpleItemRegistry(Citrine.MOD_ID);

    public static final Item TEST = ITEMS.register("regtest", new SupporterOnlyItem(new Item.Settings()));

    public static void init(){}
}
