package a;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.Xml;
import com.recapai.app.ui.theme.CrownDrawing;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: a.rg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2110rg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2459a;
    public Object b;

    public /* synthetic */ C2110rg(int i, Object obj) {
        this.f2459a = i;
        this.b = obj;
    }

    public static C2110rg d(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        int i2;
        int color;
        float f;
        float f2;
        Object radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        int i3;
        TypedArray typedArrayObtainStyledAttributes;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                return new C2110rg(obj, Cif.b(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        int[] iArr = AT.d;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSetAsAttributeSet, iArr) : theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr, 0, 0);
        float f3 = !AbstractC2438vw.Z(xml, "startX") ? 0.0f : typedArrayObtainAttributes.getFloat(8, CrownDrawing.CENTER_Y_DP);
        float f4 = !AbstractC2438vw.Z(xml, "startY") ? 0.0f : typedArrayObtainAttributes.getFloat(9, CrownDrawing.CENTER_Y_DP);
        float f5 = !AbstractC2438vw.Z(xml, "endX") ? 0.0f : typedArrayObtainAttributes.getFloat(10, CrownDrawing.CENTER_Y_DP);
        float f6 = !AbstractC2438vw.Z(xml, "endY") ? 0.0f : typedArrayObtainAttributes.getFloat(11, CrownDrawing.CENTER_Y_DP);
        float f7 = !AbstractC2438vw.Z(xml, "centerX") ? 0.0f : typedArrayObtainAttributes.getFloat(3, CrownDrawing.CENTER_Y_DP);
        float f8 = !AbstractC2438vw.Z(xml, "centerY") ? 0.0f : typedArrayObtainAttributes.getFloat(4, CrownDrawing.CENTER_Y_DP);
        int i4 = !AbstractC2438vw.Z(xml, "type") ? 0 : typedArrayObtainAttributes.getInt(2, 0);
        int color2 = !AbstractC2438vw.Z(xml, "startColor") ? 0 : typedArrayObtainAttributes.getColor(0, 0);
        boolean Z = AbstractC2438vw.Z(xml, "centerColor");
        int color3 = !AbstractC2438vw.Z(xml, "centerColor") ? 0 : typedArrayObtainAttributes.getColor(7, 0);
        if (AbstractC2438vw.Z(xml, "endColor")) {
            i2 = 0;
            color = typedArrayObtainAttributes.getColor(1, 0);
        } else {
            i2 = 0;
            color = 0;
        }
        if (AbstractC2438vw.Z(xml, "tileMode")) {
            i2 = typedArrayObtainAttributes.getInt(6, i2);
        }
        float f9 = !AbstractC2438vw.Z(xml, "gradientRadius") ? CrownDrawing.CENTER_Y_DP : typedArrayObtainAttributes.getFloat(5, CrownDrawing.CENTER_Y_DP);
        typedArrayObtainAttributes.recycle();
        int depth = xml.getDepth() + 1;
        float f10 = f9;
        ArrayList arrayList = new ArrayList(20);
        float f11 = f7;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f6;
            if (next2 == 1) {
                f2 = f5;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f5;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                int[] iArr2 = AT.e;
                if (theme == null) {
                    typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSetAsAttributeSet, iArr2);
                    i3 = 0;
                } else {
                    i3 = 0;
                    typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSetAsAttributeSet, iArr2, 0, 0);
                }
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i3);
                boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayObtainStyledAttributes.getColor(0, 0);
                float f12 = typedArrayObtainStyledAttributes.getFloat(1, CrownDrawing.CENTER_Y_DP);
                typedArrayObtainStyledAttributes.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f12));
            }
            f6 = f;
            f5 = f2;
        }
        C0522Sc c0522Sc = arrayList2.size() > 0 ? new C0522Sc(arrayList2, arrayList) : null;
        if (c0522Sc == null) {
            c0522Sc = Z ? new C0522Sc(color2, color3, color) : new C0522Sc(color2, color);
        }
        if (i4 == 1) {
            float f13 = f8;
            if (f10 <= CrownDrawing.CENTER_Y_DP) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            if (i2 != 1) {
                tileMode = i2 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f11, f13, f10, c0522Sc.f1119a, c0522Sc.b, tileMode);
        } else if (i4 != 2) {
            if (i2 != 1) {
                tileMode2 = i2 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            radialGradient = new LinearGradient(f3, f4, f2, f, c0522Sc.f1119a, c0522Sc.b, tileMode2);
        } else {
            radialGradient = new SweepGradient(f11, f8, c0522Sc.f1119a, c0522Sc.b);
        }
        return new C2110rg(radialGradient, 0);
    }

    public Object a() {
        int i = this.f2459a;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = (Object[]) this.b;
        Object obj = objArr[i2];
        AbstractC0155Dy.s(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i2] = null;
        this.f2459a--;
        return obj;
    }

    public void b(long j) {
        int i = this.f2459a;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.b)[i2] == j) {
                return;
            }
        }
        int i3 = this.f2459a;
        long[] jArr = (long[]) this.b;
        if (i3 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i3 + 1, jArr.length * 2));
            AbstractC0155Dy.t(jArrCopyOf, "copyOf(this, newSize)");
            this.b = jArrCopyOf;
        }
        ((long[]) this.b)[i3] = j;
        if (i3 >= this.f2459a) {
            this.f2459a = i3 + 1;
        }
    }

    public C2307uA c(Float f, int i) {
        C2307uA c2307uA;
        int iNumberOfTrailingZeros;
        C2307uA c2307uA2 = new C2307uA(f, AbstractC2430vo.d);
        GI gi = (GI) this.b;
        gi.getClass();
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 >>> 7;
        int i4 = i2 & 127;
        int i5 = gi.d;
        int i6 = i3 & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = gi.f454a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            int i10 = i7;
            long j = (((-i9) >> 63) & (jArr[i8 + 1] << (64 - i9))) | (jArr[i8] >>> i9);
            long j2 = i4;
            c2307uA = c2307uA2;
            long j3 = j ^ (j2 * 72340172838076673L);
            long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j4 != 0) {
                    iNumberOfTrailingZeros = (i6 + (Long.numberOfTrailingZeros(j4) >> 3)) & i5;
                    if (gi.b[iNumberOfTrailingZeros] == i) {
                        break loop0;
                    }
                    j4 &= j4 - 1;
                }
            }
            if ((((~j) << 6) & j & (-9187201950435737472L)) != 0) {
                int iA = gi.a(i3);
                if (gi.f == 0 && ((gi.f454a[iA >> 3] >> ((iA & 7) << 3)) & 255) != 254) {
                    int i11 = gi.d;
                    if (i11 <= 8 || Long.compareUnsigned(((long) gi.e) * 32, ((long) i11) * 25) > 0) {
                        gi.d(AY.b(gi.d));
                    } else {
                        gi.d(AY.b(gi.d));
                    }
                    iA = gi.a(i3);
                }
                iNumberOfTrailingZeros = iA;
                gi.e++;
                int i12 = gi.f;
                long[] jArr2 = gi.f454a;
                int i13 = iNumberOfTrailingZeros >> 3;
                long j5 = jArr2[i13];
                int i14 = (iNumberOfTrailingZeros & 7) << 3;
                gi.f = i12 - (((j5 >> i14) & 255) != 128 ? 0 : 1);
                jArr2[i13] = ((~(255 << i14)) & j5) | (j2 << i14);
                int i15 = gi.d;
                int i16 = ((iNumberOfTrailingZeros - 7) & i15) + (i15 & 7);
                int i17 = i16 >> 3;
                int i18 = (i16 & 7) << 3;
                jArr2[i17] = ((~(255 << i18)) & jArr2[i17]) | (j2 << i18);
                break;
            }
            i7 = i10 + 8;
            i6 = (i6 + i7) & i5;
            c2307uA2 = c2307uA;
        }
        gi.b[iNumberOfTrailingZeros] = i;
        gi.c[iNumberOfTrailingZeros] = c2307uA;
        return c2307uA;
    }

    public void e(Object obj) {
        Object[] objArr;
        AbstractC0155Dy.u(obj, "instance");
        int i = this.f2459a;
        boolean z = false;
        int i2 = 0;
        while (true) {
            objArr = (Object[]) this.b;
            if (i2 >= i) {
                break;
            }
            if (objArr[i2] == obj) {
                z = true;
                break;
            }
            i2++;
        }
        if (!(!z)) {
            throw new IllegalStateException("Already in the pool!".toString());
        }
        int i3 = this.f2459a;
        if (i3 < objArr.length) {
            objArr[i3] = obj;
            this.f2459a = i3 + 1;
        }
    }

    public void f(int i) {
        int i2 = this.f2459a;
        if (i < i2) {
            int i3 = i2 - 1;
            while (i < i3) {
                long[] jArr = (long[]) this.b;
                int i4 = i + 1;
                jArr[i] = jArr[i4];
                i = i4;
            }
            this.f2459a--;
        }
    }

    public /* synthetic */ C2110rg(Object obj, int i) {
        this.b = obj;
        this.f2459a = i;
    }

    public C2110rg(int i, int i2) {
        switch (i2) {
            case 6:
                if (i > 0) {
                    this.b = new Object[i];
                    return;
                }
                throw new IllegalArgumentException("The max pool size must be > 0".toString());
            default:
                this.b = null;
                this.f2459a = i;
                return;
        }
    }

    public C2110rg(Typeface typeface) {
        this.b = typeface;
        this.f2459a = 0;
    }

    public C2110rg() {
        this.f2459a = 300;
        int i = AbstractC0699Yx.f1468a;
        this.b = new GI(6);
    }
}
