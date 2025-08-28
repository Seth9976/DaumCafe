package net.daum.android.cafe;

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
        List list0 = new ArrayList(3);
        ((ArrayList)list0).add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        ((ArrayList)list0).add(new com.kakao.keditor.DataBinderMapperImpl());
        ((ArrayList)list0).add(new com.kakao.keditor.plugin.DataBinderMapperImpl());
        return list0;
    }

    @Override  // androidx.databinding.g
    public String convertBrIdToString(int v) {
        return (String)l0.a.get(v);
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
        Integer integer0 = (Integer)m0.a.get(s);
        return integer0 == null ? 0 : ((int)integer0);
    }
}

