package com.kakao.kandinsky.core.filter;

import U7.p;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.util.Size;
import com.kakao.kandinsky.core.filter.filter.BaseFilter;
import com.kakao.kandinsky.core.filter.filter.BlurChain;
import com.kakao.kandinsky.core.filter.filter.EffectFilter;
import com.kakao.kandinsky.core.filter.filter.FilterChain;
import com.kakao.kandinsky.core.filter.filter.MosaicChain;
import com.kakao.kandinsky.core.filter.gl.GLTexture;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.Effect;
import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.utils.Logger;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JX\u0010\u0013\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\u00062\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000B\u001A\u00020\n2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001A\n\u0012\u0004\u0012\u00020\u000F\u0018\u00010\u000E2\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/kandinsky/core/filter/BitmapFilterEngine;", "Lcom/kakao/kandinsky/core/filter/FilterEngine;", "Landroid/content/res/AssetManager;", "assetManager", "<init>", "(Landroid/content/res/AssetManager;)V", "Landroid/graphics/Bitmap;", "originalBitmap", "Lcom/kakao/kandinsky/core/kdphoto/Filter;", "filter", "", "filterIntensity", "Lcom/kakao/kandinsky/core/kdphoto/Effect;", "effect", "", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "mosaic", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "blur", "filterWithBitmapResult", "(Landroid/graphics/Bitmap;Lcom/kakao/kandinsky/core/kdphoto/Filter;FLcom/kakao/kandinsky/core/kdphoto/Effect;Ljava/util/List;Lcom/kakao/kandinsky/core/kdphoto/Blur;Lkotlin/coroutines/d;)Ljava/lang/Object;", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BitmapFilterEngine extends FilterEngine {
    public BitmapFilterEngine(AssetManager assetManager0) {
        A.checkNotNullParameter(assetManager0, "assetManager");
        super(assetManager0);
    }

    public final Object filterWithBitmapResult(Bitmap bitmap0, Filter filter0, float f, Effect effect0, List list0, Blur blur0, d d0) {
        return this.withGLContext(new p(bitmap0, filter0, f, effect0, blur0, list0, null) {
            final Blur $blur;
            final Effect $effect;
            final Filter $filter;
            final float $filterIntensity;
            final List $mosaic;
            final Bitmap $originalBitmap;
            int label;

            {
                BitmapFilterEngine.this = bitmapFilterEngine0;
                this.$originalBitmap = bitmap0;
                this.$filter = filter0;
                this.$filterIntensity = f;
                this.$effect = effect0;
                this.$blur = blur0;
                this.$mosaic = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.core.filter.BitmapFilterEngine.filterWithBitmapResult.2(BitmapFilterEngine.this, this.$originalBitmap, this.$filter, this.$filterIntensity, this.$effect, this.$blur, this.$mosaic, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.core.filter.BitmapFilterEngine.filterWithBitmapResult.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                GLTexture gLTexture4;
                GLTexture gLTexture3;
                GLTexture gLTexture2;
                GLTexture gLTexture1;
                Object object1;
                try {
                    object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            goto label_3;
                        }
                        case 1: {
                            goto label_7;
                        }
                        case 2: {
                            goto label_11;
                        }
                        case 3: {
                            goto label_15;
                        }
                        case 4: {
                            goto label_19;
                        }
                        case 5: {
                            goto label_24;
                        }
                        case 6: {
                            goto label_29;
                        }
                    }
                }
                catch(Exception exception0) {
                    Logger.INSTANCE.error("exception " + exception0 + " " + this.$filter + " " + this.$originalBitmap + " ");
                    return this.$originalBitmap;
                }
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            label_3:
                r.throwOnFailure(object0);
                try {
                    this.label = 1;
                    if(BitmapFilterEngine.this.updateInput(this.$originalBitmap, this) == object1) {
                        return object1;
                    label_7:
                        r.throwOnFailure(object0);
                    }
                    this.label = 2;
                    if(BitmapFilterEngine.this.updateFilter(this.$filter, this) == object1) {
                        return object1;
                    label_11:
                        r.throwOnFailure(object0);
                    }
                    this.label = 3;
                    if(BitmapFilterEngine.this.updateFilterIntensity(this.$filterIntensity, this) == object1) {
                        return object1;
                    label_15:
                        r.throwOnFailure(object0);
                    }
                    this.label = 4;
                    if(BitmapFilterEngine.this.updateEffect(this.$effect, this) == object1) {
                        return object1;
                    label_19:
                        r.throwOnFailure(object0);
                    }
                    Size size0 = new Size(this.$originalBitmap.getWidth(), this.$originalBitmap.getHeight());
                    this.label = 5;
                    if(BitmapFilterEngine.this.updateBlur(this.$blur, size0, this) == object1) {
                        return object1;
                    label_24:
                        r.throwOnFailure(object0);
                    }
                    Size size1 = new Size(this.$originalBitmap.getWidth(), this.$originalBitmap.getHeight());
                    this.label = 6;
                    if(BitmapFilterEngine.this.updateMosaic(this.$mosaic, size1, this) == object1) {
                        return object1;
                    label_29:
                        r.throwOnFailure(object0);
                    }
                    GLTexture gLTexture0 = BitmapFilterEngine.this.getInput$filter_release();
                    if(gLTexture0 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    FilterChain filterChain0 = BitmapFilterEngine.this.getFilterChain$filter_release();
                    if(filterChain0 == null) {
                        gLTexture1 = gLTexture0;
                    }
                    else {
                        gLTexture1 = filterChain0.execute(gLTexture0, this.$filterIntensity);
                        if(gLTexture1 == null) {
                            gLTexture1 = gLTexture0;
                        }
                    }
                    EffectFilter effectFilter0 = BitmapFilterEngine.this.getEffectFilter$filter_release();
                    Bitmap bitmap0 = null;
                    if(effectFilter0 == null) {
                        gLTexture2 = gLTexture1;
                    }
                    else {
                        gLTexture2 = BaseFilter.execute$default(effectFilter0, gLTexture1, 0.0f, 2, null);
                        if(gLTexture2 == null) {
                            gLTexture2 = gLTexture1;
                        }
                    }
                    BlurChain blurChain0 = BitmapFilterEngine.this.getBlurChain$filter_release();
                    if(blurChain0 == null) {
                        gLTexture3 = gLTexture2;
                    }
                    else {
                        gLTexture3 = blurChain0.execute(gLTexture2);
                        if(gLTexture3 == null) {
                            gLTexture3 = gLTexture2;
                        }
                    }
                    MosaicChain mosaicChain0 = BitmapFilterEngine.this.getMosaicChain$filter_release();
                    if(mosaicChain0 == null) {
                        gLTexture4 = gLTexture3;
                    }
                    else {
                        gLTexture4 = mosaicChain0.execute(gLTexture3);
                        if(gLTexture4 == null) {
                            gLTexture4 = gLTexture3;
                        }
                    }
                    MosaicChain mosaicChain1 = BitmapFilterEngine.this.getMosaicChain$filter_release();
                    if(mosaicChain1 == null) {
                    label_66:
                        BlurChain blurChain1 = BitmapFilterEngine.this.getBlurChain$filter_release();
                        object2 = blurChain1 == null ? null : blurChain1.capture();
                        if(object2 == null) {
                            EffectFilter effectFilter1 = BitmapFilterEngine.this.getEffectFilter$filter_release();
                            object2 = effectFilter1 == null ? null : effectFilter1.capture();
                            if(object2 == null) {
                                FilterChain filterChain1 = BitmapFilterEngine.this.getFilterChain$filter_release();
                                if(filterChain1 != null) {
                                    bitmap0 = filterChain1.capture();
                                }
                                object2 = bitmap0 == null ? this.$originalBitmap : bitmap0;
                            }
                        }
                    }
                    else {
                        object2 = mosaicChain1.capture();
                        if(object2 == null) {
                            goto label_66;
                        }
                    }
                    gLTexture0.delete();
                    if(!A.areEqual(gLTexture1, gLTexture0)) {
                        gLTexture1.delete();
                    }
                    if(!A.areEqual(gLTexture2, gLTexture1)) {
                        gLTexture2.delete();
                    }
                    if(!A.areEqual(gLTexture3, gLTexture2)) {
                        gLTexture3.delete();
                    }
                    if(!A.areEqual(gLTexture4, gLTexture3)) {
                        gLTexture4.delete();
                        return object2;
                    }
                    return object2;
                }
                catch(Exception exception0) {
                }
                Logger.INSTANCE.error("exception " + exception0 + " " + this.$filter + " " + this.$originalBitmap + " ");
                return this.$originalBitmap;
            }
        }, d0);
    }

    public static Object filterWithBitmapResult$default(BitmapFilterEngine bitmapFilterEngine0, Bitmap bitmap0, Filter filter0, float f, Effect effect0, List list0, Blur blur0, d d0, int v, Object object0) {
        Filter filter1 = (v & 2) == 0 ? filter0 : null;
        float f1 = (v & 4) == 0 ? f : 1.0f;
        Effect effect1 = (v & 8) == 0 ? effect0 : null;
        List list1 = (v & 16) == 0 ? list0 : null;
        return (v & 0x20) == 0 ? bitmapFilterEngine0.filterWithBitmapResult(bitmap0, filter1, f1, effect1, list1, blur0, d0) : bitmapFilterEngine0.filterWithBitmapResult(bitmap0, filter1, f1, effect1, list1, null, d0);
    }
}

