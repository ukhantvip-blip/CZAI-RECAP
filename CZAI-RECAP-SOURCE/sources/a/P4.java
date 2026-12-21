package a;

import android.animation.ValueAnimator;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.view.MotionEvent;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.recapai.app.ui.theme.CrownDrawing;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class P4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f909a;
    public final /* synthetic */ Object b;

    public /* synthetic */ P4(Object obj, int i) {
        this.f909a = i;
        this.b = obj;
    }

    public B00 a() {
        C0544Sy c0544Sy = (C0544Sy) this.b;
        B00 b00 = new B00();
        Cursor cursorQuery$default = AbstractC1551kX.query$default(c0544Sy.f1139a, new C1516k4("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
        while (cursorQuery$default.moveToNext()) {
            try {
                b00.add(Integer.valueOf(cursorQuery$default.getInt(0)));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0129Cy.m(cursorQuery$default, th);
                    throw th2;
                }
            }
        }
        AbstractC0129Cy.m(cursorQuery$default, null);
        B00 b00M = AbstractC2205sx.m(b00);
        if (!b00M.f165a.isEmpty()) {
            if (((C0544Sy) this.b).h == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            X50 x50 = ((C0544Sy) this.b).h;
            if (x50 == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            x50.l();
        }
        return b00M;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set setA;
        switch (this.f909a) {
            case 0:
                R4 r4 = (R4) this.b;
                r4.removeCallbacks(this);
                MotionEvent motionEvent = r4.s0;
                if (motionEvent != null) {
                    boolean z = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i = (actionMasked == 7 || actionMasked == 9) ? 7 : 2;
                    R4 r5 = (R4) this.b;
                    r5.C(motionEvent, i, r5.t0, false);
                    return;
                }
                return;
            case 1:
                C0562Tq c0562Tq = (C0562Tq) this.b;
                int i2 = c0562Tq.A;
                ValueAnimator valueAnimator = c0562Tq.z;
                if (i2 == 1) {
                    valueAnimator.cancel();
                } else if (i2 != 2) {
                    return;
                }
                c0562Tq.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), CrownDrawing.CENTER_Y_DP);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case 2:
                Lock closeLock$room_runtime_release = ((C0544Sy) this.b).f1139a.getCloseLock$room_runtime_release();
                closeLock$room_runtime_release.lock();
                try {
                    try {
                        if (((C0544Sy) this.b).b() && ((C0544Sy) this.b).f.compareAndSet(true, false) && !((C0544Sy) this.b).f1139a.inTransaction()) {
                            T50 t50A = ((C0591Ut) ((C0544Sy) this.b).f1139a.getOpenHelper()).a();
                            t50A.y();
                            try {
                                setA = a();
                                t50A.w();
                                t50A.e();
                                closeLock$room_runtime_release.unlock();
                                ((C0544Sy) this.b).getClass();
                                if (!setA.isEmpty()) {
                                    C0544Sy c0544Sy = (C0544Sy) this.b;
                                    synchronized (c0544Sy.j) {
                                        Iterator it = c0544Sy.j.iterator();
                                        while (true) {
                                            LX lx = (LX) it;
                                            if (lx.hasNext()) {
                                                ((C0518Ry) ((Map.Entry) lx.next()).getValue()).a(setA);
                                            }
                                        }
                                    }
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                t50A.e();
                                throw th;
                            }
                        }
                        closeLock$room_runtime_release.unlock();
                        ((C0544Sy) this.b).getClass();
                        return;
                    } catch (Throwable th2) {
                        closeLock$room_runtime_release.unlock();
                        ((C0544Sy) this.b).getClass();
                        throw th2;
                    }
                } catch (SQLiteException e) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                    setA = C1574kp.f2089a;
                } catch (IllegalStateException e2) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e2);
                    setA = C1574kp.f2089a;
                }
                break;
            default:
                ((StaggeredGridLayoutManager) this.b).t0();
                return;
        }
    }
}
