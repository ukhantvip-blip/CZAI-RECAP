package a;

import android.graphics.Bitmap;
import com.recapai.app.data.local.RenderJobEntity;
import com.recapai.app.ui.screens.RenderScreenKt;
import com.recapai.app.ui.screens.support.SupportProofScreenKt;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HV implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f512a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ InterfaceC0721Zt f;
    public final /* synthetic */ InterfaceC0695Yt g;
    public final /* synthetic */ InterfaceC0695Yt h;
    public final /* synthetic */ InterfaceC0695Yt j;
    public final /* synthetic */ InterfaceC0695Yt k;
    public final /* synthetic */ GH l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Number t;
    public final /* synthetic */ Object v;

    public /* synthetic */ HV(RenderJobEntity renderJobEntity, String str, Bitmap bitmap, Long l, InterfaceC0695Yt interfaceC0695Yt, InterfaceC0695Yt interfaceC0695Yt2, GH gh, InterfaceC0695Yt interfaceC0695Yt3, InterfaceC0695Yt interfaceC0695Yt4, boolean z, boolean z2, Long l2, Long l3, String str2, InterfaceC0721Zt interfaceC0721Zt, int i, int i2, int i3) {
        this.q = renderJobEntity;
        this.b = str;
        this.r = bitmap;
        this.s = l;
        this.g = interfaceC0695Yt;
        this.h = interfaceC0695Yt2;
        this.l = gh;
        this.j = interfaceC0695Yt3;
        this.k = interfaceC0695Yt4;
        this.d = z;
        this.e = z2;
        this.t = l2;
        this.v = l3;
        this.c = str2;
        this.f = interfaceC0721Zt;
        this.m = i;
        this.n = i2;
        this.p = i3;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        switch (this.f512a) {
            case 0:
                return RenderScreenKt.RenderProgressView$lambda$606((RenderJobEntity) this.q, this.b, (Bitmap) this.r, (Long) this.s, this.g, this.h, this.l, this.j, this.k, this.d, this.e, (Long) this.t, (Long) this.v, this.c, this.f, this.m, this.n, this.p, interfaceC1411ih, ((Integer) obj2).intValue());
            default:
                return SupportProofScreenKt.SupportProofScreen$lambda$33(this.b, this.c, (List) this.q, this.d, (String) this.r, (String) this.s, this.e, (Float) this.t, this.f, this.g, this.h, this.j, this.k, (InterfaceC0695Yt) this.v, this.l, this.m, this.n, this.p, interfaceC1411ih, ((Integer) obj2).intValue());
        }
    }

    public /* synthetic */ HV(String str, String str2, List list, boolean z, String str3, String str4, boolean z2, Float f, InterfaceC0721Zt interfaceC0721Zt, InterfaceC0695Yt interfaceC0695Yt, InterfaceC0695Yt interfaceC0695Yt2, InterfaceC0695Yt interfaceC0695Yt3, InterfaceC0695Yt interfaceC0695Yt4, InterfaceC0695Yt interfaceC0695Yt5, GH gh, int i, int i2, int i3) {
        this.b = str;
        this.c = str2;
        this.q = list;
        this.d = z;
        this.r = str3;
        this.s = str4;
        this.e = z2;
        this.t = f;
        this.f = interfaceC0721Zt;
        this.g = interfaceC0695Yt;
        this.h = interfaceC0695Yt2;
        this.j = interfaceC0695Yt3;
        this.k = interfaceC0695Yt4;
        this.v = interfaceC0695Yt5;
        this.l = gh;
        this.m = i;
        this.n = i2;
        this.p = i3;
    }
}
