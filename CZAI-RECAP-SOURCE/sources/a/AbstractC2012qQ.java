package a;

import android.app.Person;
import android.graphics.drawable.Icon;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: a.qQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2012qQ {
    public static C2089rQ a(Person person) {
        CharSequence name = person.getName();
        IconCompat iconCompatB = person.getIcon() != null ? IconCompat.b(person.getIcon()) : null;
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        C2089rQ c2089rQ = new C2089rQ();
        c2089rQ.f2444a = name;
        c2089rQ.b = iconCompatB;
        c2089rQ.c = uri;
        c2089rQ.d = key;
        c2089rQ.e = zIsBot;
        c2089rQ.f = zIsImportant;
        return c2089rQ;
    }

    public static Person b(C2089rQ c2089rQ) {
        Person.Builder name = new Person.Builder().setName(c2089rQ.f2444a);
        Icon iconF = null;
        IconCompat iconCompat = c2089rQ.b;
        if (iconCompat != null) {
            iconCompat.getClass();
            iconF = AbstractC1581kw.f(iconCompat, null);
        }
        return name.setIcon(iconF).setUri(c2089rQ.c).setKey(c2089rQ.d).setBot(c2089rQ.e).setImportant(c2089rQ.f).build();
    }
}
