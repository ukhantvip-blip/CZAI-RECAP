package a;

/* JADX INFO: renamed from: a.Vo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0612Vo implements InterfaceC0586Uo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1302a;
    public int b = -1;
    public int c = -1;

    public C0612Vo(int i) {
        this.f1302a = i;
    }

    @Override // a.InterfaceC0586Uo
    public final Object a() {
        return this;
    }

    @Override // a.InterfaceC0586Uo
    public final boolean h(CharSequence charSequence, int i, int i2, C0778ab0 c0778ab0) {
        int i3 = this.f1302a;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.b = i;
        this.c = i2;
        return false;
    }
}
