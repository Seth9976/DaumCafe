package com.kakao.kandinsky.core.filter;

import U7.p;
import android.content.res.AssetManager;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.util.Size;
import com.kakao.kandinsky.core.filter.filter.BlurChain;
import com.kakao.kandinsky.core.filter.filter.BlurFilter;
import com.kakao.kandinsky.core.filter.filter.EffectFilter;
import com.kakao.kandinsky.core.filter.filter.FilterChain;
import com.kakao.kandinsky.core.filter.filter.FilterFactory;
import com.kakao.kandinsky.core.filter.filter.MosaicChain;
import com.kakao.kandinsky.core.filter.filter.MosaicFilter;
import com.kakao.kandinsky.core.filter.gl.GLBitmapTexture;
import com.kakao.kandinsky.core.filter.gl.GLContext;
import com.kakao.kandinsky.core.filter.gl.GLResourcesProvider;
import com.kakao.kandinsky.core.filter.gl.GLTexture;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.Effect;
import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.core.kdphoto.Mosaic;
import com.kakao.kandinsky.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.A0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000\u00B4\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u001A\u0010\t\u001A\u00020\b2\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H\u0086@\u00A2\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001A\u00020\b2\u0006\u0010\f\u001A\u00020\u000BH\u0086@\u00A2\u0006\u0004\b\r\u0010\u000EJ\u001A\u0010\u0011\u001A\u00020\b2\b\u0010\u0010\u001A\u0004\u0018\u00010\u000FH\u0086@\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u001C\u0010\u0015\u001A\u0004\u0018\u00010\b2\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0086@\u00A2\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u001C\u001A\u00020\b2\u000E\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u0010\u001B\u001A\u00020\u001AH\u0086@\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\"\u0010 \u001A\u00020\b2\b\u0010\u001F\u001A\u0004\u0018\u00010\u001E2\u0006\u0010\u001B\u001A\u00020\u001AH\u0086@\u00A2\u0006\u0004\b \u0010!J\u0010\u0010\"\u001A\u00020\bH\u0097@\u00A2\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001A\u00020\bH\u0086@\u00A2\u0006\u0004\b$\u0010#J:\u0010*\u001A\u00028\u0000\"\u0004\b\u0000\u0010%2\"\u0010)\u001A\u001E\b\u0001\u0012\u0004\u0012\u00020\'\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000(\u0012\u0006\u0012\u0004\u0018\u00010\u00010&H\u0084@\u00A2\u0006\u0004\b*\u0010+J\u0018\u0010-\u001A\u00020,2\u0006\u0010\u0007\u001A\u00020\u0006H\u0082@\u00A2\u0006\u0004\b-\u0010\nJ\u0018\u0010/\u001A\u00020.2\u0006\u0010\u0010\u001A\u00020\u000FH\u0082@\u00A2\u0006\u0004\b/\u0010\u0012J&\u00101\u001A\u0002002\f\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001B\u001A\u00020\u001AH\u0082@\u00A2\u0006\u0004\b1\u0010\u001DJ \u00103\u001A\u0002022\u0006\u0010\u001F\u001A\u00020\u001E2\u0006\u0010\u001B\u001A\u00020\u001AH\u0082@\u00A2\u0006\u0004\b3\u0010!R\u001A\u00105\u001A\u0002048\u0000X\u0080\u0004\u00A2\u0006\f\n\u0004\b5\u00106\u001A\u0004\b7\u00108R\u001A\u0010:\u001A\u0002098\u0000X\u0080\u0004\u00A2\u0006\f\n\u0004\b:\u0010;\u001A\u0004\b<\u0010=R\u0014\u0010?\u001A\u00020>8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b?\u0010@R\"\u0010B\u001A\u00020A8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bB\u0010C\u001A\u0004\bB\u0010D\"\u0004\bE\u0010FR$\u0010I\u001A\u00060Gj\u0002`H8\u0004X\u0084\u0004\u00A2\u0006\u0012\n\u0004\bI\u0010J\u0012\u0004\bM\u0010N\u001A\u0004\bK\u0010LR$\u0010P\u001A\u0004\u0018\u00010O8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\bP\u0010Q\u001A\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010V\u001A\u0004\u0018\u00010.8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\bV\u0010W\u001A\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010\\\u001A\u00020\u000B8\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\b\\\u0010]\u001A\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010c\u001A\u0004\u0018\u00010b8\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\bc\u0010d\u001A\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010i\u001A\u0004\u0018\u0001008\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\bi\u0010j\u001A\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010o\u001A\u0004\u0018\u0001028\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0012\n\u0004\bo\u0010p\u001A\u0004\bq\u0010r\"\u0004\bs\u0010t\u00A8\u0006u"}, d2 = {"Lcom/kakao/kandinsky/core/filter/FilterEngine;", "", "Landroid/content/res/AssetManager;", "assetManager", "<init>", "(Landroid/content/res/AssetManager;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lkotlin/L;", "updateInput", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "value", "updateFilterIntensity", "(FLkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "filter", "updateFilter", "(Lcom/kakao/kandinsky/core/kdphoto/Filter;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/kakao/kandinsky/core/kdphoto/Effect;", "effect", "updateEffect", "(Lcom/kakao/kandinsky/core/kdphoto/Effect;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "mosaicList", "Landroid/util/Size;", "originBitmapSize", "updateMosaic", "(Ljava/util/List;Landroid/util/Size;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "blur", "updateBlur", "(Lcom/kakao/kandinsky/core/kdphoto/Blur;Landroid/util/Size;Lkotlin/coroutines/d;)Ljava/lang/Object;", "releaseResource", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "delete", "T", "Lkotlin/Function2;", "Lkotlinx/coroutines/V;", "Lkotlin/coroutines/d;", "block", "withGLContext", "(LU7/p;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/kakao/kandinsky/core/filter/gl/GLBitmapTexture;", "createBitmapTexture", "Lcom/kakao/kandinsky/core/filter/filter/FilterChain;", "createFilterChain", "Lcom/kakao/kandinsky/core/filter/filter/MosaicChain;", "createMosaicChain", "Lcom/kakao/kandinsky/core/filter/filter/BlurChain;", "createBlurChain", "Lcom/kakao/kandinsky/core/filter/gl/GLContext;", "glContext", "Lcom/kakao/kandinsky/core/filter/gl/GLContext;", "getGlContext$filter_release", "()Lcom/kakao/kandinsky/core/filter/gl/GLContext;", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "glResourcesProvider", "Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "getGlResourcesProvider$filter_release", "()Lcom/kakao/kandinsky/core/filter/gl/GLResourcesProvider;", "Lcom/kakao/kandinsky/core/filter/filter/FilterFactory;", "filterFactory", "Lcom/kakao/kandinsky/core/filter/filter/FilterFactory;", "", "isActive", "Z", "()Z", "setActive", "(Z)V", "Lkotlinx/coroutines/A0;", "Lkotlinx/coroutines/CloseableCoroutineDispatcher;", "glThreadContext", "Lkotlinx/coroutines/A0;", "getGlThreadContext", "()Lkotlinx/coroutines/A0;", "getGlThreadContext$annotations", "()V", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "input", "Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "getInput$filter_release", "()Lcom/kakao/kandinsky/core/filter/gl/GLTexture;", "setInput$filter_release", "(Lcom/kakao/kandinsky/core/filter/gl/GLTexture;)V", "filterChain", "Lcom/kakao/kandinsky/core/filter/filter/FilterChain;", "getFilterChain$filter_release", "()Lcom/kakao/kandinsky/core/filter/filter/FilterChain;", "setFilterChain$filter_release", "(Lcom/kakao/kandinsky/core/filter/filter/FilterChain;)V", "filterIntensity", "F", "getFilterIntensity", "()F", "setFilterIntensity", "(F)V", "Lcom/kakao/kandinsky/core/filter/filter/EffectFilter;", "effectFilter", "Lcom/kakao/kandinsky/core/filter/filter/EffectFilter;", "getEffectFilter$filter_release", "()Lcom/kakao/kandinsky/core/filter/filter/EffectFilter;", "setEffectFilter$filter_release", "(Lcom/kakao/kandinsky/core/filter/filter/EffectFilter;)V", "mosaicChain", "Lcom/kakao/kandinsky/core/filter/filter/MosaicChain;", "getMosaicChain$filter_release", "()Lcom/kakao/kandinsky/core/filter/filter/MosaicChain;", "setMosaicChain$filter_release", "(Lcom/kakao/kandinsky/core/filter/filter/MosaicChain;)V", "blurChain", "Lcom/kakao/kandinsky/core/filter/filter/BlurChain;", "getBlurChain$filter_release", "()Lcom/kakao/kandinsky/core/filter/filter/BlurChain;", "setBlurChain$filter_release", "(Lcom/kakao/kandinsky/core/filter/filter/BlurChain;)V", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class FilterEngine {
    private BlurChain blurChain;
    private EffectFilter effectFilter;
    private FilterChain filterChain;
    private final FilterFactory filterFactory;
    private float filterIntensity;
    private final GLContext glContext;
    private final GLResourcesProvider glResourcesProvider;
    private final A0 glThreadContext;
    private GLTexture input;
    private boolean isActive;
    private MosaicChain mosaicChain;

    public FilterEngine(AssetManager assetManager0) {
        A.checkNotNullParameter(assetManager0, "assetManager");
        super();
        this.glContext = new GLContext();
        GLResourcesProvider gLResourcesProvider0 = new GLResourcesProvider();
        this.glResourcesProvider = gLResourcesProvider0;
        this.filterFactory = new FilterFactory(gLResourcesProvider0, assetManager0);
        this.isActive = true;
        this.glThreadContext = t1.newSingleThreadContext("glThread");
        this.filterIntensity = 1.0f;
    }

    private final Object createBitmapTexture(Bitmap bitmap0, d d0) {
        return this.withGLContext(new p(null) {
            final Bitmap $bitmap;
            int label;

            {
                this.$bitmap = bitmap0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.createBitmapTexture.2(this.$bitmap, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.createBitmapTexture.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Bitmap bitmap0 = this.$bitmap.copy(Bitmap.Config.ARGB_8888, false);
                A.checkNotNullExpressionValue(bitmap0, "copy(...)");
                return new GLBitmapTexture(bitmap0);
            }
        }, d0);
    }

    private final Object createBlurChain(Blur blur0, Size size0, d d0) {
        return this.withGLContext(new p(blur0, size0, null) {
            final Blur $blur;
            final Size $originBitmapSize;
            int label;

            {
                FilterEngine.this = filterEngine0;
                this.$blur = blur0;
                this.$originBitmapSize = size0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.createBlurChain.2(FilterEngine.this, this.$blur, this.$originBitmapSize, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.createBlurChain.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return new BlurChain(FilterEngine.this.getGlResourcesProvider$filter_release(), h0.listOf(new BlurFilter[]{new BlurFilter(FilterEngine.this.getGlResourcesProvider$filter_release(), this.$blur, this.$originBitmapSize, 0), new BlurFilter(FilterEngine.this.getGlResourcesProvider$filter_release(), this.$blur, this.$originBitmapSize, 1), new BlurFilter(FilterEngine.this.getGlResourcesProvider$filter_release(), this.$blur, this.$originBitmapSize, 2), new BlurFilter(FilterEngine.this.getGlResourcesProvider$filter_release(), this.$blur, this.$originBitmapSize, 3)}));
            }
        }, d0);
    }

    private final Object createFilterChain(Filter filter0, d d0) {
        return this.withGLContext(new p(filter0, null) {
            final Filter $filter;
            int label;

            {
                FilterEngine.this = filterEngine0;
                this.$filter = filter0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.createFilterChain.2(FilterEngine.this, this.$filter, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.createFilterChain.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                List list0 = FilterEngine.this.filterFactory.createFilterList(this.$filter);
                return new FilterChain(FilterEngine.this.getGlResourcesProvider$filter_release(), list0);
            }
        }, d0);
    }

    private final Object createMosaicChain(List list0, Size size0, d d0) {
        return this.withGLContext(new p(list0, size0, null) {
            final List $mosaicList;
            final Size $originBitmapSize;
            int label;

            {
                FilterEngine.this = filterEngine0;
                this.$mosaicList = list0;
                this.$originBitmapSize = size0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.createMosaicChain.2(FilterEngine.this, this.$mosaicList, this.$originBitmapSize, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.createMosaicChain.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                GLResourcesProvider gLResourcesProvider0 = FilterEngine.this.getGlResourcesProvider$filter_release();
                FilterEngine filterEngine0 = FilterEngine.this;
                Size size0 = this.$originBitmapSize;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.$mosaicList, 10));
                for(Object object1: this.$mosaicList) {
                    arrayList0.add(new MosaicFilter(filterEngine0.getGlResourcesProvider$filter_release(), ((Mosaic)object1), size0));
                }
                return new MosaicChain(gLResourcesProvider0, arrayList0);
            }
        }, d0);
    }

    public final Object delete(d d0) {
        Object object0 = this.withGLContext(new p(null) {
            int label;

            {
                FilterEngine.this = filterEngine0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.delete.2(FilterEngine.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.delete.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Logger.INSTANCE.log("filterEngine delete");
                        this.label = 1;
                        if(FilterEngine.this.releaseResource(this) == object1) {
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
                FilterEngine.this.getGlContext$filter_release().delete();
                FilterEngine.this.setActive(false);
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final BlurChain getBlurChain$filter_release() {
        return this.blurChain;
    }

    public final EffectFilter getEffectFilter$filter_release() {
        return this.effectFilter;
    }

    public final FilterChain getFilterChain$filter_release() {
        return this.filterChain;
    }

    public final float getFilterIntensity() {
        return this.filterIntensity;
    }

    public final GLContext getGlContext$filter_release() {
        return this.glContext;
    }

    public final GLResourcesProvider getGlResourcesProvider$filter_release() {
        return this.glResourcesProvider;
    }

    public final A0 getGlThreadContext() {
        return this.glThreadContext;
    }

    public static void getGlThreadContext$annotations() {
    }

    public final GLTexture getInput$filter_release() {
        return this.input;
    }

    public final MosaicChain getMosaicChain$filter_release() {
        return this.mosaicChain;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public Object releaseResource(d d0) {
        return FilterEngine.releaseResource$suspendImpl(this, d0);
    }

    public static Object releaseResource$suspendImpl(FilterEngine filterEngine0, d d0) {
        Object object0 = filterEngine0.withGLContext(new p(filterEngine0, null) {
            int label;

            {
                FilterEngine.this = filterEngine0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.releaseResource.2(FilterEngine.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.releaseResource.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Logger.INSTANCE.log("filterEngine release resource");
                GLTexture gLTexture0 = FilterEngine.this.getInput$filter_release();
                if(gLTexture0 != null) {
                    gLTexture0.delete();
                }
                FilterEngine.this.setInput$filter_release(null);
                FilterChain filterChain0 = FilterEngine.this.getFilterChain$filter_release();
                if(filterChain0 != null) {
                    filterChain0.delete();
                }
                FilterEngine.this.setFilterChain$filter_release(null);
                EffectFilter effectFilter0 = FilterEngine.this.getEffectFilter$filter_release();
                if(effectFilter0 != null) {
                    effectFilter0.release();
                }
                FilterEngine.this.setEffectFilter$filter_release(null);
                MosaicChain mosaicChain0 = FilterEngine.this.getMosaicChain$filter_release();
                if(mosaicChain0 != null) {
                    mosaicChain0.delete();
                }
                FilterEngine.this.setMosaicChain$filter_release(null);
                BlurChain blurChain0 = FilterEngine.this.getBlurChain$filter_release();
                if(blurChain0 != null) {
                    blurChain0.delete();
                }
                FilterEngine.this.setBlurChain$filter_release(null);
                FilterEngine.this.getGlResourcesProvider$filter_release().release();
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    public final void setBlurChain$filter_release(BlurChain blurChain0) {
        this.blurChain = blurChain0;
    }

    public final void setEffectFilter$filter_release(EffectFilter effectFilter0) {
        this.effectFilter = effectFilter0;
    }

    public final void setFilterChain$filter_release(FilterChain filterChain0) {
        this.filterChain = filterChain0;
    }

    public final void setFilterIntensity(float f) {
        this.filterIntensity = f;
    }

    public final void setInput$filter_release(GLTexture gLTexture0) {
        this.input = gLTexture0;
    }

    public final void setMosaicChain$filter_release(MosaicChain mosaicChain0) {
        this.mosaicChain = mosaicChain0;
    }

    public final Object updateBlur(Blur blur0, Size size0, d d0) {
        Object object0 = this.withGLContext(new p(blur0, size0, null) {
            final Blur $blur;
            final Size $originBitmapSize;
            Object L$0;
            int label;

            {
                FilterEngine.this = filterEngine0;
                this.$blur = blur0;
                this.$originBitmapSize = size0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.updateBlur.2(FilterEngine.this, this.$blur, this.$originBitmapSize, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.updateBlur.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                BlurChain blurChain1;
                FilterEngine filterEngine0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        BlurChain blurChain0 = FilterEngine.this.getBlurChain$filter_release();
                        if(blurChain0 != null) {
                            blurChain0.delete();
                        }
                        filterEngine0 = FilterEngine.this;
                        Blur blur0 = this.$blur;
                        if(blur0 == null) {
                            blurChain1 = null;
                        }
                        else {
                            this.L$0 = filterEngine0;
                            this.label = 1;
                            Object object2 = filterEngine0.createBlurChain(blur0, this.$originBitmapSize, this);
                            if(object2 == object1) {
                                return object1;
                            }
                            blurChain1 = (BlurChain)object2;
                        }
                        break;
                    }
                    case 1: {
                        FilterEngine filterEngine1 = (FilterEngine)this.L$0;
                        r.throwOnFailure(object0);
                        blurChain1 = (BlurChain)object0;
                        filterEngine0 = filterEngine1;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                filterEngine0.setBlurChain$filter_release(blurChain1);
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateEffect(Effect effect0, d d0) {
        return this.withGLContext(new p(this, null) {
            final Effect $effect;
            int label;

            {
                this.$effect = effect0;
                FilterEngine.this = filterEngine0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.updateEffect.2(this.$effect, FilterEngine.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.updateEffect.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(this.$effect != null && !A.areEqual(this.$effect, Effect.Companion.getDefault())) {
                    FilterEngine filterEngine0 = FilterEngine.this;
                    EffectFilter effectFilter0 = filterEngine0.getEffectFilter$filter_release();
                    if(effectFilter0 == null) {
                        effectFilter0 = new EffectFilter(FilterEngine.this.getGlResourcesProvider$filter_release());
                    }
                    filterEngine0.setEffectFilter$filter_release(effectFilter0);
                    EffectFilter effectFilter1 = FilterEngine.this.getEffectFilter$filter_release();
                    if(effectFilter1 != null) {
                        effectFilter1.updateEffect(this.$effect);
                        return L.INSTANCE;
                    }
                    return null;
                }
                EffectFilter effectFilter2 = FilterEngine.this.getEffectFilter$filter_release();
                if(effectFilter2 != null) {
                    effectFilter2.release();
                }
                FilterEngine.this.setEffectFilter$filter_release(null);
                return L.INSTANCE;
            }
        }, d0);
    }

    public final Object updateFilter(Filter filter0, d d0) {
        Object object0 = this.withGLContext(new p(filter0, null) {
            final Filter $filter;
            Object L$0;
            int label;

            {
                FilterEngine.this = filterEngine0;
                this.$filter = filter0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.updateFilter.2(FilterEngine.this, this.$filter, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.updateFilter.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                FilterChain filterChain1;
                FilterEngine filterEngine0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        FilterChain filterChain0 = FilterEngine.this.getFilterChain$filter_release();
                        if(filterChain0 != null) {
                            filterChain0.delete();
                        }
                        filterEngine0 = FilterEngine.this;
                        Filter filter0 = this.$filter;
                        if(filter0 == null) {
                            filterChain1 = null;
                        }
                        else {
                            this.L$0 = filterEngine0;
                            this.label = 1;
                            Object object2 = filterEngine0.createFilterChain(filter0, this);
                            if(object2 == object1) {
                                return object1;
                            }
                            filterChain1 = (FilterChain)object2;
                        }
                        break;
                    }
                    case 1: {
                        FilterEngine filterEngine1 = (FilterEngine)this.L$0;
                        r.throwOnFailure(object0);
                        filterChain1 = (FilterChain)object0;
                        filterEngine0 = filterEngine1;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                filterEngine0.setFilterChain$filter_release(filterChain1);
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateFilterIntensity(float f, d d0) {
        Object object0 = this.withGLContext(new p(f, null) {
            final float $value;
            int label;

            {
                FilterEngine.this = filterEngine0;
                this.$value = f;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.updateFilterIntensity.2(FilterEngine.this, this.$value, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.updateFilterIntensity.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                FilterEngine.this.setFilterIntensity(this.$value);
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateInput(Bitmap bitmap0, d d0) {
        Object object0 = this.withGLContext(new p(bitmap0, null) {
            final Bitmap $bitmap;
            Object L$0;
            int label;

            {
                FilterEngine.this = filterEngine0;
                this.$bitmap = bitmap0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.updateInput.2(FilterEngine.this, this.$bitmap, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.updateInput.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                GLBitmapTexture gLBitmapTexture0;
                FilterEngine filterEngine1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        GLTexture gLTexture0 = FilterEngine.this.getInput$filter_release();
                        if(gLTexture0 != null) {
                            gLTexture0.delete();
                        }
                        FilterEngine filterEngine0 = FilterEngine.this;
                        Bitmap bitmap0 = this.$bitmap;
                        if(bitmap0 == null) {
                            filterEngine1 = filterEngine0;
                            gLBitmapTexture0 = null;
                        }
                        else {
                            this.L$0 = filterEngine0;
                            this.label = 1;
                            Object object2 = filterEngine0.createBitmapTexture(bitmap0, this);
                            if(object2 == object1) {
                                return object1;
                            }
                            filterEngine1 = filterEngine0;
                            gLBitmapTexture0 = (GLBitmapTexture)object2;
                        }
                        break;
                    }
                    case 1: {
                        filterEngine1 = (FilterEngine)this.L$0;
                        r.throwOnFailure(object0);
                        gLBitmapTexture0 = (GLBitmapTexture)object0;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                filterEngine1.setInput$filter_release(gLBitmapTexture0);
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object updateMosaic(List list0, Size size0, d d0) {
        Object object0 = this.withGLContext(new p(list0, size0, null) {
            final List $mosaicList;
            final Size $originBitmapSize;
            Object L$0;
            int label;

            {
                FilterEngine.this = filterEngine0;
                this.$mosaicList = list0;
                this.$originBitmapSize = size0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.FilterEngine.updateMosaic.2(FilterEngine.this, this.$mosaicList, this.$originBitmapSize, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.updateMosaic.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                MosaicChain mosaicChain1;
                FilterEngine filterEngine0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        MosaicChain mosaicChain0 = FilterEngine.this.getMosaicChain$filter_release();
                        if(mosaicChain0 != null) {
                            mosaicChain0.delete();
                        }
                        filterEngine0 = FilterEngine.this;
                        List list0 = this.$mosaicList;
                        mosaicChain1 = null;
                        if(list0 != null) {
                            if(list0.isEmpty()) {
                                list0 = null;
                            }
                            if(list0 != null) {
                                this.L$0 = filterEngine0;
                                this.label = 1;
                                Object object2 = FilterEngine.this.createMosaicChain(this.$mosaicList, this.$originBitmapSize, this);
                                if(object2 == object1) {
                                    return object1;
                                }
                                mosaicChain1 = (MosaicChain)object2;
                            }
                        }
                        break;
                    }
                    case 1: {
                        FilterEngine filterEngine1 = (FilterEngine)this.L$0;
                        r.throwOnFailure(object0);
                        mosaicChain1 = (MosaicChain)object0;
                        filterEngine0 = filterEngine1;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                filterEngine0.setMosaicChain$filter_release(mosaicChain1);
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object withGLContext(p p0, d d0) {
        com.kakao.kandinsky.core.filter.FilterEngine.withGLContext.2 filterEngine$withGLContext$20 = new p(p0, null) {
            final p $block;
            private Object L$0;
            int label;

            {
                FilterEngine.this = filterEngine0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new com.kakao.kandinsky.core.filter.FilterEngine.withGLContext.2(FilterEngine.this, this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.FilterEngine.withGLContext.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        FilterEngine.this.getGlContext$filter_release().makeCurrent();
                        this.label = 1;
                        object0 = this.$block.invoke(v0, this);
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
        return j.withContext(this.glThreadContext, filterEngine$withGLContext$20, d0);
    }
}

