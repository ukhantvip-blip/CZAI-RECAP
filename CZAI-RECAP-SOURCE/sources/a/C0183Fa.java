package a;

import com.recapai.app.BilibiliDownloadService;
import com.recapai.app.data.ProjectRepository;
import com.recapai.app.data.TranslationStatusFileKt;
import com.recapai.app.data.VoiceoverRepository;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: renamed from: a.Fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0183Fa implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f410a;
    public final /* synthetic */ String b;

    public /* synthetic */ C0183Fa(String str, int i) {
        this.f410a = i;
        this.b = str;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f410a) {
            case 0:
                return BilibiliDownloadService.runJob$lambda$100$lambda$98(this.b, file);
            case 1:
                return ProjectRepository.deleteProject$lambda$7(this.b, file);
            case 2:
                return TranslationStatusFileKt.loadLatestTranslationStatus$lambda$0(this.b, file);
            default:
                return VoiceoverRepository.deleteStaleMasterTmpFiles$lambda$4(this.b, file);
        }
    }
}
