package v;

import java.util.Arrays;

public final class f {
    public final int a;
    public final CharSequence b;

    public f(int v, CharSequence charSequence0) {
        super();
        this.a = v;
        this.b = charSequence0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 instanceof f && this.a == ((f)object0).a) {
            String s = null;
            String s1 = this.b == null ? null : this.b.toString();
            CharSequence charSequence0 = ((f)object0).b;
            if(charSequence0 != null) {
                s = charSequence0.toString();
            }
            return s1 == null && s == null || s1 != null && s1.equals(s);
        }
        return false;
    }

    @Override
    public int hashCode() {
        Integer integer0 = this.a;
        return this.b == null ? Arrays.hashCode(new Object[]{integer0, null}) : Arrays.hashCode(new Object[]{integer0, this.b.toString()});
    }
}

