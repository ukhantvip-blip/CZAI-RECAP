package a;

/* JADX INFO: renamed from: a.dH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0992dH {
    public final int endVersion;
    public final int startVersion;

    public AbstractC0992dH(int i, int i2) {
        this.startVersion = i;
        this.endVersion = i2;
    }

    public abstract void migrate(T50 t50);
}
