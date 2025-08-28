package com.kakao.keditor.plugin.itemspec.paragraph;

import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.plugin.attrs.Alignment.Left;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.item.Aligned;
import com.kakao.keditor.plugin.attrs.item.NoUpdateWhenGotFocus;
import com.kakao.keditor.plugin.attrs.text.ParagraphStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0011\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000B\u001A\u00020\u0004¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000E\u001A\u00020\b¢\u0006\u0004\b\u000E\u0010\nJ\r\u0010\u000F\u001A\u00020\b¢\u0006\u0004\b\u000F\u0010\nJ\r\u0010\u0010\u001A\u00020\b¢\u0006\u0004\b\u0010\u0010\nR\"\u0010\u0005\u001A\u00020\u00048\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001A\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u0007R*\u0010\u0016\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u00148\u0006@FX\u0086\u000E¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0018\u0010\u0019\"\u0004\b\u001A\u0010\u001BR$\u0010\u001D\u001A\u0004\u0018\u00010\u001C8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R*\u0010$\u001A\u00020#2\u0006\u0010\u0015\u001A\u00020#8\u0016@VX\u0096\u000E¢\u0006\u0012\n\u0004\b$\u0010%\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R\u001C\u0010/\u001A\u00020*8&@&X¦\u000E¢\u0006\f\u001A\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001C\u00105\u001A\u0002008&@&X¦\u000E¢\u0006\f\u001A\u0004\b1\u00102\"\u0004\b3\u00104R\u001C\u00108\u001A\u0002008&@&X¦\u000E¢\u0006\f\u001A\u0004\b6\u00102\"\u0004\b7\u00104¨\u00069"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/paragraph/TextItem;", "Lcom/kakao/keditor/KeditorItem;", "Lcom/kakao/keditor/plugin/attrs/item/Aligned;", "Lcom/kakao/keditor/plugin/attrs/item/NoUpdateWhenGotFocus;", "", "hasPendingFocus", "<init>", "(Z)V", "Lkotlin/L;", "clearSelection", "()V", "hasSelection", "()Z", "isEmpty", "consumeFocus", "keepFocus", "consumePendingStyle", "Z", "getHasPendingFocus", "setHasPendingFocus", "Lcom/kakao/keditor/plugin/attrs/text/ParagraphStyle;", "value", "paragraphStyle", "Lcom/kakao/keditor/plugin/attrs/text/ParagraphStyle;", "getParagraphStyle", "()Lcom/kakao/keditor/plugin/attrs/text/ParagraphStyle;", "setParagraphStyle", "(Lcom/kakao/keditor/plugin/attrs/text/ParagraphStyle;)V", "Landroid/text/style/CharacterStyle;", "pendingStyle", "Landroid/text/style/CharacterStyle;", "getPendingStyle", "()Landroid/text/style/CharacterStyle;", "setPendingStyle", "(Landroid/text/style/CharacterStyle;)V", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "alignment", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "getAlignment", "()Lcom/kakao/keditor/plugin/attrs/Alignment;", "setAlignment", "(Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "Landroid/text/SpannableStringBuilder;", "getText", "()Landroid/text/SpannableStringBuilder;", "setText", "(Landroid/text/SpannableStringBuilder;)V", "text", "", "getSelectionStart", "()I", "setSelectionStart", "(I)V", "selectionStart", "getSelectionEnd", "setSelectionEnd", "selectionEnd", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class TextItem extends KeditorItem implements Aligned, NoUpdateWhenGotFocus {
    private Alignment alignment;
    private boolean hasPendingFocus;
    private ParagraphStyle paragraphStyle;
    private CharacterStyle pendingStyle;

    public TextItem() {
        this(false, 1, null);
    }

    public TextItem(boolean z) {
        super();
        this.hasPendingFocus = z;
        this.paragraphStyle = ParagraphStyle.ParagraphStyle5;
        this.alignment = Left.INSTANCE;
    }

    public TextItem(boolean z, int v, s s0) {
        if((v & 1) != 0) {
            z = false;
        }
        this(z);
    }

    public final void clearSelection() {
        this.setSelectionStart(-1);
        this.setSelectionEnd(-1);
    }

    public final void consumeFocus() {
        this.setHasPendingFocus(false);
    }

    public final void consumePendingStyle() {
        this.pendingStyle = null;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Aligned
    public Alignment getAlignment() {
        return this.alignment;
    }

    public boolean getHasPendingFocus() {
        return this.hasPendingFocus;
    }

    public final ParagraphStyle getParagraphStyle() {
        return this.paragraphStyle;
    }

    public final CharacterStyle getPendingStyle() {
        return this.pendingStyle;
    }

    public abstract int getSelectionEnd();

    public abstract int getSelectionStart();

    public abstract SpannableStringBuilder getText();

    public final boolean hasSelection() {
        return this.getSelectionStart() != -1 && this.getSelectionEnd() != -1;
    }

    @Override  // com.kakao.keditor.KeditorItem
    public boolean isEmpty() {
        return this.getText().length() == 0;
    }

    public final void keepFocus() {
        this.setHasPendingFocus(true);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Aligned
    public void setAlignment(Alignment alignment0) {
        A.checkNotNullParameter(alignment0, "value");
        this.removeBypass("textAlign");
        this.alignment = alignment0;
    }

    public void setHasPendingFocus(boolean z) {
        this.hasPendingFocus = z;
    }

    public final void setParagraphStyle(ParagraphStyle paragraphStyle0) {
        A.checkNotNullParameter(paragraphStyle0, "value");
        this.removeBypass("size");
        this.paragraphStyle = paragraphStyle0;
    }

    public final void setPendingStyle(CharacterStyle characterStyle0) {
        this.pendingStyle = characterStyle0;
    }

    public abstract void setSelectionEnd(int arg1);

    public abstract void setSelectionStart(int arg1);

    public abstract void setText(SpannableStringBuilder arg1);
}

