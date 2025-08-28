package com.kakao.kandinsky.core.filter;

import U7.p;
import android.content.res.AssetManager;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.util.Size;
import com.kakao.kandinsky.core.filter.filter.BaseFilter;
import com.kakao.kandinsky.core.filter.filter.BlurChain;
import com.kakao.kandinsky.core.filter.filter.EffectFilter;
import com.kakao.kandinsky.core.filter.filter.FilterChain;
import com.kakao.kandinsky.core.filter.filter.MosaicChain;
import com.kakao.kandinsky.core.filter.gl.GLTexture;
import com.kakao.kandinsky.core.filter.gl.GLTools;
import com.kakao.kandinsky.core.filter.io.SurfaceOutput;
import com.kakao.kandinsky.utils.Logger;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JF\u0010\u000E\u001A\u00020\f2$\b\u0002\u0010\n\u001A\u001E\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00062\u000E\b\u0002\u0010\r\u001A\b\u0012\u0004\u0012\u00020\f0\u000BH\u0086@¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u001A\u0010\u0014\u001A\u00020\f2\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001A\u00020\f2\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0018\u001A\u00020\u0016H\u0086@¢\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\fH\u0096@¢\u0006\u0004\b\u001B\u0010\u0011R\u0018\u0010\u001D\u001A\u0004\u0018\u00010\u001C8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001D\u0010\u001E¨\u0006\u001F"}, d2 = {"Lcom/kakao/kandinsky/core/filter/ViewFilterEngine;", "Lcom/kakao/kandinsky/core/filter/FilterEngine;", "Landroid/content/res/AssetManager;", "assetManager", "<init>", "(Landroid/content/res/AssetManager;)V", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "", "", "update", "Lkotlin/Function0;", "Lkotlin/L;", "onComplete", "updateAndExecute", "(LU7/p;LU7/a;Lkotlin/coroutines/d;)Ljava/lang/Object;", "clear", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/graphics/SurfaceTexture;", "surface", "updateOutput", "(Landroid/graphics/SurfaceTexture;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "width", "height", "updateOutputSize", "(IILkotlin/coroutines/d;)Ljava/lang/Object;", "releaseResource", "Lcom/kakao/kandinsky/core/filter/io/SurfaceOutput;", "output", "Lcom/kakao/kandinsky/core/filter/io/SurfaceOutput;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ViewFilterEngine extends FilterEngine {
    private SurfaceOutput output;

    public ViewFilterEngine(AssetManager assetManager0) {
        A.checkNotNullParameter(assetManager0, "assetManager");
        super(assetManager0);
    }

    public final Object clear(d d0) {
        Object object0 = this.withGLContext(new p(null) {
            int label;

            {
                ViewFilterEngine.this = viewFilterEngine0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.ViewFilterEngine.clear.2(ViewFilterEngine.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.ViewFilterEngine.clear.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                GLES20.glClearDepthf(0.0f);
                GLES20.glClearStencil(0);
                GLES20.glClear(0x4500);
                ViewFilterEngine.this.getGlContext$filter_release().swapBuffer();
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // com.kakao.kandinsky.core.filter.FilterEngine
    public Object releaseResource(d d0) {
        Object object0 = this.withGLContext(new p(null) {
            int label;

            {
                ViewFilterEngine.this = viewFilterEngine0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.ViewFilterEngine.releaseResource.2(ViewFilterEngine.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.ViewFilterEngine.releaseResource.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        SurfaceOutput surfaceOutput0 = ViewFilterEngine.this.output;
                        if(surfaceOutput0 != null) {
                            surfaceOutput0.delete();
                        }
                        ViewFilterEngine.this.output = null;
                        this.label = 1;
                        return ViewFilterEngine.this.super.releaseResource(this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateAndExecute(p p0, U7.a a0, d d0) {
        Object object0 = this.withGLContext(new p(this, a0, null) {
            final U7.a $onComplete;
            final p $update;
            int label;

            {
                this.$update = p0;
                ViewFilterEngine.this = viewFilterEngine0;
                this.$onComplete = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.ViewFilterEngine.updateAndExecute.4(this.$update, ViewFilterEngine.this, this.$onComplete, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.ViewFilterEngine.updateAndExecute.4)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                GLTexture gLTexture5;
                GLTexture gLTexture4;
                GLTexture gLTexture3;
                GLTexture gLTexture2;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = this.$update.invoke(ViewFilterEngine.this, this);
                        if(object0 == object1) {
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
                if(((Boolean)object0).booleanValue()) {
                    try {
                        Logger logger0 = Logger.INSTANCE;
                        GLTexture gLTexture0 = ViewFilterEngine.this.getInput$filter_release();
                        Size size0 = gLTexture0 == null ? null : gLTexture0.getSize();
                        SurfaceOutput surfaceOutput0 = ViewFilterEngine.this.output;
                        logger0.log("engine execute input-" + ViewFilterEngine.this.getInput$filter_release() + " " + size0 + "\nchain-" + ViewFilterEngine.this.getFilterChain$filter_release() + "\neffect-" + ViewFilterEngine.this.getEffectFilter$filter_release() + "output-" + ViewFilterEngine.this.output + " " + (surfaceOutput0 == null ? null : surfaceOutput0.getOutputSize()));
                        GLTexture gLTexture1 = ViewFilterEngine.this.getInput$filter_release();
                        if(gLTexture1 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        SurfaceOutput surfaceOutput1 = ViewFilterEngine.this.output;
                        if(surfaceOutput1 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        if(surfaceOutput1.getOutputSize().getWidth() <= 0 || surfaceOutput1.getOutputSize().getHeight() <= 0) {
                            throw new IllegalStateException("Check failed.");
                        }
                        FilterChain filterChain0 = ViewFilterEngine.this.getFilterChain$filter_release();
                        if(filterChain0 == null) {
                            gLTexture2 = gLTexture1;
                        }
                        else {
                            gLTexture2 = filterChain0.execute(gLTexture1, ViewFilterEngine.this.getFilterIntensity());
                            if(gLTexture2 == null) {
                                gLTexture2 = gLTexture1;
                            }
                        }
                        EffectFilter effectFilter0 = ViewFilterEngine.this.getEffectFilter$filter_release();
                        if(effectFilter0 == null) {
                            gLTexture3 = gLTexture2;
                        }
                        else {
                            gLTexture3 = BaseFilter.execute$default(effectFilter0, gLTexture2, 0.0f, 2, null);
                            if(gLTexture3 == null) {
                                gLTexture3 = gLTexture2;
                            }
                        }
                        BlurChain blurChain0 = ViewFilterEngine.this.getBlurChain$filter_release();
                        if(blurChain0 == null) {
                            gLTexture4 = gLTexture3;
                        }
                        else {
                            gLTexture4 = blurChain0.execute(gLTexture3);
                            if(gLTexture4 == null) {
                                gLTexture4 = gLTexture3;
                            }
                        }
                        MosaicChain mosaicChain0 = ViewFilterEngine.this.getMosaicChain$filter_release();
                        if(mosaicChain0 == null) {
                            gLTexture5 = gLTexture4;
                        }
                        else {
                            gLTexture5 = mosaicChain0.execute(gLTexture4);
                            if(gLTexture5 == null) {
                                gLTexture5 = gLTexture4;
                            }
                        }
                        surfaceOutput1.execute(gLTexture5);
                        if(!A.areEqual(gLTexture5, gLTexture1) && !A.areEqual(gLTexture5, gLTexture4)) {
                            ViewFilterEngine.this.getGlResourcesProvider$filter_release().releaseTexture(gLTexture5);
                        }
                        if(!A.areEqual(gLTexture4, gLTexture1) && !A.areEqual(gLTexture4, gLTexture3)) {
                            ViewFilterEngine.this.getGlResourcesProvider$filter_release().releaseTexture(gLTexture4);
                        }
                        if(!A.areEqual(gLTexture3, gLTexture1) && !A.areEqual(gLTexture3, gLTexture2)) {
                            ViewFilterEngine.this.getGlResourcesProvider$filter_release().releaseTexture(gLTexture3);
                        }
                        if(!A.areEqual(gLTexture2, gLTexture1)) {
                            ViewFilterEngine.this.getGlResourcesProvider$filter_release().releaseTexture(gLTexture2);
                        }
                        GLES20.glFlush();
                        ViewFilterEngine.this.getGlContext$filter_release().swapBuffer();
                        GLTools.INSTANCE.checkGLError("engine execute", true);
                        logger0.log("view engine execute complete");
                        goto label_67;
                    }
                    catch(Exception exception0) {
                    }
                    Logger.INSTANCE.error("exception " + exception0);
                }
            label_67:
                this.$onComplete.invoke();
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object updateAndExecute$default(ViewFilterEngine viewFilterEngine0, p p0, U7.a a0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            p0 = new p(null) {
                int label;

                {
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new com.kakao.kandinsky.core.filter.ViewFilterEngine.updateAndExecute.2(d0);
                }

                public final Object invoke(ViewFilterEngine viewFilterEngine0, d d0) {
                    return ((com.kakao.kandinsky.core.filter.ViewFilterEngine.updateAndExecute.2)this.create(viewFilterEngine0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((ViewFilterEngine)object0), ((d)object1));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    return O7.a.boxBoolean(true);
                }
            };
        }
        if((v & 2) != 0) {
            a0 = com.kakao.kandinsky.core.filter.ViewFilterEngine.updateAndExecute.3.INSTANCE;
        }
        return viewFilterEngine0.updateAndExecute(p0, a0, d0);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.core.filter.ViewFilterEngine.updateAndExecute.3 extends Lambda implements U7.a {
            public static final com.kakao.kandinsky.core.filter.ViewFilterEngine.updateAndExecute.3 INSTANCE;

            static {
                com.kakao.kandinsky.core.filter.ViewFilterEngine.updateAndExecute.3.INSTANCE = new com.kakao.kandinsky.core.filter.ViewFilterEngine.updateAndExecute.3();
            }

            public com.kakao.kandinsky.core.filter.ViewFilterEngine.updateAndExecute.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public final Object updateOutput(SurfaceTexture surfaceTexture0, d d0) {
        Object object0 = this.withGLContext(new p(surfaceTexture0, null) {
            final SurfaceTexture $surface;
            int label;

            {
                ViewFilterEngine.this = viewFilterEngine0;
                this.$surface = surfaceTexture0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.ViewFilterEngine.updateOutput.2(ViewFilterEngine.this, this.$surface, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.ViewFilterEngine.updateOutput.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(ViewFilterEngine.this.releaseResource(this) == object1) {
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
                if(this.$surface == null) {
                    ViewFilterEngine.this.getGlContext$filter_release().resetCurrentSurface();
                    return L.INSTANCE;
                }
                ViewFilterEngine.this.getGlContext$filter_release().setCurrentSurface(this.$surface);
                SurfaceOutput surfaceOutput0 = new SurfaceOutput(ViewFilterEngine.this.getGlResourcesProvider$filter_release());
                ViewFilterEngine.this.output = surfaceOutput0;
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateOutputSize(int v, int v1, d d0) {
        Object object0 = this.withGLContext(new p(v, v1, null) {
            final int $height;
            final int $width;
            int label;

            {
                ViewFilterEngine.this = viewFilterEngine0;
                this.$width = v;
                this.$height = v1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.ViewFilterEngine.updateOutputSize.2(ViewFilterEngine.this, this.$width, this.$height, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.ViewFilterEngine.updateOutputSize.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                SurfaceOutput surfaceOutput0 = ViewFilterEngine.this.output;
                if(surfaceOutput0 != null) {
                    surfaceOutput0.setOutputSize(new Size(this.$width, this.$height));
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

