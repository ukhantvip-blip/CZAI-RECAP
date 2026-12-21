package a;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: a.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1174fe implements InterfaceC0078Az, InterfaceC1096ee {
    public static final Map b;
    public static final HashMap c;
    public static final LinkedHashMap d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f1825a;

    static {
        List listL0 = AbstractC0394Ne.l0(InterfaceC0695Yt.class, InterfaceC0721Zt.class, InterfaceC1035du.class, InterfaceC1113eu.class, InterfaceC1191fu.class, InterfaceC1269gu.class, InterfaceC1347hu.class, InterfaceC1423iu.class, C0319Kg.class, C0319Kg.class, C0319Kg.class, C0319Kg.class, InterfaceC0801au.class, C0319Kg.class, C0319Kg.class, C0319Kg.class, C0319Kg.class, C0319Kg.class, C0319Kg.class, C0319Kg.class, C0319Kg.class, C0319Kg.class, InterfaceC0958cu.class);
        ArrayList arrayList = new ArrayList(AbstractC0420Oe.r0(listL0));
        int i = 0;
        for (Object obj : listL0) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC0394Ne.q0();
                throw null;
            }
            arrayList.add(new TO((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        b = AbstractC1224gG.q0(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        AbstractC0155Dy.t(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            AbstractC0155Dy.r(str);
            sb.append(AbstractC1753n50.m1(str, '.', str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1224gG.j0(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            linkedHashMap.put(key, AbstractC1753n50.m1(str2, '.', str2));
        }
        d = linkedHashMap;
    }

    public C1174fe(Class cls) {
        AbstractC0155Dy.u(cls, "jClass");
        this.f1825a = cls;
    }

    @Override // a.InterfaceC1096ee
    public final Class b() {
        return this.f1825a;
    }

    public final String c() {
        String str;
        Class cls = this.f1825a;
        AbstractC0155Dy.u(cls, "jClass");
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        boolean zIsArray = cls.isArray();
        HashMap map = c;
        if (!zIsArray) {
            String str2 = (String) map.get(cls.getName());
            return str2 == null ? cls.getCanonicalName() : str2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (str = (String) map.get(componentType.getName())) != null) {
            strConcat = str.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final String d() {
        String str;
        Class cls = this.f1825a;
        AbstractC0155Dy.u(cls, "jClass");
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            LinkedHashMap linkedHashMap = d;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(cls.getName());
                return str2 == null ? cls.getSimpleName() : str2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return AbstractC1753n50.l1(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return AbstractC1753n50.k1(simpleName, '$', simpleName);
        }
        return AbstractC1753n50.l1(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    public final boolean e(Object obj) {
        Class clsM = this.f1825a;
        AbstractC0155Dy.u(clsM, "jClass");
        Map map = b;
        AbstractC0155Dy.s(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(clsM);
        if (num != null) {
            return Ua0.O(num.intValue(), obj);
        }
        if (clsM.isPrimitive()) {
            clsM = AbstractC2127rx.M(OU.a(clsM));
        }
        return clsM.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1174fe) && AbstractC2127rx.M(this).equals(AbstractC2127rx.M((InterfaceC0078Az) obj));
    }

    public final int hashCode() {
        return AbstractC2127rx.M(this).hashCode();
    }

    public final String toString() {
        return this.f1825a.toString() + " (Kotlin reflection is not available)";
    }
}
