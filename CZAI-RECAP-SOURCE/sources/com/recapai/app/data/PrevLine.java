package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import a.J7;

/* JADX INFO: loaded from: classes.dex */
public final class PrevLine {
    public static final int $stable = 0;
    private final String burmese;
    private final int id;
    private final String source;

    public PrevLine(int i, String str, String str2) {
        AbstractC0155Dy.u(str, "source");
        AbstractC0155Dy.u(str2, "burmese");
        this.id = i;
        this.source = str;
        this.burmese = str2;
    }

    public static /* synthetic */ PrevLine copy$default(PrevLine prevLine, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = prevLine.id;
        }
        if ((i2 & 2) != 0) {
            str = prevLine.source;
        }
        if ((i2 & 4) != 0) {
            str2 = prevLine.burmese;
        }
        return prevLine.copy(i, str, str2);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.source;
    }

    public final String component3() {
        return this.burmese;
    }

    public final PrevLine copy(int i, String str, String str2) {
        AbstractC0155Dy.u(str, "source");
        AbstractC0155Dy.u(str2, "burmese");
        return new PrevLine(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrevLine)) {
            return false;
        }
        PrevLine prevLine = (PrevLine) obj;
        return this.id == prevLine.id && AbstractC0155Dy.n(this.source, prevLine.source) && AbstractC0155Dy.n(this.burmese, prevLine.burmese);
    }

    public final String getBurmese() {
        return this.burmese;
    }

    public final int getId() {
        return this.id;
    }

    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        return this.burmese.hashCode() + AbstractC2146s70.d(Integer.hashCode(this.id) * 31, 31, this.source);
    }

    public String toString() {
        int i = this.id;
        String str = this.source;
        return AbstractC2146s70.m(J7.q("PrevLine(id=", i, ", source=", str, ", burmese="), this.burmese, ")");
    }
}
