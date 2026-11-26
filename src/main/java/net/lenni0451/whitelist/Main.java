package net.lenni0451.whitelist;

import net.lenni0451.lambdaevents.EventHandler;
import net.raphimc.viaproxy.ViaProxy;
import net.raphimc.viaproxy.plugins.ViaProxyPlugin;
import net.raphimc.viaproxy.plugins.events.ConnectEvent;
import net.raphimc.viaproxy.plugins.events.ViaProxyLoadedEvent;
import net.raphimc.viaproxy.util.logging.Logger;

public class Main extends ViaProxyPlugin {

    @Override
    public void onEnable() {
        WhitelistConfig.load();
        ViaProxy.EVENT_MANAGER.register(this);
    }

    @EventHandler
    public void onViaProxyLoaded(final ViaProxyLoadedEvent event) {
        if (WhitelistConfig.nameWhitelistEnabled && !ViaProxy.getConfig().isProxyOnlineMode()) {
            Logger.LOGGER.warn("Proxy online mode is disabled while the name whitelist is enabled!");
            Logger.LOGGER.warn("Player names can be spoofed. Consider enabling online mode or using the IP whitelist.");
        }
    }

    @EventHandler(priority = Integer.MIN_VALUE)
    public void onConnect(final ConnectEvent event) {
        event.getProxyConnection().getPacketHandlers().add(0, new LoginListener(event.getProxyConnection()));
    }

}
