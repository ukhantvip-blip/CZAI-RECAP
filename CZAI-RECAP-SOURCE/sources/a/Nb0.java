package a;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class Nb0 extends Pb0 {
    @Override // a.Pb0
    public final boolean c(long j, Object obj) {
        return this.f939a.getBoolean(obj, j);
    }

    @Override // a.Pb0
    public final byte d(long j, Object obj) {
        return this.f939a.getByte(obj, j);
    }

    @Override // a.Pb0
    public final double e(long j, Object obj) {
        return this.f939a.getDouble(obj, j);
    }

    @Override // a.Pb0
    public final float f(long j, Object obj) {
        return this.f939a.getFloat(obj, j);
    }

    @Override // a.Pb0
    public final void k(boolean z, Object obj, long j) {
        this.f939a.putBoolean(obj, j, z);
    }

    @Override // a.Pb0
    public final void l(Object obj, long j, byte b) {
        this.f939a.putByte(obj, j, b);
    }

    @Override // a.Pb0
    public final void m(Object obj, long j, double d) {
        this.f939a.putDouble(obj, j, d);
    }

    @Override // a.Pb0
    public final void n(Object obj, long j, float f) {
        this.f939a.putFloat(obj, j, f);
    }

    @Override // a.Pb0
    public final boolean r() {
        if (!super.r()) {
            return false;
        }
        try {
            Class<?> cls = this.f939a.getClass();
            Class cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Rb0.a(th);
            return false;
        }
    }

    @Override // a.Pb0
    public final boolean s() {
        Unsafe unsafe = this.f939a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (Rb0.e() != null) {
                    try {
                        Class<?> cls3 = this.f939a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th) {
                        Rb0.a(th);
                        return false;
                    }
                }
            } catch (Throwable th2) {
                Rb0.a(th2);
            }
        }
        return false;
    }
}
