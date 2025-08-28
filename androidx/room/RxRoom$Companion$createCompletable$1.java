package androidx.room;

import O7.d;
import U7.l;
import U7.p;
import androidx.room.util.c;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.room.RxRoom$Companion$createCompletable$1", f = "RxRoom.kt", i = {}, l = {0x60}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {2, 1, 0})
final class RxRoom.Companion.createCompletable.1 extends SuspendLambda implements p {
    final l $block;
    final RoomDatabase $db;
    final boolean $inTransaction;
    final boolean $isReadOnly;
    int label;

    public RxRoom.Companion.createCompletable.1(RoomDatabase roomDatabase0, boolean z, boolean z1, l l0, kotlin.coroutines.d d0) {
        this.$db = roomDatabase0;
        this.$isReadOnly = z;
        this.$inTransaction = z1;
        this.$block = l0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new RxRoom.Companion.createCompletable.1(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((RxRoom.Companion.createCompletable.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                return c.performSuspending(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

