package a;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.recapai.app.data.media.AudioExtractorKt;

/* JADX INFO: loaded from: classes.dex */
public final class X0 {
    public static final X0 c;
    public static final X0 d;
    public static final X0 e;
    public static final X0 f;
    public static final X0 g;
    public static final X0 h;
    public static final X0 i;
    public static final X0 j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1366a;
    public final int b;

    static {
        new X0(null, 1, null, null);
        new X0(null, 2, null, null);
        new X0(null, 4, null, null);
        new X0(null, 8, null, null);
        new X0(null, 16, null, null);
        new X0(null, 32, null, null);
        c = new X0(null, 64, null, null);
        d = new X0(null, 128, null, null);
        new X0(null, 256, null, AbstractC1122f1.class);
        new X0(null, 512, null, AbstractC1122f1.class);
        new X0(null, 1024, null, AbstractC1200g1.class);
        new X0(null, 2048, null, AbstractC1200g1.class);
        e = new X0(null, 4096, null, null);
        f = new X0(null, 8192, null, null);
        new X0(null, 16384, null, null);
        new X0(null, 32768, null, null);
        new X0(null, androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE, null, null);
        new X0(null, 131072, null, AbstractC1510k1.class);
        new X0(null, AudioExtractorKt.COPY_BUFFER_INITIAL_BYTES, null, null);
        new X0(null, 524288, null, null);
        new X0(null, 1048576, null, null);
        new X0(null, 2097152, null, AbstractC1588l1.class);
        int i2 = Build.VERSION.SDK_INT;
        new X0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null);
        new X0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, AbstractC1356i1.class);
        g = new X0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null);
        h = new X0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null);
        i = new X0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null);
        j = new X0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null);
        new X0(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null);
        new X0(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null);
        new X0(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null);
        new X0(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null);
        new X0(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null);
        new X0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, AbstractC1432j1.class);
        new X0(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, AbstractC1278h1.class);
        new X0(i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null);
        new X0(i2 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null);
        new X0(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null);
        new X0(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null);
        new X0(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null);
        new X0(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null);
        new X0(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null);
        new X0(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null);
        new X0(i2 >= 34 ? AbstractC0731a1.a() : null, R.id.accessibilityActionScrollInDirection, null, null);
    }

    public X0(CharSequence charSequence, int i2) {
        this(null, i2, charSequence, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof X0)) {
            return false;
        }
        Object obj2 = ((X0) obj).f1366a;
        Object obj3 = this.f1366a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f1366a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strD = C0888c1.d(this.b);
        if (strD.equals("ACTION_UNKNOWN")) {
            Object obj = this.f1366a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strD = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(strD);
        return sb.toString();
    }

    public X0(Object obj, int i2, CharSequence charSequence, Class cls) {
        this.b = i2;
        if (obj == null) {
            this.f1366a = new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence);
        } else {
            this.f1366a = obj;
        }
    }
}
