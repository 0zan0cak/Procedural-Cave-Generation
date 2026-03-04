
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class MapGenerator {

    private final int width;
    private final int height;
    private int[][] map;
    private final int fillPercent;

    public MapGenerator(int width, int height, int fillPercent) {
        this.width = width;
        this.height = height;
        this.fillPercent = fillPercent;
        this.map = new int[width][height];
    }

    public void randomFillMap() {
        Random rand = new Random();

        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {

                if (i == 0 || i == width - 1 || j == 0 || j == height - 1) {
                    map[i][j] = 1;
                } else {
                    map[i][j] = (rand.nextInt(100) < fillPercent) ? 1 : 0;
                }
            }
        }
    }

    public int getSurroudingWallCount(int gridX, int gridY) {
        int wallCount = 0;
        for (int ix = gridX - 1; ix <= gridX + 1; ix++) {
            for (int iy = gridY - 1; iy <= gridY + 1; iy++) {
                if (ix == gridX && iy == gridY) {
                    continue;
                }

                if (ix < 0 || ix >= width || iy < 0 || iy >= height) {
                    wallCount++;
                } else {
                    wallCount += map[ix][iy];
                }
            }
        }
        return wallCount;
    }

    public void printMap() {
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                if (map[i][j] == 1) {
                    System.out.print("#"); //Wall
                } else {
                    System.out.print(" "); // Space
                }
            }
            System.out.println();
        }
    }

    public void smoothMap() {
        int[][] newMap = new int[width][height];

        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                if (i == 0 || i == width - 1 || j == 0 || j == height - 1) {
                    newMap[i][j] = 1;
                    continue;
                }

                int neighborWallCount = getSurroudingWallCount(i, j);

                if (neighborWallCount > 4) {
                    newMap[i][j] = 1;
                } else if (neighborWallCount < 4) {
                    newMap[i][j] = 0;
                } else {
                    newMap[i][j] = map[i][j];
                }
            }
        }
        this.map = newMap;
    }

    static class Coord {

        public int tileX;
        public int tileY;

        public Coord(int x, int y) {
            this.tileX = x;
            this.tileY = y;
        }
    }

    public List<Coord> getRegion(int startX, int startY, boolean[][] visited) {
        List<Coord> tiles = new ArrayList<>();
        Queue<Coord> queue = new LinkedList<>();

        queue.add(new Coord(startX, startY));
        visited[startX][startY] = true;

        while (!queue.isEmpty()) {
            Coord tile = queue.remove();
            tiles.add(tile);

            int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

            for (int[] dir : directions) {
                int nextX = tile.tileX + dir[0];
                int nextY = tile.tileY + dir[1];

                if (nextX >= 0 && nextX < width && nextY >= 0 && nextY < height) {
                    if (map[nextX][nextY] == 0 && !visited[nextX][nextY]) {
                        visited[nextX][nextY] = true;
                        queue.add(new Coord(nextX, nextY));
                    }
                }
            }
        }
        return tiles;
    }

    public void processMap() {
        boolean[][] visited = new boolean[width][height];

        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                if (map[i][j] == 0 && !visited[i][j]) {
                    List<Coord> room = getRegion(i, j, visited);
                    int roomSizeTreshold = 50;

                    if (room.size() < roomSizeTreshold) {
                        for (Coord tile : room) {
                            map[tile.tileX][tile.tileY] = 1;
                        }
                    }
                }
            }
        }
    }

    public void showGUI() {
        int tileSize = 15;

        String[] statusText = {"Start: Random Noise"};

        JFrame frame = new JFrame("Procedural Cave Generator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(width * tileSize + 50, height * tileSize + 50);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                for (int i = 0; i < width; i++) {
                    for (int j = 0; j < height; j++) {
                        if (map[i][j] == 1) {
                            g.setColor(Color.DARK_GRAY);
                        } else {
                            g.setColor(new Color(200, 200, 200));
                        }

                        g.fillRect(i * tileSize, j * tileSize, tileSize, tileSize);

                        // For grids
                        // g.setColor(Color.BLACK);
                        // g.drawRect(i * tileSize, j * tileSize, tileSize, tileSize);
                    }
                }
                g.setColor(new Color(0, 0, 0, 150));
                g.fillRect(10, 10, 320, 35);

                g.setColor(Color.WHITE);
                g.setFont(new Font("Consolas", Font.BOLD, 16));
                g.drawString(statusText[0], 20, 33);
            }
        };

        frame.add(panel);
        frame.setVisible(true);

        Timer timer = new Timer(1500, new ActionListener() {
            int generation = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (generation < 5) {
                    smoothMap();
                    panel.repaint();
                    generation++;
                    statusText[0] = "Generation: " + generation;
                } else if (generation == 5) {
                    processMap();
                    panel.repaint();
                    statusText[0] = "Map is Ready! Flood Fill applied.";
                    ((Timer) e.getSource()).stop();
                }
            }
        });

        timer.start();
    }

    public static void main(String[] args) {
        MapGenerator generator = new MapGenerator(70, 50, 48);
        generator.randomFillMap();

        generator.showGUI();
    }
}
