package com.kakao.emoticon.controller;

import V6.u;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001A\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0005"}, d2 = {"com/kakao/emoticon/controller/EmoticonSectionViewController$initializeViews$1$1$1", "Landroidx/recyclerview/widget/LinearLayoutManager;", "canScrollHorizontally", "", "kakaoemoticon-sdk-lib_release", "com/kakao/emoticon/controller/EmoticonSectionViewController$$special$$inlined$also$lambda$1"}, k = 1, mv = {1, 4, 0})
public final class EmoticonSectionViewController.initializeViews..inlined.apply.lambda.1 extends LinearLayoutManager {
    public final u a;

    public EmoticonSectionViewController.initializeViews..inlined.apply.lambda.1(u u0, Context context0) {
        this.a = u0;
        super(context0, 0, false);
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public boolean canScrollHorizontally() {
        return !this.a.isContentViewTouch();
    }
}

