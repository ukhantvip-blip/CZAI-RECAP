package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Ga0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ga0 f465a;
    public static final Ga0 b;
    public static final Ga0 c;
    public static final /* synthetic */ Ga0[] d;

    static {
        Ga0 ga0 = new Ga0("ContinueTraversal", 0);
        f465a = ga0;
        Ga0 ga1 = new Ga0("SkipSubtreeAndContinueTraversal", 1);
        b = ga1;
        Ga0 ga2 = new Ga0("CancelTraversal", 2);
        c = ga2;
        d = new Ga0[]{ga0, ga1, ga2};
    }

    public static Ga0 valueOf(String str) {
        return (Ga0) Enum.valueOf(Ga0.class, str);
    }

    public static Ga0[] values() {
        return (Ga0[]) d.clone();
    }
}
