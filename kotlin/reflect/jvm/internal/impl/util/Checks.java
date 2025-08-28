package kotlin.reflect.jvm.internal.impl.util;

import U7.l;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.text.Regex;

public final class Checks {
    public final i a;
    public final Regex b;
    public final Collection c;
    public final l d;
    public final j[] e;

    public Checks(Collection collection0, j[] arr_j, l l0) {
        A.checkNotNullParameter(collection0, "nameList");
        A.checkNotNullParameter(arr_j, "checks");
        A.checkNotNullParameter(l0, "additionalChecks");
        this(null, null, collection0, l0, ((j[])Arrays.copyOf(arr_j, arr_j.length)));
    }

    public Checks(Collection collection0, j[] arr_j, l l0, int v, s s0) {
        if((v & 4) != 0) {
            l0 = kotlin.reflect.jvm.internal.impl.util.Checks.4.INSTANCE;
        }
        this(collection0, arr_j, l0);

        final class kotlin.reflect.jvm.internal.impl.util.Checks.4 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.util.Checks.4 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.util.Checks.4.INSTANCE = new kotlin.reflect.jvm.internal.impl.util.Checks.4();
            }

            public kotlin.reflect.jvm.internal.impl.util.Checks.4() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((L)object0));
            }

            public final Void invoke(L l0) {
                A.checkNotNullParameter(l0, "$this$null");
                return null;
            }
        }

    }

    public Checks(i i0, Regex regex0, Collection collection0, l l0, j[] arr_j) {
        super();
        this.a = i0;
        this.b = regex0;
        this.c = collection0;
        this.d = l0;
        this.e = arr_j;
    }

    public Checks(i i0, j[] arr_j, l l0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(arr_j, "checks");
        A.checkNotNullParameter(l0, "additionalChecks");
        this(i0, null, null, l0, ((j[])Arrays.copyOf(arr_j, arr_j.length)));
    }

    public Checks(i i0, j[] arr_j, l l0, int v, s s0) {
        if((v & 4) != 0) {
            l0 = kotlin.reflect.jvm.internal.impl.util.Checks.2.INSTANCE;
        }
        this(i0, arr_j, l0);

        final class kotlin.reflect.jvm.internal.impl.util.Checks.2 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.util.Checks.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.util.Checks.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.util.Checks.2();
            }

            public kotlin.reflect.jvm.internal.impl.util.Checks.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((L)object0));
            }

            public final Void invoke(L l0) {
                A.checkNotNullParameter(l0, "$this$null");
                return null;
            }
        }

    }

    public Checks(Regex regex0, j[] arr_j, l l0) {
        A.checkNotNullParameter(regex0, "regex");
        A.checkNotNullParameter(arr_j, "checks");
        A.checkNotNullParameter(l0, "additionalChecks");
        this(null, regex0, null, l0, ((j[])Arrays.copyOf(arr_j, arr_j.length)));
    }

    public Checks(Regex regex0, j[] arr_j, l l0, int v, s s0) {
        if((v & 4) != 0) {
            l0 = kotlin.reflect.jvm.internal.impl.util.Checks.3.INSTANCE;
        }
        this(regex0, arr_j, l0);

        final class kotlin.reflect.jvm.internal.impl.util.Checks.3 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.util.Checks.3 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.util.Checks.3.INSTANCE = new kotlin.reflect.jvm.internal.impl.util.Checks.3();
            }

            public kotlin.reflect.jvm.internal.impl.util.Checks.3() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((L)object0));
            }

            public final Void invoke(L l0) {
                A.checkNotNullParameter(l0, "$this$null");
                return null;
            }
        }

    }

    public final n checkAll(L l0) {
        A.checkNotNullParameter(l0, "functionDescriptor");
        j[] arr_j = this.e;
        for(int v = 0; v < arr_j.length; ++v) {
            String s = arr_j[v].invoke(l0);
            if(s != null) {
                return new kotlin.reflect.jvm.internal.impl.util.l(s);
            }
        }
        String s1 = (String)this.d.invoke(l0);
        return s1 != null ? new kotlin.reflect.jvm.internal.impl.util.l(s1) : m.INSTANCE;
    }

    public final boolean isApplicable(L l0) {
        A.checkNotNullParameter(l0, "functionDescriptor");
        if(this.a != null && !A.areEqual(((r)l0).getName(), this.a)) {
            return false;
        }
        Regex regex0 = this.b;
        if(regex0 != null) {
            String s = ((r)l0).getName().asString();
            A.checkNotNullExpressionValue(s, "functionDescriptor.name.asString()");
            return regex0.matches(s) ? this.c == null || this.c.contains(((r)l0).getName()) : false;
        }
        return this.c == null || this.c.contains(((r)l0).getName());
    }
}

