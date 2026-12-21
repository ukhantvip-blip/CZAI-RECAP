package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC0949cl;
import a.InterfaceC0172Ep;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public enum LlmProvider {
    GEMINI("gemini", "Gemini"),
    OPENROUTER("openrouter", "OpenRouter");

    private final String id;
    private final String label;
    private static final /* synthetic */ InterfaceC0172Ep $ENTRIES = AbstractC0155Dy.E(values());
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        private Companion() {
        }

        public final LlmProvider fromId(String str) {
            Object next;
            AbstractC0155Dy.u(str, TtmlNode.ATTR_ID);
            Iterator<E> it = LlmProvider.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC0155Dy.n(((LlmProvider) next).getId(), str));
            LlmProvider llmProvider = (LlmProvider) next;
            return llmProvider == null ? LlmProvider.GEMINI : llmProvider;
        }

        public /* synthetic */ Companion(AbstractC0949cl abstractC0949cl) {
            this();
        }
    }

    LlmProvider(String str, String str2) {
        this.id = str;
        this.label = str2;
    }

    public static InterfaceC0172Ep getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }
}
