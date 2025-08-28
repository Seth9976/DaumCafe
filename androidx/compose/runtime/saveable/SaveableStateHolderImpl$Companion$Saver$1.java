package androidx.compose.runtime.saveable;

import U7.p;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0010 \n\u0002\b\u0003\u0010\n\u001A$\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00070\u0005\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/runtime/saveable/SaveableStateHolderImpl;", "it", "", "", "", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/runtime/saveable/SaveableStateHolderImpl;)Ljava/util/Map;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaveableStateHolderImpl.Companion.Saver.1 extends Lambda implements p {
    public static final SaveableStateHolderImpl.Companion.Saver.1 INSTANCE;

    static {
        SaveableStateHolderImpl.Companion.Saver.1.INSTANCE = new SaveableStateHolderImpl.Companion.Saver.1();
    }

    public SaveableStateHolderImpl.Companion.Saver.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((SaveableStateHolderImpl)object1));
    }

    public final Map invoke(l l0, SaveableStateHolderImpl saveableStateHolderImpl0) {
        return SaveableStateHolderImpl.access$saveAll(saveableStateHolderImpl0);
    }
}

