package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.b8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0824b8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0824b8 f1590a;
    public static final EnumC0824b8 b;
    public static final EnumC0824b8 c;
    public static final EnumC0824b8 d;
    public static final EnumC0824b8 e;
    public static final /* synthetic */ EnumC0824b8[] f;

    static {
        EnumC0824b8 enumC0824b8 = new EnumC0824b8("Paragraph", 0);
        f1590a = enumC0824b8;
        EnumC0824b8 enumC0824b9 = new EnumC0824b8("Span", 1);
        b = enumC0824b9;
        EnumC0824b8 enumC0824b10 = new EnumC0824b8("VerbatimTts", 2);
        c = enumC0824b10;
        EnumC0824b8 enumC0824b11 = new EnumC0824b8("Url", 3);
        d = enumC0824b11;
        EnumC0824b8 enumC0824b12 = new EnumC0824b8("String", 4);
        e = enumC0824b12;
        f = new EnumC0824b8[]{enumC0824b8, enumC0824b9, enumC0824b10, enumC0824b11, enumC0824b12};
    }

    public static EnumC0824b8 valueOf(String str) {
        return (EnumC0824b8) Enum.valueOf(EnumC0824b8.class, str);
    }

    public static EnumC0824b8[] values() {
        return (EnumC0824b8[]) f.clone();
    }
}
