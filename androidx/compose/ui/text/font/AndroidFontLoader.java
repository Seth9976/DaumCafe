package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.ui.text.googlefonts.i;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class AndroidFontLoader implements a0 {
    public static final int $stable = 8;
    public final Context a;

    public AndroidFontLoader(Context context0) {
        super();
        this.a = context0.getApplicationContext();
    }

    @Override  // androidx.compose.ui.text.font.a0
    public Object awaitLoad(q q0, d d0) {
        androidx.compose.ui.text.font.AndroidFontLoader.awaitLoad.1 androidFontLoader$awaitLoad$10;
        if(d0 instanceof androidx.compose.ui.text.font.AndroidFontLoader.awaitLoad.1) {
            androidFontLoader$awaitLoad$10 = (androidx.compose.ui.text.font.AndroidFontLoader.awaitLoad.1)d0;
            int v = androidFontLoader$awaitLoad$10.label;
            if((v & 0x80000000) == 0) {
                androidFontLoader$awaitLoad$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        AndroidFontLoader.this = androidFontLoader0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AndroidFontLoader.this.awaitLoad(null, this);
                    }
                };
            }
            else {
                androidFontLoader$awaitLoad$10.label = v ^ 0x80000000;
            }
        }
        else {
            androidFontLoader$awaitLoad$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    AndroidFontLoader.this = androidFontLoader0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AndroidFontLoader.this.awaitLoad(null, this);
                }
            };
        }
        Object object0 = androidFontLoader$awaitLoad$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(androidFontLoader$awaitLoad$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Context context0 = this.a;
                if(q0 instanceof b) {
                    androidx.compose.ui.text.font.a a0 = ((b)q0).getTypefaceLoader();
                    androidFontLoader$awaitLoad$10.label = 1;
                    object0 = ((i)a0).awaitLoad(context0, ((b)q0), androidFontLoader$awaitLoad$10);
                    return object0 == object1 ? object1 : object0;
                }
                if(!(q0 instanceof h0)) {
                    throw new IllegalArgumentException("Unknown font type: " + q0);
                }
                androidFontLoader$awaitLoad$10.L$0 = this;
                androidFontLoader$awaitLoad$10.L$1 = q0;
                androidFontLoader$awaitLoad$10.label = 2;
                object0 = androidx.compose.ui.text.font.d.access$loadAsync(((h0)q0), context0, androidFontLoader$awaitLoad$10);
                return object0 == object1 ? object1 : g0.setFontVariationSettings(((Typeface)object0), ((h0)q0).getVariationSettings(), this.a);
            }
            case 1: {
                r.throwOnFailure(object0);
                return object0;
            }
            case 2: {
                q0 = (q)androidFontLoader$awaitLoad$10.L$1;
                AndroidFontLoader androidFontLoader0 = (AndroidFontLoader)androidFontLoader$awaitLoad$10.L$0;
                r.throwOnFailure(object0);
                return g0.setFontVariationSettings(((Typeface)object0), ((h0)q0).getVariationSettings(), androidFontLoader0.a);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // androidx.compose.ui.text.font.a0
    public Object getCacheKey() {
        return null;
    }

    public Typeface loadBlocking(q q0) {
        Object object1;
        Object object0 = null;
        Context context0 = this.a;
        if(q0 instanceof b) {
            return ((i)((b)q0).getTypefaceLoader()).loadBlocking(context0, ((b)q0));
        }
        if(q0 instanceof h0) {
            int v = q0.getLoadingStrategy-PKNRLFQ();
            D d0 = E.Companion;
            if(E.equals-impl0(v, d0.getBlocking-PKNRLFQ())) {
                return g0.setFontVariationSettings(androidx.compose.ui.text.font.d.access$load(((h0)q0), context0), ((h0)q0).getVariationSettings(), context0);
            }
            if(E.equals-impl0(v, d0.getOptionalLocal-PKNRLFQ())) {
                try {
                    object1 = Result.constructor-impl(androidx.compose.ui.text.font.d.access$load(((h0)q0), context0));
                }
                catch(Throwable throwable0) {
                    object1 = Result.constructor-impl(r.createFailure(throwable0));
                }
                if(!Result.isFailure-impl(object1)) {
                    object0 = object1;
                }
                return g0.setFontVariationSettings(((Typeface)object0), ((h0)q0).getVariationSettings(), context0);
            }
            if(E.equals-impl0(v, d0.getAsync-PKNRLFQ())) {
                throw new UnsupportedOperationException("Unsupported Async font load path");
            }
            throw new IllegalArgumentException("Unknown loading type " + E.toString-impl(q0.getLoadingStrategy-PKNRLFQ()));
        }
        return null;
    }

    @Override  // androidx.compose.ui.text.font.a0
    public Object loadBlocking(q q0) {
        return this.loadBlocking(q0);
    }
}

