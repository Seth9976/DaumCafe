package android.support.v4.media;

import android.annotation.SuppressLint;
import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.Log;

@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator CREATOR = null;
    public static final int RATING_3_STARS = 3;
    public static final int RATING_4_STARS = 4;
    public static final int RATING_5_STARS = 5;
    public static final int RATING_HEART = 1;
    public static final int RATING_NONE = 0;
    public static final int RATING_PERCENTAGE = 6;
    public static final int RATING_THUMB_UP_DOWN = 2;
    public final int b;
    public final float c;
    public Object d;

    static {
        RatingCompat.CREATOR = new E();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public RatingCompat(int v, float f) {
        super();
        this.b = v;
        this.c = f;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return this.b;
    }

    public static RatingCompat fromRating(Object object0) {
        RatingCompat ratingCompat0 = null;
        if(object0 != null) {
            int v = ((Rating)object0).getRatingStyle();
            if(((Rating)object0).isRated()) {
                switch(v) {
                    case 1: {
                        ratingCompat0 = RatingCompat.newHeartRating(((Rating)object0).hasHeart());
                        break;
                    }
                    case 2: {
                        ratingCompat0 = RatingCompat.newThumbRating(((Rating)object0).isThumbUp());
                        break;
                    }
                    case 3: 
                    case 4: 
                    case 5: {
                        ratingCompat0 = RatingCompat.newStarRating(v, ((Rating)object0).getStarRating());
                        break;
                    }
                    case 6: {
                        ratingCompat0 = RatingCompat.newPercentageRating(((Rating)object0).getPercentRating());
                        break;
                    }
                    default: {
                        return null;
                    }
                }
            }
            else {
                ratingCompat0 = RatingCompat.newUnratedRating(v);
            }
            ratingCompat0.d = object0;
        }
        return ratingCompat0;
    }

    public float getPercentRating() {
        return this.b != 6 || !this.isRated() ? -1.0f : this.c;
    }

    public Object getRating() {
        if(this.d == null) {
            int v = this.b;
            if(this.isRated()) {
                switch(v) {
                    case 1: {
                        this.d = Rating.newHeartRating(this.hasHeart());
                        return this.d;
                    }
                    case 2: {
                        this.d = Rating.newThumbRating(this.isThumbUp());
                        return this.d;
                    }
                    case 3: 
                    case 4: 
                    case 5: {
                        this.d = Rating.newStarRating(v, this.getStarRating());
                        return this.d;
                    }
                    case 6: {
                        this.d = Rating.newPercentageRating(this.getPercentRating());
                        return this.d;
                    }
                    default: {
                        return null;
                    }
                }
            }
            this.d = Rating.newUnratedRating(v);
        }
        return this.d;
    }

    public int getRatingStyle() {
        return this.b;
    }

    public float getStarRating() {
        return this.b != 3 && this.b != 4 && this.b != 5 || !this.isRated() ? -1.0f : this.c;
    }

    public boolean hasHeart() {
        return this.b == 1 ? this.c == 1.0f : false;
    }

    public boolean isRated() {
        return this.c >= 0.0f;
    }

    public boolean isThumbUp() {
        return this.b == 2 ? this.c == 1.0f : false;
    }

    // 去混淆评级： 低(20)
    public static RatingCompat newHeartRating(boolean z) {
        return z ? new RatingCompat(1, 1.0f) : new RatingCompat(1, 0.0f);
    }

    public static RatingCompat newPercentageRating(float f) {
        if(f >= 0.0f && f <= 100.0f) {
            return new RatingCompat(6, f);
        }
        Log.e("Rating", "Invalid percentage-based rating value");
        return null;
    }

    public static RatingCompat newStarRating(int v, float f) {
        float f1;
        switch(v) {
            case 3: {
                f1 = 3.0f;
                break;
            }
            case 4: {
                f1 = 4.0f;
                break;
            }
            case 5: {
                f1 = 5.0f;
                break;
            }
            default: {
                Log.e("Rating", "Invalid rating style (" + v + ") for a star rating");
                return null;
            }
        }
        if(f >= 0.0f && f <= f1) {
            return new RatingCompat(v, f);
        }
        Log.e("Rating", "Trying to set out of range star-based rating");
        return null;
    }

    // 去混淆评级： 低(20)
    public static RatingCompat newThumbRating(boolean z) {
        return z ? new RatingCompat(2, 1.0f) : new RatingCompat(2, 0.0f);
    }

    public static RatingCompat newUnratedRating(int v) {
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                return new RatingCompat(v, -1.0f);
            }
            default: {
                return null;
            }
        }
    }

    @Override
    public String toString() {
        return "Rating:style=" + this.b + " rating=" + (this.c < 0.0f ? "unrated" : String.valueOf(this.c));
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.b);
        parcel0.writeFloat(this.c);
    }
}

