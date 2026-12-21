package a;

/* JADX INFO: loaded from: classes.dex */
public interface GH {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f453a = 0;

    boolean all(InterfaceC0721Zt interfaceC0721Zt);

    Object foldIn(Object obj, InterfaceC1035du interfaceC1035du);

    default GH then(GH gh) {
        return gh == DH.b ? this : new C0603Vf(this, gh);
    }
}
