package net.daum.android.cafe.model.map;

import Ab.w;
import B.e;
import java.io.Serializable;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.dao.base.a;
import net.daum.android.cafe.model.write.WritableData;
import net.daum.android.cafe.util.z;

public class AttachMapModel implements Serializable, WritableData {
    private String addr;
    private String docId;
    private String label;
    private String placeId;
    private String positionX;
    private String positionY;
    private String rcode;
    private static final long serialVersionUID = 0xE94647AFE856AB64L;

    public AttachMapModel() {
        super();
        this.docId = "";
        this.label = "";
        this.addr = "";
        this.positionX = "";
        this.positionY = "";
        this.rcode = "";
        this.placeId = "";
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public void convertDataForTempWrite() {
    }

    public String getAddr() {
        return this.addr;
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public String getArticleContent() {
        return e.o("<p class=\"cafe-editor-map\">", w.getMapKey(this), "</p>");
    }

    public String getDocId() {
        return this.docId;
    }

    public String getLabel() {
        return this.label;
    }

    public String getPlaceId() {
        return this.placeId;
    }

    public String getPositionX() {
        return this.positionX;
    }

    public String getPositionY() {
        return this.positionY;
    }

    public String getRcode() {
        return this.rcode;
    }

    // 去混淆评级： 低(20)
    public String getSnapshot() {
        return z.isEmpty(this.positionX) || z.isEmpty(this.positionY) ? "" : String.format("%1$s/location/image?x=%2$s&y=%3$s", a.INSTANCE.getUrlWithV1(), this.positionX, this.positionY);
    }

    @Override  // net.daum.android.cafe.model.write.WritableData
    public WriteContentType getType() {
        return WriteContentType.MAP;
    }

    public void setAddr(String s) {
        this.addr = s;
    }

    public void setDocId(String s) {
        this.docId = s;
    }

    public void setLabel(String s) {
        this.label = s;
    }

    public void setPlaceId(String s) {
        this.placeId = s;
    }

    public void setPositionX(String s) {
        this.positionX = s;
    }

    public void setPositionY(String s) {
        this.positionY = s;
    }

    public void setRcode(String s) {
        this.rcode = s;
    }
}

