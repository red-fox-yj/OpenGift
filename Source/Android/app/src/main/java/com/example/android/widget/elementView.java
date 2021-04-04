package com.example.android.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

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
        // 这里取得 declare-styleable 集合
        TypedArray typedArray =  context.obtainStyledAttributes(attrs,R.styleable.elementView);
        // 这里从集合里取出相对应的属性值。 参数2：如果使用者没有配置该属性时，所用的默认值
        String text = typedArray.getString(R.styleable.elementView_mText);
        TextView item = (TextView)findViewById(R.id.item);
        item.setText(text);
        int color=typedArray.getColor(R.styleable.elementView_mColor,getResources().getColor(R.color.transparent));
        item.setBackgroundColor(color);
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
