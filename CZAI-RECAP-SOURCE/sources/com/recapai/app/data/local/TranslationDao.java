package com.recapai.app.data.local;

import a.C2258tb0;
import a.InterfaceC0278Ir;
import a.InterfaceC1567ki;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface TranslationDao {
    Object countForProject(String str, String str2, InterfaceC1567ki<? super Integer> interfaceC1567ki);

    Object deleteBySegmentIds(String str, String str2, List<String> list, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object deleteForProject(String str, String str2, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);

    Object getForProject(String str, String str2, InterfaceC1567ki<? super List<TranslationEntity>> interfaceC1567ki);

    InterfaceC0278Ir observeCountForProject(String str);

    InterfaceC0278Ir observeForProject(String str, String str2);

    Object upsertAll(List<TranslationEntity> list, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);
}
