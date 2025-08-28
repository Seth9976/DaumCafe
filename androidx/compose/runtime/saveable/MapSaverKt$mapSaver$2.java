package androidx.compose.runtime.saveable;

import U7.l;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u00012\u000E\u0010\u0002\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "T", "list", "", "", "invoke", "(Ljava/util/List;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class MapSaverKt.mapSaver.2 extends Lambda implements l {
    final l $restore;

    public MapSaverKt.mapSaver.2(l l0) {
        this.$restore = l0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((List)object0));
    }

    public final Object invoke(List list0) {
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        if(list0.size() % 2 != 0) {
            throw new IllegalStateException("non-zero remainder");
        }
        for(int v = 0; v < list0.size(); v += 2) {
            Object object0 = list0.get(v);
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap0.put(((String)object0), list0.get(v + 1));
        }
        return this.$restore.invoke(linkedHashMap0);
    }
}

