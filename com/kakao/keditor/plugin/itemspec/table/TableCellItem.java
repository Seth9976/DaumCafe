package com.kakao.keditor.plugin.itemspec.table;

import android.text.SpannableStringBuilder;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.attrs.Alignment.Left;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.AlignmentType.Text;
import com.kakao.keditor.plugin.attrs.item.Aligned;
import com.kakao.keditor.plugin.attrs.text.spans.KeImageSpan;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@KeditorItemType(type = "tableCell")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0007\u0010\u0005J\u0015\u0010\u000B\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b\u000E\u0010\u000FR.\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00110\u00108\u0014@\u0014X\u0094\u000E\u00A2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001A\u00020\u00188\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0019\u0010\u001A\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u001ER$\u0010\u001F\u001A\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001A\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b%\u0010 \u001A\u0004\b&\u0010\"\"\u0004\b\'\u0010$R\"\u0010(\u001A\u00020\r8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b(\u0010)\u001A\u0004\b*\u0010\u000F\"\u0004\b+\u0010,R$\u0010.\u001A\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b.\u0010/\u001A\u0004\b0\u00101\"\u0004\b2\u00103R$\u00104\u001A\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b4\u0010 \u001A\u0004\b5\u0010\"\"\u0004\b6\u0010$R$\u00107\u001A\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b7\u0010 \u001A\u0004\b8\u0010\"\"\u0004\b9\u0010$R(\u0010;\u001A\b\u0012\u0004\u0012\u00020\n0:8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b;\u0010<\u001A\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001A\u00020A8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bB\u0010C\u001A\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010I\u001A\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bI\u0010J\u001A\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001A\u00020O8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bP\u0010Q\u001A\u0004\bR\u0010S\"\u0004\bT\u0010U\u00A8\u0006V"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/table/TableCellItem;", "Lcom/kakao/keditor/KeditorItem;", "Lcom/kakao/keditor/plugin/attrs/item/Aligned;", "Ljava/io/Serializable;", "<init>", "()V", "Lkotlin/L;", "clearSelection", "", "index", "Lcom/kakao/keditor/plugin/itemspec/table/TableImage;", "removeTableImageAt", "(I)Lcom/kakao/keditor/plugin/itemspec/table/TableImage;", "", "toString", "()Ljava/lang/String;", "", "", "bypassStored", "Ljava/util/Map;", "getBypassStored", "()Ljava/util/Map;", "setBypassStored", "(Ljava/util/Map;)V", "Landroid/text/SpannableStringBuilder;", "text", "Landroid/text/SpannableStringBuilder;", "getText", "()Landroid/text/SpannableStringBuilder;", "setText", "(Landroid/text/SpannableStringBuilder;)V", "selectionStart", "Ljava/lang/Integer;", "getSelectionStart", "()Ljava/lang/Integer;", "setSelectionStart", "(Ljava/lang/Integer;)V", "selectionEnd", "getSelectionEnd", "setSelectionEnd", "height", "Ljava/lang/String;", "getHeight", "setHeight", "(Ljava/lang/String;)V", "", "widthPercent", "Ljava/lang/Double;", "getWidthPercent", "()Ljava/lang/Double;", "setWidthPercent", "(Ljava/lang/Double;)V", "colSpan", "getColSpan", "setColSpan", "rowSpan", "getRowSpan", "setRowSpan", "", "images", "Ljava/util/List;", "getImages", "()Ljava/util/List;", "setImages", "(Ljava/util/List;)V", "", "textDeletedFlag", "Z", "getTextDeletedFlag", "()Z", "setTextDeletedFlag", "(Z)V", "Lcom/kakao/keditor/plugin/attrs/text/spans/KeImageSpan;", "editingImageSpan", "Lcom/kakao/keditor/plugin/attrs/text/spans/KeImageSpan;", "getEditingImageSpan", "()Lcom/kakao/keditor/plugin/attrs/text/spans/KeImageSpan;", "setEditingImageSpan", "(Lcom/kakao/keditor/plugin/attrs/text/spans/KeImageSpan;)V", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "alignment", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "getAlignment", "()Lcom/kakao/keditor/plugin/attrs/Alignment;", "setAlignment", "(Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TableCellItem extends KeditorItem implements Aligned, Serializable {
    private Alignment alignment;
    private Map bypassStored;
    private Integer colSpan;
    private KeImageSpan editingImageSpan;
    private String height;
    private List images;
    private Integer rowSpan;
    private Integer selectionEnd;
    private Integer selectionStart;
    private SpannableStringBuilder text;
    private boolean textDeletedFlag;
    private Double widthPercent;

    public TableCellItem() {
        super();
        this.bypassStored = new LinkedHashMap();
        this.text = new SpannableStringBuilder("");
        this.height = "";
        this.images = new ArrayList();
        this.alignment = Left.INSTANCE;
    }

    public final void clearSelection() {
        this.selectionStart = null;
        this.selectionEnd = null;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Aligned
    public Alignment getAlignment() {
        return this.alignment;
    }

    @Override  // com.kakao.keditor.KeditorItem
    public Map getBypassStored() {
        return this.bypassStored;
    }

    public final Integer getColSpan() {
        return this.colSpan;
    }

    public final KeImageSpan getEditingImageSpan() {
        return this.editingImageSpan;
    }

    public final String getHeight() {
        return this.height;
    }

    public final List getImages() {
        return this.images;
    }

    public final Integer getRowSpan() {
        return this.rowSpan;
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

    public final boolean getTextDeletedFlag() {
        return this.textDeletedFlag;
    }

    public final Double getWidthPercent() {
        return this.widthPercent;
    }

    public final TableImage removeTableImageAt(int v) {
        return (TableImage)this.images.remove(v);
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Aligned
    public void setAlignment(Alignment alignment0) {
        A.checkNotNullParameter(alignment0, "<set-?>");
        this.alignment = alignment0;
    }

    @Override  // com.kakao.keditor.KeditorItem
    public void setBypassStored(Map map0) {
        A.checkNotNullParameter(map0, "<set-?>");
        this.bypassStored = map0;
    }

    public final void setColSpan(Integer integer0) {
        this.colSpan = integer0;
    }

    public final void setEditingImageSpan(KeImageSpan keImageSpan0) {
        this.editingImageSpan = keImageSpan0;
    }

    public final void setHeight(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.height = s;
    }

    public final void setImages(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.images = list0;
    }

    public final void setRowSpan(Integer integer0) {
        this.rowSpan = integer0;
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

    public final void setTextDeletedFlag(boolean z) {
        this.textDeletedFlag = z;
    }

    public final void setWidthPercent(Double double0) {
        this.widthPercent = double0;
    }

    @Override
    public String toString() {
        return "TableCellItem(text=" + this.text + ", selectionStart=" + this.selectionStart + ", selectionEnd=" + this.selectionEnd + ", height=" + this.height + ", width=" + this.widthPercent + ", colSpan=" + this.colSpan + ", rowSpan-" + this.rowSpan + ", alignment=" + this.getAlignment().toCdmValue(Text.INSTANCE) + ")";
    }
}

