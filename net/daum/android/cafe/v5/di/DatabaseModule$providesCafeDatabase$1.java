package net.daum.android.cafe.v5.di;

import C1.d;
import Lb.e;
import Lb.g;
import Lb.k;
import U7.p;
import androidx.room.U;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import net.daum.android.cafe.db.CafeDatabase;

public final class DatabaseModule.providesCafeDatabase.1 extends U {
    @Override  // androidx.room.U
    public void onOpen(d d0) {
        A.checkNotNullParameter(d0, "db");
        super.onOpen(d0);
        l.launch$default(W.CoroutineScope(j0.getIO()), null, null, new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.di.DatabaseModule.providesCafeDatabase.1.onOpen.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.di.DatabaseModule.providesCafeDatabase.1.onOpen.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                CafeDatabase cafeDatabase0 = null;
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        CafeDatabase cafeDatabase1 = s0.access$getCAFE_DATABASE_INSTANCE$p();
                        if(cafeDatabase1 == null) {
                            A.throwUninitializedPropertyAccessException("CAFE_DATABASE_INSTANCE");
                            cafeDatabase1 = null;
                        }
                        g g0 = cafeDatabase1.readOtableUnreadHistoryDao();
                        this.label = 1;
                        if(((k)g0).deleteByLimitCount(this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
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
                CafeDatabase cafeDatabase2 = s0.access$getCAFE_DATABASE_INSTANCE$p();
                if(cafeDatabase2 == null) {
                    A.throwUninitializedPropertyAccessException("CAFE_DATABASE_INSTANCE");
                }
                else {
                    cafeDatabase0 = cafeDatabase2;
                }
                Lb.a a0 = cafeDatabase0.readCafeUnreadHistoryDao();
                this.label = 2;
                return ((e)a0).deleteByLimitCount(this) == object1 ? object1 : L.INSTANCE;
            }
        }, 3, null);
    }
}

