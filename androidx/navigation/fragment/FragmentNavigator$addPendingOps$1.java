package androidx.navigation.fragment;

import U7.l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0012\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "", "invoke", "(Lkotlin/Pair;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class FragmentNavigator.addPendingOps.1 extends Lambda implements l {
    final String $id;

    public FragmentNavigator.addPendingOps.1(String s) {
        this.$id = s;
        super(1);
    }

    public final Boolean invoke(Pair pair0) {
        A.checkNotNullParameter(pair0, "it");
        return Boolean.valueOf(A.areEqual(pair0.getFirst(), this.$id));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Pair)object0));
    }
}

