package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

public final class r implements q {
    public final LocaleList a;

    public r(LocaleList localeList0) {
        super();
        this.a = localeList0;
    }

    @Override
    public boolean equals(Object object0) {
        Object object1 = ((q)object0).getLocaleList();
        return this.a.equals(object1);
    }

    @Override  // androidx.core.os.q
    public Locale get(int v) {
        return this.a.get(v);
    }

    @Override  // androidx.core.os.q
    public Locale getFirstMatch(String[] arr_s) {
        return this.a.getFirstMatch(arr_s);
    }

    @Override  // androidx.core.os.q
    public Object getLocaleList() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // androidx.core.os.q
    public int indexOf(Locale locale0) {
        return this.a.indexOf(locale0);
    }

    @Override  // androidx.core.os.q
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override  // androidx.core.os.q
    public int size() {
        return this.a.size();
    }

    @Override  // androidx.core.os.q
    public String toLanguageTags() {
        return this.a.toLanguageTags();
    }

    @Override
    public String toString() {
        return this.a.toString();
    }
}

