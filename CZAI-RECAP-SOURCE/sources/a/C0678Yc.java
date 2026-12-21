package a;

/* JADX INFO: renamed from: a.Yc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0678Yc implements InterfaceC0382Ms {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0678Yc f1454a = new C0678Yc();
    public static Boolean b;

    @Override // a.InterfaceC0382Ms
    public final boolean a() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("canFocus is read before it is written".toString());
    }

    @Override // a.InterfaceC0382Ms
    public final void b(boolean z) {
        b = Boolean.valueOf(z);
    }
}
