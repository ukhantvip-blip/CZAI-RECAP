package a;

/* JADX INFO: renamed from: a.eZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1087eZ extends AbstractC1645li {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1165fZ f1771a;
    public long b;
    public /* synthetic */ Object c;
    public final /* synthetic */ C1165fZ d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1087eZ(C1165fZ c1165fZ, InterfaceC1567ki interfaceC1567ki) {
        super(interfaceC1567ki);
        this.d = c1165fZ;
    }

    @Override // a.AbstractC1632la
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.o(0L, 0L, this);
    }
}
