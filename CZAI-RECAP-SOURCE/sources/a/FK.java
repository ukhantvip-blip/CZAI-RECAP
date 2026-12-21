package a;

/* JADX INFO: loaded from: classes.dex */
public final class FK extends AbstractC1645li {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f399a;
    public final /* synthetic */ HK b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FK(HK hk, InterfaceC1567ki interfaceC1567ki) {
        super(interfaceC1567ki);
        this.b = hk;
    }

    @Override // a.AbstractC1632la
    public final Object invokeSuspend(Object obj) {
        this.f399a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(0L, 0L, this);
    }
}
