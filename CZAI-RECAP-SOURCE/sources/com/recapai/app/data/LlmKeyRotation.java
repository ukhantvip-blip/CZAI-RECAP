package com.recapai.app.data;

import a.AbstractC0155Dy;
import a.AbstractC1753n50;
import a.InterfaceC0721Zt;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface LlmKeyRotation {

    public static final class DefaultImpls {
        public static /* synthetic */ void markKeySuccess$default(LlmKeyRotation llmKeyRotation, String str, String str2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markKeySuccess");
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            llmKeyRotation.markKeySuccess(str, str2);
        }

        public static /* synthetic */ void markSuccess$default(LlmKeyRotation llmKeyRotation, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markSuccess");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            llmKeyRotation.markSuccess(str);
        }

        public static String slotLabelOf(LlmKeyRotation llmKeyRotation, String str) {
            AbstractC0155Dy.u(str, "key");
            int iSlotOf = llmKeyRotation.slotOf(str);
            if (iSlotOf <= 0) {
                return null;
            }
            return iSlotOf + "..." + AbstractC1753n50.s1(str);
        }
    }

    String activeKeyExcluding(Set<String> set);

    int activeKeyIndex();

    String activeKeyLabel();

    String activeKeyMasked();

    String activeKeySlot();

    List<String> allKeys();

    int availableKeyCount();

    List<String> availableKeys();

    List<String> availableKeysExcluding(Set<String> set);

    KeySwitch getLastSwitch();

    boolean isKeyFailure(Throwable th);

    int keyCount();

    String lastUsedKeyFingerprint();

    String lastUsedKeySlot();

    void markKeySuccess(String str, String str2);

    void markSuccess(String str);

    LlmFailureClass restKey(String str, Throwable th);

    boolean rotateOnFailure(Throwable th);

    boolean rotateOnModelRateLimit(String str, InterfaceC0721Zt interfaceC0721Zt);

    String slotLabelOf(String str);

    int slotOf(String str);
}
