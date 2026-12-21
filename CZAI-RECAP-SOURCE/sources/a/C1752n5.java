package a;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;

/* JADX INFO: renamed from: a.n5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1752n5 extends PA implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2213a;
    public final /* synthetic */ ZI b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1752n5(int i, ZI zi) {
        super(1);
        this.f2213a = i;
        this.b = zi;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        C2258tb0 c2258tb0 = C2258tb0.f2566a;
        ZI zi = this.b;
        switch (this.f2213a) {
            case 0:
                Configuration configuration = new Configuration((Configuration) obj);
                C2118ro c2118ro = AndroidCompositionLocals_androidKt.f2943a;
                zi.setValue(configuration);
                break;
            default:
                zi.setValue((List) obj);
                break;
        }
        return c2258tb0;
    }
}
