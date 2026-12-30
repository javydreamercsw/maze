/*
 * Copyright 2017 Javier Ortiz Bultron <javier.ortiz.78@gmail.com>.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package maze.room;

import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import maze.Direction;
import maze.test.TestHelper;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 *
 * @author Javier Ortiz Bultron <javier.ortiz.78@gmail.com>
 */
public class RoomTest {

    @Test
    public void playerArrowScalesWithRoomSize() {
        for (Direction direction : Direction.values()) {
            Rectangle small = playerBounds(16, 16, direction);
            Rectangle normal = playerBounds(40, 40, direction);
            Rectangle large = playerBounds(80, 80, direction);
            assertTrue(small.width < normal.width && normal.width < large.width);
            assertTrue(small.height < normal.height && normal.height < large.height);
        }
    }

    @Test
    public void playerStaysInsideNarrowRoomsAfterRotation() {
        for (Direction direction : Direction.values()) {
            playerBounds(8, 80, direction);
            playerBounds(80, 8, direction);
            playerBounds(1, 1, direction);
        }
    }

    private Rectangle playerBounds(int width, int height, Direction direction) {
        Room room = new Room(1);
        room.setInRoom(true);
        Rectangle area = new Rectangle(12, 12, width, height);
        BufferedImage image = new BufferedImage(width + 24, height + 24, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        try {
            room.draw(g, area.x, area.y, width, height, direction);
        } finally {
            g.dispose();
        }

        Rectangle bounds = new Rectangle(-1, -1);
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if (image.getRGB(x, y) == Room.PLAYER_COLOR.getRGB()) {
                    bounds.add(new Rectangle(x, y, 1, 1));
                }
            }
        }
        assertTrue("Player should be visible", !bounds.isEmpty());
        assertTrue("Player should fit inside room", area.contains(bounds));
        return bounds;
    }

    /**
     * Test of clone method, of class Room.
     *
     * @throws java.lang.Exception
     */
    @Test
    public void testClone() throws Exception {
        System.out.println("clone");
        Room instance = new Room(1);
        instance.setLocation(new Point(1, 2));
        Room result = (Room) instance.clone();
        TestHelper.compareRooms(instance, result);
    }
}
