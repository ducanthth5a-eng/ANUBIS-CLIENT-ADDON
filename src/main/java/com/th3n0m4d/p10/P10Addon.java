package com.th3n0m4d.p10;

import com.th3n0m4d.p10.modules.SwingSpeedModule;
import net.anubis.client.addon.AnubisAddon;
import net.anubis.client.module.ModuleCategory;
import net.anubis.client.module.ModuleRegistry;

public final class P10Addon extends AnubisAddon {
    public static ModuleCategory CATEGORY;

    @Override
    public void onRegisterCategories() {
        CATEGORY = ModuleCategory.register("P10_ADDON", "P10 Addon");
    }

    @Override
    public void onInitialize() {
        SwingSpeedModule.INSTANCE = new SwingSpeedModule();
        ModuleRegistry.add(SwingSpeedModule.INSTANCE);
    }

    @Override
    public String getPackage() {
        return "com.th3n0m4d.p10";
    }

    @Override
    public GithubRepo getRepo() {
        return new GithubRepo("Th3n0m4d", "p10-anubis-addon");
    }
}
