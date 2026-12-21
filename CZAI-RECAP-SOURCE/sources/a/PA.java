package a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PA implements InterfaceC1579ku, Serializable {
    private final int arity;

    public PA(int i) {
        this.arity = i;
    }

    @Override // a.InterfaceC1579ku
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        OU.f875a.getClass();
        String strA = PU.a(this);
        AbstractC0155Dy.t(strA, "renderLambdaToString(...)");
        return strA;
    }
}
