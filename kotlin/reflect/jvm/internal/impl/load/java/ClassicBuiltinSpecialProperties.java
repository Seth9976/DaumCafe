package kotlin.reflect.jvm.internal.impl.load.java;

import U7.l;
import java.util.Collection;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class ClassicBuiltinSpecialProperties {
    public static final ClassicBuiltinSpecialProperties INSTANCE;

    static {
        ClassicBuiltinSpecialProperties.INSTANCE = new ClassicBuiltinSpecialProperties();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final String getBuiltinSpecialPropertyGetterName(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        n.isBuiltIn(c0);
        c c1 = DescriptorUtilsKt.firstOverridden$default(DescriptorUtilsKt.getPropertyIfAccessor(c0), false, kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties.getBuiltinSpecialPropertyGetterName.descriptor.1.INSTANCE, 1, null);
        if(c1 == null) {
            return null;
        }
        i i0 = (i)e.INSTANCE.getPROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP().get(DescriptorUtilsKt.getFqNameSafe(c1));
        return i0 == null ? null : i0.asString();

        final class kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties.getBuiltinSpecialPropertyGetterName.descriptor.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties.getBuiltinSpecialPropertyGetterName.descriptor.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties.getBuiltinSpecialPropertyGetterName.descriptor.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties.getBuiltinSpecialPropertyGetterName.descriptor.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties.getBuiltinSpecialPropertyGetterName.descriptor.1() {
                super(1);
            }

            public final Boolean invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                return Boolean.valueOf(ClassicBuiltinSpecialProperties.INSTANCE.hasBuiltinSpecialPropertyFqName(c0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }

    }

    public final boolean hasBuiltinSpecialPropertyFqName(c c0) {
        A.checkNotNullParameter(c0, "callableMemberDescriptor");
        e e0 = e.INSTANCE;
        if(!e0.getSPECIAL_SHORT_NAMES().contains(c0.getName())) {
            return false;
        }
        if(s0.contains(e0.getSPECIAL_FQ_NAMES(), DescriptorUtilsKt.fqNameOrNull(c0)) && c0.getValueParameters().isEmpty()) {
            return true;
        }
        if(n.isBuiltIn(c0)) {
            Collection collection0 = c0.getOverriddenDescriptors();
            A.checkNotNullExpressionValue(collection0, "overriddenDescriptors");
            if(!collection0.isEmpty()) {
                for(Object object0: collection0) {
                    A.checkNotNullExpressionValue(((c)object0), "it");
                    if(ClassicBuiltinSpecialProperties.INSTANCE.hasBuiltinSpecialPropertyFqName(((c)object0))) {
                        return true;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        return false;
    }
}

