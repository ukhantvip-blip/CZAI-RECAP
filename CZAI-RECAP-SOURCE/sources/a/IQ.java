package a;

/* JADX INFO: loaded from: classes.dex */
public final class IQ {
    public static final IQ c = new IQ(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f559a;
    public final int b;

    public IQ() {
        this.f559a = false;
        this.b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IQ)) {
            return false;
        }
        IQ iq = (IQ) obj;
        return this.f559a == iq.f559a && this.b == iq.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.f559a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f559a + ", emojiSupportMatch=" + ((Object) C0664Xo.a(this.b)) + ')';
    }

    public IQ(int i, boolean z) {
        this.f559a = z;
        this.b = i;
    }
}
