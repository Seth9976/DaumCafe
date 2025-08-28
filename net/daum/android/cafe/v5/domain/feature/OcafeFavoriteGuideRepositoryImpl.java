package net.daum.android.cafe.v5.domain.feature;

import U7.l;
import java.time.Duration;
import java.time.OffsetDateTime;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.model.OcafeFavoriteGuideLastShown;
import net.daum.android.cafe.model.OcafePostVisit;
import net.daum.android.cafe.util.setting.DataStoreAdapterImpl;
import net.daum.android.cafe.util.setting.b;

public final class OcafeFavoriteGuideRepositoryImpl implements i {
    public static final int $stable;
    public final String a;
    public final b b;
    public final b c;

    public OcafeFavoriteGuideRepositoryImpl(String s, b b0, b b1) {
        A.checkNotNullParameter(s, "userId");
        A.checkNotNullParameter(b0, "ocafePostVisitDataStore");
        A.checkNotNullParameter(b1, "ocafeLastShownDataStore");
        super();
        this.a = s;
        this.b = b0;
        this.c = b1;
        OffsetDateTime offsetDateTime0 = OffsetDateTime.now();
        A.checkNotNullExpressionValue(offsetDateTime0, "now(...)");
        OffsetDateTime offsetDateTime1 = offsetDateTime0.minus(Duration.ofHours(24L));
        ((DataStoreAdapterImpl)b0).runWithScope(new OcafeFavoriteGuideRepositoryImpl.removeOutdatedEntries.1(this, offsetDateTime1, null));
        ((DataStoreAdapterImpl)b1).runWithScope(new OcafeFavoriteGuideRepositoryImpl.removeOutdatedEntries.2(this, offsetDateTime1, null));
    }

    public static final b access$getOcafeLastShownDataStore$p(OcafeFavoriteGuideRepositoryImpl ocafeFavoriteGuideRepositoryImpl0) {
        return ocafeFavoriteGuideRepositoryImpl0.c;
    }

    public static final b access$getOcafePostVisitDataStore$p(OcafeFavoriteGuideRepositoryImpl ocafeFavoriteGuideRepositoryImpl0) {
        return ocafeFavoriteGuideRepositoryImpl0.b;
    }

    @Override  // net.daum.android.cafe.v5.domain.feature.i
    public Object clearFavoriteGuidePopup(long v, d d0) {
        net.daum.android.cafe.v5.domain.feature.OcafeFavoriteGuideRepositoryImpl.clearFavoriteGuidePopup.1 ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.feature.OcafeFavoriteGuideRepositoryImpl.clearFavoriteGuidePopup.1) {
            ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10 = (net.daum.android.cafe.v5.domain.feature.OcafeFavoriteGuideRepositoryImpl.clearFavoriteGuidePopup.1)d0;
            int v1 = ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10.label;
            if((v1 & 0x80000000) == 0) {
                ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10 = new ContinuationImpl(d0) {
                    long J$0;
                    int label;
                    Object result;

                    {
                        OcafeFavoriteGuideRepositoryImpl.this = ocafeFavoriteGuideRepositoryImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OcafeFavoriteGuideRepositoryImpl.this.clearFavoriteGuidePopup(0L, this);
                    }
                };
            }
            else {
                ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10 = new ContinuationImpl(d0) {
                long J$0;
                int label;
                Object result;

                {
                    OcafeFavoriteGuideRepositoryImpl.this = ocafeFavoriteGuideRepositoryImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OcafeFavoriteGuideRepositoryImpl.this.clearFavoriteGuidePopup(0L, this);
                }
            };
        }
        Object object0 = ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                j j0 = new j(this, v, 2);
                ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10.J$0 = v;
                ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10.label = 1;
                if(((DataStoreAdapterImpl)this.b).removeAll(j0, ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                v = ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10.J$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        j j1 = new j(this, v, 3);
        ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10.J$0 = v;
        ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10.label = 2;
        return ((DataStoreAdapterImpl)this.c).removeAll(j1, ocafeFavoriteGuideRepositoryImpl$clearFavoriteGuidePopup$10) == object1 ? object1 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.domain.feature.i
    public Object postponeFavoriteGuidePopup(long v, d d0) {
        OffsetDateTime offsetDateTime0 = OffsetDateTime.now();
        A.checkNotNullExpressionValue(offsetDateTime0, "now(...)");
        OcafeFavoriteGuideLastShown ocafeFavoriteGuideLastShown0 = new OcafeFavoriteGuideLastShown(this.a, v, offsetDateTime0);
        Object object0 = b.insertOrReplace$default(this.c, ocafeFavoriteGuideLastShown0, null, d0, 2, null);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.domain.feature.i
    public Object visitOcafePost(long v, String s, l l0, d d0) {
        String s2;
        l l2;
        String s4;
        Object object2;
        l l4;
        net.daum.android.cafe.v5.domain.feature.OcafeFavoriteGuideRepositoryImpl.visitOcafePost.1 ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.feature.OcafeFavoriteGuideRepositoryImpl.visitOcafePost.1) {
            ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10 = (net.daum.android.cafe.v5.domain.feature.OcafeFavoriteGuideRepositoryImpl.visitOcafePost.1)d0;
            int v1 = ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.label;
            if((v1 & 0x80000000) == 0) {
                ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10 = new ContinuationImpl(d0) {
                    int I$0;
                    long J$0;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        OcafeFavoriteGuideRepositoryImpl.this = ocafeFavoriteGuideRepositoryImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OcafeFavoriteGuideRepositoryImpl.this.visitOcafePost(0L, null, null, this);
                    }
                };
            }
            else {
                ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10 = new ContinuationImpl(d0) {
                int I$0;
                long J$0;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    OcafeFavoriteGuideRepositoryImpl.this = ocafeFavoriteGuideRepositoryImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OcafeFavoriteGuideRepositoryImpl.this.visitOcafePost(0L, null, null, this);
                }
            };
        }
        Object object0 = ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                j j0 = new j(this, v, 0);
                ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$0 = s;
                ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$1 = l0;
                ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.J$0 = v;
                ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.label = 1;
                Object object3 = ((DataStoreAdapterImpl)this.c).find(j0, ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10);
                if(object3 == object1) {
                    return object1;
                }
                l4 = l0;
                object2 = object3;
                s4 = s;
                break;
            }
            case 1: {
                v = ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.J$0;
                l l3 = (l)ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$1;
                String s3 = (String)ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$0;
                r.throwOnFailure(object0);
                l4 = l3;
                object2 = object0;
                s4 = s3;
                break;
            }
            case 2: {
                v = ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.J$0;
                l2 = (l)ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$1;
                s2 = (String)ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$0;
                r.throwOnFailure(object0);
                goto label_59;
            }
            case 3: {
                v = ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.J$0;
                l2 = (l)ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$1;
                s2 = (String)ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$0;
                r.throwOnFailure(object0);
                goto label_67;
            }
            case 4: {
                l l1 = (l)ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$1;
                String s1 = (String)ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((OcafeFavoriteGuideLastShown)object2) != null) {
            return L.INSTANCE;
        }
        OffsetDateTime offsetDateTime0 = OffsetDateTime.now();
        A.checkNotNullExpressionValue(offsetDateTime0, "now(...)");
        OcafePostVisit ocafePostVisit0 = new OcafePostVisit(this.a, v, s4, offsetDateTime0);
        ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$0 = null;
        ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$1 = l4;
        ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.J$0 = v;
        ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.label = 2;
        if(b.insertOrReplace$default(this.b, ocafePostVisit0, null, ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10, 2, null) == object1) {
            return object1;
        }
        l2 = l4;
    label_59:
        h h0 = ((DataStoreAdapterImpl)this.b).getAll();
        ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$0 = null;
        ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$1 = l2;
        ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.J$0 = v;
        ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.label = 3;
        object0 = kotlinx.coroutines.flow.j.first(h0, ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10);
        if(object0 == object1) {
            return object1;
        }
    label_67:
        int v2 = SequencesKt___SequencesKt.count(SequencesKt___SequencesKt.filter(s0.asSequence(((Iterable)object0)), new j(this, v, 1)));
        if(v2 >= 3) {
            ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$0 = null;
            ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.L$1 = null;
            ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.J$0 = v;
            ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.I$0 = v2;
            ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10.label = 4;
            return l2.invoke(ocafeFavoriteGuideRepositoryImpl$visitOcafePost$10) == object1 ? object1 : L.INSTANCE;
        }
        return L.INSTANCE;
    }
}

