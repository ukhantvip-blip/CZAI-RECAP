package a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WY implements InterfaceC1154fO {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1341a;
    public final List b;
    public Float c = null;
    public Float d = null;
    public KY e = null;
    public KY f = null;

    public WY(int i, List list) {
        this.f1341a = i;
        this.b = list;
    }

    @Override // a.InterfaceC1154fO
    public final boolean A() {
        return this.b.contains(this);
    }
}
