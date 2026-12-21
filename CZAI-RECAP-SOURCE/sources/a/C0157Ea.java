package a;

import com.recapai.app.BilibiliDownloadService;
import com.recapai.app.data.remote.BilibiliDownloader;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: renamed from: a.Ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0157Ea implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f352a;
    public final /* synthetic */ File b;

    public /* synthetic */ C0157Ea(File file, int i) {
        this.f352a = i;
        this.b = file;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f352a) {
            case 0:
                return BilibiliDownloadService.runJob$lambda$89(this.b, file);
            case 1:
                return BilibiliDownloader.downloadAdaptive$lambda$31(this.b, file);
            default:
                return BilibiliDownloader.hasPartFiles$lambda$18(this.b, file);
        }
    }
}
