package a;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TQ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f1168a;
    public final C1416im b;
    public final int c;
    public int d;

    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    public TQ(List list, C1416im c1416im) {
        this.f1168a = list;
        this.b = c1416im;
        MotionEvent motionEvent = c1416im != null ? (MotionEvent) ((C1516k4) c1416im.d).c : null;
        int i = 0;
        this.c = motionEvent != null ? motionEvent.getButtonState() : 0;
        MotionEvent motionEvent2 = c1416im != null ? (MotionEvent) ((C1516k4) c1416im.d).c : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = c1416im != null ? (MotionEvent) ((C1516k4) c1416im.d).c : null;
        int i2 = 1;
        if (motionEvent3 == null) {
            int size = list.size();
            while (true) {
                if (i >= size) {
                    i2 = 3;
                    break;
                }
                C0845bR c0845bR = (C0845bR) list.get(i);
                if (AbstractC0128Cx.m(c0845bR)) {
                    i2 = 2;
                    break;
                } else if (AbstractC0128Cx.k(c0845bR)) {
                    break;
                } else {
                    i++;
                }
            }
        } else {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked == 0) {
                i = 1;
            } else if (actionMasked == 1) {
                i = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i = 1;
                        break;
                    case 6:
                        i = 2;
                        break;
                    case 7:
                        i = 3;
                        break;
                    case 8:
                        i = 6;
                        break;
                    case 9:
                        i = 4;
                        break;
                    case 10:
                        i = 5;
                        break;
                }
            } else {
                i = 3;
            }
            i2 = i;
        }
        this.d = i2;
    }
}
