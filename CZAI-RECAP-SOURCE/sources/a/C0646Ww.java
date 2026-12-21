package a;

import java.util.Objects;

/* JADX INFO: renamed from: a.Ww, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0646Ww extends AbstractC0205Fw {
    @Override // a.AbstractC0205Fw
    public final /* bridge */ /* synthetic */ AbstractC0205Fw b(Object obj) {
        h(obj);
        return this;
    }

    public final void h(Object obj) {
        obj.getClass();
        a(obj);
    }

    public final AbstractC0672Xw i() {
        int i = this.b;
        if (i == 0) {
            int i2 = AbstractC0672Xw.c;
            return C0927cV.k;
        }
        if (i != 1) {
            AbstractC0672Xw abstractC0672XwO = AbstractC0672Xw.o(this.f430a, i);
            this.b = abstractC0672XwO.size();
            this.c = true;
            return abstractC0672XwO;
        }
        Object obj = this.f430a[0];
        Objects.requireNonNull(obj);
        int i3 = AbstractC0672Xw.c;
        return new C0970d20(obj);
    }
}
