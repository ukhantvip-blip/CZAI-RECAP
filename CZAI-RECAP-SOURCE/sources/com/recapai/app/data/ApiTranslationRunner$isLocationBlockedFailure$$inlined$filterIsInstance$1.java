package com.recapai.app.data;

import a.InterfaceC0721Zt;
import a.PA;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes.dex */
public final class ApiTranslationRunner$isLocationBlockedFailure$$inlined$filterIsInstance$1 extends PA implements InterfaceC0721Zt {
    public static final ApiTranslationRunner$isLocationBlockedFailure$$inlined$filterIsInstance$1 INSTANCE = new ApiTranslationRunner$isLocationBlockedFailure$$inlined$filterIsInstance$1();

    public ApiTranslationRunner$isLocationBlockedFailure$$inlined$filterIsInstance$1() {
        super(1);
    }

    @Override // a.InterfaceC0721Zt
    public final Boolean invoke(Object obj) {
        return Boolean.valueOf(obj instanceof HttpException);
    }
}
