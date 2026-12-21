package a;

import androidx.media3.common.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: a.yu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2670yu extends AbstractC1742n0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC2670yu> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C2336ub0 unknownFields;

    public AbstractC2670yu() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C2336ub0.f;
    }

    public static void g(AbstractC2670yu abstractC2670yu) throws C0414Ny {
        if (!o(abstractC2670yu, true)) {
            throw new C0414Ny(new C2025qb0().getMessage());
        }
    }

    public static AbstractC2670yu l(Class cls) {
        AbstractC2670yu abstractC2670yuA = defaultInstanceMap.get(cls);
        if (abstractC2670yuA == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC2670yuA = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC2670yuA == null) {
            abstractC2670yuA = ((AbstractC2670yu) Rb0.b(cls)).a();
            if (abstractC2670yuA == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC2670yuA);
        }
        return abstractC2670yuA;
    }

    public static Object n(Object obj, Method method, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final boolean o(AbstractC2670yu abstractC2670yu, boolean z) {
        byte bByteValue = ((Byte) abstractC2670yu.k(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C1004dT c1004dT = C1004dT.c;
        c1004dT.getClass();
        boolean zC = c1004dT.a(abstractC2670yu.getClass()).c(abstractC2670yu);
        if (z) {
            abstractC2670yu.k(2);
        }
        return zC;
    }

    public static AbstractC2670yu u(AbstractC2670yu abstractC2670yu, AbstractC0366Mc abstractC0366Mc, C0173Eq c0173Eq) throws C0414Ny {
        C0315Kc c0315Kc = (C0315Kc) abstractC0366Mc;
        C0109Ce c0109CeK = AbstractC0213Ge.k(c0315Kc.d, c0315Kc.l(), c0315Kc.size(), true);
        AbstractC2670yu abstractC2670yuV = v(abstractC2670yu, c0109CeK, c0173Eq);
        c0109CeK.c(0);
        g(abstractC2670yuV);
        return abstractC2670yuV;
    }

    public static AbstractC2670yu v(AbstractC2670yu abstractC2670yu, AbstractC0213Ge abstractC0213Ge, C0173Eq c0173Eq) throws C0414Ny {
        AbstractC2670yu abstractC2670yuT = abstractC2670yu.t();
        try {
            C1004dT c1004dT = C1004dT.c;
            c1004dT.getClass();
            EY eyA = c1004dT.a(abstractC2670yuT.getClass());
            C0239He c0239He = (C0239He) abstractC0213Ge.d;
            if (c0239He == null) {
                c0239He = new C0239He(abstractC0213Ge);
            }
            eyA.j(abstractC2670yuT, c0239He, c0173Eq);
            eyA.b(abstractC2670yuT);
            return abstractC2670yuT;
        } catch (C0414Ny e) {
            if (e.f846a) {
                throw new C0414Ny(e.getMessage(), e);
            }
            throw e;
        } catch (C2025qb0 e2) {
            throw new C0414Ny(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof C0414Ny) {
                throw ((C0414Ny) e3.getCause());
            }
            throw new C0414Ny(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof C0414Ny) {
                throw ((C0414Ny) e4.getCause());
            }
            throw e4;
        }
    }

    public static void w(Class cls, AbstractC2670yu abstractC2670yu) {
        abstractC2670yu.r();
        defaultInstanceMap.put(cls, abstractC2670yu);
    }

    @Override // a.AbstractC1742n0
    public final int b(EY ey) {
        int iE;
        int iE2;
        if (p()) {
            if (ey == null) {
                C1004dT c1004dT = C1004dT.c;
                c1004dT.getClass();
                iE2 = c1004dT.a(getClass()).e(this);
            } else {
                iE2 = ey.e(this);
            }
            if (iE2 >= 0) {
                return iE2;
            }
            throw new IllegalStateException(LM.h(iE2, "serialized size must be non-negative, was "));
        }
        int i = this.memoizedSerializedSize;
        if ((i & Log.LOG_LEVEL_OFF) != Integer.MAX_VALUE) {
            return i & Log.LOG_LEVEL_OFF;
        }
        if (ey == null) {
            C1004dT c1004dT2 = C1004dT.c;
            c1004dT2.getClass();
            iE = c1004dT2.a(getClass()).e(this);
        } else {
            iE = ey.e(this);
        }
        x(iE);
        return iE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1004dT c1004dT = C1004dT.c;
        c1004dT.getClass();
        return c1004dT.a(getClass()).d(this, (AbstractC2670yu) obj);
    }

    @Override // a.AbstractC1742n0
    public final void f(C0265Ie c0265Ie) {
        C1004dT c1004dT = C1004dT.c;
        c1004dT.getClass();
        EY eyA = c1004dT.a(getClass());
        Q1 q1 = c0265Ie.p;
        if (q1 == null) {
            q1 = new Q1(c0265Ie);
        }
        eyA.h(this, q1);
    }

    public final void h() {
        this.memoizedHashCode = 0;
    }

    public final int hashCode() {
        if (p()) {
            C1004dT c1004dT = C1004dT.c;
            c1004dT.getClass();
            return c1004dT.a(getClass()).g(this);
        }
        if (this.memoizedHashCode == 0) {
            C1004dT c1004dT2 = C1004dT.c;
            c1004dT2.getClass();
            this.memoizedHashCode = c1004dT2.a(getClass()).g(this);
        }
        return this.memoizedHashCode;
    }

    public final void i() {
        x(Log.LOG_LEVEL_OFF);
    }

    public final AbstractC2358uu j() {
        return (AbstractC2358uu) k(5);
    }

    public abstract Object k(int i);

    @Override // a.TG
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final AbstractC2670yu a() {
        return (AbstractC2670yu) k(6);
    }

    public final boolean p() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void q() {
        C1004dT c1004dT = C1004dT.c;
        c1004dT.getClass();
        c1004dT.a(getClass()).b(this);
        r();
    }

    public final void r() {
        this.memoizedSerializedSize &= Log.LOG_LEVEL_OFF;
    }

    @Override // a.AbstractC1742n0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final AbstractC2358uu d() {
        return (AbstractC2358uu) k(5);
    }

    public final AbstractC2670yu t() {
        return (AbstractC2670yu) k(4);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = UG.f1218a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        UG.c(this, sb, 0);
        return sb.toString();
    }

    public final void x(int i) {
        if (i < 0) {
            throw new IllegalStateException(LM.h(i, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i & Log.LOG_LEVEL_OFF) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    public final AbstractC2358uu y() {
        AbstractC2358uu abstractC2358uu = (AbstractC2358uu) k(5);
        abstractC2358uu.g(this);
        return abstractC2358uu;
    }
}
