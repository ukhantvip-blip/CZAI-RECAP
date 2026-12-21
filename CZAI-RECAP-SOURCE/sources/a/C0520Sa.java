package a;

import com.recapai.app.BilibiliJobStateStore;
import com.recapai.app.RecapApplication;
import com.recapai.app.data.StorageScannerKt;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: renamed from: a.Sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0520Sa implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1115a;

    public /* synthetic */ C0520Sa(int i) {
        this.f1115a = i;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f1115a) {
            case 0:
                return BilibiliJobStateStore.readAll$lambda$5$lambda$3(file);
            case 1:
                return RecapApplication.onCreate$lambda$12$lambda$11(file);
            default:
                return StorageScannerKt.pruneOldTombstones$lambda$0(file);
        }
    }
}
