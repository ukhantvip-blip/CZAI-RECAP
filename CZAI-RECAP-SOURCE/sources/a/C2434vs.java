package a;

/* JADX INFO: renamed from: a.vs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2434vs extends PA implements InterfaceC1113eu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2695a;
    public final /* synthetic */ int[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2434vs(int[] iArr, int i) {
        super(3);
        this.f2695a = i;
        this.b = iArr;
    }

    @Override // a.InterfaceC1113eu
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f2695a) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                return Integer.valueOf(this.b[iIntValue]);
            default:
                int iIntValue2 = ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                return Integer.valueOf(this.b[iIntValue2]);
        }
    }
}
