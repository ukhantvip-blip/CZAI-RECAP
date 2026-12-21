package a;

import androidx.media3.common.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: a.zu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2748zu extends AbstractC1820o0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC2748zu> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C2414vb0 unknownFields;

    public AbstractC2748zu() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C2414vb0.f;
    }

    public static AbstractC2748zu g(Class cls) {
        AbstractC2748zu abstractC2748zu = defaultInstanceMap.get(cls);
        if (abstractC2748zu == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC2748zu = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC2748zu == null) {
            abstractC2748zu = (AbstractC2748zu) ((AbstractC2748zu) Sb0.b(cls)).f(6);
            if (abstractC2748zu == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC2748zu);
        }
        return abstractC2748zu;
    }

    public static Object h(Object obj, Method method, Object... objArr) {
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

    public static final boolean i(AbstractC2748zu abstractC2748zu, boolean z) {
        byte bByteValue = ((Byte) abstractC2748zu.f(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C1081eT c1081eT = C1081eT.c;
        c1081eT.getClass();
        boolean zC = c1081eT.a(abstractC2748zu.getClass()).c(abstractC2748zu);
        if (z) {
            abstractC2748zu.f(2);
        }
        return zC;
    }

    public static void m(Class cls, AbstractC2748zu abstractC2748zu) {
        abstractC2748zu.k();
        defaultInstanceMap.put(cls, abstractC2748zu);
    }

    @Override // a.AbstractC1820o0
    public final int a() {
        return b(null);
    }

    @Override // a.AbstractC1820o0
    public final int b(FY fy) {
        int iE;
        int iE2;
        if (j()) {
            if (fy == null) {
                C1081eT c1081eT = C1081eT.c;
                c1081eT.getClass();
                iE2 = c1081eT.a(getClass()).e(this);
            } else {
                iE2 = fy.e(this);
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
        if (fy == null) {
            C1081eT c1081eT2 = C1081eT.c;
            c1081eT2.getClass();
            iE = c1081eT2.a(getClass()).e(this);
        } else {
            iE = fy.e(this);
        }
        n(iE);
        return iE;
    }

    @Override // a.AbstractC1820o0
    public final void c(C0317Ke c0317Ke) {
        C1081eT c1081eT = C1081eT.c;
        c1081eT.getClass();
        FY fyA = c1081eT.a(getClass());
        Q1 q1 = c0317Ke.y;
        if (q1 == null) {
            q1 = new Q1(c0317Ke);
        }
        fyA.h(this, q1);
    }

    public final void d() {
        this.memoizedHashCode = 0;
    }

    public final void e() {
        n(Log.LOG_LEVEL_OFF);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1081eT c1081eT = C1081eT.c;
        c1081eT.getClass();
        return c1081eT.a(getClass()).d(this, (AbstractC2748zu) obj);
    }

    public abstract Object f(int i);

    public final int hashCode() {
        if (j()) {
            C1081eT c1081eT = C1081eT.c;
            c1081eT.getClass();
            return c1081eT.a(getClass()).g(this);
        }
        if (this.memoizedHashCode == 0) {
            C1081eT c1081eT2 = C1081eT.c;
            c1081eT2.getClass();
            this.memoizedHashCode = c1081eT2.a(getClass()).g(this);
        }
        return this.memoizedHashCode;
    }

    public final boolean j() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void k() {
        this.memoizedSerializedSize &= Log.LOG_LEVEL_OFF;
    }

    public final AbstractC2748zu l() {
        return (AbstractC2748zu) f(4);
    }

    public final void n(int i) {
        if (i < 0) {
            throw new IllegalStateException(LM.h(i, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i & Log.LOG_LEVEL_OFF) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = VG.f1274a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        VG.c(this, sb, 0);
        return sb.toString();
    }
}
