package com.kakao.keditor.plugin.itemspec.menulistener;

import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.text.CharacterSize;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import com.kakao.keditor.plugin.attrs.text.FontStyle;
import com.kakao.keditor.plugin.attrs.text.ParagraphStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001A\u00020\u00022\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001A\u00020\u00022\u0006\u0010\u000B\u001A\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001A\u00020\u00022\u0006\u0010\u000F\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000F\u0010\u0013\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000F\u0010\u0014\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000F\u0010\u0015\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J!\u0010\u001A\u001A\u00020\u00022\b\u0010\u0017\u001A\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001A\u00020\u0018H\u0016¢\u0006\u0004\b\u001A\u0010\u001BJ\u0017\u0010\u001E\u001A\u00020\u00022\u0006\u0010\u001D\u001A\u00020\u001CH\u0016¢\u0006\u0004\b\u001E\u0010\u001FJ\u000F\u0010 \u001A\u00020\u0002H\u0016¢\u0006\u0004\b \u0010\u0004J\u000F\u0010!\u001A\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000F\u0010\"\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u0017\u0010%\u001A\u00020\u00022\u0006\u0010$\u001A\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001A\u00020\u00022\u0006\u0010\'\u001A\u00020#H\u0016¢\u0006\u0004\b(\u0010&J\u0017\u0010*\u001A\u00020\u00022\u0006\u0010)\u001A\u00020#H\u0016¢\u0006\u0004\b*\u0010&¨\u0006+"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/menulistener/TextMenuClickListener;", "", "Lkotlin/L;", "onBackMenuClicked", "()V", "onRemoveMenuClicked", "Lcom/kakao/keditor/plugin/attrs/text/ParagraphStyle;", "inputStyle", "onParagraphSizeClicked", "(Lcom/kakao/keditor/plugin/attrs/text/ParagraphStyle;)V", "Lcom/kakao/keditor/plugin/attrs/text/CharacterSize;", "charactorSize", "onTextSizeClicked", "(Lcom/kakao/keditor/plugin/attrs/text/CharacterSize;)V", "Lcom/kakao/keditor/plugin/attrs/text/FontStyle;", "fontStyle", "onFontStyleClicked", "(Lcom/kakao/keditor/plugin/attrs/text/FontStyle;)V", "onBoldClicked", "onItalicClicked", "onUnderlineClicked", "onStrikeClicked", "Lcom/kakao/keditor/plugin/attrs/text/ColorType;", "color", "", "target", "onColorPickerClicked", "(Lcom/kakao/keditor/plugin/attrs/text/ColorType;I)V", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "alignment", "onAlignmentClicked", "(Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "onLinkTextClicked", "onListClicked", "onBlockQuoteClicked", "", "blockQuoteType", "onBlockQuoteTypeClicked", "(Ljava/lang/String;)V", "listType", "onListTypeClicked", "styleName", "onTableStylePickerClicked", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface TextMenuClickListener {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void onAlignmentClicked(TextMenuClickListener textMenuClickListener0, Alignment alignment0) {
            A.checkNotNullParameter(alignment0, "alignment");
        }

        public static void onBackMenuClicked(TextMenuClickListener textMenuClickListener0) {
        }

        public static void onBlockQuoteClicked(TextMenuClickListener textMenuClickListener0) {
        }

        public static void onBlockQuoteTypeClicked(TextMenuClickListener textMenuClickListener0, String s) {
            A.checkNotNullParameter(s, "blockQuoteType");
        }

        public static void onBoldClicked(TextMenuClickListener textMenuClickListener0) {
        }

        public static void onColorPickerClicked(TextMenuClickListener textMenuClickListener0, ColorType colorType0, int v) {
        }

        public static void onFontStyleClicked(TextMenuClickListener textMenuClickListener0, FontStyle fontStyle0) {
            A.checkNotNullParameter(fontStyle0, "fontStyle");
        }

        public static void onItalicClicked(TextMenuClickListener textMenuClickListener0) {
        }

        public static void onLinkTextClicked(TextMenuClickListener textMenuClickListener0) {
        }

        public static void onListClicked(TextMenuClickListener textMenuClickListener0) {
        }

        public static void onListTypeClicked(TextMenuClickListener textMenuClickListener0, String s) {
            A.checkNotNullParameter(s, "listType");
        }

        public static void onParagraphSizeClicked(TextMenuClickListener textMenuClickListener0, ParagraphStyle paragraphStyle0) {
            A.checkNotNullParameter(paragraphStyle0, "inputStyle");
        }

        public static void onRemoveMenuClicked(TextMenuClickListener textMenuClickListener0) {
        }

        public static void onStrikeClicked(TextMenuClickListener textMenuClickListener0) {
        }

        public static void onTableStylePickerClicked(TextMenuClickListener textMenuClickListener0, String s) {
            A.checkNotNullParameter(s, "styleName");
        }

        public static void onTextSizeClicked(TextMenuClickListener textMenuClickListener0, CharacterSize characterSize0) {
            A.checkNotNullParameter(characterSize0, "charactorSize");
        }

        public static void onUnderlineClicked(TextMenuClickListener textMenuClickListener0) {
        }
    }

    void onAlignmentClicked(Alignment arg1);

    void onBackMenuClicked();

    void onBlockQuoteClicked();

    void onBlockQuoteTypeClicked(String arg1);

    void onBoldClicked();

    void onColorPickerClicked(ColorType arg1, int arg2);

    void onFontStyleClicked(FontStyle arg1);

    void onItalicClicked();

    void onLinkTextClicked();

    void onListClicked();

    void onListTypeClicked(String arg1);

    void onParagraphSizeClicked(ParagraphStyle arg1);

    void onRemoveMenuClicked();

    void onStrikeClicked();

    void onTableStylePickerClicked(String arg1);

    void onTextSizeClicked(CharacterSize arg1);

    void onUnderlineClicked();
}

