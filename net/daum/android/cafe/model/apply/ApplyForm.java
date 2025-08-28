package net.daum.android.cafe.model.apply;

import java.util.ArrayList;

public class ApplyForm {
    private String description;
    private ArrayList images;
    private ArrayList questions;

    public ApplyForm(String s, ArrayList arrayList0, ArrayList arrayList1) {
        super();
        this.description = s;
        this.questions = arrayList0;
        this.images = arrayList1;
    }

    public String getDescription() {
        return this.description;
    }

    public ArrayList getImages() {
        return this.images;
    }

    public ArrayList getQuestions() {
        return this.questions;
    }

    public void setDescription(String s) {
        this.description = s;
    }

    public void setImages(ArrayList arrayList0) {
        this.images = arrayList0;
    }

    public void setQuestions(ArrayList arrayList0) {
        this.questions = arrayList0;
    }
}

