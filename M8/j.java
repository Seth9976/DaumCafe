package m8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.u;

public abstract class j {
    public static final Object getExtensionOrNull(ExtendableMessage generatedMessageLite$ExtendableMessage0, u u0) {
        A.checkNotNullParameter(generatedMessageLite$ExtendableMessage0, "<this>");
        A.checkNotNullParameter(u0, "extension");
        return generatedMessageLite$ExtendableMessage0.hasExtension(u0) ? generatedMessageLite$ExtendableMessage0.getExtension(u0) : null;
    }

    public static final Object getExtensionOrNull(ExtendableMessage generatedMessageLite$ExtendableMessage0, u u0, int v) {
        A.checkNotNullParameter(generatedMessageLite$ExtendableMessage0, "<this>");
        A.checkNotNullParameter(u0, "extension");
        return v >= generatedMessageLite$ExtendableMessage0.getExtensionCount(u0) ? null : generatedMessageLite$ExtendableMessage0.getExtension(u0, v);
    }
}

