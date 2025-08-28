package sc;

import android.content.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.block.Block;
import pa.n;
import xd.m;

public final class c {
    public static final int $stable;
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static void a(HashMap hashMap0, List list0) {
        for(Object object0: list0) {
            Article article0 = (Article)object0;
            if(article0.getBlock() != null) {
                if(hashMap0.containsKey(article0.getUserid())) {
                    continue;
                }
                article0.setBlock(null);
            }
            else if(hashMap0.containsKey(article0.getUserid())) {
                article0.setBlock(((Block)hashMap0.get(article0.getUserid())));
            }
        }
    }

    public static final int getBlockRequestFailureResId(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "throwable");
        return !(throwable0 instanceof NestedCafeException) || !A.areEqual("51000", ((NestedCafeException)throwable0).getInternalResultCode()) ? Z0.Toast_block_failure : Z0.error_code_51000;
    }

    public final void init(HashMap hashMap0, List list0) {
        A.checkNotNullParameter(hashMap0, "<this>");
        A.checkNotNullParameter(list0, "initList");
        hashMap0.clear();
        for(Object object0: list0) {
            Article article0 = (Article)object0;
            Block block0 = article0.getBlock();
            if(block0 != null) {
                hashMap0.put(article0.getUserid(), block0);
            }
        }
    }

    public final void moreThenUpdate(HashMap hashMap0, List list0, List list1) {
        A.checkNotNullParameter(hashMap0, "<this>");
        A.checkNotNullParameter(list0, "moreList");
        A.checkNotNullParameter(list1, "articleListForUpdate");
        for(Object object0: list0) {
            Article article0 = (Article)object0;
            Block block0 = article0.getBlock();
            if(block0 != null) {
                hashMap0.put(article0.getUserid(), block0);
            }
            else if(hashMap0.containsKey(article0.getUserid())) {
                hashMap0.remove(article0.getUserid());
            }
        }
        c.a(hashMap0, list1);
    }

    public final void removeThenUpdate(HashMap hashMap0, String s, List list0) {
        A.checkNotNullParameter(hashMap0, "<this>");
        A.checkNotNullParameter(s, "userId");
        A.checkNotNullParameter(list0, "articleListForUpdate");
        if(hashMap0.containsKey(s)) {
            hashMap0.remove(s);
        }
        c.a(hashMap0, list0);
    }

    public static final void showBlockDialog(Context context0, Runnable runnable0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(runnable0, "onBlock");
        new m(context0, 0, 2, null).setTitle(Z0.AlertDialog_block_cafe_user_title).setMessage(Z0.AlertDialog_block_cafe_user_message).setPositiveButton(Z0.block, new b(runnable0, 1)).setNegativeButton(Z0.cancel, new n(2)).show();
    }

    public static final void showUnblockDialog(Context context0, Runnable runnable0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(runnable0, "onUnblock");
        new m(context0, 0, 2, null).setTitle(Z0.AlertDialog_unblock_cafe_user_title).setMessage(Z0.AlertDialog_unblock_cafe_user_message).setPositiveButton(Z0.AlertDialog_select_button_unblock, new b(runnable0, 0)).setNegativeButton(Z0.cancel, new n(1)).show();
    }

    public final void updateThenUpdate(HashMap hashMap0, Map map0, Set set0, List list0) {
        A.checkNotNullParameter(hashMap0, "<this>");
        A.checkNotNullParameter(map0, "blockMap");
        A.checkNotNullParameter(set0, "unblockSet");
        A.checkNotNullParameter(list0, "articleListForUpdate");
        for(Object object0: map0.entrySet()) {
            hashMap0.put(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
        }
        for(Object object1: set0) {
            String s = (String)object1;
            if(hashMap0.containsKey(s)) {
                hashMap0.remove(s);
            }
        }
        c.a(hashMap0, list0);
    }
}

