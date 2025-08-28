package androidx.compose.ui.platform;

import U7.p;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.v;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public abstract class PlatformTextInputModifierNodeKt {
    public static final Z0 a;

    static {
        PlatformTextInputModifierNodeKt.a = CompositionLocalKt.staticCompositionLocalOf(PlatformTextInputModifierNodeKt.LocalChainedPlatformTextInputInterceptor.1.INSTANCE);
    }

    public static final void InterceptPlatformTextInput(Y0 y00, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(1315007550);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(y00) : ((s)o1).changedInstance(y00)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            Z0 z00 = PlatformTextInputModifierNodeKt.a;
            ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor0 = (ChainedPlatformTextInputInterceptor)((s)o1).consume(z00);
            boolean z = ((s)o1).changed(chainedPlatformTextInputInterceptor0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new ChainedPlatformTextInputInterceptor(y00, chainedPlatformTextInputInterceptor0);
                ((s)o1).updateRememberedValue(object0);
            }
            ((ChainedPlatformTextInputInterceptor)object0).updateInterceptor(y00);
            CompositionLocalKt.CompositionLocalProvider(z00.provides(((ChainedPlatformTextInputInterceptor)object0)), p0, ((s)o1), v1 & 0x70 | a1.$stable);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(y00, p0, v) {
                final int $$changed;
                final p $content;
                final Y0 $interceptor;

                {
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    PlatformTextInputModifierNodeKt.InterceptPlatformTextInput(null, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final Object a(X0 x00, ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor0, p p0, d d0) {
        PlatformTextInputModifierNodeKt.interceptedTextInputSession.1 platformTextInputModifierNodeKt$interceptedTextInputSession$10;
        if(d0 instanceof PlatformTextInputModifierNodeKt.interceptedTextInputSession.1) {
            platformTextInputModifierNodeKt$interceptedTextInputSession$10 = (PlatformTextInputModifierNodeKt.interceptedTextInputSession.1)d0;
            int v = platformTextInputModifierNodeKt$interceptedTextInputSession$10.label;
            if((v & 0x80000000) == 0) {
                platformTextInputModifierNodeKt$interceptedTextInputSession$10 = new PlatformTextInputModifierNodeKt.interceptedTextInputSession.1(d0);
            }
            else {
                platformTextInputModifierNodeKt$interceptedTextInputSession$10.label = v ^ 0x80000000;
            }
        }
        else {
            platformTextInputModifierNodeKt$interceptedTextInputSession$10 = new PlatformTextInputModifierNodeKt.interceptedTextInputSession.1(d0);
        }
        Object object0 = platformTextInputModifierNodeKt$interceptedTextInputSession$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(platformTextInputModifierNodeKt$interceptedTextInputSession$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(chainedPlatformTextInputInterceptor0 == null) {
                    platformTextInputModifierNodeKt$interceptedTextInputSession$10.label = 1;
                    if(((AndroidComposeView)x00).textInputSession(p0, platformTextInputModifierNodeKt$interceptedTextInputSession$10) != object1) {
                        throw new KotlinNothingValueException();
                    }
                    return object1;
                }
                platformTextInputModifierNodeKt$interceptedTextInputSession$10.label = 2;
                if(chainedPlatformTextInputInterceptor0.textInputSession(x00, p0, platformTextInputModifierNodeKt$interceptedTextInputSession$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                throw new KotlinNothingValueException();
            }
            case 2: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }

    public static final Object access$interceptedTextInputSession(X0 x00, ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor0, p p0, d d0) {
        return PlatformTextInputModifierNodeKt.a(x00, chainedPlatformTextInputInterceptor0, p0, d0);
    }

    public static final Object establishTextInputSession(androidx.compose.ui.platform.a1 a10, p p0, d d0) {
        androidx.compose.ui.platform.PlatformTextInputModifierNodeKt.establishTextInputSession.1 platformTextInputModifierNodeKt$establishTextInputSession$10;
        if(d0 instanceof androidx.compose.ui.platform.PlatformTextInputModifierNodeKt.establishTextInputSession.1) {
            platformTextInputModifierNodeKt$establishTextInputSession$10 = (androidx.compose.ui.platform.PlatformTextInputModifierNodeKt.establishTextInputSession.1)d0;
            int v = platformTextInputModifierNodeKt$establishTextInputSession$10.label;
            if((v & 0x80000000) == 0) {
                platformTextInputModifierNodeKt$establishTextInputSession$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PlatformTextInputModifierNodeKt.establishTextInputSession(null, null, this);
                    }
                };
            }
            else {
                platformTextInputModifierNodeKt$establishTextInputSession$10.label = v ^ 0x80000000;
            }
        }
        else {
            platformTextInputModifierNodeKt$establishTextInputSession$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PlatformTextInputModifierNodeKt.establishTextInputSession(null, null, this);
                }
            };
        }
        Object object0 = platformTextInputModifierNodeKt$establishTextInputSession$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(platformTextInputModifierNodeKt$establishTextInputSession$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!((v)a10).getNode().isAttached()) {
                    throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
                }
                X0 x00 = k.requireOwner(a10);
                ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor0 = (ChainedPlatformTextInputInterceptor)((g)k.requireLayoutNode(a10).getCompositionLocalMap()).get(PlatformTextInputModifierNodeKt.a);
                platformTextInputModifierNodeKt$establishTextInputSession$10.label = 1;
                if(PlatformTextInputModifierNodeKt.a(x00, chainedPlatformTextInputInterceptor0, p0, platformTextInputModifierNodeKt$establishTextInputSession$10) == object1) {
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
        throw new KotlinNothingValueException();
    }
}

