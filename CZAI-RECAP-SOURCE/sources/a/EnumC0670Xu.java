package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.Xu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0670Xu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0670Xu f1413a;
    public static final EnumC0670Xu b;
    public static final EnumC0670Xu c;
    public static final /* synthetic */ EnumC0670Xu[] d;

    static {
        EnumC0670Xu enumC0670Xu = new EnumC0670Xu("None", 0);
        f1413a = enumC0670Xu;
        EnumC0670Xu enumC0670Xu2 = new EnumC0670Xu("Selection", 1);
        b = enumC0670Xu2;
        EnumC0670Xu enumC0670Xu3 = new EnumC0670Xu("Cursor", 2);
        c = enumC0670Xu3;
        d = new EnumC0670Xu[]{enumC0670Xu, enumC0670Xu2, enumC0670Xu3};
    }

    public static EnumC0670Xu valueOf(String str) {
        return (EnumC0670Xu) Enum.valueOf(EnumC0670Xu.class, str);
    }

    public static EnumC0670Xu[] values() {
        return (EnumC0670Xu[]) d.clone();
    }
}
