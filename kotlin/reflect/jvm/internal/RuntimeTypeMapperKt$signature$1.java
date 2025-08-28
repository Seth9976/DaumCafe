package kotlin.reflect.jvm.internal;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0016\u0010\u0002\u001A\u0012\u0012\u0002\b\u0003 \u0004*\b\u0012\u0002\b\u0003\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class RuntimeTypeMapperKt.signature.1 extends Lambda implements l {
    public static final RuntimeTypeMapperKt.signature.1 INSTANCE;

    static {
        RuntimeTypeMapperKt.signature.1.INSTANCE = new RuntimeTypeMapperKt.signature.1();
    }

    public RuntimeTypeMapperKt.signature.1() {
        super(1);
    }

    public final CharSequence invoke(Class class0) {
        A.checkNotNullExpressionValue(class0, "it");
        return ReflectClassUtilKt.getDesc(class0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Class)object0));
    }
}

