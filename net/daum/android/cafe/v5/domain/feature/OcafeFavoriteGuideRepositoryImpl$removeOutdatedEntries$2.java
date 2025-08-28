package net.daum.android.cafe.v5.domain.feature;

import O7.d;
import U7.l;
import java.time.OffsetDateTime;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.OcafeFavoriteGuideLastShown;
import net.daum.android.cafe.util.setting.DataStoreAdapterImpl;

@d(c = "net.daum.android.cafe.v5.domain.feature.OcafeFavoriteGuideRepositoryImpl$removeOutdatedEntries$2", f = "OcafeFavoriteGuideRepositoryImpl.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeFavoriteGuideRepositoryImpl.removeOutdatedEntries.2 extends SuspendLambda implements l {
    final OffsetDateTime $twentyFourHoursAgo;
    int label;

    public OcafeFavoriteGuideRepositoryImpl.removeOutdatedEntries.2(OcafeFavoriteGuideRepositoryImpl ocafeFavoriteGuideRepositoryImpl0, OffsetDateTime offsetDateTime0, kotlin.coroutines.d d0) {
        OcafeFavoriteGuideRepositoryImpl.this = ocafeFavoriteGuideRepositoryImpl0;
        this.$twentyFourHoursAgo = offsetDateTime0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new OcafeFavoriteGuideRepositoryImpl.removeOutdatedEntries.2(OcafeFavoriteGuideRepositoryImpl.this, this.$twentyFourHoursAgo, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((OcafeFavoriteGuideRepositoryImpl.removeOutdatedEntries.2)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                k k0 = new k(this.$twentyFourHoursAgo, 1);
                this.label = 1;
                return ((DataStoreAdapterImpl)OcafeFavoriteGuideRepositoryImpl.access$getOcafeLastShownDataStore$p(OcafeFavoriteGuideRepositoryImpl.this)).removeAll(k0, this) == object1 ? object1 : L.INSTANCE;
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

    private static final boolean invokeSuspend$lambda$0(OffsetDateTime offsetDateTime0, OcafeFavoriteGuideLastShown ocafeFavoriteGuideLastShown0) {
        return ocafeFavoriteGuideLastShown0.getDate().isBefore(offsetDateTime0);
    }
}

