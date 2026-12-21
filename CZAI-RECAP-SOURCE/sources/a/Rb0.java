package a;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class Rb0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f1057a;
    public static final Class b;
    public static final Pb0 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    static {
        Unsafe unsafeM = m();
        f1057a = unsafeM;
        b = AbstractC1750n4.f2212a;
        boolean zF = f(Long.TYPE);
        boolean zF2 = f(Integer.TYPE);
        Pb0 nb0 = null;
        if (unsafeM != null) {
            if (!AbstractC1750n4.a()) {
                nb0 = new Nb0(unsafeM);
            } else if (zF) {
                nb0 = new Lb0(unsafeM, 1);
            } else if (zF2) {
                nb0 = new Lb0(unsafeM, 0);
            }
        }
        c = nb0;
        d = nb0 == null ? false : nb0.s();
        e = nb0 == null ? false : nb0.r();
        f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field fieldE = e();
        if (fieldE != null && nb0 != null) {
            nb0.j(fieldE);
        }
        g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(Rb0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return f1057a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static int c(Class cls) {
        if (e) {
            return c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (e) {
            c.b(cls);
        }
    }

    public static Field e() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC1750n4.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static boolean f(Class cls) {
        if (!AbstractC1750n4.a()) {
            return false;
        }
        try {
            Class cls2 = b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte g(byte[] bArr, long j) {
        return c.d(f + j, bArr);
    }

    public static byte h(long j, Object obj) {
        return (byte) ((c.g((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static byte i(long j, Object obj) {
        return (byte) ((c.g((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static int j(long j, Object obj) {
        return c.g(j, obj);
    }

    public static long k(long j, Object obj) {
        return c.h(j, obj);
    }

    public static Object l(long j, Object obj) {
        return c.i(j, obj);
    }

    public static Unsafe m() {
        try {
            return (Unsafe) AccessController.doPrivileged(new Jb0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void n(boolean z, Object obj, long j) {
        c.k(z, obj, j);
    }

    public static void o(byte[] bArr, long j, byte b2) {
        c.l(bArr, f + j, b2);
    }

    public static void p(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int iG = c.g(j2, obj);
        int i = ((~((int) j)) & 3) << 3;
        t(((255 & b2) << i) | (iG & (~(255 << i))), j2, obj);
    }

    public static void q(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        t(((255 & b2) << i) | (c.g(j2, obj) & (~(255 << i))), j2, obj);
    }

    public static void r(Object obj, long j, double d2) {
        c.m(obj, j, d2);
    }

    public static void s(Object obj, long j, float f2) {
        c.n(obj, j, f2);
    }

    public static void t(int i, long j, Object obj) {
        c.o(i, j, obj);
    }

    public static void u(Object obj, long j, long j2) {
        c.p(obj, j, j2);
    }

    public static void v(long j, Object obj, Object obj2) {
        c.q(j, obj, obj2);
    }
}
