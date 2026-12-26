package com.th3n0m4d.p10.modules;

import com.th3n0m4d.p10.P10Addon;
import net.anubis.client.module.ClientModule;

public final class SwingSpeedModule extends ClientModule {
    public static SwingSpeedModule INSTANCE;
    // Fixed for now; becomes a setting once the Anubis settings API is known
    public static final float SPEED = 2.0f;

    public SwingSpeedModule() {
        super("Swing Speed", "Tăng tốc hoạt ảnh vung tay.", P10Addon.CATEGORY);
    }
}
