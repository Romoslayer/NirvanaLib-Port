//? if forge && >1.20.1 {
/*package com.clefal.nirvana_lib.mixin.forge;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/^*
 * Forge 26.x has no NeoForge-style GuiGraphicsExtractor.peekScissorStack(). Its getScissorStack()
 * returns the package-private ScissorStack, whose public peek() can't be called from outside its
 * package, so the batch renderers reach it through this invoker instead.
 ^/
@Mixin(targets = "net.minecraft.client.gui.GuiGraphicsExtractor$ScissorStack")
public interface ScissorStackAccessor {
    @Invoker("peek")
    ScreenRectangle nirvana_lib$peek();
}
*///?}
