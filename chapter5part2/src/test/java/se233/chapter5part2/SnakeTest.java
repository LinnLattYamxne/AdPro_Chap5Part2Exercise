package se233.chapter5part2;

import javafx.geometry.Point2D;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se233.chapter5part2.model.Direction;
import se233.chapter5part2.model.Food;
import se233.chapter5part2.model.Snake;
import se233.chapter5part2.model.SpecialFood;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SnakeTest {
    private Snake snake;
    private Food food;

    //    @BeforeAll
//    public static void initJfxRuntime(){
//        javafx.application.Platform.startup(()-> {});
//    }
    @BeforeEach
    public void setup(){
        snake = new Snake(new Point2D(0, 0));
        Food normalFood = new Food(new Point2D(0,0));
        SpecialFood specialFood = new SpecialFood(new Point2D(0,0));

    }
    @Test
    public void initialPosition_shouldBe_atOrigin(){
        assertEquals(snake.getHead(), new Point2D(0, 0));
    }
    @Test
    public void move_afterInitialized_headShouldBeInDownwardDirection() {
        snake.setDirection(Direction.DOWN);
        snake.move();
        assertEquals(snake.getHead(), new Point2D(0, 1));
    }
    @Test
    public void grow_shouldIncreaseLengthByOne(){
        snake.grow();
        assertEquals(snake.getLength(),2);
    }
    @Test
    public void grow_shouldAddPreviousHeadToBody(){
        Point2D cur_head = snake.getHead();
        snake.move();
        snake.grow();
        assertTrue(snake.getBody().contains(cur_head));
    }
    @Test
    public void collided_withSnake_shouldBeDetected(){
        Food food =new Food(new Point2D(0,0));
        assertTrue(snake.collided(food));
    }
    @Test
    public void checkDead_ifHitGameBorder_snakeWillDie() {
        snake = new Snake(new Point2D(30,30));
        snake.setDirection(Direction.RIGHT);
        snake.move();
        assertTrue(snake.checkDead());
    }
    @Test
    public void checkDead_ifHitItself_snakeWillDie() {
        snake = new Snake(new Point2D(0,0));
        snake.setDirection(Direction.DOWN);
        snake.move();
        snake.grow();
        snake.setDirection(Direction.LEFT);
        snake.move();
        snake.grow();
        snake.setDirection(Direction.UP);
        snake.move();
        snake.grow();
        snake.setDirection(Direction.RIGHT);
        snake.move();
        snake.grow();
        assertTrue(snake.checkDead());
    }

    @Test
    public void score_shouldIncreaseByOne_whenFoodIsEaten() {
        Food foodAtHead = new Food(snake.getHead());
        snake.collided(foodAtHead); // grows and adds 1 point internally
        assertEquals(1, snake.getScore());
    }

    @Test
    public void score_shouldIncreaseByFive_whenSpecialFoodIsEaten() {
        SpecialFood specialFoodAtHead = new SpecialFood(snake.getHead());
        snake.collided(specialFoodAtHead); // grows and adds 5 points internally
        assertEquals(5, snake.getScore());
    }

    @Test
    public void snake_shouldNotReverseDirectionDirectly() {
        // Start moving right
        snake.setDirection(Direction.RIGHT);

        // Try to reverse to left immediately
        snake.setDirection(Direction.LEFT);

        // Direction should remain RIGHT
        assertEquals(Direction.RIGHT, snake.getDirection(),
                "Snake should not be able to reverse direction directly");

        // Change to UP (allowed)
        snake.setDirection(Direction.UP);
        assertEquals(Direction.UP, snake.getDirection(),
                "Snake should be able to turn UP from RIGHT");

        // Now try to reverse to DOWN immediately (not allowed)
        snake.setDirection(Direction.DOWN);
        assertEquals(Direction.UP, snake.getDirection(),
                "Snake should not reverse from UP to DOWN directly");
    }

}