package a;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface T50 extends Closeable {
    Cursor D(W50 w50);

    Cursor E(String str);

    void e();

    void f();

    void g(String str);

    Cursor h(W50 w50, CancellationSignal cancellationSignal);

    boolean isOpen();

    X50 m(String str);

    boolean r();

    boolean t();

    void w();

    void y();
}
