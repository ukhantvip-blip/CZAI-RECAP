package a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF12' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class hf0 {
    public static final df0 c;
    public static final ef0 d;
    public static final ff0 e;
    public static final /* synthetic */ hf0[] f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final if0 f1923a;
    public final int b;

    /* JADX INFO: Fake field, exist only in values array */
    hf0 EF10;

    /* JADX INFO: Fake field, exist only in values array */
    hf0 EF11;

    /* JADX INFO: Fake field, exist only in values array */
    hf0 EF12;

    static {
        hf0 hf0Var = new hf0("DOUBLE", 0, if0.DOUBLE, 1);
        hf0 hf0Var2 = new hf0("FLOAT", 1, if0.FLOAT, 5);
        if0 if0Var = if0.LONG;
        hf0 hf0Var3 = new hf0("INT64", 2, if0Var, 0);
        hf0 hf0Var4 = new hf0("UINT64", 3, if0Var, 0);
        if0 if0Var2 = if0.INT;
        hf0 hf0Var5 = new hf0("INT32", 4, if0Var2, 0);
        hf0 hf0Var6 = new hf0("FIXED64", 5, if0Var, 1);
        hf0 hf0Var7 = new hf0("FIXED32", 6, if0Var2, 5);
        hf0 hf0Var8 = new hf0("BOOL", 7, if0.BOOLEAN, 0);
        df0 df0Var = new df0("STRING", 8, if0.STRING, 2);
        c = df0Var;
        if0 if0Var3 = if0.MESSAGE;
        ef0 ef0Var = new ef0("GROUP", 9, if0Var3, 3);
        d = ef0Var;
        ff0 ff0Var = new ff0("MESSAGE", 10, if0Var3, 2);
        e = ff0Var;
        f = new hf0[]{hf0Var, hf0Var2, hf0Var3, hf0Var4, hf0Var5, hf0Var6, hf0Var7, hf0Var8, df0Var, ef0Var, ff0Var, new gf0("BYTES", 11, if0.BYTE_STRING, 2), new hf0("UINT32", 12, if0Var2, 0), new hf0("ENUM", 13, if0.ENUM, 0), new hf0("SFIXED32", 14, if0Var2, 5), new hf0("SFIXED64", 15, if0Var, 1), new hf0("SINT32", 16, if0Var2, 0), new hf0("SINT64", 17, if0Var, 0)};
    }

    public hf0(String str, int i, if0 if0Var, int i2) {
        super(str, i);
        this.f1923a = if0Var;
        this.b = i2;
    }

    public static hf0 valueOf(String str) {
        return (hf0) Enum.valueOf(hf0.class, str);
    }

    public static hf0[] values() {
        return (hf0[]) f.clone();
    }
}
