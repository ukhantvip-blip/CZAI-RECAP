package a;

/* JADX INFO: renamed from: a.Yo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0690Yo implements InterfaceC0804ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1464a;

    public C0690Yo(boolean z) {
        this.f1464a = z;
    }

    @Override // a.InterfaceC0804ax
    public final C0760aL c() {
        return null;
    }

    @Override // a.InterfaceC0804ax
    public final boolean isActive() {
        return this.f1464a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f1464a ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
