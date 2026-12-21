package a;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.Gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0221Gm implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0221Gm f478a;
    public static final /* synthetic */ EnumC0221Gm[] b;

    static {
        EnumC0221Gm enumC0221Gm = new EnumC0221Gm("INSTANCE", 0);
        f478a = enumC0221Gm;
        b = new EnumC0221Gm[]{enumC0221Gm};
    }

    public static EnumC0221Gm valueOf(String str) {
        return (EnumC0221Gm) Enum.valueOf(EnumC0221Gm.class, str);
    }

    public static EnumC0221Gm[] values() {
        return (EnumC0221Gm[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
