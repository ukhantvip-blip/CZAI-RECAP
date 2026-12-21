package a;

import androidx.media3.effect.BaseGlShaderProgram;

/* JADX INFO: renamed from: a.ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1710ma implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2188a;
    public final /* synthetic */ BaseGlShaderProgram b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ RunnableC1710ma(BaseGlShaderProgram baseGlShaderProgram, Exception exc, int i) {
        this.f2188a = i;
        this.b = baseGlShaderProgram;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2188a) {
            case 0:
                this.b.lambda$queueInputFrame$1(this.c);
                break;
            default:
                this.b.lambda$onError$2(this.c);
                break;
        }
    }
}
