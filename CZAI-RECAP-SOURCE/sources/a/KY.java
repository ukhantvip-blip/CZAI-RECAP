package a;

/* JADX INFO: loaded from: classes.dex */
public final class KY {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0695Yt f666a;
    public final InterfaceC0695Yt b;
    public final boolean c;

    public KY(boolean z, InterfaceC0695Yt interfaceC0695Yt, InterfaceC0695Yt interfaceC0695Yt2) {
        this.f666a = interfaceC0695Yt;
        this.b = interfaceC0695Yt2;
        this.c = z;
    }

    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f666a.invoke()).floatValue() + ", maxValue=" + ((Number) this.b.invoke()).floatValue() + ", reverseScrolling=" + this.c + ')';
    }
}
