package a;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: a.pu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1969pu implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2361a;
    public Object b;
    public final Object c;

    public /* synthetic */ RunnableC1969pu(Object obj, int i, Object obj2) {
        this.f2361a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable th;
        switch (this.f2361a) {
            case 0:
                Future future = (Future) this.b;
                boolean z = future instanceof AbstractC2284ty;
                InterfaceC1891ou interfaceC1891ou = (InterfaceC1891ou) this.c;
                if (z) {
                    N n = (N) ((AbstractC2284ty) future);
                    n.getClass();
                    if (n instanceof H) {
                        Object obj = n.f791a;
                        if (obj instanceof C) {
                            th = ((C) obj).f219a;
                        } else {
                            th = null;
                        }
                    } else {
                        th = null;
                    }
                    if (th != null) {
                        interfaceC1891ou.onFailure(th);
                    }
                }
                try {
                    interfaceC1891ou.onSuccess(AbstractC0649Wz.t(future));
                } catch (ExecutionException e) {
                    interfaceC1891ou.onFailure(e.getCause());
                    return;
                } catch (Throwable th2) {
                    interfaceC1891ou.onFailure(th2);
                    return;
                }
                break;
            case 1:
                ((DS) this.b).getClass();
                break;
            case 2:
                ((InterfaceC1017dd) this.b).y((C0802av) this.c);
                break;
            case 3:
                int i = 0;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th3) {
                        AbstractC1768nG.G(C0953cp.f1684a, th3);
                    }
                    C1144fE c1144fE = (C1144fE) this.c;
                    Runnable runnableI = c1144fE.I();
                    if (runnableI == null) {
                        break;
                    } else {
                        this.b = runnableI;
                        i++;
                        if (i >= 16) {
                            AbstractC0450Pi abstractC0450Pi = c1144fE.b;
                            if (abstractC0450Pi.H()) {
                                abstractC0450Pi.F(c1144fE, this);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            case 4:
                ((C2566xZ) ((InterfaceC2644yZ) this.b)).h((IM) this.c, C2258tb0.f2566a);
                break;
            case 5:
                ((InterfaceC1017dd) this.c).y((AbstractC0450Pi) this.b);
                break;
            default:
                C2420ve0.g((View) this.b);
                ((ValueAnimator) this.c).start();
                break;
        }
    }

    public String toString() {
        switch (this.f2361a) {
            case 0:
                G8 g8 = new G8(RunnableC1969pu.class.getSimpleName());
                C1516k4 c1516k4 = new C1516k4(11, false);
                ((C1516k4) g8.d).c = c1516k4;
                g8.d = c1516k4;
                c1516k4.b = (InterfaceC1891ou) this.c;
                return g8.toString();
            default:
                return super.toString();
        }
    }

    public RunnableC1969pu(C1144fE c1144fE, Runnable runnable) {
        this.f2361a = 3;
        this.c = c1144fE;
        this.b = runnable;
    }

    public RunnableC1969pu(View view, Ae0 ae0, C1516k4 c1516k4, ValueAnimator valueAnimator) {
        this.f2361a = 6;
        this.b = view;
        this.c = valueAnimator;
    }
}
