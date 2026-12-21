package a;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f634a;
    public final C0888c1 b;
    public final int c;

    public K0(int i, C0888c1 c0888c1, int i2) {
        this.f634a = i;
        this.b = c0888c1;
        this.c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f634a);
        this.b.f1637a.performAction(this.c, bundle);
    }
}
