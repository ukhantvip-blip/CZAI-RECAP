package a;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: a.Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0430Oo {
    public static final Object j = new Object();
    public static volatile C0430Oo k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f895a;
    public final C0983d9 b;
    public volatile int c;
    public final Handler d;
    public final C0327Ko e;
    public final InterfaceC0404No f;
    public final Md0 g;
    public final int h;
    public final C1726ml i;

    public C0430Oo(C2046qt c2046qt) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f895a = reentrantReadWriteLock;
        this.c = 3;
        InterfaceC0404No interfaceC0404No = (InterfaceC0404No) c2046qt.b;
        this.f = interfaceC0404No;
        int i = c2046qt.f732a;
        this.h = i;
        this.i = (C1726ml) c2046qt.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new C0983d9(0);
        this.g = new Md0(28);
        C0327Ko c0327Ko = new C0327Ko(this);
        this.e = c0327Ko;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.f895a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                interfaceC0404No.g(new C0301Jo(c0327Ko));
            } catch (Throwable th2) {
                e(th2);
            }
        }
    }

    public static C0430Oo a() {
        C0430Oo c0430Oo;
        synchronized (j) {
            try {
                c0430Oo = k;
                if (!(c0430Oo != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0430Oo;
    }

    public static boolean c() {
        return k != null;
    }

    public final int b() {
        this.f895a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.f895a.readLock().unlock();
        }
    }

    public final void d() {
        if (!(this.h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f895a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.f895a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.f895a.writeLock().unlock();
            C0327Ko c0327Ko = this.e;
            C0430Oo c0430Oo = c0327Ko.f678a;
            try {
                c0430Oo.f.g(new C0301Jo(c0327Ko));
            } catch (Throwable th) {
                c0430Oo.e(th);
            }
        } catch (Throwable th2) {
            this.f895a.writeLock().unlock();
            throw th2;
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f895a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.f895a.writeLock().unlock();
            this.d.post(new RunnableC0626Wc(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.f895a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList();
        this.f895a.writeLock().lock();
        try {
            this.c = 1;
            arrayList.addAll(this.b);
            this.b.clear();
            this.f895a.writeLock().unlock();
            this.d.post(new RunnableC0626Wc(arrayList, this.c, null));
        } catch (Throwable th) {
            this.f895a.writeLock().unlock();
            throw th;
        }
    }
}
