package a;

import java.util.ArrayList;

/* JADX INFO: renamed from: a.Kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0319Kg implements InterfaceC1035du, InterfaceC1113eu, InterfaceC1191fu, InterfaceC1269gu, InterfaceC1347hu, InterfaceC1423iu, InterfaceC0880bu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f673a;
    public final boolean b;
    public Object c;
    public YT d;
    public ArrayList e;

    public C0319Kg(int i, Object obj, boolean z) {
        this.f673a = i;
        this.b = z;
        this.c = obj;
    }

    public final Object b(Float f, C0576Ue c0576Ue, C0576Ue c0576Ue2, Float f2, Float f3, InterfaceC1411ih interfaceC1411ih, int i) {
        C1800nh c1800nh = (C1800nh) interfaceC1411ih;
        c1800nh.c0(this.f673a);
        h(c1800nh);
        int iF = c1800nh.h(this) ? AbstractC0925cT.f(2, 5) : AbstractC0925cT.f(1, 5);
        Object obj = this.c;
        AbstractC0155Dy.s(obj, "null cannot be cast to non-null type kotlin.Function7<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'p5')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        Ua0.l(7, obj);
        Object objE = ((InterfaceC1423iu) obj).e(f, c0576Ue, c0576Ue2, f2, f3, c1800nh, Integer.valueOf(i | iF));
        YT ytY = c1800nh.y();
        if (ytY != null) {
            ytY.d = new C1990q7(this, f, c0576Ue, c0576Ue2, f2, f3, i, 3);
        }
        return objE;
    }

    public final Object c(Object obj, InterfaceC1411ih interfaceC1411ih, int i) {
        C1800nh c1800nh = (C1800nh) interfaceC1411ih;
        c1800nh.c0(this.f673a);
        h(c1800nh);
        int iF = c1800nh.h(this) ? AbstractC0925cT.f(2, 1) : AbstractC0925cT.f(1, 1);
        Object obj2 = this.c;
        AbstractC0155Dy.s(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        Ua0.l(3, obj2);
        Object objInvoke = ((InterfaceC1113eu) obj2).invoke(obj, c1800nh, Integer.valueOf(iF | i));
        YT ytY = c1800nh.y();
        if (ytY != null) {
            ytY.d = new C1908p5(i, 3, this, obj);
        }
        return objInvoke;
    }

    public final Object d(Object obj, Object obj2, InterfaceC1411ih interfaceC1411ih, int i) {
        C1800nh c1800nh = (C1800nh) interfaceC1411ih;
        c1800nh.c0(this.f673a);
        h(c1800nh);
        int iF = c1800nh.h(this) ? AbstractC0925cT.f(2, 2) : AbstractC0925cT.f(1, 2);
        Object obj3 = this.c;
        AbstractC0155Dy.s(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        Ua0.l(4, obj3);
        Object objInvoke = ((InterfaceC1191fu) obj3).invoke(obj, obj2, c1800nh, Integer.valueOf(iF | i));
        YT ytY = c1800nh.y();
        if (ytY != null) {
            ytY.d = new C2299u6(this, obj, obj2, i, 1);
        }
        return objInvoke;
    }

    @Override // a.InterfaceC1423iu
    public final /* bridge */ /* synthetic */ Object e(Float f, C0576Ue c0576Ue, C0576Ue c0576Ue2, Float f2, Float f3, Object obj, Integer num) {
        return b(f, c0576Ue, c0576Ue2, f2, f3, (InterfaceC1411ih) obj, num.intValue());
    }

    public final Object f(Object obj, Object obj2, Object obj3, InterfaceC1411ih interfaceC1411ih, int i) {
        C1800nh c1800nh = (C1800nh) interfaceC1411ih;
        c1800nh.c0(this.f673a);
        h(c1800nh);
        int iF = c1800nh.h(this) ? AbstractC0925cT.f(2, 3) : AbstractC0925cT.f(1, 3);
        Object obj4 = this.c;
        AbstractC0155Dy.s(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        Ua0.l(5, obj4);
        Object objInvoke = ((InterfaceC1269gu) obj4).invoke(obj, obj2, obj3, c1800nh, Integer.valueOf(iF | i));
        YT ytY = c1800nh.y();
        if (ytY != null) {
            ytY.d = new C2295u4(this, obj, obj2, obj3, i, 1);
        }
        return objInvoke;
    }

    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC1411ih interfaceC1411ih, int i) {
        C1800nh c1800nh = (C1800nh) interfaceC1411ih;
        c1800nh.c0(this.f673a);
        h(c1800nh);
        int iF = c1800nh.h(this) ? AbstractC0925cT.f(2, 4) : AbstractC0925cT.f(1, 4);
        Object obj5 = this.c;
        AbstractC0155Dy.s(obj5, "null cannot be cast to non-null type kotlin.Function6<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'p3')] kotlin.Any?, @[ParameterName(name = 'p4')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        Ua0.l(6, obj5);
        Object objInvoke = ((InterfaceC1347hu) obj5).invoke(obj, obj2, obj3, obj4, c1800nh, Integer.valueOf(iF | i));
        YT ytY = c1800nh.y();
        if (ytY != null) {
            ytY.d = new Y6(this, obj, obj2, obj3, obj4, i);
        }
        return objInvoke;
    }

    public final void h(InterfaceC1411ih interfaceC1411ih) {
        C1800nh c1800nh;
        YT ytE;
        if (!this.b || (ytE = (c1800nh = (C1800nh) interfaceC1411ih).E()) == null) {
            return;
        }
        c1800nh.getClass();
        ytE.f1446a |= 1;
        if (AbstractC0925cT.F(this.d, ytE)) {
            this.d = ytE;
            return;
        }
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.e = arrayList2;
            arrayList2.add(ytE);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (AbstractC0925cT.F((YT) arrayList.get(i), ytE)) {
                arrayList.set(i, ytE);
                return;
            }
        }
        arrayList.add(ytE);
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        C1800nh c1800nh = (C1800nh) ((InterfaceC1411ih) obj);
        c1800nh.c0(this.f673a);
        h(c1800nh);
        int iF = iIntValue | (c1800nh.h(this) ? AbstractC0925cT.f(2, 0) : AbstractC0925cT.f(1, 0));
        Object obj3 = this.c;
        AbstractC0155Dy.s(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        Ua0.l(2, obj3);
        Object objInvoke = ((InterfaceC1035du) obj3).invoke(c1800nh, Integer.valueOf(iF));
        YT ytY = c1800nh.y();
        if (ytY != null) {
            Ua0.l(2, this);
            ytY.d = this;
        }
        return objInvoke;
    }

    @Override // a.InterfaceC1113eu
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return c(obj, (InterfaceC1411ih) obj2, ((Number) obj3).intValue());
    }

    @Override // a.InterfaceC1191fu
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return d(obj, obj2, (InterfaceC1411ih) obj3, ((Number) obj4).intValue());
    }

    @Override // a.InterfaceC1269gu
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return f(obj, obj2, obj3, (InterfaceC1411ih) obj4, ((Number) obj5).intValue());
    }

    @Override // a.InterfaceC1347hu
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return g(obj, obj2, obj3, obj4, (InterfaceC1411ih) obj5, ((Number) obj6).intValue());
    }
}
