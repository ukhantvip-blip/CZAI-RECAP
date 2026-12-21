package a;

import android.R;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.Serializable;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: a.xS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2559xS implements InterfaceC2637yS, U7, InterfaceC2728zc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2785a;
    public final Object b;

    public /* synthetic */ C2559xS(Object obj, int i) {
        this.f2785a = i;
        this.b = obj;
    }

    @Override // a.InterfaceC2728zc0, a.InterfaceC2572xc0
    public boolean a() {
        ((U2) this.b).getClass();
        return false;
    }

    @Override // a.InterfaceC2572xc0
    public long b(T7 t7, T7 t8, T7 t9) {
        return ((U2) this.b).b(t7, t8, t9);
    }

    @Override // a.InterfaceC2572xc0
    public T7 c(long j, T7 t7, T7 t8, T7 t9) {
        return ((U2) this.b).c(j, t7, t8, t9);
    }

    @Override // a.InterfaceC2637yS
    public void d(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override // a.InterfaceC2572xc0
    public T7 e(long j, T7 t7, T7 t8, T7 t9) {
        return ((U2) this.b).e(j, t7, t8, t9);
    }

    @Override // a.InterfaceC2572xc0
    public T7 f(T7 t7, T7 t8, T7 t9) {
        return ((U2) this.b).f(t7, t8, t9);
    }

    @Override // a.U7
    public InterfaceC0122Cr get(int i) {
        switch (this.f2785a) {
            case 12:
                return (C0174Er) this.b;
            default:
                return (InterfaceC0122Cr) this.b;
        }
    }

    public void h(Object obj, Object obj2) {
        UI ui = (UI) this.b;
        int iD = ui.d(obj);
        boolean z = iD < 0;
        Object obj3 = z ? null : ui.c[iD];
        if (obj3 != null) {
            if (obj3 instanceof VI) {
                ((VI) obj3).a(obj2);
            } else if (obj3 != obj2) {
                VI vi = new VI();
                vi.a(obj3);
                vi.a(obj2);
                obj2 = vi;
            }
            obj2 = obj3;
        }
        if (!z) {
            ui.c[iD] = obj2;
            return;
        }
        int i = ~iD;
        ui.b[i] = obj;
        ui.c[i] = obj2;
    }

    public AbstractC2730zd0 j(C1174fe c1174fe) {
        String strC = c1174fe.c();
        if (strC == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels".toString());
        }
        return ((G8) this.b).x(c1174fe, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC));
    }

    public void k() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public boolean l(long j, C0069Aq c0069Aq) {
        C1837o80 c1837o80;
        C1371i80 c1371i80 = (C1371i80) this.b;
        if (c1371i80.k().f2484a.f1428a.length() == 0 || (c1837o80 = c1371i80.d) == null || c1837o80.d() == null) {
            return false;
        }
        C1371i80.c(c1371i80, c1371i80.k(), j, false, false, c0069Aq, false);
        return true;
    }

    public void m() {
    }

    public boolean n(long j, C0069Aq c0069Aq) {
        C1837o80 c1837o80;
        C1371i80 c1371i80 = (C1371i80) this.b;
        if (c1371i80.k().f2484a.f1428a.length() == 0 || (c1837o80 = c1371i80.d) == null || c1837o80.d() == null) {
            return false;
        }
        C0460Ps c0460Ps = c1371i80.j;
        if (c0460Ps != null) {
            c0460Ps.a();
        }
        c1371i80.l = j;
        c1371i80.q = -1;
        c1371i80.h(true);
        C1371i80.c(c1371i80, c1371i80.k(), c1371i80.l, true, false, c0069Aq, false);
        return true;
    }

    public boolean o(Object obj, Object obj2) {
        UI ui = (UI) this.b;
        Object objE = ui.e(obj);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof VI)) {
            if (!objE.equals(obj2)) {
                return false;
            }
            ui.g(obj);
            return true;
        }
        VI vi = (VI) objE;
        boolean zH = vi.h(obj2);
        if (zH && vi.g()) {
            ui.g(obj);
        }
        return zH;
    }

    public void p(Object obj) {
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        int i3;
        long j;
        long j2;
        int i4;
        boolean zG;
        UI ui = (UI) this.b;
        long[] jArr3 = ui.f1219a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j3 = jArr3[i5];
            long j4 = -9187201950435737472L;
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8;
                int i7 = 8 - ((~(i5 - length)) >>> 31);
                int i8 = 0;
                while (i8 < i7) {
                    if ((j3 & 255) < 128) {
                        int i9 = (i5 << 3) + i8;
                        Object obj2 = ui.b[i9];
                        Object obj3 = ui.c[i9];
                        if (obj3 instanceof VI) {
                            AbstractC0155Dy.s(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1>");
                            VI vi = (VI) obj3;
                            Object[] objArr = vi.b;
                            long[] jArr4 = vi.f1275a;
                            int length2 = jArr4.length - 2;
                            jArr2 = jArr3;
                            i2 = length;
                            if (length2 >= 0) {
                                int i10 = 0;
                                while (true) {
                                    long j5 = jArr4[i10];
                                    i3 = i5;
                                    j = j3;
                                    j2 = -9187201950435737472L;
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((j5 & 255) < 128) {
                                                int i13 = (i10 << 3) + i12;
                                                if (objArr[i13] == obj) {
                                                    vi.i(i13);
                                                }
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i11 != 8) {
                                            break;
                                        }
                                    }
                                    if (i10 == length2) {
                                        break;
                                    }
                                    i10++;
                                    i5 = i3;
                                    j3 = j;
                                }
                            } else {
                                i3 = i5;
                                j = j3;
                                j2 = -9187201950435737472L;
                            }
                            zG = vi.g();
                        } else {
                            jArr2 = jArr3;
                            i2 = length;
                            i3 = i5;
                            j = j3;
                            j2 = j4;
                            AbstractC0155Dy.s(obj3, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1");
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            ui.h(i9);
                        }
                        i4 = 8;
                    } else {
                        jArr2 = jArr3;
                        i2 = length;
                        i3 = i5;
                        j = j3;
                        j2 = j4;
                        i4 = i6;
                    }
                    j3 = j >> i4;
                    i8++;
                    i6 = i4;
                    j4 = j2;
                    jArr3 = jArr2;
                    length = i2;
                    i5 = i3;
                }
                jArr = jArr3;
                int i14 = length;
                int i15 = i5;
                if (i7 != i6) {
                    return;
                }
                length = i14;
                i = i15;
            } else {
                jArr = jArr3;
                i = i5;
            }
            if (i == length) {
                return;
            }
            i5 = i + 1;
            jArr3 = jArr;
        }
    }

    public void q() {
        View viewFindViewById;
        View view = (View) this.b;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new G4(viewFindViewById, 15));
    }

    public C2559xS(byte b, int i) {
        this.f2785a = i;
        switch (i) {
            case 11:
                this.b = new WeakHashMap();
                break;
            default:
                long[] jArr = AY.f140a;
                this.b = new UI();
                break;
        }
    }

    public C2559xS(InterfaceC1028dm interfaceC1028dm) {
        this.f2785a = 6;
        this.b = new C2745zr(AbstractC1129f40.f1799a, interfaceC1028dm);
    }

    public C2559xS(View view) {
        this.f2785a = 5;
        if (Build.VERSION.SDK_INT >= 30) {
            Q30 q30 = new Q30(view, 4);
            q30.c = view;
            this.b = q30;
            return;
        }
        this.b = new C2559xS(view, 4);
    }

    public C2559xS(Fd0 fd0, Cd0 cd0, AbstractC1646lj abstractC1646lj) {
        this.f2785a = 15;
        AbstractC0155Dy.u(fd0, "store");
        AbstractC0155Dy.u(cd0, "factory");
        AbstractC0155Dy.u(abstractC1646lj, "defaultCreationExtras");
        this.b = new G8(fd0, cd0, abstractC1646lj);
    }

    public C2559xS(int i) {
        this.f2785a = 10;
        this.b = new C2624yF(i);
    }

    public C2559xS(float f, float f2, T7 t7) {
        U7 c2559xS;
        this.f2785a = 14;
        if (t7 != null) {
            c2559xS = new C2478wP(f, f2, t7);
        } else {
            c2559xS = new C2559xS(f, f2);
        }
        this.b = new U2(c2559xS);
    }

    public C2559xS(float f, float f2) {
        this.f2785a = 12;
        this.b = new C0174Er(f, f2, 0.01f);
    }
}
