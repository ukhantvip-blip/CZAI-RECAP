package a;

import com.recapai.app.data.OpenRouterModelList;
import com.recapai.app.data.PipelineOrchestrator;
import com.recapai.app.data.PipelineStep;
import com.recapai.app.ui.screens.AutoProgressListItem;
import com.recapai.app.ui.screens.AutoProgressListViewModelKt;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: a.v9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2383v9 implements InterfaceC0721Zt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2654a;
    public final /* synthetic */ Map b;

    public /* synthetic */ C2383v9(Map map, int i) {
        this.f2654a = i;
        this.b = map;
    }

    @Override // a.InterfaceC0721Zt
    public final Object invoke(Object obj) {
        switch (this.f2654a) {
            case 0:
                return AutoProgressListViewModelKt.mapAutoProgressList$lambda$5(this.b, (AutoProgressListItem) obj);
            case 1:
                return OpenRouterModelList.sortOpenRouterModelsRecommendedFirst$lambda$2((LinkedHashMap) this.b, (String) obj);
            case 2:
                return PipelineOrchestrator.Companion.encodeSteps$lambda$1(this.b, (PipelineStep) obj);
            default:
                return PipelineOrchestrator.Companion.encodeElapsed$lambda$5(this.b, (PipelineStep) obj);
        }
    }
}
