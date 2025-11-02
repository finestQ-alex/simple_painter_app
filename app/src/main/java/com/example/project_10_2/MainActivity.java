package com.example.project_10_2;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;

public class MainActivity extends AppCompatActivity {
    final static int Line = 1; // switch 구문에서 인식이 안되므로 상수로 변경 원래는 if문 사용해야 한다.
    final static int Circle = 2; // switch 구문에서 인식이 안되므로 상수로 변경 원래는 if문 사용해야 한다.
    static int curShape = 1;

    // 터치 지점 과 손을 뗀 곳의 좌표의 변수
    int startX = -1;
    int startY = -1;
    int stopX = -1;
    int stopY = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // setContentView(R.layout.activity_main); 이번 프로젝트는 xml을 사용하지 않습니다.
        setContentView(new MyGraphicView(this));
        setTitle("간단 그림판");
    }

    class MyGraphicView extends View {

        public MyGraphicView(Context context) {
            super(context);
        }

        @Override
        // 화면 터치시 발생되는 이벤트
        public boolean onTouchEvent(MotionEvent event) {
            switch (event.getAction()) {
                case MotionEvent.ACTION_DOWN:
                    // 터치한 곳을 시작점으로 잡고 작업
                    startX = (int) event.getX();
                    startY = (int) event.getY();
                    break;
                case MotionEvent.ACTION_MOVE:
                case MotionEvent.ACTION_UP:
                    // 손을 떼는 곳이 종료 지점
                    stopX = (int) event.getX();
                    stopY = (int) event.getY();
                    this.invalidate(); // 계속 화면 갱신
                    break;
            }
            return true;
        }

        @Override
        // 그리기 기능 구현
        protected void onDraw(@NonNull Canvas canvas) {
            super.onDraw(canvas);
            Paint paint = new Paint();

            paint.setAntiAlias(true);
            paint.setStrokeWidth(5);
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(Color.RED);

            switch (curShape) {
                case Line:
                    canvas.drawLine(startX, startY, stopX, stopY, paint);
                    break;
                case Circle:
                    int radius = (int) Math.sqrt(Math.pow(stopX - startX, 2) + Math.pow(stopY - startY, 2)); // 반지름 구하는 공식
                    canvas.drawCircle(startX, startY, radius, paint);
                    break;
            }
        }
    }

    @Override
    // 메뉴 만들기
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        menu.add(0, 1, 0, "선 그리기"); // 첫번째 메뉴
        menu.add(0, 2, 0, "원 그리기"); // 두번째 메뉴
        return true;
    }

    @Override
    // 메뉴 선택시 동작
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case 1:
                // 선 그리기
                curShape = Line;
                return true;
            case 2:
                // 원 그리기
                curShape = Circle;
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}