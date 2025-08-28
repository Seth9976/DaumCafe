package com.kakao.keditor.internal;

import androidx.recyclerview.widget.Q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u000B\n\u0002\u0010!\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\b\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000B\u001A\u00028\u00002\u0006\u0010\n\u001A\u00020\u0007H\u0086\u0004¢\u0006\u0004\b\u000B\u0010\fJ\u001A\u0010\r\u001A\u0004\u0018\u00018\u00002\u0006\u0010\n\u001A\u00020\u0007H\u0086\u0004¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000E\u001A\u00028\u0000¢\u0006\u0004\b\u000E\u0010\u000FJ\u0018\u0010\u0011\u001A\u00020\u00102\u0006\u0010\n\u001A\u00020\u0007H\u0086\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001E\u0010\u0016\u001A\u00020\u00152\f\u0010\u0014\u001A\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0086\u0004¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001B\u001A\u00020\u00072\b\b\u0002\u0010\u0018\u001A\u00020\u00072\u0012\u0010\u001A\u001A\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0019\"\u00028\u0000H\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u0017\u0010\u001D\u001A\u00020\u00152\u0006\u0010\u0018\u001A\u00020\u0007H\u0016¢\u0006\u0004\b\u001D\u0010\u001EJ\u0017\u0010\u001D\u001A\u00020\u00152\u0006\u0010\u001F\u001A\u00028\u0000H\u0016¢\u0006\u0004\b\u001D\u0010 J\u001F\u0010!\u001A\u00020\u00152\u0006\u0010\u0018\u001A\u00020\u00072\u0006\u0010\u001F\u001A\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001A\u00020\u00072\u0006\u0010\u001F\u001A\u00028\u0000¢\u0006\u0004\b#\u0010$R\u001A\u0010&\u001A\b\u0012\u0004\u0012\u00028\u00000%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\'R\u0017\u0010\u0014\u001A\b\u0012\u0004\u0012\u00028\u00000%8F¢\u0006\u0006\u001A\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/kakao/keditor/internal/BaseAdapter;", "T", "Landroidx/recyclerview/widget/z1;", "VH", "Landroidx/recyclerview/widget/Q0;", "<init>", "()V", "", "getItemCount", "()I", "index", "get", "(I)Ljava/lang/Object;", "getOrNull", "last", "()Ljava/lang/Object;", "", "isValidIndex", "(I)Z", "", "items", "Lkotlin/L;", "setItems", "(Ljava/util/List;)V", "position", "", "addItems", "add", "(I[Ljava/lang/Object;)I", "delete", "(I)V", "item", "(Ljava/lang/Object;)V", "setItem", "(ILjava/lang/Object;)V", "indexOf", "(Ljava/lang/Object;)I", "", "data", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class BaseAdapter extends Q0 {
    private final List data;

    public BaseAdapter() {
        super();
        this.data = new ArrayList();
    }

    public int add(int v, Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "addItems");
        Collection collection0 = b0.toList(arr_object);
        this.data.addAll(v, collection0);
        this.notifyItemRangeInserted(v, arr_object.length);
        return v;
    }

    public static int add$default(BaseAdapter baseAdapter0, int v, Object[] arr_object, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: add");
        }
        if((v1 & 1) != 0) {
            v = baseAdapter0.data.size() - 1;
        }
        return baseAdapter0.add(v, arr_object);
    }

    public void delete(int v) {
        this.data.remove(v);
        this.notifyItemRemoved(v);
    }

    public void delete(Object object0) {
        this.delete(this.data.indexOf(object0));
    }

    public final Object get(int v) {
        return this.getItems().get(v);
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.getItems().size();
    }

    public final List getItems() {
        return this.data;
    }

    public final Object getOrNull(int v) {
        return s0.getOrNull(this.getItems(), v);
    }

    // 去混淆评级： 低(20)
    public final int indexOf(Object object0) {
        return this.data.contains(object0) ? this.data.indexOf(object0) : -1;
    }

    public final boolean isValidIndex(int v) {
        return v >= 0 && v <= h0.getLastIndex(this.getItems());
    }

    public final Object last() {
        return this.getItems().get(h0.getLastIndex(this.getItems()));
    }

    public void setItem(int v, Object object0) {
        this.data.set(v, object0);
        this.notifyItemChanged(v);
    }

    public final void setItems(List list0) {
        A.checkNotNullParameter(list0, "items");
        this.data.clear();
        this.data.addAll(list0);
        this.notifyDataSetChanged();
    }
}

