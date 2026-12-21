package a;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: a.fG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1146fG extends T90 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1146fG(Iterator it, int i) {
        super(it);
        this.b = i;
    }

    @Override // a.T90
    public final Object a(Object obj) {
        switch (this.b) {
            case 0:
                return ((Map.Entry) obj).getKey();
            default:
                return ((Map.Entry) obj).getValue();
        }
    }
}
