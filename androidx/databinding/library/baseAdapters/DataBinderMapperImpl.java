package androidx.databinding.library.baseAdapters;

import R0.a;
import R0.b;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.W;
import androidx.databinding.g;
import androidx.databinding.h;
import java.util.ArrayList;
import java.util.List;

public class DataBinderMapperImpl extends g {
    public static final SparseIntArray a;

    static {
        DataBinderMapperImpl.a = new SparseIntArray(0);
    }

    public DataBinderMapperImpl() {
        super();
    }

    @Override  // androidx.databinding.g
    public List collectDependencies() {
        return new ArrayList(0);
    }

    @Override  // androidx.databinding.g
    public String convertBrIdToString(int v) {
        return (String)a.a.get(v);
    }

    @Override  // androidx.databinding.g
    public W getDataBinder(h h0, View view0, int v) {
        if(DataBinderMapperImpl.a.get(v) > 0 && view0.getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override  // androidx.databinding.g
    public W getDataBinder(h h0, View[] arr_view, int v) {
        if(arr_view != null && arr_view.length != 0 && DataBinderMapperImpl.a.get(v) > 0 && arr_view[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override  // androidx.databinding.g
    public int getLayoutId(String s) {
        if(s == null) {
            return 0;
        }
        Integer integer0 = (Integer)b.a.get(s);
        return integer0 == null ? 0 : ((int)integer0);
    }
}

