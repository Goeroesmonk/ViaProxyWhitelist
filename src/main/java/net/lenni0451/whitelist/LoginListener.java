package net.lenni0451.whitelist;

import io.netty.channel.ChannelFutureListener;
import net.raphimc.netminecraft.packet.Packet;
import net.raphimc.netminecraft.packet.impl.login.C2SLoginHelloPacket;
import net.raphimc.viaproxy.proxy.packethandler.PacketHandler;
import net.raphimc.viaproxy.proxy.session.ProxyConnection;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.List;

public class LoginListener extends PacketHandler {

    public LoginListener(final ProxyConnection proxyConnection) {
        super(proxyConnection);
    }

    @Override
    public boolean handleC2P(Packet packet, List<ChannelFutureListener> listeners) {
        if (packet instanceof C2SLoginHelloPacket loginHello) {
            if (!this.isAllowed(loginHello.name)) {
                this.proxyConnection.kickClient(WhitelistConfig.kickMessage);
            }
        }
        return true;
    }

    private boolean isAllowed(final String name) {
        boolean nameOn = WhitelistConfig.nameWhitelistEnabled;
        boolean ipOn = WhitelistConfig.ipWhitelistEnabled;
        if (!nameOn && !ipOn) return true;

        boolean nameOk = nameOn && WhitelistConfig.whitelist.contains(name);
        boolean ipOk = false;
        if (ipOn) {
            SocketAddress remote = this.proxyConnection.getC2P().remoteAddress();
            ipOk = remote instanceof InetSocketAddress inet && inet.getAddress() != null
                    && IpMatcher.matches(inet.getAddress(), WhitelistConfig.ipWhitelist);
        }

        if (nameOn && ipOn) return WhitelistConfig.requireAll ? (nameOk && ipOk) : (nameOk || ipOk);
        return nameOn ? nameOk : ipOk;
    }

}
