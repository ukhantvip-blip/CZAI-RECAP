package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public final class SubtitleFontEntry {
    public static final int $stable = 0;
    private final String file;
    private final String id;
    private final String name;
    private final String sha256;

    public SubtitleFontEntry(String str, String str2, String str3, String str4) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "name");
        AbstractC0155Dy.u(str3, "file");
        this.id = str;
        this.name = str2;
        this.file = str3;
        this.sha256 = str4;
    }

    public static /* synthetic */ SubtitleFontEntry copy$default(SubtitleFontEntry subtitleFontEntry, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subtitleFontEntry.id;
        }
        if ((i & 2) != 0) {
            str2 = subtitleFontEntry.name;
        }
        if ((i & 4) != 0) {
            str3 = subtitleFontEntry.file;
        }
        if ((i & 8) != 0) {
            str4 = subtitleFontEntry.sha256;
        }
        return subtitleFontEntry.copy(str, str2, str3, str4);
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

    public final String component4() {
        return this.sha256;
    }

    public final SubtitleFontEntry copy(String str, String str2, String str3, String str4) {
        AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
        AbstractC0155Dy.u(str2, "name");
        AbstractC0155Dy.u(str3, "file");
        return new SubtitleFontEntry(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubtitleFontEntry)) {
            return false;
        }
        SubtitleFontEntry subtitleFontEntry = (SubtitleFontEntry) obj;
        return AbstractC0155Dy.n(this.id, subtitleFontEntry.id) && AbstractC0155Dy.n(this.name, subtitleFontEntry.name) && AbstractC0155Dy.n(this.file, subtitleFontEntry.file) && AbstractC0155Dy.n(this.sha256, subtitleFontEntry.sha256);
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

    public final String getSha256() {
        return this.sha256;
    }

    public int hashCode() {
        int iD = AbstractC2146s70.d(AbstractC2146s70.d(this.id.hashCode() * 31, 31, this.name), 31, this.file);
        String str = this.sha256;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.file;
        String str4 = this.sha256;
        StringBuilder sbN = AbstractC2146s70.n("SubtitleFontEntry(id=", str, ", name=", str2, ", file=");
        sbN.append(str3);
        sbN.append(", sha256=");
        sbN.append(str4);
        sbN.append(")");
        return sbN.toString();
    }

    public /* synthetic */ SubtitleFontEntry(String str, String str2, String str3, String str4, int i, AbstractC0949cl abstractC0949cl) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4);
    }
}
