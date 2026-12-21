package a;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: renamed from: a.Po, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0456Po implements InterfaceC2661yl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SD f953a;
    public final /* synthetic */ EmojiCompatInitializer b;

    public C0456Po(EmojiCompatInitializer emojiCompatInitializer, SD sd) {
        this.b = emojiCompatInitializer;
        this.f953a = sd;
    }

    @Override // a.InterfaceC2661yl
    public final void c(ZD zd) {
        this.b.getClass();
        (Build.VERSION.SDK_INT >= 28 ? AbstractC0190Fh.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC0508Ro(0), 500L);
        this.f953a.b(this);
    }
}
