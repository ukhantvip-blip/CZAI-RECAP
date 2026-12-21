package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.InterfaceC0172Ep;

/* JADX INFO: loaded from: classes.dex */
public enum TranslationLanguage {
    MYANMAR("my", "Myanmar"),
    THAI("th", "Thai");

    private final String code;
    private final String label;
    private static final /* synthetic */ InterfaceC0172Ep $ENTRIES = AbstractC0155Dy.E(values());
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
        public final TranslationLanguage fromCode(String str) {
            AbstractC0155Dy.u(str, "code");
            for (TranslationLanguage translationLanguage : TranslationLanguage.values()) {
                if (AbstractC0155Dy.n(translationLanguage.getCode(), str)) {
                    if (translationLanguage == null) {
                        return TranslationLanguage.MYANMAR;
                    }
                    return translationLanguage;
                }
            }
            translationLanguage = null;
            if (translationLanguage == null) {
                return TranslationLanguage.MYANMAR;
            }
            return translationLanguage;
        }

        public /* synthetic */ Companion(AbstractC0949cl abstractC0949cl) {
            this();
        }
    }

    TranslationLanguage(String str, String str2) {
        this.code = str;
        this.label = str2;
    }

    public static InterfaceC0172Ep getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getLabel() {
        return this.label;
    }
}
