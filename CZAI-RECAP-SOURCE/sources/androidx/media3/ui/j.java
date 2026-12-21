package androidx.media3.ui;

import a.InterfaceC2168sR;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements InterfaceC2168sR {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3040a;

    public /* synthetic */ j(int i) {
        this.f3040a = i;
    }

    @Override // a.InterfaceC2168sR
    public final boolean apply(Object obj) {
        switch (this.f3040a) {
            case 0:
                return SubtitleViewUtils.lambda$removeAllEmbeddedStyling$0(obj);
            default:
                return SubtitleViewUtils.lambda$removeEmbeddedFontSizes$1(obj);
        }
    }
}
