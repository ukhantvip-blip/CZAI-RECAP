package a;

import android.view.View;

/* JADX INFO: renamed from: a.Lq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0355Lq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f734a;
    public int b;

    public C0355Lq(int i, int i2) {
        this.f734a = i;
        this.b = i2;
    }

    public void a(androidx.recyclerview.widget.g gVar) {
        View view = gVar.itemView;
        this.f734a = view.getLeft();
        this.b = view.getTop();
        view.getRight();
        view.getBottom();
    }
}
