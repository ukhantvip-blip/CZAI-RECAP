package a;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: renamed from: a.k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1518k5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1518k5 f2048a = new C1518k5();

    public final void a(View view) {
        view.clearViewTranslationCallback();
    }

    public final void b(View view, ViewTranslationCallback viewTranslationCallback) {
        view.setViewTranslationCallback(viewTranslationCallback);
    }
}
