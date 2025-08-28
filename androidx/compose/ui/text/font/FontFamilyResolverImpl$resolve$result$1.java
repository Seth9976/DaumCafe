package androidx.compose.ui.text.font;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00012\u0012\u0010\u0003\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/text/font/p0;", "Lkotlin/L;", "onAsyncCompletion", "invoke", "(LU7/l;)Landroidx/compose/ui/text/font/p0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FontFamilyResolverImpl.resolve.result.1 extends Lambda implements l {
    final m0 $typefaceRequest;

    public FontFamilyResolverImpl.resolve.result.1(FontFamilyResolverImpl fontFamilyResolverImpl0, m0 m00) {
        FontFamilyResolverImpl.this = fontFamilyResolverImpl0;
        this.$typefaceRequest = m00;
        super(1);
    }

    public final p0 invoke(l l0) {
        FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter0 = FontFamilyResolverImpl.access$getFontListFontFamilyTypefaceAdapter$p(FontFamilyResolverImpl.this);
        a0 a00 = FontFamilyResolverImpl.this.getPlatformFontLoader$ui_text_release();
        l l1 = FontFamilyResolverImpl.access$getCreateDefaultTypeface$p(FontFamilyResolverImpl.this);
        p0 p00 = fontListFontFamilyTypefaceAdapter0.resolve(this.$typefaceRequest, a00, l0, l1);
        if(p00 == null) {
            Z z0 = FontFamilyResolverImpl.access$getPlatformFamilyTypefaceAdapter$p(FontFamilyResolverImpl.this);
            a0 a01 = FontFamilyResolverImpl.this.getPlatformFontLoader$ui_text_release();
            l l2 = FontFamilyResolverImpl.access$getCreateDefaultTypeface$p(FontFamilyResolverImpl.this);
            p00 = z0.resolve(this.$typefaceRequest, a01, l0, l2);
            if(p00 == null) {
                throw new IllegalStateException("Could not load font");
            }
        }
        return p00;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((l)object0));
    }
}

