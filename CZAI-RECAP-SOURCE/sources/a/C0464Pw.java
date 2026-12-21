package a;

/* JADX INFO: renamed from: a.Pw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0464Pw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f959a;
    public final Object b;
    public final Object c;

    public C0464Pw(Object obj, Object obj2, Object obj3) {
        this.f959a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public final IllegalArgumentException a() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f959a;
        sb.append(obj);
        sb.append("=");
        sb.append(this.b);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.c);
        return new IllegalArgumentException(sb.toString());
    }
}
