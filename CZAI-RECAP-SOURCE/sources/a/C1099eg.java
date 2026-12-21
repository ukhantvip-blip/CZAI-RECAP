package a;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: a.eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1099eg extends AbstractMap implements Serializable {
    public static final Object k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object f1780a;
    public transient int[] b;
    public transient Object[] c;
    public transient Object[] d;
    public transient int e;
    public transient int f;
    public transient C0787ag g;
    public transient C0787ag h;
    public transient C1022dg j;

    public static C1099eg a(int i) {
        C1099eg c1099eg = new C1099eg();
        if (!(i >= 0)) {
            throw new IllegalArgumentException("Expected size must be >= 0");
        }
        c1099eg.e = Math.min(Math.max(i, 1), 1073741823);
        return c1099eg;
    }

    public final Map b() {
        Object obj = this.f1780a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final int c() {
        return (1 << (this.e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (g()) {
            return;
        }
        this.e += 32;
        Map mapB = b();
        if (mapB != null) {
            this.e = Math.min(Math.max(size(), 3), 1073741823);
            mapB.clear();
            this.f1780a = null;
            this.f = 0;
            return;
        }
        Arrays.fill(k(), 0, this.f, (Object) null);
        Arrays.fill(l(), 0, this.f, (Object) null);
        Object obj = this.f1780a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(j(), 0, this.f, 0);
        this.f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsKey(obj);
        }
        return d(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsValue(obj);
        }
        for (int i = 0; i < this.f; i++) {
            if (AbstractC0128Cx.r(obj, l()[i])) {
                return true;
            }
        }
        return false;
    }

    public final int d(Object obj) {
        if (g()) {
            return -1;
        }
        int iH0 = Cf0.h0(obj);
        int iC = c();
        Object obj2 = this.f1780a;
        Objects.requireNonNull(obj2);
        int iH = AbstractC0649Wz.H(iH0 & iC, obj2);
        if (iH == 0) {
            return -1;
        }
        int i = ~iC;
        int i2 = iH0 & i;
        do {
            int i3 = iH - 1;
            int i4 = j()[i3];
            if ((i4 & i) == i2 && AbstractC0128Cx.r(obj, k()[i3])) {
                return i3;
            }
            iH = i4 & iC;
        } while (iH != 0);
        return -1;
    }

    public final void e(int i, int i2) {
        Object obj = this.f1780a;
        Objects.requireNonNull(obj);
        int[] iArrJ = j();
        Object[] objArrK = k();
        Object[] objArrL = l();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrK[i] = null;
            objArrL[i] = null;
            iArrJ[i] = 0;
            return;
        }
        Object obj2 = objArrK[i3];
        objArrK[i] = obj2;
        objArrL[i] = objArrL[i3];
        objArrK[i3] = null;
        objArrL[i3] = null;
        iArrJ[i] = iArrJ[i3];
        iArrJ[i3] = 0;
        int iH0 = Cf0.h0(obj2) & i2;
        int iH = AbstractC0649Wz.H(iH0, obj);
        if (iH == size) {
            AbstractC0649Wz.I(iH0, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrJ[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrJ[i4] = AbstractC0649Wz.B(i5, i + 1, i2);
                return;
            }
            iH = i6;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0787ag c0787ag = this.h;
        if (c0787ag != null) {
            return c0787ag;
        }
        C0787ag c0787ag2 = new C0787ag(this, 0);
        this.h = c0787ag2;
        return c0787ag2;
    }

    public final boolean g() {
        return this.f1780a == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.get(obj);
        }
        int iD = d(obj);
        if (iD == -1) {
            return null;
        }
        return l()[iD];
    }

    public final Object i(Object obj) {
        boolean zG = g();
        Object obj2 = k;
        if (zG) {
            return obj2;
        }
        int iC = c();
        Object obj3 = this.f1780a;
        Objects.requireNonNull(obj3);
        int iF = AbstractC0649Wz.F(obj, null, iC, obj3, j(), k(), null);
        if (iF == -1) {
            return obj2;
        }
        Object obj4 = l()[iF];
        e(iF, iC);
        this.f--;
        this.e += 32;
        return obj4;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int[] j() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] k() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C0787ag c0787ag = this.g;
        if (c0787ag != null) {
            return c0787ag;
        }
        C0787ag c0787ag2 = new C0787ag(this, 1);
        this.g = c0787ag2;
        return c0787ag2;
    }

    public final Object[] l() {
        Object[] objArr = this.d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int m(int i, int i2, int i3, int i4) {
        Object objM = AbstractC0649Wz.m(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            AbstractC0649Wz.I(i3 & i5, i4 + 1, objM);
        }
        Object obj = this.f1780a;
        Objects.requireNonNull(obj);
        int[] iArrJ = j();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = AbstractC0649Wz.H(i6, obj);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrJ[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iH2 = AbstractC0649Wz.H(i10, objM);
                AbstractC0649Wz.I(i10, iH, objM);
                iArrJ[i7] = AbstractC0649Wz.B(i9, iH2, i5);
                iH = i8 & i;
            }
        }
        this.f1780a = objM;
        this.e = AbstractC0649Wz.B(this.e, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x0104 A[LOOP:1: B:42:0x00ed->B:45:0x0104, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8 A[EDGE_INSN: B:66:0x00e8->B:40:0x00e8 BREAK  A[LOOP:1: B:42:0x00ed->B:45:0x0104], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0102 -> B:40:0x00e8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r21, java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.C1099eg.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.remove(obj);
        }
        Object objI = i(obj);
        if (objI == k) {
            return null;
        }
        return objI;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapB = b();
        return mapB != null ? mapB.size() : this.f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C1022dg c1022dg = this.j;
        if (c1022dg != null) {
            return c1022dg;
        }
        C1022dg c1022dg2 = new C1022dg(this);
        this.j = c1022dg2;
        return c1022dg2;
    }
}
