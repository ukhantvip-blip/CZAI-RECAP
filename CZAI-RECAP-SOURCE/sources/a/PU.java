package a;

/* JADX INFO: loaded from: classes2.dex */
public final class PU {
    public static String a(InterfaceC1579ku interfaceC1579ku) {
        String string = interfaceC1579ku.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
