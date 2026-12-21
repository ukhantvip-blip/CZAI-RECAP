package a;

import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: a.bT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0847bT implements InterfaceC2522x00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1607a;
    public final C0392Nc b;
    public final AbstractC0366Mc c;
    public final EnumC0545Sz d;
    public final SN e;
    public final Integer f;

    public C0847bT(String str, AbstractC0366Mc abstractC0366Mc, EnumC0545Sz enumC0545Sz, SN sn, Integer num) {
        this.f1607a = str;
        this.b = AbstractC1249gc0.b(str);
        this.c = abstractC0366Mc;
        this.d = enumC0545Sz;
        this.e = sn;
        this.f = num;
    }

    public static C0847bT a(String str, AbstractC0366Mc abstractC0366Mc, EnumC0545Sz enumC0545Sz, SN sn, Integer num) throws GeneralSecurityException {
        if (sn == SN.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new C0847bT(str, abstractC0366Mc, enumC0545Sz, sn, num);
    }
}
