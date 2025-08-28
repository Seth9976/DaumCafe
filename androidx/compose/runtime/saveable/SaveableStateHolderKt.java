package androidx.compose.runtime.saveable;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class SaveableStateHolderKt {
    public static final a rememberSaveableStateHolder(o o0, int v) {
        ((s)o0).startReplaceGroup(-796080049);
        i i0 = SaveableStateHolderImpl.Companion.getSaver();
        a a0 = (SaveableStateHolderImpl)RememberSaveableKt.rememberSaveable(new Object[0], i0, null, androidx.compose.runtime.saveable.SaveableStateHolderKt.rememberSaveableStateHolder.1.INSTANCE, ((s)o0), 0xC00, 4);
        ((SaveableStateHolderImpl)a0).setParentSaveableStateRegistry(((e)((s)o0).consume(h.getLocalSaveableStateRegistry())));
        ((s)o0).endReplaceGroup();
        return a0;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/compose/runtime/saveable/SaveableStateHolderImpl;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.runtime.saveable.SaveableStateHolderKt.rememberSaveableStateHolder.1 extends Lambda implements U7.a {
            public static final androidx.compose.runtime.saveable.SaveableStateHolderKt.rememberSaveableStateHolder.1 INSTANCE;

            static {
                androidx.compose.runtime.saveable.SaveableStateHolderKt.rememberSaveableStateHolder.1.INSTANCE = new androidx.compose.runtime.saveable.SaveableStateHolderKt.rememberSaveableStateHolder.1();
            }

            public androidx.compose.runtime.saveable.SaveableStateHolderKt.rememberSaveableStateHolder.1() {
                super(0);
            }

            public final SaveableStateHolderImpl invoke() {
                return new SaveableStateHolderImpl(null, 1, null);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }
}

