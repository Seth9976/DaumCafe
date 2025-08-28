package com.kakao.keditor.plugin.itemspec.textlist;

import android.text.SpannableStringBuilder;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.plugin.KeditorItemType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@KeditorItemType(type = "listItem")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010\f\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000E\u001A\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000E\u0010\u000FJ\u0012\u0010\u0010\u001A\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000FJ2\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001A\u0010\u001B\u001A\u00020\u001A2\b\u0010\u0019\u001A\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001B\u0010\u001CR\"\u0010\u0003\u001A\u00020\u00028\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0003\u0010\u001D\u001A\u0004\b\u001E\u0010\r\"\u0004\b\u001F\u0010 R$\u0010\u0005\u001A\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001A\u0004\b\"\u0010\u000F\"\u0004\b#\u0010$R$\u0010\u0006\u001A\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001A\u0004\b%\u0010\u000F\"\u0004\b&\u0010$¨\u0006\'"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItemContent;", "Lcom/kakao/keditor/KeditorItem;", "Landroid/text/SpannableStringBuilder;", "text", "", "selectionStart", "selectionEnd", "<init>", "(Landroid/text/SpannableStringBuilder;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Lkotlin/L;", "clearSelection", "()V", "component1", "()Landroid/text/SpannableStringBuilder;", "component2", "()Ljava/lang/Integer;", "component3", "copy", "(Landroid/text/SpannableStringBuilder;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/kakao/keditor/plugin/itemspec/textlist/TextListItemContent;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/text/SpannableStringBuilder;", "getText", "setText", "(Landroid/text/SpannableStringBuilder;)V", "Ljava/lang/Integer;", "getSelectionStart", "setSelectionStart", "(Ljava/lang/Integer;)V", "getSelectionEnd", "setSelectionEnd", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TextListItemContent extends KeditorItem {
    private Integer selectionEnd;
    private Integer selectionStart;
    private SpannableStringBuilder text;

    public TextListItemContent() {
        this(null, null, null, 7, null);
    }

    public TextListItemContent(SpannableStringBuilder spannableStringBuilder0, Integer integer0, Integer integer1) {
        A.checkNotNullParameter(spannableStringBuilder0, "text");
        super();
        this.text = spannableStringBuilder0;
        this.selectionStart = integer0;
        this.selectionEnd = integer1;
    }

    public TextListItemContent(SpannableStringBuilder spannableStringBuilder0, Integer integer0, Integer integer1, int v, s s0) {
        if((v & 1) != 0) {
            spannableStringBuilder0 = new SpannableStringBuilder("");
        }
        if((v & 2) != 0) {
            integer0 = null;
        }
        if((v & 4) != 0) {
            integer1 = null;
        }
        this(spannableStringBuilder0, integer0, integer1);
    }

    public final void clearSelection() {
        this.selectionStart = null;
        this.selectionEnd = null;
    }

    public final SpannableStringBuilder component1() {
        return this.text;
    }

    public final Integer component2() {
        return this.selectionStart;
    }

    public final Integer component3() {
        return this.selectionEnd;
    }

    public final TextListItemContent copy(SpannableStringBuilder spannableStringBuilder0, Integer integer0, Integer integer1) {
        A.checkNotNullParameter(spannableStringBuilder0, "text");
        return new TextListItemContent(spannableStringBuilder0, integer0, integer1);
    }

    public static TextListItemContent copy$default(TextListItemContent textListItemContent0, SpannableStringBuilder spannableStringBuilder0, Integer integer0, Integer integer1, int v, Object object0) {
        if((v & 1) != 0) {
            spannableStringBuilder0 = textListItemContent0.text;
        }
        if((v & 2) != 0) {
            integer0 = textListItemContent0.selectionStart;
        }
        if((v & 4) != 0) {
            integer1 = textListItemContent0.selectionEnd;
        }
        return textListItemContent0.copy(spannableStringBuilder0, integer0, integer1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TextListItemContent)) {
            return false;
        }
        if(!A.areEqual(this.text, ((TextListItemContent)object0).text)) {
            return false;
        }
        return A.areEqual(this.selectionStart, ((TextListItemContent)object0).selectionStart) ? A.areEqual(this.selectionEnd, ((TextListItemContent)object0).selectionEnd) : false;
    }

    public final Integer getSelectionEnd() {
        return this.selectionEnd;
    }

    public final Integer getSelectionStart() {
        return this.selectionStart;
    }

    public final SpannableStringBuilder getText() {
        return this.text;
    }

    @Override
    public int hashCode() {
        int v = this.text.hashCode();
        int v1 = 0;
        int v2 = this.selectionStart == null ? 0 : this.selectionStart.hashCode();
        Integer integer0 = this.selectionEnd;
        if(integer0 != null) {
            v1 = integer0.hashCode();
        }
        return (v * 0x1F + v2) * 0x1F + v1;
    }

    public final void setSelectionEnd(Integer integer0) {
        this.selectionEnd = integer0;
    }

    public final void setSelectionStart(Integer integer0) {
        this.selectionStart = integer0;
    }

    public final void setText(SpannableStringBuilder spannableStringBuilder0) {
        A.checkNotNullParameter(spannableStringBuilder0, "<set-?>");
        this.text = spannableStringBuilder0;
    }

    @Override
    public String toString() {
        return "TextListItemContent(text=" + this.text + ", selectionStart=" + this.selectionStart + ", selectionEnd=" + this.selectionEnd + ")";
    }
}

