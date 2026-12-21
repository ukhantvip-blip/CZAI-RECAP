package a;

import java.util.LinkedHashMap;
import java.util.UUID;

/* JADX INFO: renamed from: a.yh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2657yh extends PA implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2852a;
    public static final C2657yh b = new C2657yh(0, 0);
    public static final C2657yh c = new C2657yh(0, 1);
    public static final C2657yh d = new C2657yh(0, 2);
    public static final C2657yh e = new C2657yh(0, 3);
    public static final C2657yh f = new C2657yh(0, 4);
    public static final C2657yh g = new C2657yh(0, 5);
    public static final C2657yh h = new C2657yh(0, 6);
    public static final C2657yh j = new C2657yh(0, 7);
    public static final C2657yh k = new C2657yh(0, 8);
    public static final C2657yh l = new C2657yh(0, 9);
    public static final C2657yh m = new C2657yh(0, 10);
    public static final C2657yh n = new C2657yh(0, 11);
    public static final C2657yh p = new C2657yh(0, 12);
    public static final C2657yh q = new C2657yh(0, 13);
    public static final C2657yh r = new C2657yh(0, 14);
    public static final C2657yh s = new C2657yh(0, 15);
    public static final C2657yh t = new C2657yh(0, 16);
    public static final C2657yh v = new C2657yh(0, 17);
    public static final C2657yh w = new C2657yh(0, 18);
    public static final C2657yh x = new C2657yh(0, 19);
    public static final C2657yh y = new C2657yh(0, 20);
    public static final C2657yh z = new C2657yh(0, 21);
    public static final C2657yh B = new C2657yh(0, 22);
    public static final C2657yh C = new C2657yh(0, 23);
    public static final C2657yh D = new C2657yh(0, 24);
    public static final C2657yh E = new C2657yh(0, 25);
    public static final C2657yh F = new C2657yh(0, 26);
    public static final C2657yh G = new C2657yh(0, 27);
    public static final C2657yh H = new C2657yh(0, 28);
    public static final C2657yh I = new C2657yh(0, 29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2657yh(int i, int i2) {
        super(i);
        this.f2852a = i2;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f2852a) {
            case 0:
                AbstractC2735zh.b("LocalInputManager");
                throw null;
            case 1:
                AbstractC2735zh.b("LocalLayoutDirection");
                throw null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                AbstractC2735zh.b("LocalTextToolbar");
                throw null;
            case 6:
                AbstractC2735zh.b("LocalUriHandler");
                throw null;
            case 7:
                AbstractC2735zh.b("LocalViewConfiguration");
                throw null;
            case 8:
                AbstractC2735zh.b("LocalWindowInfo");
                throw null;
            case 9:
                return new C0576Ue(C0576Ue.b);
            case 10:
                return new C0576Ue(C0576Ue.b);
            case 11:
                return new LinkedHashMap();
            case 12:
                return C2258tb0.f2566a;
            case 13:
                return C2258tb0.f2566a;
            case 14:
                return new C1417in(0);
            case 15:
                return C1182fl.f1831a;
            case 16:
                return null;
            case 17:
                return null;
            case 18:
                return C1104el.b;
            case 19:
                return Boolean.FALSE;
            case 20:
                return null;
            case 21:
                return Boolean.TRUE;
            case 22:
                return new androidx.compose.ui.node.a(false, 3, 0);
            case 23:
                return null;
            case 24:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present".toString());
            case 25:
                return null;
            case 26:
                return null;
            case 27:
                return UUID.randomUUID();
            case 28:
                return null;
            default:
                return new C0763aO();
        }
    }
}
