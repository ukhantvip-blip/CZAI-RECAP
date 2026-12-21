package a;

/* JADX INFO: loaded from: classes.dex */
public final class Y9 extends AbstractC1645li {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1567ki f1431a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Z9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y9(Z9 z9, InterfaceC1567ki interfaceC1567ki) {
        super(interfaceC1567ki);
        this.c = z9;
    }

    @Override // a.AbstractC1632la
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.c(this);
    }
}
