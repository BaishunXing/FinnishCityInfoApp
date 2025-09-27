package com.example.anew.finland;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;

import com.jjoe64.graphview.GraphView;

public class MyGraphView extends GraphView {

    public MyGraphView(Context context) {
        super(context);
    }

    public MyGraphView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public MyGraphView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

    }
}