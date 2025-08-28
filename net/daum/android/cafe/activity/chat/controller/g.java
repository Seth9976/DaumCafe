package net.daum.android.cafe.activity.chat.controller;

import J9.a;
import J9.b;
import N9.f;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStub;
import android.widget.AbsListView.LayoutParams;
import android.widget.ListView;
import java.util.List;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.util.z0;

public final class g implements a {
    public final f a;
    public final ChatRoomActivity b;
    public final Object c;
    public View d;
    public final ListView e;
    public final b f;
    public final Handler g;

    public g(ChatRoomActivity chatRoomActivity0) {
        super();
        this.c = new Object();
        this.g = new Handler(Looper.getMainLooper());
        this.b = chatRoomActivity0;
        f f0 = chatRoomActivity0.getChatRoomManager();
        this.a = f0;
        ListView listView0 = (ListView)chatRoomActivity0.findViewById(T0.activity_chat_room_list);
        this.e = listView0;
        View view0 = new View(chatRoomActivity0);
        view0.setLayoutParams(new AbsListView.LayoutParams(-1, z0.dp2px(14)));
        listView0.addHeaderView(view0);
        this.c(2);
        b b0 = new b(chatRoomActivity0, f0.getChatInfo());
        this.f = b0;
        b0.setOnChatLoadListener(this);
        listView0.setOnScrollListener(new c(this));
        listView0.setOnTouchListener(new d(chatRoomActivity0));
        listView0.setAdapter(b0);
    }

    public final void a() {
        ListView listView0 = this.e;
        if(listView0 == null) {
            return;
        }
        int v = listView0.getCount();
        if(v > 0) {
            listView0.setSelection(v - 1);
        }
        this.c(2);
        if(this.d != null && this.d.getVisibility() == 0) {
            this.b(false);
        }
    }

    public void arriveNewMessage() {
        if(this.e == null || this.e.getLastVisiblePosition() < this.e.getCount() - 1) {
            if(z0.isUIThread()) {
                this.d();
            }
            else {
                e e0 = new e(this);
                this.g.post(e0);
            }
        }
        this.a.loadNextChatMsgList(true);
    }

    public final void b(boolean z) {
        View view0 = this.d;
        if(view0 == null) {
            return;
        }
        if(z) {
            view0.setVisibility(0);
            return;
        }
        view0.setVisibility(8);
    }

    public final void c(int v) {
        ListView listView0 = this.e;
        if(listView0 == null) {
            return;
        }
        if(listView0.getTranscriptMode() != v) {
            listView0.setTranscriptMode(v);
        }
    }

    public final void d() {
        if(this.d == null) {
            View view0 = ((ViewStub)this.b.findViewById(T0.activity_chat_room_new_message_arrived)).inflate();
            this.d = view0;
            view0.setOnClickListener(new net.daum.android.cafe.activity.chat.controller.f(this));
        }
        this.b(true);
    }

    @Override  // J9.a
    public void onNextChatLoad() {
        this.a.loadNextChatMsgList(false);
    }

    @Override  // J9.a
    public void onPrevChatLoad() {
        this.a.loadPrevChatMsgList();
    }

    public void updateChatInfo(ChatInfo chatInfo0) {
        this.f.updateChatInfo(chatInfo0);
    }

    public void updateChatMessageList(List list0) {
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            long v = this.a.updateTargetLastReadMsgid(list0);
            int v1 = list0.size() - this.f.getCount();
            if(v1 > 0) {
                this.f.updateChatMsgList(list0);
            }
            else {
                ListView listView0 = this.e;
                if(listView0 != null) {
                    listView0.invalidateViews();
                }
            }
            if(!this.a.isInitialLoading()) {
                if(this.a.isRecentLoading()) {
                    this.a();
                }
                else if(this.a.isPreviousLoading()) {
                    ListView listView2 = this.e;
                    if(listView2 != null) {
                        if(v1 < 0) {
                            v1 = 0;
                        }
                        int v2 = this.f.getCount();
                        int v3 = listView2.getFirstVisiblePosition();
                        listView2.setSelection(Math.min(v2 - 1, listView2.getHeaderViewsCount() + (v3 + v1)));
                        this.c(0);
                    }
                }
            }
            else if(this.a.hasBookMark()) {
                ListView listView1 = this.e;
                if(listView1 != null) {
                    listView1.setSelectionFromTop(this.f.getBookMarkIndex(), z0.getScreenHeight() / 4);
                    this.c(0);
                }
            }
            else {
                this.a();
            }
            this.a.resetMessageLoadingType();
            this.a.readLastMsg(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

