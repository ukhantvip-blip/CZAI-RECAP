package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.AbstractC2146s70;
import a.C1186fp;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CleanedLine {
    public static final int $stable = 8;
    private final String cleanedText;
    private final List<String> converted;
    private final String removed;

    public CleanedLine() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CleanedLine copy$default(CleanedLine cleanedLine, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cleanedLine.cleanedText;
        }
        if ((i & 2) != 0) {
            str2 = cleanedLine.removed;
        }
        if ((i & 4) != 0) {
            list = cleanedLine.converted;
        }
        return cleanedLine.copy(str, str2, list);
    }

    public final String component1() {
        return this.cleanedText;
    }

    public final String component2() {
        return this.removed;
    }

    public final List<String> component3() {
        return this.converted;
    }

    public final CleanedLine copy(String str, String str2, List<String> list) {
        AbstractC0155Dy.u(str, "cleanedText");
        AbstractC0155Dy.u(str2, "removed");
        AbstractC0155Dy.u(list, "converted");
        return new CleanedLine(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CleanedLine)) {
            return false;
        }
        CleanedLine cleanedLine = (CleanedLine) obj;
        return AbstractC0155Dy.n(this.cleanedText, cleanedLine.cleanedText) && AbstractC0155Dy.n(this.removed, cleanedLine.removed) && AbstractC0155Dy.n(this.converted, cleanedLine.converted);
    }

    public final String getCleanedText() {
        return this.cleanedText;
    }

    public final List<String> getConverted() {
        return this.converted;
    }

    public final String getRemoved() {
        return this.removed;
    }

    public int hashCode() {
        return this.converted.hashCode() + AbstractC2146s70.d(this.cleanedText.hashCode() * 31, 31, this.removed);
    }

    public String toString() {
        String str = this.cleanedText;
        String str2 = this.removed;
        List<String> list = this.converted;
        StringBuilder sbN = AbstractC2146s70.n("CleanedLine(cleanedText=", str, ", removed=", str2, ", converted=");
        sbN.append(list);
        sbN.append(")");
        return sbN.toString();
    }

    public CleanedLine(String str, String str2, List<String> list) {
        AbstractC0155Dy.u(str, "cleanedText");
        AbstractC0155Dy.u(str2, "removed");
        AbstractC0155Dy.u(list, "converted");
        this.cleanedText = str;
        this.removed = str2;
        this.converted = list;
    }

    public /* synthetic */ CleanedLine(String str, String str2, List list, int i, AbstractC0949cl abstractC0949cl) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? C1186fp.f1835a : list);
    }
}
