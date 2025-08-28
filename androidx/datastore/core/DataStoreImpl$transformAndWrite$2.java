package androidx.datastore.core;

import O7.d;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;

@d(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", i = {1, 2}, l = {330, 331, 337}, m = "invokeSuspend", n = {"curData", "newData"}, s = {"L$0", "L$0"})
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001A\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008A@"}, d2 = {"<anonymous>", "T"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DataStoreImpl.transformAndWrite.2 extends SuspendLambda implements l {
    final m $callerContext;
    final p $transform;
    Object L$0;
    int label;

    public DataStoreImpl.transformAndWrite.2(DataStoreImpl dataStoreImpl0, m m0, p p0, kotlin.coroutines.d d0) {
        DataStoreImpl.this = dataStoreImpl0;
        this.$callerContext = m0;
        this.$transform = p0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new DataStoreImpl.transformAndWrite.2(DataStoreImpl.this, this.$callerContext, this.$transform, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((DataStoreImpl.transformAndWrite.2)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        f f0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                object0 = DataStoreImpl.access$readDataOrHandleCorruption(DataStoreImpl.this, true, this);
                if(object0 == object1) {
                    return object1;
                }
                goto label_12;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_12:
                f0 = (f)object0;
                androidx.datastore.core.DataStoreImpl.transformAndWrite.2.newData.1 dataStoreImpl$transformAndWrite$2$newData$10 = new p(f0, null) {
                    final f $curData;
                    final p $transform;
                    int label;

                    {
                        this.$transform = p0;
                        this.$curData = f0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new androidx.datastore.core.DataStoreImpl.transformAndWrite.2.newData.1(this.$transform, this.$curData, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.datastore.core.DataStoreImpl.transformAndWrite.2.newData.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                object0 = this.$transform.invoke(this.$curData.getValue(), this);
                                return object0 == object1 ? object1 : object0;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return object0;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                this.L$0 = f0;
                this.label = 2;
                object0 = j.withContext(this.$callerContext, dataStoreImpl$transformAndWrite$2$newData$10, this);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 2: {
                f0 = (f)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 3: {
                Object object2 = this.L$0;
                r.throwOnFailure(object0);
                return object2;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        f0.checkHashCode();
        if(!A.areEqual(f0.getValue(), object0)) {
            this.L$0 = object0;
            this.label = 3;
            return DataStoreImpl.this.writeData$datastore_core_release(object0, true, this) == object1 ? object1 : object0;
        }
        return object0;
    }
}

