package com.kakao.keditor.plugin.itemspec.table;

import android.text.SpannableStringBuilder;
import androidx.compose.ui.contentcapture.a;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.attrs.Alignment.Center;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.AlignmentType.Others;
import com.kakao.keditor.plugin.attrs.item.Aligned;
import com.kakao.keditor.plugin.attrs.item.HasExtraUploadable;
import com.kakao.keditor.plugin.attrs.item.NoUpdateWhenAlignmentChanged;
import com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider;
import com.kakao.keditor.plugin.itemspec.paragraph.TextItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

@KeditorItemType(type = "table")
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0007\u00A2\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\t0\u000EH\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001A\u0004\u0018\u00010\tH\u0016\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0015\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001A\u00020\u0016\u00A2\u0006\u0004\b\u0019\u0010\bJ\u000F\u0010\u001A\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\u001A\u0010\u0014R.\u0010\u001D\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001C0\u001B8\u0014@\u0014X\u0094\u000E\u00A2\u0006\u0012\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R(\u0010%\u001A\b\u0012\u0004\u0012\u00020$0#8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b%\u0010&\u001A\u0004\b\'\u0010\u0010\"\u0004\b(\u0010)R*\u0010,\u001A\u00020*2\u0006\u0010+\u001A\u00020*8\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b,\u0010-\u001A\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00102\u001A\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b2\u00103\u001A\u0004\b4\u0010\u0014\"\u0004\b5\u0010\u0018R\"\u00107\u001A\u0002068\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b7\u00108\u001A\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001A\u00020=8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\b>\u0010?\u001A\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010D\u001A\u00020=8\u0016@\u0016X\u0096\u000E\u00A2\u0006\u0012\n\u0004\bD\u0010?\u001A\u0004\bE\u0010A\"\u0004\bF\u0010CR*\u0010H\u001A\u00020G2\u0006\u0010+\u001A\u00020G8\u0016@VX\u0096\u000E\u00A2\u0006\u0012\n\u0004\bH\u0010I\u001A\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010O\u001A\u00020N8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bO\u0010P\u001A\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001A\u0010W\u001A\b\u0012\u0004\u0012\u00020U0#8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bV\u0010\u0010R\u001A\u0010Y\u001A\b\u0012\u0004\u0012\u00020U0#8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\bX\u0010\u0010R\u0011\u0010[\u001A\u00020=8F\u00A2\u0006\u0006\u001A\u0004\bZ\u0010AR\u0011\u0010]\u001A\u00020=8F\u00A2\u0006\u0006\u001A\u0004\b\\\u0010A\u00A8\u0006^"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/table/TableItem;", "Lcom/kakao/keditor/plugin/itemspec/paragraph/TextItem;", "Ljava/io/Serializable;", "Lcom/kakao/keditor/plugin/attrs/item/Aligned;", "Lcom/kakao/keditor/plugin/attrs/item/HasExtraUploadable;", "Lcom/kakao/keditor/plugin/attrs/item/NoUpdateWhenAlignmentChanged;", "Lcom/kakao/keditor/plugin/attrs/item/RepresentativeImageProvider;", "<init>", "()V", "", "representativeImageSrc", "", "hasImage", "(Ljava/lang/String;)Z", "", "getImageSrcList", "()Ljava/util/List;", "containsRepresentativeImage", "()Z", "getRepresentativeImage", "()Ljava/lang/String;", "representativeImage", "Lkotlin/L;", "setRepresentativeImage", "(Ljava/lang/String;)V", "clearRepresentationImage", "toString", "", "", "bypassStored", "Ljava/util/Map;", "getBypassStored", "()Ljava/util/Map;", "setBypassStored", "(Ljava/util/Map;)V", "", "Lcom/kakao/keditor/plugin/itemspec/table/TableRowItem;", "rows", "Ljava/util/List;", "getRows", "setRows", "(Ljava/util/List;)V", "Lcom/kakao/keditor/plugin/itemspec/table/TableStyle;", "value", "style", "Lcom/kakao/keditor/plugin/itemspec/table/TableStyle;", "getStyle", "()Lcom/kakao/keditor/plugin/itemspec/table/TableStyle;", "setStyle", "(Lcom/kakao/keditor/plugin/itemspec/table/TableStyle;)V", "widthPercent", "Ljava/lang/String;", "getWidthPercent", "setWidthPercent", "Landroid/text/SpannableStringBuilder;", "text", "Landroid/text/SpannableStringBuilder;", "getText", "()Landroid/text/SpannableStringBuilder;", "setText", "(Landroid/text/SpannableStringBuilder;)V", "", "selectionStart", "I", "getSelectionStart", "()I", "setSelectionStart", "(I)V", "selectionEnd", "getSelectionEnd", "setSelectionEnd", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "alignment", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "getAlignment", "()Lcom/kakao/keditor/plugin/attrs/Alignment;", "setAlignment", "(Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "Lcom/kakao/keditor/plugin/itemspec/table/TablePosition;", "focusedCellPosition", "Lcom/kakao/keditor/plugin/itemspec/table/TablePosition;", "getFocusedCellPosition", "()Lcom/kakao/keditor/plugin/itemspec/table/TablePosition;", "setFocusedCellPosition", "(Lcom/kakao/keditor/plugin/itemspec/table/TablePosition;)V", "Lcom/kakao/keditor/plugin/itemspec/table/TableImage;", "getTableImages", "tableImages", "getUploadables", "uploadables", "getRepresentativeImageIndex", "representativeImageIndex", "getColumnCount", "columnCount", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TableItem extends TextItem implements Aligned, HasExtraUploadable, NoUpdateWhenAlignmentChanged, RepresentativeImageProvider, Serializable {
    private Alignment alignment;
    private Map bypassStored;
    private TablePosition focusedCellPosition;
    private List rows;
    private int selectionEnd;
    private int selectionStart;
    private TableStyle style;
    private SpannableStringBuilder text;
    private String widthPercent;

    public TableItem() {
        super(false, 1, null);
        this.bypassStored = new LinkedHashMap();
        this.rows = new ArrayList();
        this.style = TableStyle.STYLE0;
        this.text = new SpannableStringBuilder("");
        this.alignment = Center.INSTANCE;
        this.focusedCellPosition = new TablePosition(-1, -1);
    }

    public final void clearRepresentationImage() {
        for(Object object0: this.getTableImages()) {
            ((TableImage)object0).setRepresent(false);
        }
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public boolean containsRepresentativeImage() {
        Iterable iterable0 = this.getTableImages();
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(((TableImage)object0).isRepresent()) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem, com.kakao.keditor.plugin.attrs.item.Aligned
    public Alignment getAlignment() {
        return this.alignment;
    }

    @Override  // com.kakao.keditor.KeditorItem
    public Map getBypassStored() {
        return this.bypassStored;
    }

    public final int getColumnCount() {
        int v = 0;
        if(this.rows != null && !this.rows.isEmpty()) {
            for(Object object0: ((TableRowItem)this.rows.get(0)).getCells()) {
                Integer integer0 = ((TableCellItem)object0).getColSpan();
                v += (integer0 == null ? 1 : ((int)integer0));
            }
        }
        return v;
    }

    public final TablePosition getFocusedCellPosition() {
        return this.focusedCellPosition;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public List getImageSrcList() {
        Iterable iterable0 = this.getTableImages();
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            list0.add(((TableImage)object0).getSrc());
        }
        return list0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public String getRepresentativeImage() {
        for(Object object0: this.getTableImages()) {
            if(((TableImage)object0).isRepresent()) {
                return ((TableImage)object0) == null ? null : ((TableImage)object0).getSrc();
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public final int getRepresentativeImageIndex() {
        List list0 = this.getTableImages();
        for(Object object0: list0) {
            if(((TableImage)object0).isRepresent()) {
                return s0.indexOf(list0, object0);
            }
            if(false) {
                break;
            }
        }
        return s0.indexOf(list0, null);
    }

    public final List getRows() {
        return this.rows;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public int getSelectionEnd() {
        return this.selectionEnd;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public int getSelectionStart() {
        return this.selectionStart;
    }

    public final TableStyle getStyle() {
        return this.style;
    }

    private final List getTableImages() {
        List list0 = new ArrayList();
        for(Object object0: this.rows) {
            for(Object object1: ((TableRowItem)object0).getCells()) {
                list0.addAll(((TableCellItem)object1).getImages());
            }
        }
        return list0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public SpannableStringBuilder getText() {
        return this.text;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.HasExtraUploadable
    public List getUploadables() {
        return this.getTableImages();
    }

    public final String getWidthPercent() {
        return this.widthPercent;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public boolean hasImage(String s) {
        A.checkNotNullParameter(s, "representativeImageSrc");
        Iterable iterable0 = this.getTableImages();
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(A.areEqual(((TableImage)object0).getSrc(), s)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem, com.kakao.keditor.plugin.attrs.item.Aligned
    public void setAlignment(Alignment alignment0) {
        A.checkNotNullParameter(alignment0, "value");
        this.removeBypass("align");
        this.alignment = alignment0;
    }

    @Override  // com.kakao.keditor.KeditorItem
    public void setBypassStored(Map map0) {
        A.checkNotNullParameter(map0, "<set-?>");
        this.bypassStored = map0;
    }

    public final void setFocusedCellPosition(TablePosition tablePosition0) {
        A.checkNotNullParameter(tablePosition0, "<set-?>");
        this.focusedCellPosition = tablePosition0;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.RepresentativeImageProvider
    public void setRepresentativeImage(String s) {
        Object object0 = null;
        A.checkNotNullParameter(s, "representativeImage");
        for(Object object1: this.getTableImages()) {
            if(A.areEqual(((TableImage)object1).getSrc(), s)) {
                object0 = object1;
                break;
            }
        }
        if(((TableImage)object0) != null) {
            ((TableImage)object0).setRepresent(true);
        }
    }

    public final void setRows(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.rows = list0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public void setSelectionEnd(int v) {
        this.selectionEnd = v;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public void setSelectionStart(int v) {
        this.selectionStart = v;
    }

    public final void setStyle(TableStyle tableStyle0) {
        A.checkNotNullParameter(tableStyle0, "value");
        this.removeBypass("style");
        this.style = tableStyle0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.paragraph.TextItem
    public void setText(SpannableStringBuilder spannableStringBuilder0) {
        A.checkNotNullParameter(spannableStringBuilder0, "<set-?>");
        this.text = spannableStringBuilder0;
    }

    public final void setWidthPercent(String s) {
        this.widthPercent = s;
    }

    @Override
    public String toString() {
        String s = this.getAlignment().toCdmValue(Others.INSTANCE);
        String s1 = this.widthPercent;
        List list0 = this.rows;
        StringBuilder stringBuilder0 = a.w("TableItem(alignment=", s, ", styleName=", this.style.getStyleName(), ", width=");
        stringBuilder0.append(s1);
        stringBuilder0.append(", rows=");
        stringBuilder0.append(list0);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

