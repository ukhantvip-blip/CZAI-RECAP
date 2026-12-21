package a;

import com.recapai.app.BilibiliDownloadService;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: renamed from: a.Ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0261Ia implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f568a;
    public final /* synthetic */ File b;
    public final /* synthetic */ File c;

    public /* synthetic */ C0261Ia(File file, File file2, int i) {
        this.f568a = i;
        this.b = file;
        this.c = file2;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f568a) {
            case 0:
                return BilibiliDownloadService.tryEstimatedDashRangeOutputs$lambda$66(this.b, this.c, file);
            case 1:
                return BilibiliDownloadService.tryEstimatedDashRangeOutputs$dropRangeFiles$58$lambda$56(this.b, this.c, file);
            case 2:
                return BilibiliDownloadService.tryDashSidxOutputs$lambda$34(this.b, this.c, file);
            case 3:
                return BilibiliDownloadService.tryDashSidxOutputs$lambda$23(this.b, this.c, file);
            case 4:
                return BilibiliDownloadService.tryDashSidxOutputs$dropRangeFiles$lambda$21(this.b, this.c, file);
            default:
                return BilibiliDownloadService.pageTrackBytesOnDisk$lambda$15(this.b, this.c, file);
        }
    }
}
