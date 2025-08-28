package androidx.compose.ui.tooling.preview.datasource;

import U7.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.IntRef;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LoremIpsum.generateLoremIpsum.1 extends Lambda implements a {
    final int $loremIpsumMaxSize;
    final Ref.IntRef $wordsUsed;

    public LoremIpsum.generateLoremIpsum.1(Ref.IntRef ref$IntRef0, int v) {
        this.$wordsUsed = ref$IntRef0;
        this.$loremIpsumMaxSize = v;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final String invoke() {
        List list0 = androidx.compose.ui.tooling.preview.datasource.a.access$getLOREM_IPSUM_SOURCE$p();
        int v = this.$wordsUsed.element;
        this.$wordsUsed.element = v + 1;
        return (String)list0.get(v % this.$loremIpsumMaxSize);
    }
}

