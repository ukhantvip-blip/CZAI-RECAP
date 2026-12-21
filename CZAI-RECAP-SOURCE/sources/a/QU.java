package a;

/* JADX INFO: loaded from: classes2.dex */
public final class QU extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SU f991a;
    public final /* synthetic */ CharSequence b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QU(SU su, CharSequence charSequence, int i) {
        super(0);
        this.f991a = su;
        this.b = charSequence;
        this.c = i;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        return this.f991a.b(this.b, this.c);
    }
}
