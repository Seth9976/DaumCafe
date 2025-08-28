package androidx.compose.foundation.text;

import T.d;
import T.g;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class KeyMappingKt.defaultKeyMapping.1 extends PropertyReference1Impl {
    public static final KeyMappingKt.defaultKeyMapping.1 INSTANCE;

    static {
        KeyMappingKt.defaultKeyMapping.1.INSTANCE = new KeyMappingKt.defaultKeyMapping.1();
    }

    public KeyMappingKt.defaultKeyMapping.1() {
        super(g.class, "isCtrlPressed", "isCtrlPressed-ZmokQxo(Landroid/view/KeyEvent;)Z", 1);
    }

    @Override  // kotlin.jvm.internal.PropertyReference1Impl
    public Object get(Object object0) {
        return Boolean.valueOf(g.isCtrlPressed-ZmokQxo(((d)object0).unbox-impl()));
    }
}

