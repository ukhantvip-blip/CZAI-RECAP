package a;

import java.io.File;

/* JADX INFO: renamed from: a.fr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1188fr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f1837a;

    public AbstractC1188fr(File file) {
        AbstractC0155Dy.u(file, "root");
        this.f1837a = file;
    }

    public abstract File a();
}
