package com.kakao.kandinsky.preview.ui;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.TextureView.SurfaceTextureListener;
import android.view.TextureView;
import android.view.ViewGroup.LayoutParams;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.D;
import androidx.compose.foundation.layout.E;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.K1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.w;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.designsystem.util.SizeExtensionKt;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.reflect.h;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u001A)\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001AH\u0010\u0013\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\t2\u001E\u0010\u000E\u001A\u001A\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\u000B2\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00060\u000FH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u0019²\u0006\u000E\u0010\u0015\u001A\u00020\u00148\n@\nX\u008A\u008E\u0002²\u0006\u000E\u0010\u0017\u001A\u00020\u00168\n@\nX\u008A\u008E\u0002²\u0006\f\u0010\u0018\u001A\u00020\u00148\nX\u008A\u0084\u0002"}, d2 = {"Landroidx/compose/ui/w;", "modifier", "Lcom/kakao/kandinsky/preview/ui/PreviewTextureLoader;", "textureLoader", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "Lkotlin/L;", "PreviewTextureView", "(Landroidx/compose/ui/w;Lcom/kakao/kandinsky/preview/ui/PreviewTextureLoader;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Landroidx/compose/runtime/o;II)V", "Lg0/A;", "textureSize", "Lkotlin/Function3;", "Landroid/graphics/SurfaceTexture;", "", "updateSurfaceInfo", "Lkotlin/Function0;", "removeSurfaceInfo", "TextureView-03bzQGs", "(JLU7/q;LU7/a;Landroidx/compose/runtime/o;I)V", "TextureView", "", "bitmapScale", "", "isTextureLoaded", "alpha", "preview_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class PreviewTextureViewKt {
    public static final void PreviewTextureView(w w0, PreviewTextureLoader previewTextureLoader0, KDPhoto kDPhoto0, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(previewTextureLoader0, "textureLoader");
        A.checkNotNullParameter(kDPhoto0, "photo");
        o o1 = ((s)o0).startRestartGroup(146468580);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changed(previewTextureLoader0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x380) == 0) {
            v2 |= (((s)o1).changed(kDPhoto0) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            long v3 = previewTextureLoader0.getBitmapSize-YbymL2g();
            ((s)o1).startReplaceGroup(-336041140);
            boolean z = ((s)o1).changed(kDPhoto0.getOriginalUri());
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = U0.mutableFloatStateOf(0.0f);
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            w w3 = SizeKt.fillMaxSize$default(w2, 0.0f, 1, null);
            ((s)o1).startReplaceGroup(-336040988);
            boolean z1 = ((s)o1).changed(((z0)object0));
            Object object1 = ((s)o1).rememberedValue();
            if(z1 || object1 == o.Companion.getEmpty()) {
                object1 = new l(((z0)object0)) {
                    final z0 $bitmapScale$delegate;

                    {
                        this.$bitmapScale$delegate = z00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((x0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(x0 x00) {
                        A.checkNotNullParameter(x00, "$this$graphicsLayer");
                        ((q1)x00).setTransformOrigin-__ExYCQ(K1.TransformOrigin(0.0f, 0.0f));
                        ((q1)x00).setScaleX(PreviewTextureViewKt.access$PreviewTextureView$lambda$1(this.$bitmapScale$delegate));
                        ((q1)x00).setScaleY(PreviewTextureViewKt.access$PreviewTextureView$lambda$1(this.$bitmapScale$delegate));
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceGroup();
            BoxWithConstraintsKt.BoxWithConstraints(w0.graphicsLayer(w3, ((l)object1)), null, false, b.rememberComposableLambda(0x75350DBA, true, new q(v3, ((z0)object0), kDPhoto0, previewTextureLoader0) {
                final z0 $bitmapScale$delegate;
                final long $bitmapSize;
                final KDPhoto $photo;
                final PreviewTextureLoader $textureLoader;

                {
                    this.$bitmapSize = v;
                    this.$bitmapScale$delegate = z00;
                    this.$photo = kDPhoto0;
                    this.$textureLoader = previewTextureLoader0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((D)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(D d0, o o0, int v) {
                    A.checkNotNullParameter(d0, "$this$BoxWithConstraints");
                    if((((v & 14) == 0 ? v | (((s)o0).changed(d0) ? 4 : 2) : v) & 91) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    s s0 = (s)o0;
                    e e0 = (e)s0.consume(CompositionLocalsKt.getLocalDensity());
                    Size size0 = new Size(e0.roundToPx-0680j_4(((E)d0).getMaxWidth-D9Ej5fM()), e0.roundToPx-0680j_4(((E)d0).getMaxHeight-D9Ej5fM()));
                    s0.startMovableGroup(0x888C012, g0.A.box-impl(this.$bitmapSize));
                    if(SizeExtensionKt.isNotEmpty-ozmzZPI(this.$bitmapSize)) {
                        long v1 = this.$bitmapSize;
                        s0.startReplaceGroup(0x888C0C0);
                        boolean z = s0.changed(this.$bitmapScale$delegate);
                        boolean z1 = s0.changed(this.$photo);
                        boolean z2 = s0.changed(this.$bitmapSize);
                        boolean z3 = s0.changed(this.$textureLoader);
                        KDPhoto kDPhoto0 = this.$photo;
                        long v2 = this.$bitmapSize;
                        PreviewTextureLoader previewTextureLoader0 = this.$textureLoader;
                        z0 z00 = this.$bitmapScale$delegate;
                        Object object0 = s0.rememberedValue();
                        if((z | z1 | z2 | z3) != 0 || object0 == o.Companion.getEmpty()) {
                            object0 = new q(v2, previewTextureLoader0, z00) {
                                final z0 $bitmapScale$delegate;
                                final long $bitmapSize;
                                final KDPhoto $photo;
                                final PreviewTextureLoader $textureLoader;

                                {
                                    this.$photo = kDPhoto0;
                                    this.$bitmapSize = v;
                                    this.$textureLoader = previewTextureLoader0;
                                    this.$bitmapScale$delegate = z00;
                                    super(3);
                                }

                                @Override  // U7.q
                                public Object invoke(Object object0, Object object1, Object object2) {
                                    this.invoke(((SurfaceTexture)object0), ((Number)object1).intValue(), ((Number)object2).intValue());
                                    return L.INSTANCE;
                                }

                                public final void invoke(SurfaceTexture surfaceTexture0, int v, int v1) {
                                    A.checkNotNullParameter(surfaceTexture0, "surface");
                                    PreviewTextureViewKt.access$PreviewTextureView$lambda$2(this.$bitmapScale$delegate, ((float)g0.A.getWidth-impl(this.$photo.getBitmapSize-YbymL2g())) / ((float)g0.A.getWidth-impl(this.$bitmapSize)));
                                    this.$textureLoader.updateSurfaceInfo(surfaceTexture0, v, v1);
                                }
                            };
                            s0.updateRememberedValue(object0);
                        }
                        s0.endReplaceGroup();
                        PreviewTextureLoader previewTextureLoader1 = this.$textureLoader;
                        s0.startReplaceGroup(143180266);
                        boolean z4 = s0.changed(previewTextureLoader1);
                        Object object1 = s0.rememberedValue();
                        if(z4 || object1 == o.Companion.getEmpty()) {
                            object1 = new a() {
                                {
                                    super(0, object0, PreviewTextureLoader.class, "removeSurfaceInfo", "removeSurfaceInfo()V", 0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    ((PreviewTextureLoader)this.receiver).removeSurfaceInfo();
                                }
                            };
                            s0.updateRememberedValue(object1);
                        }
                        s0.endReplaceGroup();
                        PreviewTextureViewKt.access$TextureView-03bzQGs(v1, ((q)object0), ((a)(((h)object1))), s0, 0);
                        KDPhoto kDPhoto1 = this.$photo;
                        s0.startReplaceGroup(143180356);
                        boolean z5 = s0.changed(this.$textureLoader);
                        boolean z6 = s0.changed(this.$photo);
                        PreviewTextureLoader previewTextureLoader2 = this.$textureLoader;
                        KDPhoto kDPhoto2 = this.$photo;
                        Object object2 = s0.rememberedValue();
                        if((z5 | z6) != 0 || object2 == o.Companion.getEmpty()) {
                            object2 = new p(kDPhoto2, null) {
                                final KDPhoto $photo;
                                final PreviewTextureLoader $textureLoader;
                                int label;

                                {
                                    this.$textureLoader = previewTextureLoader0;
                                    this.$photo = kDPhoto0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new com.kakao.kandinsky.preview.ui.PreviewTextureViewKt.PreviewTextureView.2.3.1(this.$textureLoader, this.$photo, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((com.kakao.kandinsky.preview.ui.PreviewTextureViewKt.PreviewTextureView.2.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    this.$textureLoader.updatePhoto(this.$photo);
                                    return L.INSTANCE;
                                }
                            };
                            s0.updateRememberedValue(object2);
                        }
                        s0.endReplaceGroup();
                        EffectsKt.LaunchedEffect(kDPhoto1, ((p)object2), s0, 0x40);
                    }
                    s0.endMovableGroup();
                    com.kakao.kandinsky.preview.ui.PreviewTextureViewKt.PreviewTextureView.2.4 previewTextureViewKt$PreviewTextureView$2$40 = new p(this.$photo, size0, null) {
                        final KDPhoto $photo;
                        final PreviewTextureLoader $textureLoader;
                        final Size $viewSize;
                        int label;

                        {
                            this.$textureLoader = previewTextureLoader0;
                            this.$photo = kDPhoto0;
                            this.$viewSize = size0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new com.kakao.kandinsky.preview.ui.PreviewTextureViewKt.PreviewTextureView.2.4(this.$textureLoader, this.$photo, this.$viewSize, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((com.kakao.kandinsky.preview.ui.PreviewTextureViewKt.PreviewTextureView.2.4)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            this.$textureLoader.loadPhotoBitmap(this.$photo, this.$viewSize);
                            return L.INSTANCE;
                        }
                    };
                    EffectsKt.LaunchedEffect(this.$photo.getOriginalUri(), previewTextureViewKt$PreviewTextureView$2$40, s0, 0x40);
                }
            }, ((s)o1), 54), ((s)o1), 0xC00, 6);
            L l0 = L.INSTANCE;
            ((s)o1).startReplaceGroup(0xEBF8701F);
            Object object2 = ((s)o1).rememberedValue();
            if((v2 & 0x70) == 0x20 || object2 == o.Companion.getEmpty()) {
                object2 = new l(previewTextureLoader0) {
                    final PreviewTextureLoader $textureLoader;

                    {
                        this.$textureLoader = previewTextureLoader0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        A.checkNotNullParameter(a00, "$this$DisposableEffect");
                        return new Y() {
                            final PreviewTextureLoader $textureLoader$inlined;

                            {
                                this.$textureLoader$inlined = previewTextureLoader0;
                                super();
                            }

                            @Override  // androidx.compose.runtime.Y
                            public void dispose() {
                                this.$textureLoader$inlined.deleteEngine();
                            }
                        };
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            ((s)o1).endReplaceGroup();
            EffectsKt.DisposableEffect(l0, ((l)object2), ((s)o1), 6);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, previewTextureLoader0, kDPhoto0, v, v1) {
                final int $$changed;
                final int $$default;
                final w $modifier;
                final KDPhoto $photo;
                final PreviewTextureLoader $textureLoader;

                {
                    this.$modifier = w0;
                    this.$textureLoader = previewTextureLoader0;
                    this.$photo = kDPhoto0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    PreviewTextureViewKt.PreviewTextureView(this.$modifier, this.$textureLoader, this.$photo, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    private static final float PreviewTextureView$lambda$1(z0 z00) {
        return z00.getFloatValue();
    }

    private static final void PreviewTextureView$lambda$2(z0 z00, float f) {
        z00.setFloatValue(f);
    }

    private static final void TextureView-03bzQGs(long v, q q0, a a0, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(-260401803);
        int v2 = (v1 & 14) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v1 & 0x70) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v1 & 0x380) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v2 & 731) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startReplaceGroup(0x9064AD44);
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            ((s)o1).endReplaceGroup();
            float f = PreviewTextureViewKt.TextureView_03bzQGs$lambda$6(((D0)object0)) ? 1.0f : 0.0f;
            int v3 = 0;
            E0 e00 = PreviewTextureViewKt.TextureView_03bzQGs$lambda$6(((D0)object0)) ? f.spring$default(0.0f, 0.0f, null, 7, null) : f.tween$default(0, 0, null, 6, null);
            a2 a20 = AnimateAsStateKt.animateFloatAsState(f, e00, 0.0f, "", null, ((s)o1), 0xC40, 20);
            ((s)o1).startReplaceGroup(0x9064AE47);
            if((v2 & 14) == 4) {
                v3 = 1;
            }
            Object object1 = ((s)o1).rememberedValue();
            if((((v2 & 0x70) == 0x20 ? 1 : 0) | ((v2 & 0x380) == 0x100 ? 1 : 0) | v3) != 0 || object1 == n0.getEmpty()) {
                object1 = new l(v, q0, ((D0)object0), a0) {
                    final D0 $isTextureLoaded$delegate;
                    final a $removeSurfaceInfo;
                    final long $textureSize;
                    final q $updateSurfaceInfo;

                    {
                        this.$textureSize = v;
                        this.$updateSurfaceInfo = q0;
                        this.$isTextureLoaded$delegate = d00;
                        this.$removeSurfaceInfo = a0;
                        super(1);
                    }

                    public final TextureView invoke(Context context0) {
                        A.checkNotNullParameter(context0, "it");
                        TextureView textureView0 = new TextureView(context0);
                        textureView0.setSurfaceTextureListener(new TextureView.SurfaceTextureListener(this.$isTextureLoaded$delegate, this.$removeSurfaceInfo) {
                            final D0 $isTextureLoaded$delegate;
                            final a $removeSurfaceInfo;
                            final q $updateSurfaceInfo;

                            {
                                this.$updateSurfaceInfo = q0;
                                this.$isTextureLoaded$delegate = d00;
                                this.$removeSurfaceInfo = a0;
                                super();
                            }

                            @Override  // android.view.TextureView$SurfaceTextureListener
                            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
                                A.checkNotNullParameter(surfaceTexture0, "surface");
                                PreviewTextureViewKt.access$TextureView_03bzQGs$lambda$7(this.$isTextureLoaded$delegate, false);
                                this.$updateSurfaceInfo.invoke(surfaceTexture0, v, v1);
                            }

                            @Override  // android.view.TextureView$SurfaceTextureListener
                            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
                                A.checkNotNullParameter(surfaceTexture0, "surface");
                                this.$removeSurfaceInfo.invoke();
                                return true;
                            }

                            @Override  // android.view.TextureView$SurfaceTextureListener
                            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
                                A.checkNotNullParameter(surfaceTexture0, "surface");
                            }

                            @Override  // android.view.TextureView$SurfaceTextureListener
                            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
                                A.checkNotNullParameter(surfaceTexture0, "surface");
                                PreviewTextureViewKt.access$TextureView_03bzQGs$lambda$7(this.$isTextureLoaded$delegate, true);
                            }
                        });
                        textureView0.setLayoutParams(new ViewGroup.LayoutParams(g0.A.getWidth-impl(this.$textureSize), g0.A.getHeight-impl(this.$textureSize)));
                        return textureView0;
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((Context)object0));
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ((s)o1).endReplaceGroup();
            AndroidView_androidKt.AndroidView(((l)object1), androidx.compose.ui.draw.a.alpha(SizeKt.wrapContentSize(w.Companion, g.Companion.getTopStart(), true), PreviewTextureViewKt.TextureView_03bzQGs$lambda$8(a20)), null, ((s)o1), 0, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, q0, a0, v1) {
                final int $$changed;
                final a $removeSurfaceInfo;
                final long $textureSize;
                final q $updateSurfaceInfo;

                {
                    this.$textureSize = v;
                    this.$updateSurfaceInfo = q0;
                    this.$removeSurfaceInfo = a0;
                    this.$$changed = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    PreviewTextureViewKt.access$TextureView-03bzQGs(this.$textureSize, this.$updateSurfaceInfo, this.$removeSurfaceInfo, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final boolean TextureView_03bzQGs$lambda$6(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    private static final void TextureView_03bzQGs$lambda$7(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    private static final float TextureView_03bzQGs$lambda$8(a2 a20) {
        return ((Number)a20.getValue()).floatValue();
    }

    public static final float access$PreviewTextureView$lambda$1(z0 z00) {
        return PreviewTextureViewKt.PreviewTextureView$lambda$1(z00);
    }

    public static final void access$PreviewTextureView$lambda$2(z0 z00, float f) {
        PreviewTextureViewKt.PreviewTextureView$lambda$2(z00, f);
    }

    public static final void access$TextureView-03bzQGs(long v, q q0, a a0, o o0, int v1) {
        PreviewTextureViewKt.TextureView-03bzQGs(v, q0, a0, o0, v1);
    }

    public static final void access$TextureView_03bzQGs$lambda$7(D0 d00, boolean z) {
        PreviewTextureViewKt.TextureView_03bzQGs$lambda$7(d00, z);
    }
}

