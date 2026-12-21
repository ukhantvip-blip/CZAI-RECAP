package a;

import android.content.SharedPreferences;
import com.recapai.app.ui.screens.ProjectDetailViewModel;
import com.recapai.app.ui.screens.RenderViewModel;
import com.recapai.app.ui.screens.VoiceoverViewModel;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class YS implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1445a;
    public final /* synthetic */ AbstractC2730zd0 b;

    public /* synthetic */ YS(AbstractC2730zd0 abstractC2730zd0, int i) {
        this.f1445a = i;
        this.b = abstractC2730zd0;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        switch (this.f1445a) {
            case 0:
                ProjectDetailViewModel.styleChosenListener$lambda$7((ProjectDetailViewModel) this.b, sharedPreferences, str);
                break;
            case 1:
                RenderViewModel.retellCycleListener$lambda$10((RenderViewModel) this.b, sharedPreferences, str);
                break;
            default:
                VoiceoverViewModel.retellLockListener$lambda$7((VoiceoverViewModel) this.b, sharedPreferences, str);
                break;
        }
    }
}
