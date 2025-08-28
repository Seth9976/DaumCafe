package androidx.compose.ui.viewinterop;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AndroidViewHolder.Companion.OnCommitAffectingUpdate.1 extends Lambda implements l {
    public static final AndroidViewHolder.Companion.OnCommitAffectingUpdate.1 INSTANCE;

    static {
        AndroidViewHolder.Companion.OnCommitAffectingUpdate.1.INSTANCE = new AndroidViewHolder.Companion.OnCommitAffectingUpdate.1();
    }

    public AndroidViewHolder.Companion.OnCommitAffectingUpdate.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((AndroidViewHolder)object0));
        return L.INSTANCE;
    }

    public final void invoke(AndroidViewHolder androidViewHolder0) {
        androidViewHolder0.getHandler().post(new a(AndroidViewHolder.access$getRunUpdate$p(androidViewHolder0), 0));
    }

    private static final void invoke$lambda$0(U7.a a0) {
        a0.invoke();
    }
}

