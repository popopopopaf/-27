package com.example.pr27;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private ImageView car1, car2;
    private Button btnPlayer1, btnPlayer2, btnStart;
    private TextView tvResult;

    private boolean gameStarted = false;
    private boolean gameFinished = false;
    private int car1Position = 0;
    private int car2Position = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupButtons();
    }

    private void initViews() {
        car1 = findViewById(R.id.car1);
        car2 = findViewById(R.id.car2);
        btnPlayer1 = findViewById(R.id.btnPlayer1);
        btnPlayer2 = findViewById(R.id.btnPlayer2);
        btnStart = findViewById(R.id.btnStart);
        tvResult = findViewById(R.id.tvResult);
    }

    private void setupButtons() {
        // Кнопка старт/пауза
        btnStart.setOnClickListener(v -> {
            if (!gameStarted && !gameFinished) {
                startGame();
            } else if (gameStarted && !gameFinished) {
                pauseGame();
            } else {
                restartGame();
            }
        });

        // Кнопка игрока 1
        btnPlayer1.setOnClickListener(v -> {
            if (gameStarted && !gameFinished) {
                moveCar1();
            }
        });

        // Кнопка игрока 2
        btnPlayer2.setOnClickListener(v -> {
            if (gameStarted && !gameFinished) {
                moveCar2();
            }
        });
    }

    private void startGame() {
        gameStarted = true;
        btnStart.setText("ПАУЗА");
        tvResult.setText("ГОНКА НАЧАЛАСЬ!");
        resetCarsPosition();
    }

    private void pauseGame() {
        gameStarted = false;
        btnStart.setText("ПРОДОЛЖИТЬ");
        tvResult.setText("ПАУЗА");
    }

    private void restartGame() {
        gameFinished = false;
        gameStarted = false;
        btnStart.setText("СТАРТ");
        tvResult.setText("ГОТОВЫ К ГОНКЕ!");
        resetCarsPosition();
    }

    private void resetCarsPosition() {
        car1Position = 0;
        car2Position = 0;
        updateCarsPosition();
    }

    private void moveCar1() {
        if (gameStarted && !gameFinished) {
            car1Position += 20 + (int)(Math.random() * 20); // Случайное ускорение
            updateCarsPosition();
            checkWinner();
        }
    }

    private void moveCar2() {
        if (gameStarted && !gameFinished) {
            car2Position += 20 + (int)(Math.random() * 20); // Случайное ускорение
            updateCarsPosition();
            checkWinner();
        }
    }

    private void updateCarsPosition() {
        // Обновляем позиции машин
        car1.setX(car1Position);
        car2.setX(car2Position);
    }

    private void checkWinner() {
        // Дистанция до финиша
        int FINISH_LINE = 800;
        if (car1Position >= FINISH_LINE && car2Position >= FINISH_LINE) {
            gameFinished = true;
            tvResult.setText("НИЧЬЯ!");
            btnStart.setText("ЗАНОВО");
        } else if (car1Position >= FINISH_LINE) {
            gameFinished = true;
            tvResult.setText("ИГРОК 1 ПОБЕДИЛ!");
            btnStart.setText("ЗАНОВО");
        } else if (car2Position >= FINISH_LINE) {
            gameFinished = true;
            tvResult.setText("ИГРОК 2 ПОБЕДИЛ!");
            btnStart.setText("ЗАНОВО");
        }
    }
}