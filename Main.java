import processing.core.PApplet;
import java.util.ArrayList;
import processing.core.PVector;

public class Main extends PApplet{

    ArrayList<PVector> snake = new ArrayList<>();
    ArrayList<PVector> apples = new ArrayList<>();

    int appleCount = 5;
    int frame;
    int boardSize = 8;
    int tileWidth = 100;
    int speed = 15;
    char facing = 'd';
    char nextDirection = 'd';

    boolean eating = false;
    boolean loop = true;

    public static void main(String[] args) {PApplet.main("Main", args);}

    public void setup(){
        noStroke();
        snake.add(new PVector(boardSize*tileWidth/2,boardSize*tileWidth/2));
    }

    public void settings() {
        size(800, 800);
    }


    public void draw() {
        if (frame == speed){
            move();
            addApples();
            drawBackground();
            drawApples();
            drawSnake();
            frame = 0;
            drawStats();
        }
        frame++;
    }

    public void drawSnake(){
        for (PVector segment : snake) {
            if (snake.indexOf(segment)<60)
                fill(0, 255 - snake.indexOf(segment)*3, 0);
            else
                fill(0,75,0);
            rect(segment.x, segment.y, tileWidth, tileWidth);
        }
    }

    public void drawApples(){
        for (PVector apple : apples) {
            fill(255, 0, 0);
            rect(apple.x, apple.y, tileWidth, tileWidth);
        }
    }

    public void addApples() {
        while (apples.size() < appleCount) {
            while (true) {
                boolean valid = true;
                int x = tileWidth * ((int) random(boardSize));
                int y = tileWidth * ((int) random(boardSize));
                for (PVector segment : snake) {
                    if (segment.x == x && segment.y == y) {
                        valid = false;
                    }
                }
                for (PVector apple : apples) {
                    if (apple.x == x && apple.y == y) {
                        valid = false;
                    }
                }
                if (valid) {
                    apples.add(new PVector(x, y));
                    break;
                }
            }
        }
    }

    public void move(){
        snake.add(0, new PVector(snake.get(0).x, snake.get(0).y));

        if (nextDirection == 'w'){
            snake.get(0).y = snake.get(0).y-tileWidth;
        } else if (nextDirection == 's'){
            snake.get(0).y = snake.get(0).y+tileWidth;
        } else if (nextDirection == 'a'){
            snake.get(0).x = snake.get(0).x-tileWidth;
        } else if (nextDirection == 'd'){
            snake.get(0).x = snake.get(0).x+tileWidth;
        }

        facing = nextDirection;
        eating = false;

        if (key == 'w'){ facing = 'w'; }
        if (key == 's'){ facing = 's'; }
        if (key == 'a') { facing = 'a'; }
        if (key == 'd'){ facing = 'd'; }

        for(PVector apple : apples) {
            if (snake.get(0).equals(apple)){
                eating = true;
                println("eat");
                apples.remove(apple);
                break;
            }
        }
        if(!eating)
            snake.remove(snake.size()-1);

        for (int i = 1; i < snake.size(); i++) {
            if(snake.get(0).x == snake.get(i).x && snake.get(0).y == snake.get(i).y){
                onDeath();
            }
        }
        if (loop) {
            if (snake.get(0).x <= -tileWidth)
                snake.get(0).x = tileWidth * (boardSize - 1);
            if (snake.get(0).x >= boardSize * tileWidth)
                snake.get(0).x = 0;

            if (snake.get(0).y <= -tileWidth)
                snake.get(0).y = tileWidth * (boardSize - 1);
            if (snake.get(0).y >= boardSize * tileWidth)
                snake.get(0).y = 0;
        } else {
            if(snake.get(0).x <= -tileWidth || snake.get(0).x >= boardSize*(tileWidth) || snake.get(0).y <= -tileWidth || snake.get(0).y >= boardSize*(tileWidth)) {
                onDeath();
            }
        }
    }
    public void drawBackground() {
        fill(0,0,0);
        rect(0,0,boardSize*tileWidth,boardSize*tileWidth);
    }

    public void drawStats(){
        fill(255,255,255);
        text("Score: " + snake.size(), 20, 20);
        text("Apple Count: " + appleCount, 80, 20);
        text("Key: " + key, 700, 20);
        text("Facing: " + facing, 700, 40);

    }

    public void keyPressed() {
        if (key == 'w' && facing != 's') nextDirection = 'w';
        if (key == 's' && facing != 'w') nextDirection = 's';
        if (key == 'a' && facing != 'd') nextDirection = 'a';
        if (key == 'd' && facing != 'a') nextDirection = 'd';
    }

    public void onDeath(){
        snake.clear();
        apples.clear();
        snake.add(new PVector(boardSize*tileWidth/2,boardSize*tileWidth/2));
    }
}