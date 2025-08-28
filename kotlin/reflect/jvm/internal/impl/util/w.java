package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class w implements j {
    public static final w INSTANCE;

    static {
        w.INSTANCE = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.j
    public boolean check(L l0) {
        A.checkNotNullParameter(l0, "functionDescriptor");
        List list0 = l0.getValueParameters();
        A.checkNotNullExpressionValue(list0, "functionDescriptor.valueParameters");
        if(!(list0 instanceof Collection) || !list0.isEmpty()) {
            for(Object object0: list0) {
                A.checkNotNullExpressionValue(((z0)object0), "it");
                if(DescriptorUtilsKt.declaresOrInheritsDefaultValue(((z0)object0)) || ((i0)(((z0)object0))).getVarargElementType() != null) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.j
    public String getDescription() {
        return "should not have varargs or parameters with default values";
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.j
    public String invoke(L l0) {
        return i.invoke(this, l0);
    }
}

