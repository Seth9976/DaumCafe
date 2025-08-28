package net.daum.android.cafe.external.editor;

import U7.p;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Size;
import coil.ImageLoaders;
import coil.RealImageLoader;
import coil.i;
import coil.request.ImageRequest.Builder;
import coil.request.l;
import coil.request.w;
import com.kakao.kandinsky.delegate.BitmapLoader;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

public final class CoilBitmapLoader implements BitmapLoader {
    public static final int $stable;

    public CoilBitmapLoader() {
        super();
    }

    @Override  // com.kakao.kandinsky.delegate.BitmapLoader
    public Object getBitmap(Context context0, Object object0, Size size0, d d0) {
        return j.withContext(j0.getIO(), new p(object0, size0, null) {
            final Context $context;
            final Object $imageData;
            final Size $requireSize;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$context = context0;
                this.$imageData = object0;
                this.$requireSize = size0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.external.editor.CoilBitmapLoader.getBitmap.2(this.$context, this.$imageData, this.$requireSize, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.external.editor.CoilBitmapLoader.getBitmap.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = ImageLoaders.create(this.$context);
                        ImageRequest.Builder imageRequest$Builder0 = new ImageRequest.Builder(this.$context);
                        Size size0 = this.$requireSize;
                        imageRequest$Builder0.data(this.$imageData);
                        imageRequest$Builder0.allowHardware(false);
                        if(size0 == null) {
                            imageRequest$Builder0.size(coil.size.j.ORIGINAL);
                        }
                        else {
                            imageRequest$Builder0.size(size0.getWidth(), size0.getHeight());
                        }
                        l l0 = imageRequest$Builder0.build();
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        object0 = ((RealImageLoader)i0).execute(l0, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        l l1 = (l)this.L$1;
                        i i1 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                w w0 = object0 instanceof w ? ((w)object0) : null;
                Drawable drawable0 = w0 == null ? null : w0.getDrawable();
                BitmapDrawable bitmapDrawable0 = drawable0 instanceof BitmapDrawable ? ((BitmapDrawable)drawable0) : null;
                return bitmapDrawable0 != null ? bitmapDrawable0.getBitmap() : null;
            }
        }, d0);
    }
}

