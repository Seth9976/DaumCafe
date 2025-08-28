package net.daum.android.cafe.model.write;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.Board;

public class BoardHasTemplate extends Board {
    private List templateContent;

    public BoardHasTemplate() {
        super();
        this.templateContent = new ArrayList();
    }

    public List getTemplateContent() {
        return this.templateContent;
    }

    public void setTemplateContent(List list0) {
        this.templateContent = list0;
    }
}

