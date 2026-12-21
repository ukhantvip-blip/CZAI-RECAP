package com.recapai.app.data.local;

import a.C2258tb0;
import a.InterfaceC0278Ir;
import a.InterfaceC1567ki;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface RenderDao {
    Object deleteJob(String str, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object deleteParts(String str, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object getJob(String str, InterfaceC1567ki<? super RenderJobEntity> interfaceC1567ki);

    Object getParts(String str, InterfaceC1567ki<? super List<RenderPartEntity>> interfaceC1567ki);

    Object getProcessingProjects(InterfaceC1567ki<? super List<String>> interfaceC1567ki);

    InterfaceC0278Ir observeAll();

    InterfaceC0278Ir observeJob(String str);

    void updateProgressSync(String str, float f, String str2, long j);

    Object upsertJob(RenderJobEntity renderJobEntity, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object upsertPart(RenderPartEntity renderPartEntity, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);
}
