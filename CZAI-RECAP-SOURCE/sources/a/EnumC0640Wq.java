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
/* JADX INFO: renamed from: a.Wq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0640Wq {
    public static final EnumC0640Wq b;
    public static final EnumC0640Wq c;
    public static final EnumC0640Wq[] d;
    public static final /* synthetic */ EnumC0640Wq[] e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1359a;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0640Wq EF0;

    static {
        EnumC1196fz enumC1196fz = EnumC1196fz.DOUBLE;
        EnumC0640Wq enumC0640Wq = new EnumC0640Wq("DOUBLE", 0, 0, 1, enumC1196fz);
        EnumC1196fz enumC1196fz2 = EnumC1196fz.FLOAT;
        EnumC0640Wq enumC0640Wq2 = new EnumC0640Wq("FLOAT", 1, 1, 1, enumC1196fz2);
        EnumC1196fz enumC1196fz3 = EnumC1196fz.LONG;
        EnumC0640Wq enumC0640Wq3 = new EnumC0640Wq("INT64", 2, 2, 1, enumC1196fz3);
        EnumC0640Wq enumC0640Wq4 = new EnumC0640Wq("UINT64", 3, 3, 1, enumC1196fz3);
        EnumC1196fz enumC1196fz4 = EnumC1196fz.INT;
        EnumC0640Wq enumC0640Wq5 = new EnumC0640Wq("INT32", 4, 4, 1, enumC1196fz4);
        EnumC0640Wq enumC0640Wq6 = new EnumC0640Wq("FIXED64", 5, 5, 1, enumC1196fz3);
        EnumC0640Wq enumC0640Wq7 = new EnumC0640Wq("FIXED32", 6, 6, 1, enumC1196fz4);
        EnumC1196fz enumC1196fz5 = EnumC1196fz.BOOLEAN;
        EnumC0640Wq enumC0640Wq8 = new EnumC0640Wq("BOOL", 7, 7, 1, enumC1196fz5);
        EnumC1196fz enumC1196fz6 = EnumC1196fz.STRING;
        EnumC0640Wq enumC0640Wq9 = new EnumC0640Wq("STRING", 8, 8, 1, enumC1196fz6);
        EnumC1196fz enumC1196fz7 = EnumC1196fz.MESSAGE;
        EnumC0640Wq enumC0640Wq10 = new EnumC0640Wq("MESSAGE", 9, 9, 1, enumC1196fz7);
        EnumC1196fz enumC1196fz8 = EnumC1196fz.BYTE_STRING;
        EnumC0640Wq enumC0640Wq11 = new EnumC0640Wq("BYTES", 10, 10, 1, enumC1196fz8);
        EnumC0640Wq enumC0640Wq12 = new EnumC0640Wq("UINT32", 11, 11, 1, enumC1196fz4);
        EnumC1196fz enumC1196fz9 = EnumC1196fz.ENUM;
        EnumC0640Wq enumC0640Wq13 = new EnumC0640Wq("ENUM", 12, 12, 1, enumC1196fz9);
        EnumC0640Wq enumC0640Wq14 = new EnumC0640Wq("SFIXED32", 13, 13, 1, enumC1196fz4);
        EnumC0640Wq enumC0640Wq15 = new EnumC0640Wq("SFIXED64", 14, 14, 1, enumC1196fz3);
        EnumC0640Wq enumC0640Wq16 = new EnumC0640Wq("SINT32", 15, 15, 1, enumC1196fz4);
        EnumC0640Wq enumC0640Wq17 = new EnumC0640Wq("SINT64", 16, 16, 1, enumC1196fz3);
        EnumC0640Wq enumC0640Wq18 = new EnumC0640Wq("GROUP", 17, 17, 1, enumC1196fz7);
        EnumC0640Wq enumC0640Wq19 = new EnumC0640Wq("DOUBLE_LIST", 18, 18, 2, enumC1196fz);
        EnumC0640Wq enumC0640Wq20 = new EnumC0640Wq("FLOAT_LIST", 19, 19, 2, enumC1196fz2);
        EnumC0640Wq enumC0640Wq21 = new EnumC0640Wq("INT64_LIST", 20, 20, 2, enumC1196fz3);
        EnumC0640Wq enumC0640Wq22 = new EnumC0640Wq("UINT64_LIST", 21, 21, 2, enumC1196fz3);
        EnumC0640Wq enumC0640Wq23 = new EnumC0640Wq("INT32_LIST", 22, 22, 2, enumC1196fz4);
        EnumC0640Wq enumC0640Wq24 = new EnumC0640Wq("FIXED64_LIST", 23, 23, 2, enumC1196fz3);
        EnumC0640Wq enumC0640Wq25 = new EnumC0640Wq("FIXED32_LIST", 24, 24, 2, enumC1196fz4);
        EnumC0640Wq enumC0640Wq26 = new EnumC0640Wq("BOOL_LIST", 25, 25, 2, enumC1196fz5);
        EnumC0640Wq enumC0640Wq27 = new EnumC0640Wq("STRING_LIST", 26, 26, 2, enumC1196fz6);
        EnumC0640Wq enumC0640Wq28 = new EnumC0640Wq("MESSAGE_LIST", 27, 27, 2, enumC1196fz7);
        EnumC0640Wq enumC0640Wq29 = new EnumC0640Wq("BYTES_LIST", 28, 28, 2, enumC1196fz8);
        EnumC0640Wq enumC0640Wq30 = new EnumC0640Wq("UINT32_LIST", 29, 29, 2, enumC1196fz4);
        EnumC0640Wq enumC0640Wq31 = new EnumC0640Wq("ENUM_LIST", 30, 30, 2, enumC1196fz9);
        EnumC0640Wq enumC0640Wq32 = new EnumC0640Wq("SFIXED32_LIST", 31, 31, 2, enumC1196fz4);
        EnumC0640Wq enumC0640Wq33 = new EnumC0640Wq("SFIXED64_LIST", 32, 32, 2, enumC1196fz3);
        EnumC0640Wq enumC0640Wq34 = new EnumC0640Wq("SINT32_LIST", 33, 33, 2, enumC1196fz4);
        EnumC0640Wq enumC0640Wq35 = new EnumC0640Wq("SINT64_LIST", 34, 34, 2, enumC1196fz3);
        EnumC0640Wq enumC0640Wq36 = new EnumC0640Wq("DOUBLE_LIST_PACKED", 35, 35, 3, enumC1196fz);
        b = enumC0640Wq36;
        EnumC0640Wq enumC0640Wq37 = new EnumC0640Wq("FLOAT_LIST_PACKED", 36, 36, 3, enumC1196fz2);
        EnumC0640Wq enumC0640Wq38 = new EnumC0640Wq("INT64_LIST_PACKED", 37, 37, 3, enumC1196fz3);
        EnumC0640Wq enumC0640Wq39 = new EnumC0640Wq("UINT64_LIST_PACKED", 38, 38, 3, enumC1196fz3);
        EnumC0640Wq enumC0640Wq40 = new EnumC0640Wq("INT32_LIST_PACKED", 39, 39, 3, enumC1196fz4);
        EnumC0640Wq enumC0640Wq41 = new EnumC0640Wq("FIXED64_LIST_PACKED", 40, 40, 3, enumC1196fz3);
        EnumC0640Wq enumC0640Wq42 = new EnumC0640Wq("FIXED32_LIST_PACKED", 41, 41, 3, enumC1196fz4);
        EnumC0640Wq enumC0640Wq43 = new EnumC0640Wq("BOOL_LIST_PACKED", 42, 42, 3, enumC1196fz5);
        EnumC0640Wq enumC0640Wq44 = new EnumC0640Wq("UINT32_LIST_PACKED", 43, 43, 3, enumC1196fz4);
        EnumC0640Wq enumC0640Wq45 = new EnumC0640Wq("ENUM_LIST_PACKED", 44, 44, 3, enumC1196fz9);
        EnumC0640Wq enumC0640Wq46 = new EnumC0640Wq("SFIXED32_LIST_PACKED", 45, 45, 3, enumC1196fz4);
        EnumC0640Wq enumC0640Wq47 = new EnumC0640Wq("SFIXED64_LIST_PACKED", 46, 46, 3, enumC1196fz3);
        EnumC0640Wq enumC0640Wq48 = new EnumC0640Wq("SINT32_LIST_PACKED", 47, 47, 3, enumC1196fz4);
        EnumC0640Wq enumC0640Wq49 = new EnumC0640Wq("SINT64_LIST_PACKED", 48, 48, 3, enumC1196fz3);
        c = enumC0640Wq49;
        e = new EnumC0640Wq[]{enumC0640Wq, enumC0640Wq2, enumC0640Wq3, enumC0640Wq4, enumC0640Wq5, enumC0640Wq6, enumC0640Wq7, enumC0640Wq8, enumC0640Wq9, enumC0640Wq10, enumC0640Wq11, enumC0640Wq12, enumC0640Wq13, enumC0640Wq14, enumC0640Wq15, enumC0640Wq16, enumC0640Wq17, enumC0640Wq18, enumC0640Wq19, enumC0640Wq20, enumC0640Wq21, enumC0640Wq22, enumC0640Wq23, enumC0640Wq24, enumC0640Wq25, enumC0640Wq26, enumC0640Wq27, enumC0640Wq28, enumC0640Wq29, enumC0640Wq30, enumC0640Wq31, enumC0640Wq32, enumC0640Wq33, enumC0640Wq34, enumC0640Wq35, enumC0640Wq36, enumC0640Wq37, enumC0640Wq38, enumC0640Wq39, enumC0640Wq40, enumC0640Wq41, enumC0640Wq42, enumC0640Wq43, enumC0640Wq44, enumC0640Wq45, enumC0640Wq46, enumC0640Wq47, enumC0640Wq48, enumC0640Wq49, new EnumC0640Wq("GROUP_LIST", 49, 49, 2, enumC1196fz7), new EnumC0640Wq("MAP", 50, 50, 4, EnumC1196fz.VOID)};
        EnumC0640Wq[] enumC0640WqArrValues = values();
        d = new EnumC0640Wq[enumC0640WqArrValues.length];
        for (EnumC0640Wq enumC0640Wq50 : enumC0640WqArrValues) {
            d[enumC0640Wq50.f1359a] = enumC0640Wq50;
        }
    }

    public EnumC0640Wq(String str, int i, int i2, int i3, EnumC1196fz enumC1196fz) {
        super(str, i);
        this.f1359a = i2;
        int iC = J7.C(i3);
        if (iC == 1 || iC == 3) {
            enumC1196fz.getClass();
        }
        if (i3 == 1) {
            enumC1196fz.ordinal();
        }
    }

    public static EnumC0640Wq valueOf(String str) {
        return (EnumC0640Wq) Enum.valueOf(EnumC0640Wq.class, str);
    }

    public static EnumC0640Wq[] values() {
        return (EnumC0640Wq[]) e.clone();
    }

    public final int a() {
        return this.f1359a;
    }
}
