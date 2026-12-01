package entity;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import engine.DrawManager.SpriteType;
import entity.firing.HoverFiring;
import entity.firing.RandomFiring;
import entity.movement.DiveMovement;
import entity.movement.HoverMovement;
import entity.movement.ZigzagMovement;
import org.junit.jupiter.api.Test;

class EndlessEnemyFactoryTest {

    @Test
    void typeAZigzagsAndFiresRandomly() {
        ZigzagEnemyShip enemy =
                EndlessEnemyFactory.create(0, 0, SpriteType.EnemyShipA1, 1);
        assertInstanceOf(ZigzagMovement.class, enemy.getMovement());
        assertInstanceOf(RandomFiring.class, enemy.getFiring());
    }

    @Test
    void typeBDivesAndFiresRandomly() {
        ZigzagEnemyShip enemy =
                EndlessEnemyFactory.create(0, 0, SpriteType.EnemyShipB1, 1);
        assertInstanceOf(DiveMovement.class, enemy.getMovement());
        assertInstanceOf(RandomFiring.class, enemy.getFiring());
    }

    @Test
    void typeCHoversAndFiresWhileStopped() {
        ZigzagEnemyShip enemy =
                EndlessEnemyFactory.create(0, 0, SpriteType.EnemyShipC1, 1);
        assertInstanceOf(HoverMovement.class, enemy.getMovement());
        assertInstanceOf(HoverFiring.class, enemy.getFiring());
    }
}
