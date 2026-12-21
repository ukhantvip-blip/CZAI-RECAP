package com.recapai.app.data;

import a.AbstractC0155Dy;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class CutterSavedPart {
    public static final int $stable = 8;
    private final String name;
    private final Uri uri;

    public CutterSavedPart(String str, Uri uri) {
        AbstractC0155Dy.u(str, "name");
        AbstractC0155Dy.u(uri, "uri");
        this.name = str;
        this.uri = uri;
    }

    public static /* synthetic */ CutterSavedPart copy$default(CutterSavedPart cutterSavedPart, String str, Uri uri, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cutterSavedPart.name;
        }
        if ((i & 2) != 0) {
            uri = cutterSavedPart.uri;
        }
        return cutterSavedPart.copy(str, uri);
    }

    public final String component1() {
        return this.name;
    }

    public final Uri component2() {
        return this.uri;
    }

    public final CutterSavedPart copy(String str, Uri uri) {
        AbstractC0155Dy.u(str, "name");
        AbstractC0155Dy.u(uri, "uri");
        return new CutterSavedPart(str, uri);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutterSavedPart)) {
            return false;
        }
        CutterSavedPart cutterSavedPart = (CutterSavedPart) obj;
        return AbstractC0155Dy.n(this.name, cutterSavedPart.name) && AbstractC0155Dy.n(this.uri, cutterSavedPart.uri);
    }

    public final String getName() {
        return this.name;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        return this.uri.hashCode() + (this.name.hashCode() * 31);
    }

    public String toString() {
        return "CutterSavedPart(name=" + this.name + ", uri=" + this.uri + ")";
    }
}
