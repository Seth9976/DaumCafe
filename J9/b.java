package J9;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.fragment.app.O;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.activity.chat.controller.g;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.model.chat.ChatMessageType;
import net.daum.android.cafe.model.chat.Message;

public final class b extends BaseAdapter {
    public final O b;
    public ChatInfo c;
    public List d;
    public a e;

    public b(O o0, ChatInfo chatInfo0) {
        super();
        this.d = new ArrayList(0);
        this.b = o0;
        this.c = chatInfo0;
    }

    public int getBookMarkIndex() {
        int v = this.d.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((Message)this.d.get(v1)).isBookMark()) {
                return v1;
            }
        }
        return -1;
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        return this.d.size();
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
        return this.getItem(v);
    }

    public Message getItem(int v) {
        return (Message)this.d.get(v);
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return (long)v;
    }

    @Override  // android.widget.BaseAdapter
    public int getItemViewType(int v) {
        ChatMessageType chatMessageType0 = this.getItem(v).getChatMessageType();
        return chatMessageType0 == null ? -1 : chatMessageType0.ordinal();
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
        if(v == 5) {
            a a0 = this.e;
            if(a0 != null) {
                ((g)a0).onPrevChatLoad();
            }
        }
        else if(v == this.getCount() - 5) {
            a a1 = this.e;
            if(a1 != null) {
                ((g)a1).onNextChatLoad();
            }
        }
        if(this.c == null) {
            return new View(this.b);
        }
        Message message0 = this.getItem(v);
        P9.g g0 = K9.b.getChatListViewItem(this.c, message0);
        return g0 == null ? new View(this.b) : g0.getItemView(this.b, view0, viewGroup0);
    }

    @Override  // android.widget.BaseAdapter
    public int getViewTypeCount() {
        return ChatMessageType.values().length;
    }

    @Override  // android.widget.BaseAdapter
    public boolean hasStableIds() {
        return true;
    }

    public void setOnChatLoadListener(a a0) {
        this.e = a0;
    }

    public void updateChatInfo(ChatInfo chatInfo0) {
        this.c = chatInfo0;
        if(!this.d.isEmpty()) {
            this.notifyDataSetChanged();
        }
    }

    public void updateChatMsgList(List list0) {
        this.d = list0;
        this.notifyDataSetChanged();
    }
}

