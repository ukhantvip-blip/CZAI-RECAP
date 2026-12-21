package a;

/* JADX INFO: renamed from: a.n00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1743n00 implements InterfaceC0304Jr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1665m00 f2207a;

    public C1743n00(InterfaceC1665m00 interfaceC1665m00) {
        this.f2207a = interfaceC1665m00;
    }

    @Override // a.InterfaceC0304Jr
    public final Object emit(Object obj, InterfaceC1567ki interfaceC1567ki) {
        Object objH = this.f2207a.h(interfaceC1567ki, obj);
        return objH == EnumC0684Yi.f1459a ? objH : C2258tb0.f2566a;
    }
}
