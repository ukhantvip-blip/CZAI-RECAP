package a;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public class S implements Iterator, InterfaceC0156Dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1076a;
    public int b;
    public final Object c;

    public /* synthetic */ S(Object obj, int i) {
        this.f1076a = i;
        this.c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1076a) {
            case 0:
                return this.b < ((V) this.c).size();
            case 1:
                return this.b < ((Object[]) this.c).length;
            case 2:
                return this.b < ((C2126rw) this.c).f2468a;
            case 3:
                return this.b < ((U30) this.c).e();
            default:
                return this.b < ((ViewGroup) this.c).getChildCount();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1076a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.b;
                this.b = i + 1;
                return ((V) this.c).get(i);
            case 1:
                try {
                    Object[] objArr = (Object[]) this.c;
                    int i2 = this.b;
                    this.b = i2 + 1;
                    return objArr[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.b--;
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                Object[] objArr2 = ((C2126rw) this.c).b;
                int i3 = this.b;
                this.b = i3 + 1;
                Object obj = objArr2[i3];
                AbstractC0155Dy.s(obj, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                return obj;
            case 3:
                int i4 = this.b;
                this.b = i4 + 1;
                return ((U30) this.c).f(i4);
            default:
                int i5 = this.b;
                this.b = i5 + 1;
                View childAt = ((ViewGroup) this.c).getChildAt(i5);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1076a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                int i = this.b - 1;
                this.b = i;
                ((ViewGroup) this.c).removeViewAt(i);
                return;
        }
    }

    public S(Object[] objArr) {
        this.f1076a = 1;
        AbstractC0155Dy.u(objArr, "array");
        this.c = objArr;
    }
}
