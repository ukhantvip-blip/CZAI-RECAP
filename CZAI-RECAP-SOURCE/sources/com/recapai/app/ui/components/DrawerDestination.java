package com.recapai.app.ui.components;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import a.C2672yw;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: loaded from: classes2.dex */
final class DrawerDestination {
    private final C2672yw icon;
    private final String label;
    private final String route;

    public DrawerDestination(String str, String str2, C2672yw c2672yw) {
        AbstractC0155Dy.u(str, "route");
        AbstractC0155Dy.u(str2, AnnotatedPrivateKey.LABEL);
        AbstractC0155Dy.u(c2672yw, "icon");
        this.route = str;
        this.label = str2;
        this.icon = c2672yw;
    }

    public static /* synthetic */ DrawerDestination copy$default(DrawerDestination drawerDestination, String str, String str2, C2672yw c2672yw, int i, Object obj) {
        if ((i & 1) != 0) {
            str = drawerDestination.route;
        }
        if ((i & 2) != 0) {
            str2 = drawerDestination.label;
        }
        if ((i & 4) != 0) {
            c2672yw = drawerDestination.icon;
        }
        return drawerDestination.copy(str, str2, c2672yw);
    }

    public final String component1() {
        return this.route;
    }

    public final String component2() {
        return this.label;
    }

    public final C2672yw component3() {
        return this.icon;
    }

    public final DrawerDestination copy(String str, String str2, C2672yw c2672yw) {
        AbstractC0155Dy.u(str, "route");
        AbstractC0155Dy.u(str2, AnnotatedPrivateKey.LABEL);
        AbstractC0155Dy.u(c2672yw, "icon");
        return new DrawerDestination(str, str2, c2672yw);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawerDestination)) {
            return false;
        }
        DrawerDestination drawerDestination = (DrawerDestination) obj;
        return AbstractC0155Dy.n(this.route, drawerDestination.route) && AbstractC0155Dy.n(this.label, drawerDestination.label) && AbstractC0155Dy.n(this.icon, drawerDestination.icon);
    }

    public final C2672yw getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getRoute() {
        return this.route;
    }

    public int hashCode() {
        return this.icon.hashCode() + AbstractC2146s70.d(this.route.hashCode() * 31, 31, this.label);
    }

    public String toString() {
        String str = this.route;
        String str2 = this.label;
        C2672yw c2672yw = this.icon;
        StringBuilder sbN = AbstractC2146s70.n("DrawerDestination(route=", str, ", label=", str2, ", icon=");
        sbN.append(c2672yw);
        sbN.append(")");
        return sbN.toString();
    }
}
