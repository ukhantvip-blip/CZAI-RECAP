package a;

/* JADX INFO: renamed from: a.Ur, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0589Ur extends AbstractC1645li {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f1250a;
    public final /* synthetic */ C0477Qj b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0589Ur(C0477Qj c0477Qj, InterfaceC1567ki interfaceC1567ki) {
        super(interfaceC1567ki);
        this.b = c0477Qj;
    }

    @Override // a.AbstractC1632la
    public final Object invokeSuspend(Object obj) {
        this.f1250a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.emit(null, this);
    }
}
