package com.recapai.app.data.local;

import a.C2258tb0;
import a.InterfaceC0278Ir;
import a.InterfaceC1567ki;

/* JADX INFO: loaded from: classes.dex */
public interface ProjectDao {
    Object deleteById(String str, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object getById(String str, InterfaceC1567ki<? super ProjectEntity> interfaceC1567ki);

    Object insert(ProjectEntity projectEntity, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    InterfaceC0278Ir observeAll();

    InterfaceC0278Ir observeById(String str);

    InterfaceC0278Ir observeTranscriptionError(String str);

    InterfaceC0278Ir observeTranscriptionStatus(String str);

    Object updateDurationMs(String str, long j, InterfaceC1567ki<? super Integer> interfaceC1567ki);

    Object updateSourceLanguage(String str, String str2, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object updateTranscriptionStatus(String str, String str2, String str3, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);
}
