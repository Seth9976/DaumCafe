package androidx.compose.ui.platform;

import O7.d;
import U7.p;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings.Global;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.flow.i;

@d(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", f = "WindowRecomposer.android.kt", i = {0, 1}, l = {0x75, 0x7B}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/i;", "", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/flow/i;)V"}, k = 3, mv = {1, 8, 0})
final class WindowRecomposer_androidKt.getAnimationScaleFlowFor.1.1.1 extends SuspendLambda implements p {
    final Uri $animationScaleUri;
    final Context $applicationContext;
    final k $channel;
    final c2 $contentObserver;
    final ContentResolver $resolver;
    private Object L$0;
    Object L$1;
    int label;

    public WindowRecomposer_androidKt.getAnimationScaleFlowFor.1.1.1(ContentResolver contentResolver0, Uri uri0, c2 c20, k k0, Context context0, kotlin.coroutines.d d0) {
        this.$resolver = contentResolver0;
        this.$animationScaleUri = uri0;
        this.$contentObserver = c20;
        this.$channel = k0;
        this.$applicationContext = context0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new WindowRecomposer_androidKt.getAnimationScaleFlowFor.1.1.1(this.$resolver, this.$animationScaleUri, this.$contentObserver, this.$channel, this.$applicationContext, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(i i0, kotlin.coroutines.d d0) {
        return ((WindowRecomposer_androidKt.getAnimationScaleFlowFor.1.1.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        i i1;
        m m1;
        m m0;
        i i0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                i0 = (i)this.L$0;
                this.$resolver.registerContentObserver(this.$animationScaleUri, false, this.$contentObserver);
                try {
                    m0 = this.$channel.iterator();
                    goto label_16;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                m1 = (m)this.L$1;
                i1 = (i)this.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_25;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 2: {
                m0 = (m)this.L$1;
                i1 = (i)this.L$0;
                try {
                    r.throwOnFailure(object0);
                    while(true) {
                        i0 = i1;
                    label_16:
                        this.L$0 = i0;
                        this.L$1 = m0;
                        this.label = 1;
                        m1 = (g)m0;
                        Object object2 = ((g)m1).hasNext(this);
                        if(object2 == object1) {
                            return object1;
                        }
                        i1 = i0;
                        object0 = object2;
                    label_25:
                        if(!((Boolean)object0).booleanValue()) {
                            goto label_38;
                        }
                        m0 = (g)m1;
                        ((g)m0).next();
                        Float float0 = O7.a.boxFloat(Settings.Global.getFloat(this.$applicationContext.getContentResolver(), "animator_duration_scale", 1.0f));
                        this.L$0 = i1;
                        this.L$1 = m0;
                        this.label = 2;
                        if(i1.emit(float0, this) != object1) {
                            continue;
                        }
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        this.$resolver.unregisterContentObserver(this.$contentObserver);
        throw throwable0;
    label_38:
        this.$resolver.unregisterContentObserver(this.$contentObserver);
        return L.INSTANCE;
    }
}

