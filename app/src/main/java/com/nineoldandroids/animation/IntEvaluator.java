package com.nineoldandroids.animation;

/* JADX INFO: loaded from: classes.dex */
public class IntEvaluator implements TypeEvaluator<Integer> {
    @Override // com.nineoldandroids.animation.TypeEvaluator
    public Integer evaluate(float f, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        return Integer.valueOf((int) (((num2.intValue() - iIntValue) * f) + iIntValue));
    }
}
