package com.kakao.keditor.plugin.itemspec.paragraph;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import com.kakao.common.widget.ContentDescriptionKt;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.event.common.AddItem;
import com.kakao.keditor.event.common.RefreshPosition;
import com.kakao.keditor.plugin.KeditorPlugin;
import com.kakao.keditor.plugin.KeditorPluginKt;
import com.kakao.keditor.standard.EditTextStandardKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\'\u0010\u0003\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001A\u0019\u0010\u0006\u001A\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001A\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001A/\u0010\r\u001A\b\u0012\u0004\u0012\u00020\t0\b*\u00020\u00002\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\r\u0010\u000E\u001AU\u0010\u0017\u001A\u00020\u0012\"\b\b\u0000\u0010\u000F*\u00020\t*\u00020\u00002\n\u0010\u0011\u001A\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0015\u001A\u00020\u00142\u0012\u0010\n\u001A\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0016\"\u00028\u00002\b\b\u0002\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\u0017\u0010\u0018\u001A)\u0010\u001A\u001A\u00020\u0019\"\b\b\u0000\u0010\u000F*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0013\u001A\u00020\u0012¢\u0006\u0004\b\u001A\u0010\u001B¨\u0006\u001C"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/paragraph/ParagraphItem;", "Lkotlin/Triple;", "Landroid/text/SpannableStringBuilder;", "splitText", "(Lcom/kakao/keditor/plugin/itemspec/paragraph/ParagraphItem;)Lkotlin/Triple;", "requested", "merge", "(Lcom/kakao/keditor/plugin/itemspec/paragraph/ParagraphItem;Lcom/kakao/keditor/plugin/itemspec/paragraph/ParagraphItem;)Lcom/kakao/keditor/plugin/itemspec/paragraph/ParagraphItem;", "", "Lcom/kakao/keditor/KeditorItem;", "items", "", "focusOnNextParagraph", "itemListAfterSplit", "(Lcom/kakao/keditor/plugin/itemspec/paragraph/ParagraphItem;Ljava/util/List;Z)Ljava/util/List;", "T", "Lcom/kakao/keditor/plugin/KeditorPlugin;", "plugin", "", "position", "Lcom/kakao/keditor/event/EventFlow;", "flow", "", "insert", "(Lcom/kakao/keditor/plugin/itemspec/paragraph/ParagraphItem;Lcom/kakao/keditor/plugin/KeditorPlugin;ILcom/kakao/keditor/event/EventFlow;[Lcom/kakao/keditor/KeditorItem;Z)I", "Lkotlin/L;", "insertEmptyParagraphItem", "(Lcom/kakao/keditor/plugin/KeditorPlugin;I)V", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ParagraphItemKt {
    public static final int insert(ParagraphItem paragraphItem0, KeditorPlugin keditorPlugin0, int v, EventFlow eventFlow0, KeditorItem[] arr_keditorItem, boolean z) {
        A.checkNotNullParameter(paragraphItem0, "<this>");
        A.checkNotNullParameter(keditorPlugin0, "plugin");
        A.checkNotNullParameter(eventFlow0, "flow");
        A.checkNotNullParameter(arr_keditorItem, "items");
        SpannableStringBuilder spannableStringBuilder0 = null;
        CharSequence charSequence0 = !paragraphItem0.hasSelection() || paragraphItem0.getSelectionStart() >= paragraphItem0.getText().length() ? null : paragraphItem0.getText().subSequence(paragraphItem0.getSelectionStart(), paragraphItem0.getText().length());
        if(charSequence0 != null) {
            CharSequence charSequence1 = paragraphItem0.getText().subSequence(0, paragraphItem0.getSelectionStart());
            A.checkNotNull(charSequence1, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
            paragraphItem0.setText(((SpannableStringBuilder)charSequence1));
        }
        eventFlow0.post(new RefreshPosition(v));
        int v1 = v + 1;
        for(int v2 = 0; v2 < arr_keditorItem.length; ++v2) {
            KeditorItem keditorItem0 = arr_keditorItem[v2];
            eventFlow0.post(new AddItem(v1, keditorItem0, true));
            Integer integer0 = KeditorPluginKt.indexOf(keditorPlugin0, keditorItem0);
            if(integer0 != null) {
                v1 = (int)integer0;
            }
            ++v1;
        }
        Integer integer1 = v1;
        if(charSequence0 instanceof SpannableStringBuilder) {
            spannableStringBuilder0 = (SpannableStringBuilder)charSequence0;
        }
        eventFlow0.post(new AddItem(integer1, new ParagraphItem((spannableStringBuilder0 == null ? new SpannableStringBuilder("") : spannableStringBuilder0), !ContentDescriptionKt.isAccessibilityEnabled(Keditor.INSTANCE.getContext()) && z, false, 4, null), false, 4, null));
        return v1;
    }

    public static int insert$default(ParagraphItem paragraphItem0, KeditorPlugin keditorPlugin0, int v, EventFlow eventFlow0, KeditorItem[] arr_keditorItem, boolean z, int v1, Object object0) {
        if((v1 & 16) != 0) {
            z = true;
        }
        return ParagraphItemKt.insert(paragraphItem0, keditorPlugin0, v, eventFlow0, arr_keditorItem, z);
    }

    public static final void insertEmptyParagraphItem(KeditorPlugin keditorPlugin0, int v) {
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        keditorPlugin0.getFlow().post(new AddItem(v, new ParagraphItem(new SpannableStringBuilder(""), true, false, 4, null), false, 4, null));
    }

    public static final List itemListAfterSplit(ParagraphItem paragraphItem0, List list0, boolean z) {
        A.checkNotNullParameter(paragraphItem0, "<this>");
        A.checkNotNullParameter(list0, "items");
        List list1 = new ArrayList();
        SpannableStringBuilder spannableStringBuilder0 = null;
        CharSequence charSequence0 = !paragraphItem0.hasSelection() || paragraphItem0.getSelectionStart() >= paragraphItem0.getText().length() ? null : paragraphItem0.getText().subSequence(paragraphItem0.getSelectionStart(), paragraphItem0.getText().length());
        boolean z1 = false;
        if(charSequence0 != null) {
            CharSequence charSequence1 = paragraphItem0.getText().subSequence(0, paragraphItem0.getSelectionStart());
            A.checkNotNull(charSequence1, "null cannot be cast to non-null type android.text.SpannableStringBuilder");
            paragraphItem0.setText(((SpannableStringBuilder)charSequence1));
        }
        list1.add(paragraphItem0);
        list1.addAll(list0);
        if(charSequence0 != null || !(s0.last(list0) instanceof ParagraphItem)) {
            if(charSequence0 instanceof SpannableStringBuilder) {
                spannableStringBuilder0 = (SpannableStringBuilder)charSequence0;
            }
            SpannableStringBuilder spannableStringBuilder1 = spannableStringBuilder0 == null ? new SpannableStringBuilder("") : spannableStringBuilder0;
            if(!ContentDescriptionKt.isAccessibilityEnabled(Keditor.INSTANCE.getContext()) && z) {
                z1 = true;
            }
            list1.add(new ParagraphItem(spannableStringBuilder1, z1, false, 4, null));
        }
        return list1;
    }

    public static List itemListAfterSplit$default(ParagraphItem paragraphItem0, List list0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        return ParagraphItemKt.itemListAfterSplit(paragraphItem0, list0, z);
    }

    public static final ParagraphItem merge(ParagraphItem paragraphItem0, ParagraphItem paragraphItem1) {
        A.checkNotNullParameter(paragraphItem0, "<this>");
        A.checkNotNullParameter(paragraphItem1, "requested");
        paragraphItem0.setDisableOnTextChanged(true);
        CharSequence charSequence0 = paragraphItem1.getText().subSequence(0, paragraphItem1.getText().length());
        A.checkNotNullExpressionValue(charSequence0, "subSequence(...)");
        if(paragraphItem0.getText().length() > 0) {
            EditTextStandardKt.appendWithoutExpandingSpans(paragraphItem0.getText(), "\n");
        }
        paragraphItem0.getText().append(charSequence0);
        paragraphItem0.setDisableOnTextChanged(false);
        return paragraphItem0;
    }

    public static final Triple splitText(ParagraphItem paragraphItem0) {
        SpannableStringBuilder spannableStringBuilder1;
        A.checkNotNullParameter(paragraphItem0, "<this>");
        int v = paragraphItem0.getSelectionStart();
        int v1 = paragraphItem0.getSelectionEnd();
        if(v > v1) {
            int v2 = v1;
            v1 = v;
            v = v2;
        }
        if(v > 0 && v < paragraphItem0.getText().length() && paragraphItem0.getText().charAt(v) == 10 && v == v1) {
            --v;
        }
        int v3 = T.lastIndexOf(paragraphItem0.getText(), '\n', v, true);
        int v4 = T.indexOf(paragraphItem0.getText(), '\n', v1, true);
        if(v3 == -1) {
            v3 = 0;
        }
        if(v4 == -1) {
            v4 = paragraphItem0.getText().length();
        }
        SpannableStringBuilder spannableStringBuilder0 = null;
        if(v3 != 0 || 0 < paragraphItem0.getText().length() && paragraphItem0.getText().charAt(0) == 10) {
            CharSequence charSequence0 = paragraphItem0.getText().subSequence(0, v3);
            A.checkNotNull(charSequence0, "null cannot be cast to non-null type android.text.Spannable");
            spannableStringBuilder1 = new SpannableStringBuilder(((Spannable)charSequence0));
            ++v3;
            if(v4 < v3) {
                v4 = v3;
            }
        }
        else {
            spannableStringBuilder1 = null;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(paragraphItem0.getText(), v3, v4);
        if(v4 < paragraphItem0.getText().length()) {
            CharSequence charSequence1 = paragraphItem0.getText().subSequence(v4 + 1, paragraphItem0.getText().length());
            A.checkNotNull(charSequence1, "null cannot be cast to non-null type android.text.Spannable");
            spannableStringBuilder0 = new SpannableStringBuilder(((Spannable)charSequence1));
        }
        return new Triple(spannableStringBuilder1, spannableStringBuilder2, spannableStringBuilder0);
    }
}

