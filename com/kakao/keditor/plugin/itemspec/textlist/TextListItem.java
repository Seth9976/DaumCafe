package com.kakao.keditor.plugin.itemspec.textlist;

import android.text.SpannableStringBuilder;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.itemspec.paragraph.GrammarCheckTextItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@KeditorItemType(type = "list")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B\u0011\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000B\u0010\fR\"\u0010\u0003\u001A\u00020\u00028\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u0003\u0010\r\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0005R(\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001A\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u0017R*\u0010\u0019\u001A\u00020\n2\u0006\u0010\u0018\u001A\u00020\n8\u0006@FX\u0086\u000E¢\u0006\u0012\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u001ER\"\u0010 \u001A\u00020\u001F8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b \u0010!\u001A\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010&\u001A\u00020\u00028\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b&\u0010\r\u001A\u0004\b&\u0010\u000F\"\u0004\b\'\u0010\u0005R\"\u0010)\u001A\u00020(8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b)\u0010*\u001A\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010/\u001A\u00020\u001F8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b/\u0010!\u001A\u0004\b0\u0010#\"\u0004\b1\u0010%R\"\u00102\u001A\u00020\u001F8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b2\u0010!\u001A\u0004\b3\u0010#\"\u0004\b4\u0010%R\u0011\u00108\u001A\u0002058F¢\u0006\u0006\u001A\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItem;", "Lcom/kakao/keditor/plugin/itemspec/paragraph/GrammarCheckTextItem;", "", "hasPendingFocus", "<init>", "(Z)V", "Lkotlin/L;", "die", "()V", "", "", "parseGrammarCheckTexts", "()Ljava/util/List;", "Z", "getHasPendingFocus", "()Z", "setHasPendingFocus", "", "Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItemContent;", "items", "Ljava/util/List;", "getItems", "setItems", "(Ljava/util/List;)V", "value", "style", "Ljava/lang/String;", "getStyle", "()Ljava/lang/String;", "setStyle", "(Ljava/lang/String;)V", "", "focused", "I", "getFocused", "()I", "setFocused", "(I)V", "isDead", "setDead", "Landroid/text/SpannableStringBuilder;", "text", "Landroid/text/SpannableStringBuilder;", "getText", "()Landroid/text/SpannableStringBuilder;", "setText", "(Landroid/text/SpannableStringBuilder;)V", "selectionStart", "getSelectionStart", "setSelectionStart", "selectionEnd", "getSelectionEnd", "setSelectionEnd", "Lcom/kakao/keditor/plugin/itemspec/textlist/ListType;", "getListType", "()Lcom/kakao/keditor/plugin/itemspec/textlist/ListType;", "listType", "Companion", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TextListItem extends GrammarCheckTextItem {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItem$Companion;", "", "()V", "newInstance", "Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItem;", "hasFocus", "", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final TextListItem newInstance(boolean z) {
            TextListItem textListItem0 = new TextListItem(z);
            textListItem0.setFocused(0);
            textListItem0.getItems().add(new TextListItemContent(new SpannableStringBuilder(""), 0, 1));
            return textListItem0;
        }

        public static TextListItem newInstance$default(Companion textListItem$Companion0, boolean z, int v, Object object0) {
            if((v & 1) != 0) {
                z = false;
            }
            return textListItem$Companion0.newInstance(z);
        }
    }

    public static final Companion Companion;
    private int focused;
    private boolean hasPendingFocus;
    private boolean isDead;
    private List items;
    private int selectionEnd;
    private int selectionStart;
    private String style;
    private SpannableStringBuilder text;

    static {
        TextListItem.Companion = new Companion(null);
    }

    public TextListItem() {
        this(false, 1, null);
    }

    public TextListItem(boolean z) {
        super(z);
        this.hasPendingFocus = z;
        this.items = new ArrayList();
        this.style = ListType.DISC.getStyle();
        this.focused = -1;
        this.text = new SpannableStringBuilder("");
        this.selectionStart = -1;
        this.selectionEnd = -1;
    }

    public TextListItem(boolean z, int v, s s0) {
        if((v & 1) != 0) {
            z = false;
        }
        this(z);
    }

    public final void die() {
        this.isDead = true;
    }

    public final int getFocused() {
        return this.focused;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.GrammarCheckTextItem
    public boolean getHasPendingFocus() {
        return this.hasPendingFocus;
    }

    public final List getItems() {
        return this.items;
    }

    public final ListType getListType() {
        return ListType.Companion.getByName(this.style);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public int getSelectionEnd() {
        return this.selectionEnd;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public int getSelectionStart() {
        return this.selectionStart;
    }

    public final String getStyle() {
        return this.style;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public SpannableStringBuilder getText() {
        return this.text;
    }

    public final boolean isDead() {
        return this.isDead;
    }

    public static final TextListItem newInstance(boolean z) {
        return TextListItem.Companion.newInstance(z);
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.GrammarCheckTextItem
    public List parseGrammarCheckTexts() {
        Iterable iterable0 = this.items;
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            list0.add(((TextListItemContent)object0).getText().toString());
        }
        return list0;
    }

    public final void setDead(boolean z) {
        this.isDead = z;
    }

    public final void setFocused(int v) {
        this.focused = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.GrammarCheckTextItem
    public void setHasPendingFocus(boolean z) {
        this.hasPendingFocus = z;
    }

    public final void setItems(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.items = list0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public void setSelectionEnd(int v) {
        this.selectionEnd = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public void setSelectionStart(int v) {
        this.selectionStart = v;
    }

    public final void setStyle(String s) {
        A.checkNotNullParameter(s, "value");
        this.removeBypass("style");
        this.style = s;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public void setText(SpannableStringBuilder spannableStringBuilder0) {
        A.checkNotNullParameter(spannableStringBuilder0, "<set-?>");
        this.text = spannableStringBuilder0;
    }
}

