package androidx.compose.foundation.text.input.internal;

import U7.l;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory.1 extends FunctionReferenceImpl implements l {
    public static final LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory.1 INSTANCE;

    static {
        LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory.1.INSTANCE = new LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory.1();
    }

    public LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory.1() {
        super(1, InputMethodManagerImpl.class, "<init>", "<init>(Landroid/view/View;)V", 0);
    }

    public final InputMethodManagerImpl invoke(View view0) {
        return new InputMethodManagerImpl(view0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((View)object0));
    }
}

