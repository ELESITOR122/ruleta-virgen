package ruleta.client;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.item.ItemStack;

public final class Items {
    public static ItemStack modelo(int numero) {
        ItemStack s = new ItemStack(net.minecraft.item.Items.CARROT_ON_A_STICK);
        s.set(DataComponentTypes.CUSTOM_MODEL_DATA, new CustomModelDataComponent(numero));
        return s;
    }
}
