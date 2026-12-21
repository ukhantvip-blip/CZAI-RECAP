package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: a.az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0806az implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0806az f1576a;
    public static final /* synthetic */ EnumC0806az[] b;

    static {
        EnumC0806az enumC0806az = new EnumC0806az("INSTANCE", 0);
        f1576a = enumC0806az;
        b = new EnumC0806az[]{enumC0806az};
    }

    public static EnumC0806az valueOf(String str) {
        return (EnumC0806az) Enum.valueOf(EnumC0806az.class, str);
    }

    public static EnumC0806az[] values() {
        return (EnumC0806az[]) b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("no calls to next() since the last call to remove()");
    }
}
