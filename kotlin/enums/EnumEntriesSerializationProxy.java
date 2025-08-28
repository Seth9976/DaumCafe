package kotlin.enums;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \r*\u000E\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u0004:\u0001\rB\u0015\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000B\u001A\u00020\fH\u0002R\u0014\u0010\t\u001A\b\u0012\u0004\u0012\u00028\u00000\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000E"}, d2 = {"Lkotlin/enums/EnumEntriesSerializationProxy;", "E", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "entries", "", "<init>", "([Ljava/lang/Enum;)V", "c", "Ljava/lang/Class;", "readResolve", "", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class EnumEntriesSerializationProxy implements Serializable {
    private static final c Companion;
    private final Class c;
    private static final long serialVersionUID;

    static {
        EnumEntriesSerializationProxy.Companion = new c(null);
    }

    public EnumEntriesSerializationProxy(Enum[] arr_enum) {
        A.checkNotNullParameter(arr_enum, "entries");
        super();
        Class class0 = arr_enum.getClass().getComponentType();
        A.checkNotNull(class0);
        this.c = class0;
    }

    private final Object readResolve() {
        Object[] arr_object = this.c.getEnumConstants();
        A.checkNotNullExpressionValue(arr_object, "getEnumConstants(...)");
        return b.enumEntries(((Enum[])arr_object));
    }
}

