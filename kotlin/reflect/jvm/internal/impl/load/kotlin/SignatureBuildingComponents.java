package kotlin.reflect.jvm.internal.impl.load.kotlin;

import U7.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class SignatureBuildingComponents {
    public static final SignatureBuildingComponents INSTANCE;

    static {
        SignatureBuildingComponents.INSTANCE = new SignatureBuildingComponents();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final String access$escapeClassName(SignatureBuildingComponents signatureBuildingComponents0, String s) {
        signatureBuildingComponents0.getClass();
        return s.length() <= 1 ? s : "L" + s + ';';
    }

    public final String[] constructors(String[] arr_s) {
        A.checkNotNullParameter(arr_s, "signatures");
        ArrayList arrayList0 = new ArrayList(arr_s.length);
        for(int v = 0; v < arr_s.length; ++v) {
            arrayList0.add("<init>(" + arr_s[v] + ")V");
        }
        return (String[])arrayList0.toArray(new String[0]);
    }

    public final Set inClass(String s, String[] arr_s) {
        A.checkNotNullParameter(s, "internalName");
        A.checkNotNullParameter(arr_s, "signatures");
        Set set0 = new LinkedHashSet();
        for(int v = 0; v < arr_s.length; ++v) {
            set0.add(s + '.' + arr_s[v]);
        }
        return set0;
    }

    public final Set inJavaLang(String s, String[] arr_s) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(arr_s, "signatures");
        return this.inClass(this.javaLang(s), ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public final Set inJavaUtil(String s, String[] arr_s) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(arr_s, "signatures");
        return this.inClass(this.javaUtil(s), ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public final String javaFunction(String s) {
        A.checkNotNullParameter(s, "name");
        return "java/util/function/" + s;
    }

    public final String javaLang(String s) {
        A.checkNotNullParameter(s, "name");
        return "java/lang/" + s;
    }

    public final String javaUtil(String s) {
        A.checkNotNullParameter(s, "name");
        return "java/util/" + s;
    }

    public final String jvmDescriptor(String s, List list0, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(list0, "parameters");
        A.checkNotNullParameter(s1, "ret");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s);
        stringBuilder0.append('(');
        stringBuilder0.append(s0.joinToString$default(list0, "", null, null, 0, null, kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents.jvmDescriptor.1.INSTANCE, 30, null));
        stringBuilder0.append(')');
        if(s1.length() > 1) {
            s1 = "L" + s1 + ';';
        }
        stringBuilder0.append(s1);
        return stringBuilder0.toString();

        final class kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents.jvmDescriptor.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents.jvmDescriptor.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents.jvmDescriptor.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents.jvmDescriptor.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents.jvmDescriptor.1() {
                super(1);
            }

            public final CharSequence invoke(String s) {
                A.checkNotNullParameter(s, "it");
                return SignatureBuildingComponents.access$escapeClassName(SignatureBuildingComponents.INSTANCE, s);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((String)object0));
            }
        }

    }

    public final String signature(String s, String s1) {
        A.checkNotNullParameter(s, "internalName");
        A.checkNotNullParameter(s1, "jvmDescriptor");
        return s + '.' + s1;
    }
}

