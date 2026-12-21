package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class UQ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UQ f1225a;
    public static final UQ b;
    public static final UQ c;
    public static final /* synthetic */ UQ[] d;

    static {
        UQ uq = new UQ("Initial", 0);
        f1225a = uq;
        UQ uq2 = new UQ("Main", 1);
        b = uq2;
        UQ uq3 = new UQ("Final", 2);
        c = uq3;
        d = new UQ[]{uq, uq2, uq3};
    }

    public static UQ valueOf(String str) {
        return (UQ) Enum.valueOf(UQ.class, str);
    }

    public static UQ[] values() {
        return (UQ[]) d.clone();
    }
}
