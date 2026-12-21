package a;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: a.ie, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1408ie {
    public static final C1408ie c = new C1408ie();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1969a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, C1330he c1330he, QD qd, Class cls) {
        QD qd2 = (QD) map.get(c1330he);
        if (qd2 == null || qd == qd2) {
            if (qd2 == null) {
                map.put(c1330he, qd);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c1330he.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + qd2 + ", new value " + qd);
    }

    public final C1252ge a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f1969a;
        if (superclass != null) {
            C1252ge c1252geA = (C1252ge) map2.get(superclass);
            if (c1252geA == null) {
                c1252geA = a(superclass, null);
            }
            map.putAll(c1252geA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C1252ge c1252geA2 = (C1252ge) map2.get(cls2);
            if (c1252geA2 == null) {
                c1252geA2 = a(cls2, null);
            }
            for (Map.Entry entry : c1252geA2.b.entrySet()) {
                b(map, (C1330he) entry.getKey(), (QD) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            FM fm = (FM) method.getAnnotation(FM.class);
            if (fm != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!ZD.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                QD qdValue = fm.value();
                if (parameterTypes.length > 1) {
                    if (!QD.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (qdValue != QD.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new C1330he(method, i), qdValue, cls);
                z = true;
            }
        }
        C1252ge c1252ge = new C1252ge(map);
        map2.put(cls, c1252ge);
        this.b.put(cls, Boolean.valueOf(z));
        return c1252ge;
    }
}
