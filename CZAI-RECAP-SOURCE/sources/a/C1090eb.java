package a;

import com.recapai.app.ui.components.StepRowKt;
import com.recapai.app.ui.screens.BilibiliScreenKt;
import com.recapai.app.ui.screens.HistoryScreenKt;
import com.recapai.app.ui.screens.ProjectDetailScreenKt;
import com.recapai.app.ui.screens.TranslationScreenKt;
import com.recapai.app.ui.screens.VideoImportScreenKt;
import com.recapai.app.ui.screens.support.SupportDesignKt;
import com.recapai.app.ui.screens.support.SupportThankYouScreenKt;

/* JADX INFO: renamed from: a.eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1090eb implements InterfaceC1035du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1774a;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;

    public /* synthetic */ C1090eb(String str, int i, int i2) {
        this.f1774a = i2;
        this.b = str;
        this.c = i;
    }

    @Override // a.InterfaceC1035du
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f1774a;
        InterfaceC1411ih interfaceC1411ih = (InterfaceC1411ih) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return BilibiliScreenKt.InfoPill$lambda$60(this.b, this.c, interfaceC1411ih, iIntValue);
            case 1:
                return HistoryScreenKt.HistoryPausedChip$lambda$31(this.b, this.c, interfaceC1411ih, iIntValue);
            case 2:
                return ProjectDetailScreenKt.MetaChip$lambda$58(this.b, this.c, interfaceC1411ih, iIntValue);
            case 3:
                return StepRowKt.TagChip$lambda$33(this.b, this.c, interfaceC1411ih, iIntValue);
            case 4:
                return SupportDesignKt.SupportBadge$lambda$56(this.b, this.c, interfaceC1411ih, iIntValue);
            case 5:
                return SupportThankYouScreenKt.ThankYouBadge$lambda$9(this.b, this.c, interfaceC1411ih, iIntValue);
            case 6:
                return TranslationScreenKt.AmberWarningLine$lambda$0(this.b, this.c, interfaceC1411ih, iIntValue);
            case 7:
                return VideoImportScreenKt.ErrorCard$lambda$53(this.b, this.c, interfaceC1411ih, iIntValue);
            default:
                return VideoImportScreenKt.SectionLabel$lambda$38(this.b, this.c, interfaceC1411ih, iIntValue);
        }
    }
}
