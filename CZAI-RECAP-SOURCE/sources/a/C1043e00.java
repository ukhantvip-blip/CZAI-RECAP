package a;

/* JADX INFO: renamed from: a.e00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1043e00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1737a;
    public final InterfaceC1035du b;
    public boolean c;

    public C1043e00(InterfaceC1035du interfaceC1035du, String str) {
        this.f1737a = str;
        this.b = interfaceC1035du;
    }

    public final void a(InterfaceC1121f00 interfaceC1121f00, Object obj) {
        ((SZ) interfaceC1121f00).g(this, obj);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f1737a;
    }

    public /* synthetic */ C1043e00(String str) {
        this(C0730a00.g, str);
    }

    public C1043e00(String str, boolean z, InterfaceC1035du interfaceC1035du) {
        this(interfaceC1035du, str);
        this.c = z;
    }
}
