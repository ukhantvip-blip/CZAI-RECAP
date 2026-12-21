package com.recapai.app.data.remote;

import a.AbstractC0155Dy;
import a.AbstractC2146s70;

/* JADX INFO: loaded from: classes.dex */
public final class GroqWord {
    public static final int $stable = 0;
    private final double end;
    private final double start;
    private final String word;

    public GroqWord(String str, double d, double d2) {
        AbstractC0155Dy.u(str, "word");
        this.word = str;
        this.start = d;
        this.end = d2;
    }

    public static /* synthetic */ GroqWord copy$default(GroqWord groqWord, String str, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = groqWord.word;
        }
        if ((i & 2) != 0) {
            d = groqWord.start;
        }
        double d3 = d;
        if ((i & 4) != 0) {
            d2 = groqWord.end;
        }
        return groqWord.copy(str, d3, d2);
    }

    public final String component1() {
        return this.word;
    }

    public final double component2() {
        return this.start;
    }

    public final double component3() {
        return this.end;
    }

    public final GroqWord copy(String str, double d, double d2) {
        AbstractC0155Dy.u(str, "word");
        return new GroqWord(str, d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroqWord)) {
            return false;
        }
        GroqWord groqWord = (GroqWord) obj;
        return AbstractC0155Dy.n(this.word, groqWord.word) && Double.compare(this.start, groqWord.start) == 0 && Double.compare(this.end, groqWord.end) == 0;
    }

    public final double getEnd() {
        return this.end;
    }

    public final double getStart() {
        return this.start;
    }

    public final String getWord() {
        return this.word;
    }

    public int hashCode() {
        return Double.hashCode(this.end) + AbstractC2146s70.c(this.word.hashCode() * 31, 31, this.start);
    }

    public String toString() {
        return "GroqWord(word=" + this.word + ", start=" + this.start + ", end=" + this.end + ")";
    }
}
