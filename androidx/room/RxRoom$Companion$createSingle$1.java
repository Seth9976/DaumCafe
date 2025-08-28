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

@d(c = "androidx.room.RxRoom$Companion$createSingle$1", f = "RxRoom.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001A\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n"}, d2 = {"", "T", "Lkotlinx/coroutines/V;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class RxRoom.Companion.createSingle.1 extends SuspendLambda implements p {
    final l $block;
    final RoomDatabase $db;
    final boolean $inTransaction;
    final boolean $isReadOnly;
    int label;

    public RxRoom.Companion.createSingle.1(RoomDatabase roomDatabase0, boolean z, boolean z1, l l0, kotlin.coroutines.d d0) {
        this.$db = roomDatabase0;
        this.$isReadOnly = z;
        this.$inTransaction = z1;
        this.$block = l0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new RxRoom.Companion.createSingle.1(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((RxRoom.Companion.createSingle.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                object0 = c.performSuspending(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, this);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(object0 == null) {
            throw new EmptyResultSetException("Query returned empty result set.");
        }
        return object0;
    }
}

