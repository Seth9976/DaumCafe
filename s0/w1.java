package s0;

import android.os.Bundle;
import java.util.HashSet;

public final class w1 {
    public final String a;
    public final HashSet b;
    public final Bundle c;
    public CharSequence d;
    public CharSequence[] e;
    public boolean f;
    public int g;

    public w1(String s) {
        super();
        this.b = new HashSet();
        this.c = new Bundle();
        this.f = true;
        this.g = 0;
        if(s == null) {
            throw new IllegalArgumentException("Result key can\'t be null");
        }
        this.a = s;
    }

    public w1 addExtras(Bundle bundle0) {
        if(bundle0 != null) {
            this.c.putAll(bundle0);
        }
        return this;
    }

    public x1 build() {
        return new x1(this.a, this.d, this.e, this.f, this.g, this.c, this.b);
    }

    public Bundle getExtras() {
        return this.c;
    }

    public w1 setAllowDataType(String s, boolean z) {
        HashSet hashSet0 = this.b;
        if(z) {
            hashSet0.add(s);
            return this;
        }
        hashSet0.remove(s);
        return this;
    }

    public w1 setAllowFreeFormInput(boolean z) {
        this.f = z;
        return this;
    }

    public w1 setChoices(CharSequence[] arr_charSequence) {
        this.e = arr_charSequence;
        return this;
    }

    public w1 setEditChoicesBeforeSending(int v) {
        this.g = v;
        return this;
    }

    public w1 setLabel(CharSequence charSequence0) {
        this.d = charSequence0;
        return this;
    }
}

