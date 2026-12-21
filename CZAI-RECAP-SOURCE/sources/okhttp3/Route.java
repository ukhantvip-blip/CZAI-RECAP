package okhttp3;

import a.AbstractC0155Dy;
import a.InterfaceC1261gm;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes2.dex */
public final class Route {
    private final Address address;
    private final Proxy proxy;
    private final InetSocketAddress socketAddress;

    public Route(Address address, Proxy proxy, InetSocketAddress inetSocketAddress) {
        AbstractC0155Dy.u(address, "address");
        AbstractC0155Dy.u(proxy, "proxy");
        AbstractC0155Dy.u(inetSocketAddress, "socketAddress");
        this.address = address;
        this.proxy = proxy;
        this.socketAddress = inetSocketAddress;
    }

    @InterfaceC1261gm
    /* JADX INFO: renamed from: -deprecated_address, reason: not valid java name */
    public final Address m678deprecated_address() {
        return this.address;
    }

    @InterfaceC1261gm
    /* JADX INFO: renamed from: -deprecated_proxy, reason: not valid java name */
    public final Proxy m679deprecated_proxy() {
        return this.proxy;
    }

    @InterfaceC1261gm
    /* JADX INFO: renamed from: -deprecated_socketAddress, reason: not valid java name */
    public final InetSocketAddress m680deprecated_socketAddress() {
        return this.socketAddress;
    }

    public final Address address() {
        return this.address;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Route) {
            Route route = (Route) obj;
            if (AbstractC0155Dy.n(route.address, this.address) && AbstractC0155Dy.n(route.proxy, this.proxy) && AbstractC0155Dy.n(route.socketAddress, this.socketAddress)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.socketAddress.hashCode() + ((this.proxy.hashCode() + ((this.address.hashCode() + 527) * 31)) * 31);
    }

    public final Proxy proxy() {
        return this.proxy;
    }

    public final boolean requiresTunnel() {
        return this.address.sslSocketFactory() != null && this.proxy.type() == Proxy.Type.HTTP;
    }

    public final InetSocketAddress socketAddress() {
        return this.socketAddress;
    }

    public String toString() {
        return "Route{" + this.socketAddress + '}';
    }
}
