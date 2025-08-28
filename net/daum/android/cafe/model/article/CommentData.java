package net.daum.android.cafe.model.article;

import com.google.gson.d;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.Comment;

public class CommentData {
    private int commentCount;
    private List comments;

    public CommentData(int v, List list0, String s, boolean z) {
        super();
        this.comments = new ArrayList();
        this.commentCount = v;
        for(Object object0: list0) {
            this.comments.add(new CommentRenderModel(((Comment)object0), s, z));
        }
    }

    public String getJsonString() {
        return new d().toJson(this);
    }
}

