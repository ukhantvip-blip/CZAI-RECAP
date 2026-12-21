package a;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: a.sW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC2173sW implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2502a;
    public int b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new C2095rW(runnable, this.f2502a, this.b);
    }
}
