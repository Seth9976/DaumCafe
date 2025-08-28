package me.saket.telephoto.zoomable.coil;

import android.util.TypedValue;
import coil.RealImageLoader;
import coil.decode.i;
import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import me.saket.telephoto.subsamplingimage.a;
import me.saket.telephoto.subsamplingimage.c;
import me.saket.telephoto.subsamplingimage.g;
import me.saket.telephoto.subsamplingimage.h;
import me.saket.telephoto.subsamplingimage.m;
import me.saket.telephoto.subsamplingimage.v;
import okio.N;
import okio.V;
import okio.g0;
import okio.x;

public abstract class SubSamplingEligibilityKt {
    public static final Object a(g0 g00, d d0) {
        return j.withContext(j0.getIO(), new SubSamplingEligibilityKt.isSvg.4(g00, null), d0);
    }

    public static final Object access$isSvg(a a0, Resolver resolver0, d d0) {
        return SubSamplingEligibilityKt.a(N.source(a0.peek(resolver0.getRequest$coil_release().getContext())), d0);
    }

    public static final Object access$isSvg(v v0, Resolver resolver0, d d0) {
        return SubSamplingEligibilityKt.a(N.source(v0.peek(resolver0.getRequest$coil_release().getContext())), d0);
    }

    public static final Object access$isSvg(g0 g00, d d0) {
        return SubSamplingEligibilityKt.a(g00, d0);
    }

    public static final boolean b(Resolver resolver0) {
        Iterable iterable0 = ((RealImageLoader)resolver0.getImageLoader$coil_release()).getComponents().getDecoderFactories();
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                String s = G.getOrCreateKotlinClass(((i)object0).getClass()).getQualifiedName();
                if(s != null && T.contains(s, "svg", true)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public static final Object canBeSubSampled(Resolver resolver0, m m0, d d0) {
        me.saket.telephoto.zoomable.coil.SubSamplingEligibilityKt.canBeSubSampled.1 subSamplingEligibilityKt$canBeSubSampled$10;
        if(d0 instanceof me.saket.telephoto.zoomable.coil.SubSamplingEligibilityKt.canBeSubSampled.1) {
            subSamplingEligibilityKt$canBeSubSampled$10 = (me.saket.telephoto.zoomable.coil.SubSamplingEligibilityKt.canBeSubSampled.1)d0;
            int v = subSamplingEligibilityKt$canBeSubSampled$10.label;
            if((v & 0x80000000) == 0) {
                subSamplingEligibilityKt$canBeSubSampled$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SubSamplingEligibilityKt.canBeSubSampled(null, null, this);
                    }
                };
            }
            else {
                subSamplingEligibilityKt$canBeSubSampled$10.label = v ^ 0x80000000;
            }
        }
        else {
            subSamplingEligibilityKt$canBeSubSampled$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SubSamplingEligibilityKt.canBeSubSampled(null, null, this);
                }
            };
        }
        Object object0 = subSamplingEligibilityKt$canBeSubSampled$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(subSamplingEligibilityKt$canBeSubSampled$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(m0 instanceof h) {
                    TypedValue typedValue0 = new TypedValue();
                    resolver0.getRequest$coil_release().getContext().getResources().getValue(((h)m0).getId(), typedValue0, true);
                    CharSequence charSequence0 = typedValue0.string;
                    A.checkNotNullExpressionValue(charSequence0, "string");
                    return O7.a.boxBoolean(!T.endsWith$default(charSequence0, ".xml", false, 2, null));
                }
                if(m0 instanceof a) {
                    if(!SubSamplingEligibilityKt.b(resolver0)) {
                        return O7.a.boxBoolean(true);
                    }
                    subSamplingEligibilityKt$canBeSubSampled$10.label = 1;
                    object0 = SubSamplingEligibilityKt.a(N.source(((a)m0).peek(resolver0.getRequest$coil_release().getContext())), subSamplingEligibilityKt$canBeSubSampled$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    return ((Boolean)object0).booleanValue() ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
                }
                if(m0 instanceof v) {
                    if(!SubSamplingEligibilityKt.b(resolver0)) {
                        return O7.a.boxBoolean(true);
                    }
                    subSamplingEligibilityKt$canBeSubSampled$10.label = 2;
                    object0 = SubSamplingEligibilityKt.a(N.source(((v)m0).peek(resolver0.getRequest$coil_release().getContext())), subSamplingEligibilityKt$canBeSubSampled$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    return ((Boolean)object0).booleanValue() ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
                }
                if(m0 instanceof c) {
                    if(!SubSamplingEligibilityKt.b(resolver0)) {
                        return O7.a.boxBoolean(true);
                    }
                    V v1 = ((c)m0).getPath();
                    g0 g00 = x.SYSTEM.source(v1);
                    subSamplingEligibilityKt$canBeSubSampled$10.label = 3;
                    object0 = SubSamplingEligibilityKt.a(g00, subSamplingEligibilityKt$canBeSubSampled$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    return ((Boolean)object0).booleanValue() ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
                }
                if(!(m0 instanceof g)) {
                    throw new NoWhenBranchMatchedException();
                }
                if(SubSamplingEligibilityKt.b(resolver0)) {
                    g0 g01 = (g0)((g)m0).getSource().invoke();
                    subSamplingEligibilityKt$canBeSubSampled$10.label = 4;
                    object0 = SubSamplingEligibilityKt.a(g01, subSamplingEligibilityKt$canBeSubSampled$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    return ((Boolean)object0).booleanValue() ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
                }
                return O7.a.boxBoolean(true);
            }
            case 1: {
                r.throwOnFailure(object0);
                return ((Boolean)object0).booleanValue() ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
            }
            case 2: {
                r.throwOnFailure(object0);
                return ((Boolean)object0).booleanValue() ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
            }
            case 3: {
                r.throwOnFailure(object0);
                return ((Boolean)object0).booleanValue() ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
            }
            case 4: {
                r.throwOnFailure(object0);
                return ((Boolean)object0).booleanValue() ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

