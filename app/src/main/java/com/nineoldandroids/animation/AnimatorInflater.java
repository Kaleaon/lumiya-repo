package com.nineoldandroids.animation;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.animation.AnimationUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class AnimatorInflater {
    private static final int AnimatorSet_ordering = 0;
    private static final int Animator_duration = 1;
    private static final int Animator_interpolator = 0;
    private static final int Animator_repeatCount = 3;
    private static final int Animator_repeatMode = 4;
    private static final int Animator_startOffset = 2;
    private static final int Animator_valueFrom = 5;
    private static final int Animator_valueTo = 6;
    private static final int Animator_valueType = 7;
    private static final int PropertyAnimator_propertyName = 0;
    private static final int TOGETHER = 0;
    private static final int VALUE_TYPE_FLOAT = 0;
    private static final int[] AnimatorSet = {R.attr.ordering};
    private static final int[] PropertyAnimator = {R.attr.propertyName};
    private static final int[] Animator = {R.attr.interpolator, R.attr.duration, R.attr.startOffset, R.attr.repeatCount, R.attr.repeatMode, R.attr.valueFrom, R.attr.valueTo, R.attr.valueType};

    private static Animator createAnimatorFromXml(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return createAnimatorFromXml(context, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0);
    }

    private static Animator createAnimatorFromXml(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i) throws XmlPullParserException, IOException {
        int i2 = 0;
        int depth = xmlPullParser.getDepth();
        ArrayList arrayList = null;
        Animator animatorLoadObjectAnimator = null;
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("objectAnimator")) {
                    animatorLoadObjectAnimator = loadObjectAnimator(context, attributeSet);
                } else if (name.equals("animator")) {
                    animatorLoadObjectAnimator = loadAnimator(context, attributeSet, null);
                } else {
                    if (!name.equals("set")) {
                        throw new RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                    }
                    animatorLoadObjectAnimator = new AnimatorSet();
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AnimatorSet);
                    TypedValue typedValue = new TypedValue();
                    typedArrayObtainStyledAttributes.getValue(0, typedValue);
                    createAnimatorFromXml(context, xmlPullParser, attributeSet, (AnimatorSet) animatorLoadObjectAnimator, typedValue.type != 16 ? 0 : typedValue.data);
                    typedArrayObtainStyledAttributes.recycle();
                }
                if (animatorSet != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(animatorLoadObjectAnimator);
                }
                arrayList = arrayList;
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorArr[i2] = (Animator) it.next();
                i2++;
            }
            if (i != 0) {
                animatorSet.playSequentially(animatorArr);
            } else {
                animatorSet.playTogether(animatorArr);
            }
        }
        return animatorLoadObjectAnimator;
    }

    public static Animator loadAnimator(Context context, int i) throws Resources.NotFoundException {
        XmlResourceParser animation = null;
        try {
            try {
                animation = context.getResources().getAnimation(i);
                Animator animatorCreateAnimatorFromXml = createAnimatorFromXml(context, animation);
                if (animation != null) {
                    animation.close();
                }
                return animatorCreateAnimatorFromXml;
            } catch (IOException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e);
                throw notFoundException;
            } catch (XmlPullParserException e2) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                notFoundException2.initCause(e2);
                throw notFoundException2;
            }
        } catch (Throwable th) {
            if (animation != null) {
                animation.close();
            }
            throw th;
        }
    }

    private static ValueAnimator loadAnimator(Context context, AttributeSet attributeSet, ValueAnimator valueAnimator) throws Resources.NotFoundException {
        int dimension;
        int dimension2;
        int dimension3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Animator);
        long j = typedArrayObtainStyledAttributes.getInt(1, 0);
        long j2 = typedArrayObtainStyledAttributes.getInt(2, 0);
        int i = typedArrayObtainStyledAttributes.getInt(7, 0);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        boolean z = i == 0;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(5);
        boolean z2 = typedValuePeekValue != null;
        int i2 = !z2 ? 0 : typedValuePeekValue.type;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(6);
        boolean z3 = typedValuePeekValue2 != null;
        int i3 = !z3 ? 0 : typedValuePeekValue2.type;
        if ((z2 && i2 >= 28 && i2 <= 31) || (z3 && i3 >= 28 && i3 <= 31)) {
            z = false;
            valueAnimator.setEvaluator(new ArgbEvaluator());
        }
        if (z) {
            if (z2) {
                float f = i2 != 5 ? typedArrayObtainStyledAttributes.getFloat(5, 0.0f) : typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
                if (z3) {
                    valueAnimator.setFloatValues(f, i3 != 5 ? typedArrayObtainStyledAttributes.getFloat(6, 0.0f) : typedArrayObtainStyledAttributes.getDimension(6, 0.0f));
                } else {
                    valueAnimator.setFloatValues(f);
                }
            } else {
                valueAnimator.setFloatValues(i3 != 5 ? typedArrayObtainStyledAttributes.getFloat(6, 0.0f) : typedArrayObtainStyledAttributes.getDimension(6, 0.0f));
            }
        } else if (z2) {
            if (i2 != 5) {
                dimension = (i2 >= 28 && i2 <= 31) ? typedArrayObtainStyledAttributes.getColor(5, 0) : typedArrayObtainStyledAttributes.getInt(5, 0);
            } else {
                dimension = (int) typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            }
            if (z3) {
                if (i3 != 5) {
                    dimension2 = (i3 >= 28 && i3 <= 31) ? typedArrayObtainStyledAttributes.getColor(6, 0) : typedArrayObtainStyledAttributes.getInt(6, 0);
                } else {
                    dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
                }
                valueAnimator.setIntValues(dimension, dimension2);
            } else {
                valueAnimator.setIntValues(dimension);
            }
        } else if (z3) {
            if (i3 != 5) {
                dimension3 = (i3 >= 28 && i3 <= 31) ? typedArrayObtainStyledAttributes.getColor(6, 0) : typedArrayObtainStyledAttributes.getInt(6, 0);
            } else {
                dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
            }
            valueAnimator.setIntValues(dimension3);
        }
        valueAnimator.setDuration(j);
        valueAnimator.setStartDelay(j2);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            valueAnimator.setRepeatCount(typedArrayObtainStyledAttributes.getInt(3, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            valueAnimator.setRepeatMode(typedArrayObtainStyledAttributes.getInt(4, 1));
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId > 0) {
            valueAnimator.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        }
        typedArrayObtainStyledAttributes.recycle();
        return valueAnimator;
    }

    private static ObjectAnimator loadObjectAnimator(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        loadAnimator(context, attributeSet, objectAnimator);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PropertyAnimator);
        objectAnimator.setPropertyName(typedArrayObtainStyledAttributes.getString(0));
        typedArrayObtainStyledAttributes.recycle();
        return objectAnimator;
    }
}
