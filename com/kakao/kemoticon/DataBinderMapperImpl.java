package com.kakao.kemoticon;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.W;
import androidx.databinding.g;
import androidx.databinding.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends g {
    static class InnerBrLookup {
        static final SparseArray sKeys;

        static {
            SparseArray sparseArray0 = new SparseArray(1);
            InnerBrLookup.sKeys = sparseArray0;
            sparseArray0.put(0, "_all");
        }

        private InnerBrLookup() {
            super();
        }
    }

    static class InnerLayoutIdLookup {
        static final HashMap sKeys;

        static {
            InnerLayoutIdLookup.sKeys = new HashMap(0);
        }

        private InnerLayoutIdLookup() {
            super();
        }
    }

    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;

    static {
        DataBinderMapperImpl.INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(0);
    }

    public DataBinderMapperImpl() {
        super();
    }

    @Override  // androidx.databinding.g
    public List collectDependencies() {
        List list0 = new ArrayList(1);
        ((ArrayList)list0).add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return list0;
    }

    @Override  // androidx.databinding.g
    public String convertBrIdToString(int v) {
        return (String)InnerBrLookup.sKeys.get(v);
    }

    @Override  // androidx.databinding.g
    public W getDataBinder(h h0, View view0, int v) {
        if(DataBinderMapperImpl.INTERNAL_LAYOUT_ID_LOOKUP.get(v) > 0 && view0.getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override  // androidx.databinding.g
    public W getDataBinder(h h0, View[] arr_view, int v) {
        if(arr_view != null && arr_view.length != 0 && DataBinderMapperImpl.INTERNAL_LAYOUT_ID_LOOKUP.get(v) > 0 && arr_view[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override  // androidx.databinding.g
    public int getLayoutId(String s) {
        if(s == null) {
            return 0;
        }
        Integer integer0 = (Integer)InnerLayoutIdLookup.sKeys.get(s);
        return integer0 == null ? 0 : ((int)integer0);
    }
}

