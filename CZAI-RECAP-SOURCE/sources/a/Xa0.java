package a;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Xa0 extends AbstractC1194fx {
    public static Class l = null;
    public static Constructor m = null;
    public static Method n = null;
    public static Method o = null;
    public static boolean p = false;
    public final Class e;
    public final Constructor f;
    public final Method g;
    public final Method h;
    public final Method i;
    public final Method j;
    public final Method k;

    public Xa0() throws NoSuchMethodException {
        Method methodK0;
        Constructor<?> constructor;
        Method methodJ0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodJ0 = j0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodK0 = k0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodK0 = null;
            constructor = null;
            methodJ0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.e = cls;
        this.f = constructor;
        this.g = methodJ0;
        this.h = method;
        this.i = method2;
        this.j = method3;
        this.k = methodK0;
    }

    public static boolean c0(String str, boolean z, int i, Object obj) throws NoSuchMethodException {
        g0();
        try {
            return ((Boolean) n.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public static void g0() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (p) {
            return;
        }
        p = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        m = constructor;
        l = cls;
        n = method2;
        o = method;
    }

    public static Method j0(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public final void a0(Object obj) {
        try {
            this.j.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean b0(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.g.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface d0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.e, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.k.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final Typeface e0(Context context, C2357ut c2357ut, Resources resources) throws NoSuchMethodException {
        g0();
        try {
            Object objNewInstance = m.newInstance(null);
            for (C2435vt c2435vt : c2357ut.f2636a) {
                File fileT = AbstractC2127rx.T(context);
                if (fileT == null) {
                    return null;
                }
                try {
                    if (!AbstractC2127rx.w(fileT, resources, c2435vt.f)) {
                        return null;
                    }
                    if (!c0(fileT.getPath(), c2435vt.c, c2435vt.b, objNewInstance)) {
                        return null;
                    }
                    fileT.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileT.delete();
                }
            }
            g0();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) l, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) o.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final boolean f0(Object obj) {
        try {
            return ((Boolean) this.i.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean h0() {
        Method method = this.g;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object i0() {
        try {
            return this.f.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method k0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // a.AbstractC1194fx
    public final Typeface l(Context context, C2357ut c2357ut, Resources resources) {
        if (!h0()) {
            return e0(context, c2357ut, resources);
        }
        Object objI0 = i0();
        if (objI0 == null) {
            return null;
        }
        for (C2435vt c2435vt : c2357ut.f2636a) {
            if (!b0(context, objI0, c2435vt.f2696a, c2435vt.e, c2435vt.b, c2435vt.c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c2435vt.d))) {
                a0(objI0);
                return null;
            }
        }
        if (f0(objI0)) {
            return d0(objI0);
        }
        return null;
    }

    @Override // a.AbstractC1194fx
    public final Typeface m(Context context, C0176Et[] c0176EtArr) {
        Typeface typefaceD0;
        boolean zBooleanValue;
        if (c0176EtArr.length < 1) {
            return null;
        }
        if (!h0()) {
            C0176Et c0176EtP = p(c0176EtArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c0176EtP.f367a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c0176EtP.c).setItalic(c0176EtP.d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (C0176Et c0176Et : c0176EtArr) {
            if (c0176Et.e == 0) {
                Uri uri = c0176Et.f367a;
                if (!map.containsKey(uri)) {
                    map.put(uri, AbstractC2127rx.a0(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objI0 = i0();
        if (objI0 == null) {
            return null;
        }
        int length = c0176EtArr.length;
        int i = 0;
        boolean z = false;
        while (i < length) {
            C0176Et c0176Et2 = c0176EtArr[i];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(c0176Et2.f367a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.h.invoke(objI0, byteBuffer, Integer.valueOf(c0176Et2.b), null, Integer.valueOf(c0176Et2.c), Integer.valueOf(c0176Et2.d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    a0(objI0);
                    return null;
                }
                z = true;
            }
            i++;
            z = z;
        }
        if (!z) {
            a0(objI0);
            return null;
        }
        if (f0(objI0) && (typefaceD0 = d0(objI0)) != null) {
            return Typeface.create(typefaceD0, 0);
        }
        return null;
    }

    @Override // a.AbstractC1194fx
    public final Typeface n(Context context, Resources resources, int i, String str) {
        if (!h0()) {
            return super.n(context, resources, i, str);
        }
        Object objI0 = i0();
        if (objI0 == null) {
            return null;
        }
        if (!b0(context, objI0, str, 0, -1, -1, null)) {
            a0(objI0);
            return null;
        }
        if (f0(objI0)) {
            return d0(objI0);
        }
        return null;
    }
}
