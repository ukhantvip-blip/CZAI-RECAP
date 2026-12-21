package a;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: a.Vc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0600Vc implements InterfaceC2753zz, Serializable {
    public static final Object NO_RECEIVER = C0574Uc.f1238a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC2753zz reflected;
    private final String signature;

    public AbstractC0600Vc(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // a.InterfaceC2753zz
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // a.InterfaceC2753zz
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC2753zz compute() {
        InterfaceC2753zz interfaceC2753zz = this.reflected;
        if (interfaceC2753zz != null) {
            return interfaceC2753zz;
        }
        InterfaceC2753zz interfaceC2753zzComputeReflected = computeReflected();
        this.reflected = interfaceC2753zzComputeReflected;
        return interfaceC2753zzComputeReflected;
    }

    public abstract InterfaceC2753zz computeReflected();

    @Override // a.InterfaceC2675yz
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public InterfaceC0104Bz getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return OU.a(cls);
        }
        OU.f875a.getClass();
        return new C1310hO(cls);
    }

    @Override // a.InterfaceC2753zz
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract InterfaceC2753zz getReflected();

    @Override // a.InterfaceC2753zz
    public InterfaceC0415Nz getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // a.InterfaceC2753zz
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // a.InterfaceC2753zz
    public EnumC0441Oz getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // a.InterfaceC2753zz
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // a.InterfaceC2753zz
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // a.InterfaceC2753zz
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
