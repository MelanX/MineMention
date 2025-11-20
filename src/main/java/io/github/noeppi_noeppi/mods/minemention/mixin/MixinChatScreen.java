package io.github.noeppi_noeppi.mods.minemention.mixin;

import io.github.noeppi_noeppi.mods.minemention.client.MentionSuggestionHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatScreen.class)
public class MixinChatScreen {

    @Unique
    private MentionSuggestionHelper mineMention$mentions;

    @Inject(
            method = "init",
            at = @At("RETURN")
    )
    public void constructor(CallbackInfo ci) {
        this.mineMention$mentions = MentionSuggestionHelper.create(((ChatScreen) (Object) this).commandSuggestions, ((ChatScreen) (Object) this).minecraft, (ChatScreen) (Object) this, ((ChatScreen) (Object) this).font, 1, 10);
        this.mineMention$mentions.updateCommandInfo();
    }

    @Inject(
            method = "resize",
            at = @At("RETURN")
    )
    public void resize(Minecraft minecraft, int width, int height, CallbackInfo ci) {
        this.mineMention$mentions.updateCommandInfo();
    }

    @Inject(
            method = "onEdited",
            at = @At("RETURN")
    )
    public void onEdited(String str, CallbackInfo ci) {
        this.mineMention$mentions.setAllowSuggestions(true);
        this.mineMention$mentions.updateCommandInfo();
    }

    @Inject(
            method = "keyPressed",
            at = @At("HEAD"),
            cancellable = true
    )
    public void keyPressed(int keyCode, int scanCode, int modifiers, CallbackInfoReturnable<Boolean> cir) {
        if (this.mineMention$mentions.keyPressed(keyCode, scanCode, modifiers)) {
            cir.setReturnValue(true);
            cir.cancel();
        }
    }

    @Inject(
            method = "mouseScrolled",
            at = @At("HEAD"),
            cancellable = true
    )
    public void mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY, CallbackInfoReturnable<Boolean> cir) {
      if (this.mineMention$mentions.mouseScrolled(Mth.clamp(scrollY, -1, 1))) {
            cir.setReturnValue(true);
            cir.cancel();
        }
    }

    @Inject(
            method = "mouseClicked",
            at = @At("HEAD"),
            cancellable = true
    )
    public void mouseClicked(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
      if (this.mineMention$mentions.mouseClicked(mouseX, mouseY, button)) {
          cir.setReturnValue(true);
          cir.cancel();
      }
    }

    @Inject(
            method = "moveInHistory",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/CommandSuggestions;setAllowSuggestions(Z)V")
    )
    public void moveInHistory(int msgPos, CallbackInfo ci) {
        this.mineMention$mentions.setAllowSuggestions(false);
    }

    @Inject(
            method = "render",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/CommandSuggestions;render(Lnet/minecraft/client/gui/GuiGraphics;II)V")
    )
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks, CallbackInfo ci) {
        this.mineMention$mentions.render(graphics, mouseX, mouseY);
    }
}
