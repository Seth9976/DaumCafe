package com.kakao.keditor.plugin.itemspec.blockquote;

import android.graphics.Rect;
import android.view.View;
import android.widget.EditText;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.plugin.R.dimen;
import com.kakao.keditor.plugin.R.drawable;
import com.kakao.keditor.plugin.attrs.text.FontStyle;
import com.kakao.keditor.plugin.itemspec.EnumList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u001F2\u00020\u0001:\u0004\u001F !\"B3\b\u0004\u0012\b\b\u0001\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0002\u0012\u0006\u0010\t\u001A\u00020\u0002¢\u0006\u0004\b\n\u0010\u000BJ\r\u0010\r\u001A\u00020\f¢\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0011\u001A\u00020\u00102\b\u0010\u000F\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0011\u0010\u0012J\u001F\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u0014\u001A\u00020\u00132\b\u0010\u0016\u001A\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001AR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001B\u001A\u0004\b\u001C\u0010\u001DR\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001ER\u0014\u0010\b\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001AR\u0014\u0010\t\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001A\u0082\u0001\u0003#$%¨\u0006&"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType;", "", "", "backgroundDrawable", "Lcom/kakao/keditor/plugin/attrs/text/FontStyle;", "defaultFontStyle", "Landroid/graphics/Rect;", "padding", "quoteGravity", "quoteVisible", "<init>", "(ILcom/kakao/keditor/plugin/attrs/text/FontStyle;Landroid/graphics/Rect;II)V", "", "name", "()Ljava/lang/String;", "style", "", "equals", "(Ljava/lang/String;)Z", "Landroid/widget/EditText;", "editText", "Landroid/view/View;", "quoteIcon", "Lkotlin/L;", "applyQuoteType", "(Landroid/widget/EditText;Landroid/view/View;)V", "I", "Lcom/kakao/keditor/plugin/attrs/text/FontStyle;", "getDefaultFontStyle", "()Lcom/kakao/keditor/plugin/attrs/text/FontStyle;", "Landroid/graphics/Rect;", "Companion", "Style1", "Style2", "Style3", "Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType$Style1;", "Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType$Style2;", "Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType$Style3;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class BlockQuoteType {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¨\u0006\u0006"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType$Companion;", "Lcom/kakao/keditor/plugin/itemspec/EnumList;", "()V", "typeSet", "", "", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion implements EnumList {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // com.kakao.keditor.plugin.itemspec.EnumList
        public Set typeSet() {
            return T0.setOf(new String[]{Style1.INSTANCE.name(), Style2.INSTANCE.name(), Style3.INSTANCE.name()});
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType$Style1;", "Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType;", "()V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Style1 extends BlockQuoteType {
        public static final Style1 INSTANCE;

        static {
            Style1.INSTANCE = new Style1();
        }

        private Style1() {
            Rect rect0 = new Rect(0, 0, 0, 0);
            super(0, FontStyle.BON_MYUNGJO, rect0, 17, 0, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType$Style2;", "Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType;", "()V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Style2 extends BlockQuoteType {
        public static final Style2 INSTANCE;

        static {
            Style2.INSTANCE = new Style2();
        }

        private Style2() {
            int v = drawable.ke_ic_quote_img_2;
            Rect rect0 = new Rect(Keditor.INSTANCE.getContext().getResources().getDimensionPixelOffset(dimen.ke_block_quote_type_style2_padding_left), Keditor.INSTANCE.getContext().getResources().getDimensionPixelOffset(dimen.ke_block_quote_type_style2_padding_top), Keditor.INSTANCE.getContext().getResources().getDimensionPixelOffset(dimen.ke_block_quote_type_style2_padding_right), Keditor.INSTANCE.getContext().getResources().getDimensionPixelOffset(dimen.ke_block_quote_type_style2_padding_bottom));
            super(v, FontStyle.BON_GOTHIC_L, rect0, 0, 8, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType$Style3;", "Lcom/kakao/keditor/plugin/itemspec/blockquote/BlockQuoteType;", "()V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Style3 extends BlockQuoteType {
        public static final Style3 INSTANCE;

        static {
            Style3.INSTANCE = new Style3();
        }

        private Style3() {
            int v = drawable.ke_ic_quote_img_3;
            Rect rect0 = new Rect(Keditor.INSTANCE.getContext().getResources().getDimensionPixelOffset(dimen.ke_block_quote_type_style3_padding_left), Keditor.INSTANCE.getContext().getResources().getDimensionPixelOffset(dimen.ke_block_quote_type_style3_padding_top), Keditor.INSTANCE.getContext().getResources().getDimensionPixelOffset(dimen.ke_block_quote_type_style3_padding_right), Keditor.INSTANCE.getContext().getResources().getDimensionPixelOffset(dimen.ke_block_quote_type_style3_padding_bottom));
            super(v, FontStyle.BON_GOTHIC_L, rect0, 0, 8, null);
        }
    }

    public static final Companion Companion;
    private final int backgroundDrawable;
    private final FontStyle defaultFontStyle;
    private final Rect padding;
    private final int quoteGravity;
    private final int quoteVisible;

    static {
        BlockQuoteType.Companion = new Companion(null);
    }

    private BlockQuoteType(int v, FontStyle fontStyle0, Rect rect0, int v1, int v2) {
        super();
        this.backgroundDrawable = v;
        this.defaultFontStyle = fontStyle0;
        this.padding = rect0;
        this.quoteGravity = v1;
        this.quoteVisible = v2;
    }

    public BlockQuoteType(int v, FontStyle fontStyle0, Rect rect0, int v1, int v2, s s0) {
        this(v, fontStyle0, rect0, v1, v2);
    }

    public final void applyQuoteType(EditText editText0, View view0) {
        A.checkNotNullParameter(editText0, "editText");
        editText0.setBackgroundResource(this.backgroundDrawable);
        editText0.setPadding(this.padding.left, this.padding.top, this.padding.right, this.padding.bottom);
        editText0.setGravity(this.quoteGravity);
        if(view0 != null) {
            view0.setVisibility(this.quoteVisible);
        }
    }

    public final boolean equals(String s) {
        return A.areEqual(this.name(), s);
    }

    public final FontStyle getDefaultFontStyle() {
        return this.defaultFontStyle;
    }

    public final String name() {
        String s = this.getClass().getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        String s1 = s.toLowerCase();
        A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
        return s1;
    }
}

