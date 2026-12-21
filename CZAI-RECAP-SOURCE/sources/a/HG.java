package a;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class HG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f502a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final HashMap c = new HashMap();

    public HG(RunnableC2266tg runnableC2266tg) {
        this.f502a = runnableC2266tg;
    }

    public final void a() {
        this.b.remove((Object) null);
        GG gg = (GG) this.c.remove(null);
        if (gg != null) {
            gg.f452a.b(gg.b);
            gg.b = null;
        }
        this.f502a.run();
    }
}
