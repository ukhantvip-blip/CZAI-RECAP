package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.Yi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0684Yi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0684Yi f1459a;
    public static final EnumC0684Yi b;
    public static final EnumC0684Yi c;
    public static final /* synthetic */ EnumC0684Yi[] d;

    static {
        EnumC0684Yi enumC0684Yi = new EnumC0684Yi("COROUTINE_SUSPENDED", 0);
        f1459a = enumC0684Yi;
        EnumC0684Yi enumC0684Yi2 = new EnumC0684Yi("UNDECIDED", 1);
        b = enumC0684Yi2;
        EnumC0684Yi enumC0684Yi3 = new EnumC0684Yi("RESUMED", 2);
        c = enumC0684Yi3;
        EnumC0684Yi[] enumC0684YiArr = {enumC0684Yi, enumC0684Yi2, enumC0684Yi3};
        d = enumC0684YiArr;
        AbstractC0155Dy.E(enumC0684YiArr);
    }

    public static EnumC0684Yi valueOf(String str) {
        return (EnumC0684Yi) Enum.valueOf(EnumC0684Yi.class, str);
    }

    public static EnumC0684Yi[] values() {
        return (EnumC0684Yi[]) d.clone();
    }
}
