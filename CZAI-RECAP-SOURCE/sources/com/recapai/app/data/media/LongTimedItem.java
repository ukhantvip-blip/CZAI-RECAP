package com.recapai.app.data.media;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;
import a.LM;

/* JADX INFO: loaded from: classes.dex */
public final class LongTimedItem {
    public static final int $stable = 0;
    private final long endMs;
    private final int partIndex;
    private final long startMs;
    private final String text;

    public LongTimedItem(long j, long j2, String str, int i) {
        AbstractC0155Dy.u(str, "text");
        this.startMs = j;
        this.endMs = j2;
        this.text = str;
        this.partIndex = i;
    }

    public static /* synthetic */ LongTimedItem copy$default(LongTimedItem longTimedItem, long j, long j2, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = longTimedItem.startMs;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            j2 = longTimedItem.endMs;
        }
        long j4 = j2;
        if ((i2 & 4) != 0) {
            str = longTimedItem.text;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            i = longTimedItem.partIndex;
        }
        return longTimedItem.copy(j3, j4, str2, i);
    }

    public final long component1() {
        return this.startMs;
    }

    public final long component2() {
        return this.endMs;
    }

    public final String component3() {
        return this.text;
    }

    public final int component4() {
        return this.partIndex;
    }

    public final LongTimedItem copy(long j, long j2, String str, int i) {
        AbstractC0155Dy.u(str, "text");
        return new LongTimedItem(j, j2, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongTimedItem)) {
            return false;
        }
        LongTimedItem longTimedItem = (LongTimedItem) obj;
        return this.startMs == longTimedItem.startMs && this.endMs == longTimedItem.endMs && AbstractC0155Dy.n(this.text, longTimedItem.text) && this.partIndex == longTimedItem.partIndex;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    public final int getPartIndex() {
        return this.partIndex;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return Integer.hashCode(this.partIndex) + AbstractC2146s70.d(LM.b(Long.hashCode(this.startMs) * 31, 31, this.endMs), 31, this.text);
    }

    public String toString() {
        long j = this.startMs;
        long j2 = this.endMs;
        String str = this.text;
        int i = this.partIndex;
        StringBuilder sbS = LM.s("LongTimedItem(startMs=", j, ", endMs=");
        sbS.append(j2);
        sbS.append(", text=");
        sbS.append(str);
        sbS.append(", partIndex=");
        sbS.append(i);
        sbS.append(")");
        return sbS.toString();
    }
}
