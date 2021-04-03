package com.example.android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.example.android.R;

public class elementView extends RelativeLayout {
    public boolean isChose=false;

    public elementView(Context context) {
        super(context);
        init();
    }

    public elementView (Context context,AttributeSet attrs){
        super(context,attrs);
        init();
    }

    public elementView (Context context, AttributeSet attrs, int defStyleAttr){
        super(context,attrs,defStyleAttr);
        init();
    }

    /*
    绑定控件监听事件
     */
    private void init(){
        View inflate = inflate(getContext(), R.layout.element_view, this);
        inflate.setOnClickListener(view -> {
            if(!isChose) {
                inflate.findViewById(R.id.is_chose).setVisibility(VISIBLE);
                isChose=true;
            }
            else {
                inflate.findViewById(R.id.is_chose).setVisibility(INVISIBLE);
                isChose=false;
            }
        });
    }
}
