package net.daum.android.cafe.v5.data.repository;

import Lb.e;
import Lb.f;
import Lb.k;
import Lb.l;
import O7.d;
import O7.i;
import U7.p;
import java.time.OffsetDateTime;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Cafe;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Table;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

@d(c = "net.daum.android.cafe.v5.data.repository.CafeReadUnreadHistoryRepositoryImpl$updateReadHistory$2", f = "CafeReadUnreadHistoryRepositoryImpl.kt", i = {1, 1, 3, 3}, l = {0x60, 109, 0x70, 0x7C}, m = "invokeSuspend", n = {"existingHistory", "newHistory", "existingHistory", "newHistory"}, s = {"L$0", "L$1", "L$0", "L$1"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeReadUnreadHistoryRepositoryImpl.updateReadHistory.2 extends SuspendLambda implements p {
    final ReadUnreadCheckable $content;
    final String $latestReadCommentId;
    final OffsetDateTime $postReadDate;
    Object L$0;
    Object L$1;
    int label;

    public CafeReadUnreadHistoryRepositoryImpl.updateReadHistory.2(ReadUnreadCheckable readUnreadCheckable0, r r0, OffsetDateTime offsetDateTime0, String s, kotlin.coroutines.d d0) {
        this.$content = readUnreadCheckable0;
        r.this = r0;
        this.$postReadDate = offsetDateTime0;
        this.$latestReadCommentId = s;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CafeReadUnreadHistoryRepositoryImpl.updateReadHistory.2(this.$content, r.this, this.$postReadDate, this.$latestReadCommentId, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CafeReadUnreadHistoryRepositoryImpl.updateReadHistory.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object2;
        Object object3;
        l l2;
        f f2;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                ReadUnreadCheckable readUnreadCheckable0 = this.$content;
                if(readUnreadCheckable0 instanceof Cafe) {
                    h h0 = ((e)r.access$getCafeReadUnreadHistoryDao$p(r.this)).getItem(((Cafe)this.$content).getGrpId(), ((Cafe)this.$content).getFldId(), ((Cafe)this.$content).getDataId());
                    this.label = 1;
                    object3 = j.firstOrNull(h0, this);
                    if(object3 == object1) {
                        return object1;
                    }
                label_25:
                    if(((f)object3) == null) {
                    label_32:
                        String s1 = ((Cafe)this.$content).getGrpId();
                        String s2 = ((Cafe)this.$content).getFldId();
                        String s3 = ((Cafe)this.$content).getDataId();
                        OffsetDateTime offsetDateTime2 = OffsetDateTime.now();
                        A.checkNotNullExpressionValue(offsetDateTime2, "now(...)");
                        f2 = new f(null, s1, s2, s3, offsetDateTime2, this.$postReadDate, (this.$latestReadCommentId == null ? "0" : this.$latestReadCommentId), 1, null);
                    }
                    else {
                        OffsetDateTime offsetDateTime0 = OffsetDateTime.now();
                        A.checkNotNullExpressionValue(offsetDateTime0, "now(...)");
                        OffsetDateTime offsetDateTime1 = this.$postReadDate == null ? ((f)object3).getPostReadDate() : this.$postReadDate;
                        String s = ((f)object3).getLatestReadCommentId();
                        f2 = f.copy$default(((f)object3), null, null, null, null, offsetDateTime0, offsetDateTime1, r.access$maxCommentId(r.this, this.$latestReadCommentId, s), 15, null);
                        if(f2 == null) {
                            goto label_32;
                        }
                    }
                    this.L$0 = i.nullOutSpilledVariable(((f)object3));
                    this.L$1 = null;
                    this.label = 2;
                    Object object4 = ((e)r.access$getCafeReadUnreadHistoryDao$p(r.this)).insertOrReplace(f2, this);
                    return object4 == object1 ? object1 : O7.a.boxLong(((Number)object4).longValue());
                }
                if(!(readUnreadCheckable0 instanceof Table)) {
                    throw new NoWhenBranchMatchedException();
                }
                h h1 = ((k)r.access$getOtableReadUnreadHistoryDao$p(r.this)).getItem(((Table)this.$content).getTableId(), ((Table)this.$content).getPostId());
                this.label = 3;
                object2 = j.firstOrNull(h1, this);
                if(object2 == object1) {
                    return object1;
                }
            label_51:
                if(((l)object2) == null) {
                label_58:
                    long v = ((Table)this.$content).getTableId();
                    String s5 = ((Table)this.$content).getPostId();
                    OffsetDateTime offsetDateTime5 = OffsetDateTime.now();
                    A.checkNotNullExpressionValue(offsetDateTime5, "now(...)");
                    l2 = new l(null, v, s5, offsetDateTime5, this.$postReadDate, (this.$latestReadCommentId == null ? "0" : this.$latestReadCommentId), 1, null);
                }
                else {
                    OffsetDateTime offsetDateTime3 = OffsetDateTime.now();
                    A.checkNotNullExpressionValue(offsetDateTime3, "now(...)");
                    OffsetDateTime offsetDateTime4 = this.$postReadDate == null ? ((l)object2).getPostReadDate() : this.$postReadDate;
                    String s4 = ((l)object2).getLatestReadCommentId();
                    l2 = l.copy$default(((l)object2), null, 0L, null, offsetDateTime3, offsetDateTime4, r.access$maxCommentId(r.this, this.$latestReadCommentId, s4), 7, null);
                    if(l2 == null) {
                        goto label_58;
                    }
                }
                this.L$0 = i.nullOutSpilledVariable(((l)object2));
                this.L$1 = null;
                this.label = 4;
                Object object5 = ((k)r.access$getOtableReadUnreadHistoryDao$p(r.this)).insertOrReplace(l2, this);
                return object5 == object1 ? object1 : O7.a.boxLong(((Number)object5).longValue());
            }
            case 1: {
                kotlin.r.throwOnFailure(object0);
                object3 = object0;
                goto label_25;
            }
            case 2: {
                f f0 = (f)this.L$1;
                f f1 = (f)this.L$0;
                kotlin.r.throwOnFailure(object0);
                return O7.a.boxLong(((Number)object0).longValue());
            }
            case 3: {
                kotlin.r.throwOnFailure(object0);
                object2 = object0;
                goto label_51;
            }
            case 4: {
                l l0 = (l)this.L$1;
                l l1 = (l)this.L$0;
                kotlin.r.throwOnFailure(object0);
                return O7.a.boxLong(((Number)object0).longValue());
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

