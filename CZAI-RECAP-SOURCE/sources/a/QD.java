package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class QD {
    private static final /* synthetic */ QD[] $VALUES;
    public static final OD Companion;
    public static final QD ON_ANY;
    public static final QD ON_CREATE;
    public static final QD ON_DESTROY;
    public static final QD ON_PAUSE;
    public static final QD ON_RESUME;
    public static final QD ON_START;
    public static final QD ON_STOP;

    static {
        QD qd = new QD("ON_CREATE", 0);
        ON_CREATE = qd;
        QD qd2 = new QD("ON_START", 1);
        ON_START = qd2;
        QD qd3 = new QD("ON_RESUME", 2);
        ON_RESUME = qd3;
        QD qd4 = new QD("ON_PAUSE", 3);
        ON_PAUSE = qd4;
        QD qd5 = new QD("ON_STOP", 4);
        ON_STOP = qd5;
        QD qd6 = new QD("ON_DESTROY", 5);
        ON_DESTROY = qd6;
        QD qd7 = new QD("ON_ANY", 6);
        ON_ANY = qd7;
        $VALUES = new QD[]{qd, qd2, qd3, qd4, qd5, qd6, qd7};
        Companion = new OD();
    }

    public static QD valueOf(String str) {
        return (QD) Enum.valueOf(QD.class, str);
    }

    public static QD[] values() {
        return (QD[]) $VALUES.clone();
    }

    public final RD a() {
        switch (PD.f921a[ordinal()]) {
            case 1:
            case 2:
                return RD.c;
            case 3:
            case 4:
                return RD.d;
            case 5:
                return RD.e;
            case 6:
                return RD.f1036a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
