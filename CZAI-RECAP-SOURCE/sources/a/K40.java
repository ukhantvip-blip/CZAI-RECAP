package a;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public final class K40 implements O40 {
    @Override // a.O40
    public StaticLayout a(P40 p40) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(p40.f910a, p40.b, p40.c, p40.d, p40.e);
        builderObtain.setTextDirection(p40.f);
        builderObtain.setAlignment(p40.g);
        builderObtain.setMaxLines(p40.h);
        builderObtain.setEllipsize(p40.i);
        builderObtain.setEllipsizedWidth(p40.j);
        builderObtain.setLineSpacing(p40.l, p40.k);
        builderObtain.setIncludePad(p40.n);
        builderObtain.setBreakStrategy(p40.p);
        builderObtain.setHyphenationFrequency(p40.s);
        builderObtain.setIndents(p40.t, p40.u);
        int i = Build.VERSION.SDK_INT;
        L40.a(builderObtain, p40.m);
        if (i >= 28) {
            M40.a(builderObtain, p40.o);
        }
        if (i >= 33) {
            N40.b(builderObtain, p40.q, p40.r);
        }
        return builderObtain.build();
    }
}
