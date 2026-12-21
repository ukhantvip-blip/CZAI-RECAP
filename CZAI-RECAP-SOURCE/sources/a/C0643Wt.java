package a;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: renamed from: a.Wt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0643Wt extends C0617Vt implements X50 {
    public final SQLiteStatement b;

    public C0643Wt(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.b = sQLiteStatement;
    }

    @Override // a.X50
    public final long C() {
        return this.b.executeInsert();
    }

    @Override // a.X50
    public final int l() {
        return this.b.executeUpdateDelete();
    }
}
