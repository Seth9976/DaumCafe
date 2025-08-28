package androidx.compose.runtime.changelist;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class Operations.toCollectionString.1 extends Lambda implements l {
    final String $linePrefix;

    public Operations.toCollectionString.1(V v0, String s) {
        V.this = v0;
        this.$linePrefix = s;
        super(1);
    }

    public final CharSequence invoke(Object object0) {
        return V.access$formatOpArgumentToString(V.this, object0, this.$linePrefix);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

