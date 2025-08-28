package me.saket.telephoto.subsamplingimage.internal;

import U7.p;
import android.graphics.BitmapRegionDecoder;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.A0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;
import kotlinx.coroutines.t1;
import me.saket.telephoto.subsamplingimage.e;
import me.saket.telephoto.subsamplingimage.m;

public final class AndroidImageRegionDecoder.Companion.Factory.1 implements q {
    public static final AndroidImageRegionDecoder.Companion.Factory.1 INSTANCE;

    static {
        AndroidImageRegionDecoder.Companion.Factory.1.INSTANCE = new AndroidImageRegionDecoder.Companion.Factory.1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // me.saket.telephoto.subsamplingimage.internal.q
    public final Object create(r r0, d d0) {
        me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.Companion.Factory.1.create.1 androidImageRegionDecoder$Companion$Factory$1$create$10;
        if(d0 instanceof me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.Companion.Factory.1.create.1) {
            androidImageRegionDecoder$Companion$Factory$1$create$10 = (me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.Companion.Factory.1.create.1)d0;
            int v = androidImageRegionDecoder$Companion$Factory$1$create$10.label;
            if((v & 0x80000000) == 0) {
                androidImageRegionDecoder$Companion$Factory$1$create$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        AndroidImageRegionDecoder.Companion.Factory.1.this = androidImageRegionDecoder$Companion$Factory$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AndroidImageRegionDecoder.Companion.Factory.1.this.create(null, this);
                    }
                };
            }
            else {
                androidImageRegionDecoder$Companion$Factory$1$create$10.label = v ^ 0x80000000;
            }
        }
        else {
            androidImageRegionDecoder$Companion$Factory$1$create$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    AndroidImageRegionDecoder.Companion.Factory.1.this = androidImageRegionDecoder$Companion$Factory$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AndroidImageRegionDecoder.Companion.Factory.1.this.create(null, this);
                }
            };
        }
        Object object0 = androidImageRegionDecoder$Companion$Factory$1$create$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(androidImageRegionDecoder$Companion$Factory$1$create$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                A0 a00 = t1.newSingleThreadContext("AndroidImageRegionDecoder");
                m m0 = r0.getImageSource();
                e e0 = r0.getImageOptions();
                me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.Companion.Factory.1.create.2 androidImageRegionDecoder$Companion$Factory$1$create$20 = new p(null) {
                    final r $params;
                    int label;

                    {
                        this.$params = r0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.Companion.Factory.1.create.2(this.$params, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.Companion.Factory.1.create.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                object0 = this.$params.getImageSource().decoder(this.$params.getContext(), this);
                                return object0 == object1 ? object1 : object0;
                            }
                            case 1: {
                                kotlin.r.throwOnFailure(object0);
                                return object0;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                androidImageRegionDecoder$Companion$Factory$1$create$10.L$0 = r0;
                androidImageRegionDecoder$Companion$Factory$1$create$10.L$1 = a00;
                androidImageRegionDecoder$Companion$Factory$1$create$10.L$2 = m0;
                androidImageRegionDecoder$Companion$Factory$1$create$10.L$3 = e0;
                androidImageRegionDecoder$Companion$Factory$1$create$10.label = 1;
                Object object2 = j.withContext(a00, androidImageRegionDecoder$Companion$Factory$1$create$20, androidImageRegionDecoder$Companion$Factory$1$create$10);
                return object2 == object1 ? object1 : new AndroidImageRegionDecoder(m0, e0, ((BitmapRegionDecoder)object2), r0.getExif(), a00, null);
            }
            case 1: {
                e e1 = (e)androidImageRegionDecoder$Companion$Factory$1$create$10.L$3;
                m m1 = (m)androidImageRegionDecoder$Companion$Factory$1$create$10.L$2;
                A0 a01 = (A0)androidImageRegionDecoder$Companion$Factory$1$create$10.L$1;
                r r1 = (r)androidImageRegionDecoder$Companion$Factory$1$create$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return new AndroidImageRegionDecoder(m1, e1, ((BitmapRegionDecoder)object0), r1.getExif(), a01, null);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

