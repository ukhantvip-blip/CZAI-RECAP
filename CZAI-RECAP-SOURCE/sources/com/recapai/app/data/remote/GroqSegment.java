package com.recapai.app.data.remote;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import a.J7;

/* JADX INFO: loaded from: classes.dex */
public final class GroqSegment {
    public static final int $stable = 0;
    private final double end;
    private final int id;
    private final double start;
    private final String text;

    public GroqSegment(int i, String str, double d, double d2) {
        AbstractC0155Dy.u(str, "text");
        this.id = i;
        this.text = str;
        this.start = d;
        this.end = d2;
    }

    public static /* synthetic */ GroqSegment copy$default(GroqSegment groqSegment, int i, String str, double d, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = groqSegment.id;
        }
        if ((i2 & 2) != 0) {
            str = groqSegment.text;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            d = groqSegment.start;
        }
        double d3 = d;
        if ((i2 & 8) != 0) {
            d2 = groqSegment.end;
        }
        return groqSegment.copy(i, str2, d3, d2);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.text;
    }

    public final double component3() {
        return this.start;
    }

    public final double component4() {
        return this.end;
    }

    public final GroqSegment copy(int i, String str, double d, double d2) {
        AbstractC0155Dy.u(str, "text");
        return new GroqSegment(i, str, d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroqSegment)) {
            return false;
        }
        GroqSegment groqSegment = (GroqSegment) obj;
        return this.id == groqSegment.id && AbstractC0155Dy.n(this.text, groqSegment.text) && Double.compare(this.start, groqSegment.start) == 0 && Double.compare(this.end, groqSegment.end) == 0;
    }

    public final double getEnd() {
        return this.end;
    }

    public final int getId() {
        return this.id;
    }

    public final double getStart() {
        return this.start;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return Double.hashCode(this.end) + AbstractC2146s70.c(AbstractC2146s70.d(Integer.hashCode(this.id) * 31, 31, this.text), 31, this.start);
    }

    public String toString() {
        int i = this.id;
        String str = this.text;
        double d = this.start;
        double d2 = this.end;
        StringBuilder sbQ = J7.q("GroqSegment(id=", i, ", text=", str, ", start=");
        sbQ.append(d);
        sbQ.append(", end=");
        sbQ.append(d2);
        sbQ.append(")");
        return sbQ.toString();
    }
}
