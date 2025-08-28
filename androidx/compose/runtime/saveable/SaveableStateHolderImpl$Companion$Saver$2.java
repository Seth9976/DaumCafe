package androidx.compose.runtime.saveable;

import U7.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u001E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0010 \n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012&\u0010\u0002\u001A\"\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u00050\u0003H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Landroidx/compose/runtime/saveable/SaveableStateHolderImpl;", "it", "", "", "", "", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SaveableStateHolderImpl.Companion.Saver.2 extends Lambda implements l {
    public static final SaveableStateHolderImpl.Companion.Saver.2 INSTANCE;

    static {
        SaveableStateHolderImpl.Companion.Saver.2.INSTANCE = new SaveableStateHolderImpl.Companion.Saver.2();
    }

    public SaveableStateHolderImpl.Companion.Saver.2() {
        super(1);
    }

    public final SaveableStateHolderImpl invoke(Map map0) {
        return new SaveableStateHolderImpl(map0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Map)object0));
    }
}

