package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public final class UserLogoEntry {
    public static final int $stable = 0;
    private final String file;
    private final String id;
    private final String name;

    public UserLogoEntry(String str, String str2, String str3) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "name");
        AbstractC0155Dy.u(str3, "file");
        this.id = str;
        this.name = str2;
        this.file = str3;
    }

    public static /* synthetic */ UserLogoEntry copy$default(UserLogoEntry userLogoEntry, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userLogoEntry.id;
        }
        if ((i & 2) != 0) {
            str2 = userLogoEntry.name;
        }
        if ((i & 4) != 0) {
            str3 = userLogoEntry.file;
        }
        return userLogoEntry.copy(str, str2, str3);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.file;
    }

    public final UserLogoEntry copy(String str, String str2, String str3) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "name");
        AbstractC0155Dy.u(str3, "file");
        return new UserLogoEntry(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserLogoEntry)) {
            return false;
        }
        UserLogoEntry userLogoEntry = (UserLogoEntry) obj;
        return AbstractC0155Dy.n(this.id, userLogoEntry.id) && AbstractC0155Dy.n(this.name, userLogoEntry.name) && AbstractC0155Dy.n(this.file, userLogoEntry.file);
    }

    public final String getFile() {
        return this.file;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.file.hashCode() + AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.name);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        return AbstractC2146s70.m(AbstractC2146s70.n("UserLogoEntry(id=", str, ", name=", str2, ", file="), this.file, ")");
    }
}
