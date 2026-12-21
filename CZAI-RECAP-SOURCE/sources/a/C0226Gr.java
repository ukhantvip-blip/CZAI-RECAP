package a;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: renamed from: a.Gr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0226Gr extends ActionMode.Callback2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2213t2 f480a;

    public C0226Gr(C2213t2 c2213t2) {
        this.f480a = c2213t2;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.f480a.c(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        this.f480a.e(actionMode, menu);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        InterfaceC0695Yt interfaceC0695Yt = (InterfaceC0695Yt) this.f480a.f2532a;
        if (interfaceC0695Yt != null) {
            interfaceC0695Yt.invoke();
        }
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        C1470jU c1470jU = (C1470jU) this.f480a.b;
        if (rect != null) {
            rect.set((int) c1470jU.f2011a, (int) c1470jU.b, (int) c1470jU.c, (int) c1470jU.d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        C2213t2 c2213t2 = this.f480a;
        c2213t2.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        C2213t2.b(menu, 1, (InterfaceC0695Yt) c2213t2.c);
        C2213t2.b(menu, 2, (InterfaceC0695Yt) c2213t2.d);
        C2213t2.b(menu, 3, (InterfaceC0695Yt) c2213t2.e);
        C2213t2.b(menu, 4, (InterfaceC0695Yt) c2213t2.f);
        return true;
    }
}
