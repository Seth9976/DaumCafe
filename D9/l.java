package D9;

import Ib.V1;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.openchat.list.OpenChatListAdapter.Type;
import net.daum.android.cafe.model.openchat.list.OpenChatRoom;
import net.daum.android.cafe.widget.list.DefaultMoreListFooter;
import v7.j;

public final class l extends Q0 {
    public View.OnClickListener b;
    public View.OnLongClickListener c;
    public boolean d;
    public final ArrayList e;
    public long f;

    public l() {
        super();
        this.d = true;
        this.e = new ArrayList();
        this.f = 0L;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.e.size() + 1;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        return this.e.size() == v ? OpenChatListAdapter.Type.MoreLoading.ordinal() : OpenChatListAdapter.Type.ChatRoom.ordinal();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        if(z10 instanceof k) {
            ArrayList arrayList0 = this.e;
            long v1 = ((OpenChatRoom)arrayList0.get(v)).getLinkId();
            long v2 = this.f;
            boolean z = v1 == v2;
            if(z) {
                j.timer(500L, TimeUnit.MILLISECONDS).subscribe(new f(this, v2));
            }
            ((k)z10).bind(((OpenChatRoom)arrayList0.get(v)), this.b, this.c, z);
            return;
        }
        if(z10 instanceof h) {
            ((h)z10).bind(this.d);
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        if(g.a[OpenChatListAdapter.Type.getType(v).ordinal()] != 1) {
            DefaultMoreListFooter defaultMoreListFooter0 = (DefaultMoreListFooter)LayoutInflater.from(viewGroup0.getContext()).inflate(V0.default_list_footer, viewGroup0, false);
            defaultMoreListFooter0.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new h(defaultMoreListFooter0);
        }
        return new k(V1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false));
    }

    public void setCreatedRoomLinkId(long v) {
        this.f = v;
    }

    public void setData(ArrayList arrayList0) {
        this.e.clear();
        this.e.addAll(arrayList0);
        this.notifyDataSetChanged();
    }

    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
        this.b = view$OnClickListener0;
    }

    public void setOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
        this.c = view$OnLongClickListener0;
    }
}

