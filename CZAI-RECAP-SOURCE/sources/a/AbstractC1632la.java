package a;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: renamed from: a.la, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1632la implements InterfaceC1567ki, InterfaceC0710Zi, Serializable {
    private final InterfaceC1567ki<Object> completion;

    public AbstractC1632la(InterfaceC1567ki interfaceC1567ki) {
        this.completion = interfaceC1567ki;
    }

    public InterfaceC1567ki<C2258tb0> create(InterfaceC1567ki<?> interfaceC1567ki) {
        AbstractC0155Dy.u(interfaceC1567ki, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public InterfaceC0710Zi getCallerFrame() {
        InterfaceC1567ki<Object> interfaceC1567ki = this.completion;
        if (interfaceC1567ki instanceof InterfaceC0710Zi) {
            return (InterfaceC0710Zi) interfaceC1567ki;
        }
        return null;
    }

    public final InterfaceC1567ki<Object> getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strC;
        InterfaceC2348uk interfaceC2348uk = (InterfaceC2348uk) getClass().getAnnotation(InterfaceC2348uk.class);
        String str = null;
        if (interfaceC2348uk == null) {
            return null;
        }
        int iV = interfaceC2348uk.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField(AnnotatedPrivateKey.LABEL);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? interfaceC2348uk.l()[iIntValue] : -1;
        G8 g8 = AbstractC0155Dy.q;
        G8 g9 = AbstractC0155Dy.p;
        if (g8 == null) {
            try {
                G8 g10 = new G8(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), 12);
                AbstractC0155Dy.q = g10;
                g8 = g10;
            } catch (Exception unused2) {
                AbstractC0155Dy.q = g9;
                g8 = g9;
            }
        }
        if (g8 != g9) {
            Method method = (Method) g8.b;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = (Method) g8.c;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = (Method) g8.d;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = interfaceC2348uk.c();
        } else {
            strC = str + '/' + interfaceC2348uk.c();
        }
        return new StackTraceElement(strC, interfaceC2348uk.m(), interfaceC2348uk.f(), i);
    }

    public abstract Object invokeSuspend(Object obj);

    public void releaseIntercepted() {
    }

    @Override // a.InterfaceC1567ki
    public final void resumeWith(Object obj) {
        InterfaceC1567ki<Object> interfaceC1567ki = this;
        while (true) {
            AbstractC1632la abstractC1632la = (AbstractC1632la) interfaceC1567ki;
            InterfaceC1567ki<Object> interfaceC1567ki2 = abstractC1632la.completion;
            AbstractC0155Dy.r(interfaceC1567ki2);
            try {
                obj = abstractC1632la.invokeSuspend(obj);
                if (obj == EnumC0684Yi.f1459a) {
                    return;
                }
            } catch (Throwable th) {
                obj = AbstractC2439vx.m(th);
            }
            abstractC1632la.releaseIntercepted();
            if (!(interfaceC1567ki2 instanceof AbstractC1632la)) {
                interfaceC1567ki2.resumeWith(obj);
                return;
            }
            interfaceC1567ki = interfaceC1567ki2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public InterfaceC1567ki<C2258tb0> create(Object obj, InterfaceC1567ki<?> interfaceC1567ki) {
        AbstractC0155Dy.u(interfaceC1567ki, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
