package a;

/* JADX INFO: renamed from: a.ss, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2200ss extends AbstractC1645li {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2524a;
    public int b;
    public final /* synthetic */ C0711Zj c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2200ss(C0711Zj c0711Zj, InterfaceC1567ki interfaceC1567ki) {
        super(interfaceC1567ki);
        this.c = c0711Zj;
    }

    @Override // a.AbstractC1632la
    public final Object invokeSuspend(Object obj) {
        this.f2524a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.c.emit(null, this);
    }
}
