package b8;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.text.N;

public final class g {
    public g(s s0) {
        super();
    }

    public final FunctionClassKind byClassNamePrefix(d d0, String s) {
        A.checkNotNullParameter(d0, "packageFqName");
        A.checkNotNullParameter(s, "className");
        FunctionClassKind[] arr_functionClassKind = FunctionClassKind.values();
        for(int v = 0; v < arr_functionClassKind.length; ++v) {
            FunctionClassKind functionClassKind0 = arr_functionClassKind[v];
            if(A.areEqual(functionClassKind0.getPackageFqName(), d0) && N.startsWith$default(s, functionClassKind0.getClassNamePrefix(), false, 2, null)) {
                return functionClassKind0;
            }
        }
        return null;
    }

    public final FunctionClassKind getFunctionalClassKind(String s, d d0) {
        A.checkNotNullParameter(s, "className");
        A.checkNotNullParameter(d0, "packageFqName");
        f f0 = this.parseClassName(s, d0);
        return f0 == null ? null : f0.getKind();
    }

    public final f parseClassName(String s, d d0) {
        A.checkNotNullParameter(s, "className");
        A.checkNotNullParameter(d0, "packageFqName");
        FunctionClassKind functionClassKind0 = this.byClassNamePrefix(d0, s);
        if(functionClassKind0 == null) {
            return null;
        }
        String s1 = s.substring(functionClassKind0.getClassNamePrefix().length());
        A.checkNotNullExpressionValue(s1, "this as java.lang.String).substring(startIndex)");
        if(s1.length() == 0) {
            throw new NullPointerException();
        }
        int v = s1.length();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            int v3 = s1.charAt(v1);
            if(v3 - 0x30 < 0 || v3 - 0x30 >= 10) {
                throw new NullPointerException();
            }
            v2 = v2 * 10 + (v3 - 0x30);
        }
        Integer integer0 = v2;
        return integer0 == null ? null : new f(functionClassKind0, ((int)integer0));
    }
}

