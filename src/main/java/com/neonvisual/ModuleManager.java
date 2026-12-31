package com.neonvisual;

import com.neonvisual.modules.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final List<Module> modules = new ArrayList<>();

    public static void init() {
        modules.add(new FOV());
        modules.add(new ChinaHat());
        modules.add(new TargetHUD());

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            for (Module m : modules) {
                if (m.isToggled()) m.onUpdate();
            }
        });
    }
}
