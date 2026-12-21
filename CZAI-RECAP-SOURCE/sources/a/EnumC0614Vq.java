package a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: a.Vq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0614Vq {
    public static final EnumC0614Vq b;
    public static final EnumC0614Vq c;
    public static final EnumC0614Vq[] d;
    public static final /* synthetic */ EnumC0614Vq[] e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1304a;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0614Vq EF0;

    static {
        EnumC1118ez enumC1118ez = EnumC1118ez.DOUBLE;
        EnumC0614Vq enumC0614Vq = new EnumC0614Vq("DOUBLE", 0, 0, 1, enumC1118ez);
        EnumC1118ez enumC1118ez2 = EnumC1118ez.FLOAT;
        EnumC0614Vq enumC0614Vq2 = new EnumC0614Vq("FLOAT", 1, 1, 1, enumC1118ez2);
        EnumC1118ez enumC1118ez3 = EnumC1118ez.LONG;
        EnumC0614Vq enumC0614Vq3 = new EnumC0614Vq("INT64", 2, 2, 1, enumC1118ez3);
        EnumC0614Vq enumC0614Vq4 = new EnumC0614Vq("UINT64", 3, 3, 1, enumC1118ez3);
        EnumC1118ez enumC1118ez4 = EnumC1118ez.INT;
        EnumC0614Vq enumC0614Vq5 = new EnumC0614Vq("INT32", 4, 4, 1, enumC1118ez4);
        EnumC0614Vq enumC0614Vq6 = new EnumC0614Vq("FIXED64", 5, 5, 1, enumC1118ez3);
        EnumC0614Vq enumC0614Vq7 = new EnumC0614Vq("FIXED32", 6, 6, 1, enumC1118ez4);
        EnumC1118ez enumC1118ez5 = EnumC1118ez.BOOLEAN;
        EnumC0614Vq enumC0614Vq8 = new EnumC0614Vq("BOOL", 7, 7, 1, enumC1118ez5);
        EnumC1118ez enumC1118ez6 = EnumC1118ez.STRING;
        EnumC0614Vq enumC0614Vq9 = new EnumC0614Vq("STRING", 8, 8, 1, enumC1118ez6);
        EnumC1118ez enumC1118ez7 = EnumC1118ez.MESSAGE;
        EnumC0614Vq enumC0614Vq10 = new EnumC0614Vq("MESSAGE", 9, 9, 1, enumC1118ez7);
        EnumC1118ez enumC1118ez8 = EnumC1118ez.BYTE_STRING;
        EnumC0614Vq enumC0614Vq11 = new EnumC0614Vq("BYTES", 10, 10, 1, enumC1118ez8);
        EnumC0614Vq enumC0614Vq12 = new EnumC0614Vq("UINT32", 11, 11, 1, enumC1118ez4);
        EnumC1118ez enumC1118ez9 = EnumC1118ez.ENUM;
        EnumC0614Vq enumC0614Vq13 = new EnumC0614Vq("ENUM", 12, 12, 1, enumC1118ez9);
        EnumC0614Vq enumC0614Vq14 = new EnumC0614Vq("SFIXED32", 13, 13, 1, enumC1118ez4);
        EnumC0614Vq enumC0614Vq15 = new EnumC0614Vq("SFIXED64", 14, 14, 1, enumC1118ez3);
        EnumC0614Vq enumC0614Vq16 = new EnumC0614Vq("SINT32", 15, 15, 1, enumC1118ez4);
        EnumC0614Vq enumC0614Vq17 = new EnumC0614Vq("SINT64", 16, 16, 1, enumC1118ez3);
        EnumC0614Vq enumC0614Vq18 = new EnumC0614Vq("GROUP", 17, 17, 1, enumC1118ez7);
        EnumC0614Vq enumC0614Vq19 = new EnumC0614Vq("DOUBLE_LIST", 18, 18, 2, enumC1118ez);
        EnumC0614Vq enumC0614Vq20 = new EnumC0614Vq("FLOAT_LIST", 19, 19, 2, enumC1118ez2);
        EnumC0614Vq enumC0614Vq21 = new EnumC0614Vq("INT64_LIST", 20, 20, 2, enumC1118ez3);
        EnumC0614Vq enumC0614Vq22 = new EnumC0614Vq("UINT64_LIST", 21, 21, 2, enumC1118ez3);
        EnumC0614Vq enumC0614Vq23 = new EnumC0614Vq("INT32_LIST", 22, 22, 2, enumC1118ez4);
        EnumC0614Vq enumC0614Vq24 = new EnumC0614Vq("FIXED64_LIST", 23, 23, 2, enumC1118ez3);
        EnumC0614Vq enumC0614Vq25 = new EnumC0614Vq("FIXED32_LIST", 24, 24, 2, enumC1118ez4);
        EnumC0614Vq enumC0614Vq26 = new EnumC0614Vq("BOOL_LIST", 25, 25, 2, enumC1118ez5);
        EnumC0614Vq enumC0614Vq27 = new EnumC0614Vq("STRING_LIST", 26, 26, 2, enumC1118ez6);
        EnumC0614Vq enumC0614Vq28 = new EnumC0614Vq("MESSAGE_LIST", 27, 27, 2, enumC1118ez7);
        EnumC0614Vq enumC0614Vq29 = new EnumC0614Vq("BYTES_LIST", 28, 28, 2, enumC1118ez8);
        EnumC0614Vq enumC0614Vq30 = new EnumC0614Vq("UINT32_LIST", 29, 29, 2, enumC1118ez4);
        EnumC0614Vq enumC0614Vq31 = new EnumC0614Vq("ENUM_LIST", 30, 30, 2, enumC1118ez9);
        EnumC0614Vq enumC0614Vq32 = new EnumC0614Vq("SFIXED32_LIST", 31, 31, 2, enumC1118ez4);
        EnumC0614Vq enumC0614Vq33 = new EnumC0614Vq("SFIXED64_LIST", 32, 32, 2, enumC1118ez3);
        EnumC0614Vq enumC0614Vq34 = new EnumC0614Vq("SINT32_LIST", 33, 33, 2, enumC1118ez4);
        EnumC0614Vq enumC0614Vq35 = new EnumC0614Vq("SINT64_LIST", 34, 34, 2, enumC1118ez3);
        EnumC0614Vq enumC0614Vq36 = new EnumC0614Vq("DOUBLE_LIST_PACKED", 35, 35, 3, enumC1118ez);
        b = enumC0614Vq36;
        EnumC0614Vq enumC0614Vq37 = new EnumC0614Vq("FLOAT_LIST_PACKED", 36, 36, 3, enumC1118ez2);
        EnumC0614Vq enumC0614Vq38 = new EnumC0614Vq("INT64_LIST_PACKED", 37, 37, 3, enumC1118ez3);
        EnumC0614Vq enumC0614Vq39 = new EnumC0614Vq("UINT64_LIST_PACKED", 38, 38, 3, enumC1118ez3);
        EnumC0614Vq enumC0614Vq40 = new EnumC0614Vq("INT32_LIST_PACKED", 39, 39, 3, enumC1118ez4);
        EnumC0614Vq enumC0614Vq41 = new EnumC0614Vq("FIXED64_LIST_PACKED", 40, 40, 3, enumC1118ez3);
        EnumC0614Vq enumC0614Vq42 = new EnumC0614Vq("FIXED32_LIST_PACKED", 41, 41, 3, enumC1118ez4);
        EnumC0614Vq enumC0614Vq43 = new EnumC0614Vq("BOOL_LIST_PACKED", 42, 42, 3, enumC1118ez5);
        EnumC0614Vq enumC0614Vq44 = new EnumC0614Vq("UINT32_LIST_PACKED", 43, 43, 3, enumC1118ez4);
        EnumC0614Vq enumC0614Vq45 = new EnumC0614Vq("ENUM_LIST_PACKED", 44, 44, 3, enumC1118ez9);
        EnumC0614Vq enumC0614Vq46 = new EnumC0614Vq("SFIXED32_LIST_PACKED", 45, 45, 3, enumC1118ez4);
        EnumC0614Vq enumC0614Vq47 = new EnumC0614Vq("SFIXED64_LIST_PACKED", 46, 46, 3, enumC1118ez3);
        EnumC0614Vq enumC0614Vq48 = new EnumC0614Vq("SINT32_LIST_PACKED", 47, 47, 3, enumC1118ez4);
        EnumC0614Vq enumC0614Vq49 = new EnumC0614Vq("SINT64_LIST_PACKED", 48, 48, 3, enumC1118ez3);
        c = enumC0614Vq49;
        e = new EnumC0614Vq[]{enumC0614Vq, enumC0614Vq2, enumC0614Vq3, enumC0614Vq4, enumC0614Vq5, enumC0614Vq6, enumC0614Vq7, enumC0614Vq8, enumC0614Vq9, enumC0614Vq10, enumC0614Vq11, enumC0614Vq12, enumC0614Vq13, enumC0614Vq14, enumC0614Vq15, enumC0614Vq16, enumC0614Vq17, enumC0614Vq18, enumC0614Vq19, enumC0614Vq20, enumC0614Vq21, enumC0614Vq22, enumC0614Vq23, enumC0614Vq24, enumC0614Vq25, enumC0614Vq26, enumC0614Vq27, enumC0614Vq28, enumC0614Vq29, enumC0614Vq30, enumC0614Vq31, enumC0614Vq32, enumC0614Vq33, enumC0614Vq34, enumC0614Vq35, enumC0614Vq36, enumC0614Vq37, enumC0614Vq38, enumC0614Vq39, enumC0614Vq40, enumC0614Vq41, enumC0614Vq42, enumC0614Vq43, enumC0614Vq44, enumC0614Vq45, enumC0614Vq46, enumC0614Vq47, enumC0614Vq48, enumC0614Vq49, new EnumC0614Vq("GROUP_LIST", 49, 49, 2, enumC1118ez7), new EnumC0614Vq("MAP", 50, 50, 4, EnumC1118ez.VOID)};
        EnumC0614Vq[] enumC0614VqArrValues = values();
        d = new EnumC0614Vq[enumC0614VqArrValues.length];
        for (EnumC0614Vq enumC0614Vq50 : enumC0614VqArrValues) {
            d[enumC0614Vq50.f1304a] = enumC0614Vq50;
        }
    }

    public EnumC0614Vq(String str, int i, int i2, int i3, EnumC1118ez enumC1118ez) {
        super(str, i);
        this.f1304a = i2;
        int iC = J7.C(i3);
        if (iC == 1 || iC == 3) {
            enumC1118ez.getClass();
        }
        if (i3 == 1) {
            enumC1118ez.ordinal();
        }
    }

    public static EnumC0614Vq valueOf(String str) {
        return (EnumC0614Vq) Enum.valueOf(EnumC0614Vq.class, str);
    }

    public static EnumC0614Vq[] values() {
        return (EnumC0614Vq[]) e.clone();
    }

    public final int a() {
        return this.f1304a;
    }
}
