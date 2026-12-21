package a;

import android.view.RenderNode;

/* JADX INFO: renamed from: a.rV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2094rV {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2094rV f2447a = new C2094rV();

    public final int a(RenderNode renderNode) {
        return renderNode.getAmbientShadowColor();
    }

    public final int b(RenderNode renderNode) {
        return renderNode.getSpotShadowColor();
    }

    public final void c(RenderNode renderNode, int i) {
        renderNode.setAmbientShadowColor(i);
    }

    public final void d(RenderNode renderNode, int i) {
        renderNode.setSpotShadowColor(i);
    }
}
