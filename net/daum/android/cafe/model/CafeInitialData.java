package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.util.z;

public class CafeInitialData {
    private String categoryId;
    private String categoryType;
    private String dataId;
    private String fldId;
    private String grpCode;
    private CafeFragmentType type;

    public CafeInitialData() {
        super();
        this.grpCode = "";
        this.fldId = "";
        this.dataId = "";
        this.categoryId = "";
        this.categoryType = "";
        this.type = CafeFragmentType.CAFE_HOME;
    }

    public CafeInitialData(CafeFragmentType cafeFragmentType0, String s, String s1) {
        super();
        this.grpCode = "";
        this.fldId = "";
        this.dataId = "";
        this.type = cafeFragmentType0;
        this.categoryType = s;
        this.categoryId = s1;
    }

    public CafeInitialData(CafeFragmentType cafeFragmentType0, String s, String s1, String s2) {
        super();
        this.categoryId = "";
        this.categoryType = "";
        this.type = cafeFragmentType0;
        this.grpCode = s;
        this.fldId = s1;
        this.dataId = s2;
    }

    public void clearArticle() {
        this.dataId = "";
        this.type = CafeFragmentType.FOLDER_FROM_SCHEME;
    }

    public void clearFldAndArticle() {
        this.fldId = "";
        this.dataId = "";
        this.type = CafeFragmentType.CAFE_HOME;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public String getCategoryType() {
        return this.categoryType;
    }

    public String getDataId() {
        return this.dataId;
    }

    public String getFldId() {
        return this.fldId;
    }

    public String getGrpCode() {
        return this.grpCode;
    }

    public String getPath() {
        if(this.notEmpty(this.grpCode)) {
            if(this.notEmpty(this.fldId)) {
                return this.notEmpty(this.dataId) ? this.grpCode + "/" + this.fldId + "/" + this.dataId : this.grpCode + "/" + this.fldId;
            }
            return this.grpCode;
        }
        return !this.notEmpty(this.categoryType) || !this.notEmpty(this.categoryId) ? "" : this.categoryType + "/" + this.categoryId;
    }

    public CafeFragmentType getType() {
        return this.type;
    }

    private boolean notEmpty(String s) {
        return z.isNotEmpty(s);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CafeInitialData{type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", grpCode=\'");
        stringBuilder0.append(this.grpCode);
        stringBuilder0.append("\', fldId=\'");
        stringBuilder0.append(this.fldId);
        stringBuilder0.append("\', dataId=\'");
        return j0.r(stringBuilder0, this.dataId, "\'}");
    }
}

