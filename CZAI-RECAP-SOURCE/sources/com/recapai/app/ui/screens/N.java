package com.recapai.app.ui.screens;

import a.InterfaceC0695Yt;
import a.ZI;
import com.recapai.app.domain.model.Project;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements InterfaceC0695Yt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3162a;
    public final /* synthetic */ Project b;
    public final /* synthetic */ ZI c;

    public /* synthetic */ N(Project project, ZI zi, int i) {
        this.f3162a = i;
        this.b = project;
        this.c = zi;
    }

    @Override // a.InterfaceC0695Yt
    public final Object invoke() {
        switch (this.f3162a) {
            case 0:
                return HistoryScreenKt.AnonymousClass1.invoke$lambda$12$lambda$2$lambda$1$lambda$0(this.b, this.c);
            default:
                return ProjectDetailScreenKt$ProjectDetailScreen$7$3$2$1$1.invoke$lambda$2$lambda$1(this.b, this.c);
        }
    }
}
