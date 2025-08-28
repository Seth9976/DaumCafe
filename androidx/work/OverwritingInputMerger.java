package androidx.work;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001D\u0010\u0007\u001A\u00020\u00052\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/OverwritingInputMerger;", "Landroidx/work/p;", "<init>", "()V", "", "Landroidx/work/m;", "inputs", "merge", "(Ljava/util/List;)Landroidx/work/m;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class OverwritingInputMerger extends p {
    public OverwritingInputMerger() {
        super();
    }

    @Override  // androidx.work.p
    public m merge(List list0) {
        A.checkNotNullParameter(list0, "inputs");
        l l0 = new l();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: list0) {
            Map map0 = ((m)object0).getKeyValueMap();
            A.checkNotNullExpressionValue(map0, "input.keyValueMap");
            linkedHashMap0.putAll(map0);
        }
        l0.putAll(linkedHashMap0);
        m m0 = l0.build();
        A.checkNotNullExpressionValue(m0, "output.build()");
        return m0;
    }
}

