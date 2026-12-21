package a;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class Gc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0904c9 f468a;
    public final C0904c9 b;
    public final C0904c9 c;

    public Gc0(C0904c9 c0904c9, C0904c9 c0904c10, C0904c9 c0904c11) {
        this.f468a = c0904c9;
        this.b = c0904c10;
        this.c = c0904c11;
    }

    public abstract Hc0 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C0904c9 c0904c9 = this.c;
        Class cls2 = (Class) c0904c9.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(AbstractC2146s70.l(cls.getPackage().getName(), ".", cls.getSimpleName(), "Parcelizer"), false, cls.getClassLoader());
        c0904c9.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        C0904c9 c0904c9 = this.f468a;
        Method method = (Method) c0904c9.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, Gc0.class.getClassLoader()).getDeclaredMethod("read", Gc0.class);
        c0904c9.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C0904c9 c0904c9 = this.b;
        Method method = (Method) c0904c9.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, Gc0.class);
        c0904c9.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((Hc0) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((Hc0) this).e.readParcelable(Hc0.class.getClassLoader());
    }

    public final Ic0 h() {
        String string = ((Hc0) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (Ic0) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((Hc0) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((Hc0) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(Ic0 ic0) {
        if (ic0 == null) {
            ((Hc0) this).e.writeString(null);
            return;
        }
        try {
            ((Hc0) this).e.writeString(b(ic0.getClass()).getName());
            Hc0 hc0A = a();
            try {
                d(ic0.getClass()).invoke(null, ic0, hc0A);
                int i = hc0A.i;
                if (i >= 0) {
                    int i2 = hc0A.d.get(i);
                    Parcel parcel = hc0A.e;
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
                }
                throw ((RuntimeException) e4.getCause());
            }
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(ic0.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
