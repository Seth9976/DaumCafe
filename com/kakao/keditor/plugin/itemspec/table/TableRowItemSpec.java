package com.kakao.keditor.plugin.itemspec.table;

import android.content.Context;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.cdm.CDM.Item;
import com.kakao.keditor.exception.NotMatchedModelException;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.itemspec.ChildItemSpec;
import com.kakao.keditor.plugin.itemspec.ItemValidatorKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.S0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.t;

@KeditorItemType(type = "tableRow")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\t\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\u0002H\u0014J,\u0010\f\u001A\u00020\u00022\u0006\u0010\r\u001A\u00020\u000E2\u0006\u0010\u000B\u001A\u00020\n2\u0012\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0014R\u001A\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/table/TableRowItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/ChildItemSpec;", "Lcom/kakao/keditor/plugin/itemspec/table/TableRowItem;", "()V", "childValidators", "", "Lcom/kakao/keditor/plugin/itemspec/ItemValidator;", "getChildValidators", "()Ljava/util/Set;", "toCdmItem", "Lcom/kakao/keditor/cdm/CDM$Item;", "item", "toKeditorItem", "context", "Landroid/content/Context;", "attr", "", "", "", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TableRowItemSpec extends ChildItemSpec {
    public static final TableRowItemSpec INSTANCE;
    private static final Set childValidators;

    static {
        TableRowItemSpec.INSTANCE = new TableRowItemSpec();
        TableRowItemSpec.childValidators = S0.setOf(TableCellItemSpec.INSTANCE);
    }

    private TableRowItemSpec() {
        super();
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ItemSpec
    public Set getChildValidators() {
        return TableRowItemSpec.childValidators;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public Item toCdmItem(KeditorItem keditorItem0) {
        return this.toCdmItem(((TableRowItem)keditorItem0));
    }

    public Item toCdmItem(TableRowItem tableRowItem0) {
        A.checkNotNullParameter(tableRowItem0, "item");
        Item cDM$Item0 = new Item("tableRow", G0.mutableMapOf(new Pair[]{t.to("height", tableRowItem0.getHeight())}), null, 4, null);
        Iterable iterable0 = tableRowItem0.getCells();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(TableCellItemSpec.INSTANCE.convertToCdmItem(((TableCellItem)object0)));
        }
        cDM$Item0.setChildren(s0.toMutableList(arrayList0));
        return cDM$Item0;
    }

    @Override  // com.kakao.keditor.plugin.itemspec.ModelConverter
    public KeditorItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        return this.toKeditorItem(context0, cDM$Item0, map0);
    }

    public TableRowItem toKeditorItem(Context context0, Item cDM$Item0, Map map0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cDM$Item0, "item");
        A.checkNotNullParameter(map0, "attr");
        TableRowItem tableRowItem0 = new TableRowItem();
        Object object0 = ItemValidatorKt.pop$default(map0, "height", false, 2, null);
        if(object0 != null) {
            tableRowItem0.setHeight(object0.toString());
        }
        List list0 = cDM$Item0.getChildren();
        if(list0 != null) {
            for(Object object1: list0) {
                KeditorItem keditorItem0 = TableCellItemSpec.INSTANCE.convertToKeditorItem(context0, ((Item)object1));
                TableCellItem tableCellItem0 = keditorItem0 instanceof TableCellItem ? ((TableCellItem)keditorItem0) : null;
                if(tableCellItem0 == null) {
                    throw new NotMatchedModelException();
                }
                tableRowItem0.getCells().add(tableCellItem0);
            }
        }
        return tableRowItem0;
    }
}

