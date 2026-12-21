package a;

/* JADX INFO: loaded from: classes.dex */
public final class PR extends AbstractC1645li {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public QR f929a;
    public /* synthetic */ Object b;
    public final /* synthetic */ QR c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PR(QR qr, InterfaceC1567ki interfaceC1567ki) {
        super(interfaceC1567ki);
        this.c = qr;
    }

    @Override // a.AbstractC1632la
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.d(this);
    }
}
