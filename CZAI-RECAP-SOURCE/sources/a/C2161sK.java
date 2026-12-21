package a;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: a.sK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2161sK extends AbstractC2629yK {
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2161sK(boolean z, int i) {
        super(z);
        this.l = i;
    }

    public static float[] f(String str) {
        return new float[]{Float.valueOf(Float.parseFloat(str)).floatValue()};
    }

    public static int[] g(String str) {
        return new int[]{((Number) AbstractC2629yK.b.c(str)).intValue()};
    }

    public static long[] h(String str) {
        return new long[]{((Number) AbstractC2629yK.d.c(str)).longValue()};
    }

    public static boolean[] i(String str) {
        return new boolean[]{((Boolean) AbstractC2629yK.h.c(str)).booleanValue()};
    }

    @Override // a.AbstractC2629yK
    public final Object a(String str, Bundle bundle) {
        switch (this.l) {
            case 0:
                AbstractC0155Dy.u(bundle, "bundle");
                AbstractC0155Dy.u(str, "key");
                return (boolean[]) bundle.get(str);
            case 1:
                AbstractC0155Dy.u(bundle, "bundle");
                AbstractC0155Dy.u(str, "key");
                return (Boolean) bundle.get(str);
            case 2:
                AbstractC0155Dy.u(bundle, "bundle");
                AbstractC0155Dy.u(str, "key");
                return (float[]) bundle.get(str);
            case 3:
                AbstractC0155Dy.u(bundle, "bundle");
                AbstractC0155Dy.u(str, "key");
                Object obj = bundle.get(str);
                AbstractC0155Dy.s(obj, "null cannot be cast to non-null type kotlin.Float");
                return (Float) obj;
            case 4:
                AbstractC0155Dy.u(bundle, "bundle");
                AbstractC0155Dy.u(str, "key");
                return (int[]) bundle.get(str);
            case 5:
                AbstractC0155Dy.u(bundle, "bundle");
                AbstractC0155Dy.u(str, "key");
                Object obj2 = bundle.get(str);
                AbstractC0155Dy.s(obj2, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) obj2;
            case 6:
                AbstractC0155Dy.u(bundle, "bundle");
                AbstractC0155Dy.u(str, "key");
                return (long[]) bundle.get(str);
            case 7:
                AbstractC0155Dy.u(bundle, "bundle");
                AbstractC0155Dy.u(str, "key");
                Object obj3 = bundle.get(str);
                AbstractC0155Dy.s(obj3, "null cannot be cast to non-null type kotlin.Long");
                return (Long) obj3;
            case 8:
                AbstractC0155Dy.u(bundle, "bundle");
                AbstractC0155Dy.u(str, "key");
                return (String[]) bundle.get(str);
            default:
                AbstractC0155Dy.u(bundle, "bundle");
                AbstractC0155Dy.u(str, "key");
                return (String) bundle.get(str);
        }
    }

    @Override // a.AbstractC2629yK
    public final String b() {
        switch (this.l) {
            case 0:
                return "boolean[]";
            case 1:
                return "boolean";
            case 2:
                return "float[]";
            case 3:
                return "float";
            case 4:
                return "integer[]";
            case 5:
                return "integer";
            case 6:
                return "long[]";
            case 7:
                return "long";
            case 8:
                return "string[]";
            default:
                return "string";
        }
    }

    @Override // a.AbstractC2629yK
    public final Object c(String str) {
        boolean z;
        int i;
        String strSubstring;
        long j;
        switch (this.l) {
            case 0:
                return i(str);
            case 1:
                if (str.equals("true")) {
                    z = true;
                } else {
                    if (!str.equals("false")) {
                        throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                return f(str);
            case 3:
                return Float.valueOf(Float.parseFloat(str));
            case 4:
                return g(str);
            case 5:
                if (AbstractC2298u50.z0(str, "0x", false)) {
                    String strSubstring2 = str.substring(2);
                    AbstractC0155Dy.t(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    AbstractC0129Cy.k(16);
                    i = Integer.parseInt(strSubstring2, 16);
                } else {
                    i = Integer.parseInt(str);
                }
                return Integer.valueOf(i);
            case 6:
                return h(str);
            case 7:
                if (AbstractC2298u50.r0(str, "L", false)) {
                    strSubstring = str.substring(0, str.length() - 1);
                    AbstractC0155Dy.t(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    strSubstring = str;
                }
                if (AbstractC2298u50.z0(str, "0x", false)) {
                    String strSubstring3 = strSubstring.substring(2);
                    AbstractC0155Dy.t(strSubstring3, "this as java.lang.String).substring(startIndex)");
                    AbstractC0129Cy.k(16);
                    j = Long.parseLong(strSubstring3, 16);
                } else {
                    j = Long.parseLong(strSubstring);
                }
                return Long.valueOf(j);
            case 8:
                return new String[]{str};
            default:
                if (str.equals("null")) {
                    return null;
                }
                return str;
        }
    }

    @Override // a.AbstractC2629yK
    public Object d(String str, Object obj) {
        switch (this.l) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return i(str);
                }
                boolean[] zArrI = i(str);
                int length = zArr.length;
                boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
                System.arraycopy(zArrI, 0, zArrCopyOf, length, 1);
                AbstractC0155Dy.r(zArrCopyOf);
                return zArrCopyOf;
            case 1:
            case 3:
            case 5:
            case 7:
            default:
                return super.d(str, obj);
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr == null) {
                    return f(str);
                }
                float[] fArrF = f(str);
                int length2 = fArr.length;
                float[] fArrCopyOf = Arrays.copyOf(fArr, length2 + 1);
                System.arraycopy(fArrF, 0, fArrCopyOf, length2, 1);
                AbstractC0155Dy.r(fArrCopyOf);
                return fArrCopyOf;
            case 4:
                int[] iArr = (int[]) obj;
                int[] iArrG = g(str);
                return iArr != null ? AbstractC1060e9.P0(iArr, iArrG) : iArrG;
            case 6:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return h(str);
                }
                long[] jArrH = h(str);
                int length3 = jArr.length;
                long[] jArrCopyOf = Arrays.copyOf(jArr, length3 + 1);
                System.arraycopy(jArrH, 0, jArrCopyOf, length3, 1);
                AbstractC0155Dy.r(jArrCopyOf);
                return jArrCopyOf;
            case 8:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return new String[]{str};
                }
                int length4 = strArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(strArr, length4 + 1);
                System.arraycopy(new String[]{str}, 0, objArrCopyOf, length4, 1);
                AbstractC0155Dy.r(objArrCopyOf);
                return (String[]) objArrCopyOf;
        }
    }

    @Override // a.AbstractC2629yK
    public final void e(Bundle bundle, String str, Object obj) {
        switch (this.l) {
            case 0:
                AbstractC0155Dy.u(str, "key");
                bundle.putBooleanArray(str, (boolean[]) obj);
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                AbstractC0155Dy.u(str, "key");
                bundle.putBoolean(str, zBooleanValue);
                break;
            case 2:
                AbstractC0155Dy.u(str, "key");
                bundle.putFloatArray(str, (float[]) obj);
                break;
            case 3:
                float fFloatValue = ((Number) obj).floatValue();
                AbstractC0155Dy.u(str, "key");
                bundle.putFloat(str, fFloatValue);
                break;
            case 4:
                AbstractC0155Dy.u(str, "key");
                bundle.putIntArray(str, (int[]) obj);
                break;
            case 5:
                int iIntValue = ((Number) obj).intValue();
                AbstractC0155Dy.u(str, "key");
                bundle.putInt(str, iIntValue);
                break;
            case 6:
                AbstractC0155Dy.u(str, "key");
                bundle.putLongArray(str, (long[]) obj);
                break;
            case 7:
                long jLongValue = ((Number) obj).longValue();
                AbstractC0155Dy.u(str, "key");
                bundle.putLong(str, jLongValue);
                break;
            case 8:
                AbstractC0155Dy.u(str, "key");
                bundle.putStringArray(str, (String[]) obj);
                break;
            default:
                AbstractC0155Dy.u(str, "key");
                bundle.putString(str, (String) obj);
                break;
        }
    }
}
