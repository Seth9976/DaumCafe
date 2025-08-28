package androidx.compose.ui.text.font;

import U7.l;
import androidx.compose.runtime.a2;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.r;

public final class FontFamilyResolverImpl implements s {
    public static final int $stable = 8;
    public final a0 a;
    public final d0 b;
    public final TypefaceRequestCache c;
    public final FontListFontFamilyTypefaceAdapter d;
    public final Z e;
    public final l f;

    public FontFamilyResolverImpl(a0 a00, d0 d00, TypefaceRequestCache typefaceRequestCache0, FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter0, Z z0) {
        super();
        this.a = a00;
        this.b = d00;
        this.c = typefaceRequestCache0;
        this.d = fontListFontFamilyTypefaceAdapter0;
        this.e = z0;
        this.f = new l() {
            {
                FontFamilyResolverImpl.this = fontFamilyResolverImpl0;
                super(1);
            }

            public final Object invoke(m0 m00) {
                m0 m01 = m0.copy-e1PVR60$default(m00, null, null, 0, 0, null, 30, null);
                return FontFamilyResolverImpl.access$resolve(FontFamilyResolverImpl.this, m01).getValue();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((m0)object0));
            }
        };
    }

    public FontFamilyResolverImpl(a0 a00, d0 d00, TypefaceRequestCache typefaceRequestCache0, FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter0, Z z0, int v, kotlin.jvm.internal.s s0) {
        if((v & 2) != 0) {
            d00 = d0.Companion.getDefault$ui_text_release();
        }
        if((v & 4) != 0) {
            typefaceRequestCache0 = v.getGlobalTypefaceRequestCache();
        }
        if((v & 8) != 0) {
            fontListFontFamilyTypefaceAdapter0 = new FontListFontFamilyTypefaceAdapter(v.getGlobalAsyncTypefaceCache(), null, 2, null);
        }
        if((v & 16) != 0) {
            z0 = new Z();
        }
        this(a00, d00, typefaceRequestCache0, fontListFontFamilyTypefaceAdapter0, z0);
    }

    public static final a2 access$resolve(FontFamilyResolverImpl fontFamilyResolverImpl0, m0 m00) {
        fontFamilyResolverImpl0.getClass();
        FontFamilyResolverImpl.resolve.result.1 fontFamilyResolverImpl$resolve$result$10 = new FontFamilyResolverImpl.resolve.result.1(fontFamilyResolverImpl0, m00);
        return fontFamilyResolverImpl0.c.runCached(m00, fontFamilyResolverImpl$resolve$result$10);
    }

    public final a0 getPlatformFontLoader$ui_text_release() {
        return this.a;
    }

    @Override  // androidx.compose.ui.text.font.s
    public Object preload(t t0, d d0) {
        FontFamilyResolverImpl fontFamilyResolverImpl0;
        androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.1 fontFamilyResolverImpl$preload$10;
        if(d0 instanceof androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.1) {
            fontFamilyResolverImpl$preload$10 = (androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.1)d0;
            int v = fontFamilyResolverImpl$preload$10.label;
            if((v & 0x80000000) == 0) {
                fontFamilyResolverImpl$preload$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        FontFamilyResolverImpl.this = fontFamilyResolverImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FontFamilyResolverImpl.this.preload(null, this);
                    }
                };
            }
            else {
                fontFamilyResolverImpl$preload$10.label = v ^ 0x80000000;
            }
        }
        else {
            fontFamilyResolverImpl$preload$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    FontFamilyResolverImpl.this = fontFamilyResolverImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FontFamilyResolverImpl.this.preload(null, this);
                }
            };
        }
        Object object0 = fontFamilyResolverImpl$preload$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(fontFamilyResolverImpl$preload$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!(t0 instanceof z)) {
                    return L.INSTANCE;
                }
                fontFamilyResolverImpl$preload$10.L$0 = this;
                fontFamilyResolverImpl$preload$10.L$1 = t0;
                fontFamilyResolverImpl$preload$10.label = 1;
                if(this.d.preload(t0, this.a, fontFamilyResolverImpl$preload$10) == object1) {
                    return object1;
                }
                fontFamilyResolverImpl0 = this;
                break;
            }
            case 1: {
                t0 = (t)fontFamilyResolverImpl$preload$10.L$1;
                fontFamilyResolverImpl0 = (FontFamilyResolverImpl)fontFamilyResolverImpl$preload$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        List list0 = ((z)t0).getFonts();
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            q q0 = (q)list0.get(v2);
            T t1 = q0.getWeight();
            int v3 = q0.getStyle-_-LCdwA();
            int v4 = J.Companion.getAll-GVVA2EU();
            Object object2 = fontFamilyResolverImpl0.a.getCacheKey();
            arrayList0.add(new m0(fontFamilyResolverImpl0.b.interceptFontFamily(t0), fontFamilyResolverImpl0.b.interceptFontWeight(t1), fontFamilyResolverImpl0.b.interceptFontStyle-T2F_aPo(v3), v4, object2, null));
        }
        androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2 fontFamilyResolverImpl$preload$20 = new l() {
            {
                FontFamilyResolverImpl.this = fontFamilyResolverImpl0;
                super(1);
            }

            public final p0 invoke(m0 m00) {
                p0 p00 = FontFamilyResolverImpl.this.d.resolve(m00, FontFamilyResolverImpl.this.getPlatformFontLoader$ui_text_release(), androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.1.INSTANCE, FontFamilyResolverImpl.this.f);
                if(p00 == null) {
                    p00 = FontFamilyResolverImpl.this.e.resolve(m00, FontFamilyResolverImpl.this.getPlatformFontLoader$ui_text_release(), androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.2.INSTANCE, FontFamilyResolverImpl.this.f);
                    if(p00 == null) {
                        throw new IllegalStateException("Could not load font");
                    }
                }
                return p00;

                @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/font/o0;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/text/font/o0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.1 extends Lambda implements l {
                    public static final androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.1 INSTANCE;

                    static {
                        androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.1.INSTANCE = new androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.1();
                    }

                    public androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.1() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((o0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(o0 o00) {
                    }
                }


                @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/font/o0;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/text/font/o0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                final class androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.2 extends Lambda implements l {
                    public static final androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.2 INSTANCE;

                    static {
                        androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.2.INSTANCE = new androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.2();
                    }

                    public androidx.compose.ui.text.font.FontFamilyResolverImpl.preload.2.2() {
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((o0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(o0 o00) {
                    }
                }

            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((m0)object0));
            }
        };
        fontFamilyResolverImpl0.c.preWarmCache(arrayList0, fontFamilyResolverImpl$preload$20);
        return L.INSTANCE;
    }

    @Override  // androidx.compose.ui.text.font.s
    public a2 resolve-DPcqOEQ(t t0, T t1, int v, int v1) {
        Object object0 = this.a.getCacheKey();
        m0 m00 = new m0(this.b.interceptFontFamily(t0), this.b.interceptFontWeight(t1), this.b.interceptFontStyle-T2F_aPo(v), this.b.interceptFontSynthesis-Mscr08Y(v1), object0, null);
        FontFamilyResolverImpl.resolve.result.1 fontFamilyResolverImpl$resolve$result$10 = new FontFamilyResolverImpl.resolve.result.1(this, m00);
        return this.c.runCached(m00, fontFamilyResolverImpl$resolve$result$10);
    }
}

