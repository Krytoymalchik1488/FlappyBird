package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Tube {
    private Texture textureUpperTube;
    private Texture textureDownTube;

    private Random random;

    private int x, gapY;
    private int distanceBetweenTubes;

    private int speed = 7;
    private final int width = 250;
    private final int height = 500;
    private int gapHeight = 400;
    private int padding = 100;

    private boolean isPointReceived;

    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();

        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;

        textureUpperTube = new Texture("tubes/tube_flipped.png");
        textureDownTube = new Texture("tubes/tube.png");

        isPointReceived = false;
    }

    public boolean isHit(Bird bird) {
        // Отступы хитбокса внутрь от краёв картинок (чем больше число — тем меньше хитбокс)
        int birdPadX = 35; // сжатие хитбокса птички слева и справа
        int birdPadY = 30; // сжатие хитбокса птички сверху и снизу

        int tubePadX = 40; // сжатие хитбокса колонны слева и справа (отсекает лианы и края)
        int tubePadY = 20; // сжатие хитбокса колонны со стороны прохода

        // Границы хитбокса птички
        int birdLeft = bird.getX() + birdPadX;
        int birdRight = bird.getX() + bird.getWidth() - birdPadX;
        int birdBottom = bird.getY() + birdPadY;
        int birdTop = bird.getY() + bird.getHeight() - birdPadY;

        // Границы хитбокса колонн
        int tubeLeft = x + tubePadX;
        int tubeRight = x + width - tubePadX;
        int downTubeTop = gapY - gapHeight / 2 - tubePadY;
        int upperTubeBottom = gapY + gapHeight / 2 + tubePadY;

        boolean hitX = birdRight >= tubeLeft && birdLeft <= tubeRight;

        // Проверка столкновения с нижней колонной
        if (birdBottom <= downTubeTop && hitX) return true;
        // Проверка столкновения с верхней колонной
        if (birdTop >= upperTubeBottom && hitX) return true;

        return false;
    }

    public boolean needAddPoint(Bird bird) {
        return bird.getX() > x + width && !isPointReceived;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move() {
        x -= speed;

        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        }
    }

    public void dispose() {
        textureUpperTube.dispose();
        textureDownTube.dispose();
    }
}