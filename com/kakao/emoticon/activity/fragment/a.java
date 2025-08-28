package com.kakao.emoticon.activity.fragment;

import M7.e;
import com.kakao.emoticon.net.response.Emoticon;
import java.util.Comparator;

public final class a implements Comparator {
    public a() {
        super();
    }

    @Override
    public final int compare(Object object0, Object object1) {
        return e.compareValues(((Emoticon)object0).getServerOrderIndex(), ((Emoticon)object1).getServerOrderIndex());
    }
}

