package a;

/* JADX INFO: renamed from: a.Gx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0232Gx extends N0 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0232Gx(byte[] bArr, int i) {
        super(bArr);
        this.c = i;
    }

    @Override // a.N0
    public final C0206Fx g(int i, byte[] bArr) {
        switch (this.c) {
            case 0:
                return new C0206Fx(bArr, i, 0);
            default:
                return new C0206Fx(bArr, i, 1);
        }
    }
}
