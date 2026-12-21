package com.recapai.app.data;

import a.C2258tb0;
import a.InterfaceC1567ki;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface ScriptFixCleanStore {
    Object load(String str, TranslationLanguage translationLanguage, InterfaceC1567ki<? super Map<Integer, CleanedLine>> interfaceC1567ki);

    Object save(String str, TranslationLanguage translationLanguage, Map<Integer, CleanedLine> map, InterfaceC1567ki<? super C2258tb0> interfaceC1567ki);
}
