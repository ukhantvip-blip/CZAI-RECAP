package a;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class M60 implements InterfaceC2132s00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f749a;
    public final InterfaceC2132s00 b;
    public final InterfaceC0721Zt c;

    public M60(InterfaceC2132s00 interfaceC2132s00, InterfaceC0721Zt interfaceC0721Zt, int i) {
        this.f749a = i;
        switch (i) {
            case 1:
                AbstractC0155Dy.u(interfaceC2132s00, "sequence");
                this.b = interfaceC2132s00;
                this.c = interfaceC0721Zt;
                break;
            default:
                this.b = interfaceC2132s00;
                this.c = interfaceC0721Zt;
                break;
        }
    }

    @Override // a.InterfaceC2132s00
    public final Iterator iterator() {
        switch (this.f749a) {
            case 0:
                return new C1810nr(this);
            default:
                return new V90(this);
        }
    }
}
