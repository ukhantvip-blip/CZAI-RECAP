package a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: a.pA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1918pA {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f2328a;
    public final Map b;
    public final Class c;

    public AbstractC1918pA(Class cls, C1202g2... c1202g2Arr) {
        this.f2328a = cls;
        HashMap map = new HashMap();
        for (C1202g2 c1202g2 : c1202g2Arr) {
            boolean zContainsKey = map.containsKey(c1202g2.f1844a);
            Class cls2 = c1202g2.f1844a;
            if (zContainsKey) {
                throw new IllegalArgumentException(J7.g(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map.put(cls2, c1202g2);
        }
        if (c1202g2Arr.length > 0) {
            this.c = c1202g2Arr[0].f1844a;
        } else {
            this.c = Void.class;
        }
        this.b = Collections.unmodifiableMap(map);
    }

    public int a() {
        return 1;
    }

    public abstract String b();

    public final Object c(AbstractC1742n0 abstractC1742n0, Class cls) {
        C1202g2 c1202g2 = (C1202g2) this.b.get(cls);
        if (c1202g2 != null) {
            return c1202g2.a(abstractC1742n0);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract AbstractC1840oA d();

    public abstract EnumC0545Sz e();

    public abstract AbstractC1742n0 f(AbstractC0366Mc abstractC0366Mc);

    public abstract void g(AbstractC1742n0 abstractC1742n0);
}
