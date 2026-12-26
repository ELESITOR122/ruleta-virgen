package ruleta;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class Objetos {
    /** La pistola y los objetos del juego. */
    public static boolean esDelJuego(ItemStack s) {
        if (!s.isOf(Items.CARROT_ON_A_STICK)) return false;
        NbtComponent datos = s.get(DataComponentTypes.CUSTOM_DATA);
        return datos != null && datos.copyNbt().contains("rv_any");
    }
}
